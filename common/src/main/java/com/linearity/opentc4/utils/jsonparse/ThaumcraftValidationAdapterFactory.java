package com.linearity.opentc4.utils.jsonparse;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.AnnotationChecker;
import com.linearity.opentc4.utils.jsonparse.annotations.ValidatedBy;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ThaumcraftValidationAdapterFactory implements TypeAdapterFactory {

    public static final ThaumcraftValidationAdapterFactory
            INSTANCE = new ThaumcraftValidationAdapterFactory();

    protected ThaumcraftValidationAdapterFactory() {
    }

    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
        Class<? super T> clazz = type.getRawType();

        String pkg = clazz.getName();
        if (clazz.isPrimitive() || pkg.startsWith("java.") || pkg.startsWith("net.minecraft.")) {
            return gson.getDelegateAdapter(this, type);
        }
        var adapter = findAdapter(gson, type);

        return new TypeAdapter<>() {
            @Override
            public void write(JsonWriter out, T value) throws IOException {
                adapter.write(out, value);
            }

            @Override
            public T read(JsonReader in) throws IOException {
                String path = in.getPath();
                T obj = adapter.read(in);
                if (obj == null) return null;
                processAnnotations(obj, path);
                return obj;
            }

            private static <T> void processAnnotations(T obj, String path) {
                for (Class<?> c = obj.getClass(); c != null && c != Object.class;
                     c = c.getSuperclass()) {
                    for (Field field : c.getDeclaredFields()) {
                        for (Annotation ann : field.getAnnotations()) {
                            ValidatedBy meta =
                                    ann.annotationType().getAnnotation(ValidatedBy.class);
                            if (meta == null) continue;

                            try {
                                field.setAccessible(true);
                                var oldVal = field.get(obj);
                                AnnotationChecker checker =
                                        meta.value().getDeclaredConstructor().newInstance();

                                var newVal = checker.checkAndReplace(
                                        ann,
                                        oldVal,
                                        path + "." + field.getName()
                                );
                                if (newVal != oldVal) {
                                    field.set(obj, newVal);
                                }
                            } catch (ReflectiveOperationException e) {
                                throw new RuntimeException(
                                        "Cannot initialize checker: " + meta.value().getName(),
                                        e
                                );
                            }
                        }
                    }
                }
            }
        };
    }

    private <T> TypeAdapter<T> findAdapter(
            Gson gson,
            TypeToken<T> type
    ) {
        Class<? super T> clazz = type.getRawType();
        Codec<T> foundCodec = findCodec(clazz);
        TypeAdapter<T> baseAdapter = (foundCodec != null) ? createCodecAdapter(gson, foundCodec) : null;
        if (baseAdapter == null) {
            var disp = findDispatcher(clazz);
            if (disp != null) {
                baseAdapter = disp.create(gson, type);
            }
        }
        if (baseAdapter == null) {
            baseAdapter = gson.getDelegateAdapter(this, type);
        }
        return baseAdapter;
    }

    private static final String[] AUTO_USE_CODEC_FIELD_NAME = {"CODEC"};

    public static final Map<Class<?>,Codec<?>> REGISTERED_CODEC_CACHE = new ConcurrentHashMap<>();
    private static final Codec<?> FAKE_CODEC = ResourceLocation.CODEC;
    @SuppressWarnings("unchecked")
    private <T> Codec<T> findCodec(Class<? super T> claz) {

        var r = REGISTERED_CODEC_CACHE.computeIfAbsent(claz, clazz -> {
            for (var fieldName : AUTO_USE_CODEC_FIELD_NAME) {
                try {
                    var result = findFieldWithExpectedType(clazz, fieldName,Codec.class);
                    if (result != null) {
                        return result;
                    }
                } catch (NoSuchFieldException ignored) {

                } catch (IllegalAccessException e) {
                    OpenTC4.RESOURCE_MANAGER_LOGGER.warn("",new RuntimeException(
                            "found field " + fieldName + " but cannot access it in class:" + clazz.getName(),
                            e
                    ));
                }
            }
            return FAKE_CODEC;
        });
        if (r == FAKE_CODEC) return null;
        return (Codec<T>) r;
    }

    private static final String[] AUTO_FIND_ADAPTER_BY_NAME = {"DISPATCHER"};

    private static final Map<Class<?>,GsonDispatcher<?>> FOUND_DISPATCHER_CACHE = new ConcurrentHashMap<>();
    private static final GsonDispatcher<?> FAKE_DISPATCHER = new GsonDispatcher<>(IRenderableResearchItem.class);
    @SuppressWarnings("unchecked")
    private <T extends GsonDispatcher.ResourceLocationTypeOwner> GsonDispatcher<T> findDispatcher(
            Class<? super T> claz
    ) {
        var r = (GsonDispatcher<T>) FOUND_DISPATCHER_CACHE.computeIfAbsent(
                claz,clazz -> {
                    for (var fieldName : AUTO_FIND_ADAPTER_BY_NAME) {
                        try {
                            var result = findFieldWithExpectedType(
                                    clazz,
                                    fieldName,
                                    GsonDispatcher.class
                            );
                            if (result != null) {
                                return result;
                            }
                        } catch (NoSuchFieldException ignored) {

                        } catch (IllegalAccessException e) {
                            OpenTC4.RESOURCE_MANAGER_LOGGER.warn("",new RuntimeException(
                                    "found field " + fieldName + " but cannot access it in class:" + clazz.getName(),
                                    e
                            ));
                        }
                    }
                    return FAKE_DISPATCHER;
                }
        );
        if (r == FAKE_DISPATCHER) {
            return null;
        }

        return r;
    }

    @SuppressWarnings("unchecked")
    private static <T,A> @Nullable A findFieldWithExpectedType(
            Class<? super T> clazz,
            String fieldName,
            Class<A> expectedClass
    ) throws NoSuchFieldException, IllegalAccessException {
        Field f = clazz.getDeclaredField(fieldName);
        if (Modifier.isStatic(f.getModifiers())) {
            if (expectedClass.isAssignableFrom(f.getType())) {
                f.setAccessible(true);
                return (A) f.get(null);
            } else {
                OpenTC4.RESOURCE_MANAGER_LOGGER.warn("found field " + fieldName + " without expect type:" + clazz.getName() + " wanted:" + expectedClass);
            }
        }
        return null;
    }

    private <T> TypeAdapter<T> createCodecAdapter(Gson gson, Codec<T> codec) {
        return new TypeAdapter<>() {
            @Override
            public void write(JsonWriter out, T value) throws IOException {
                if (value == null) {
                    out.nullValue();
                    return;
                }
                JsonElement json = codec.encodeStart(JsonOps.INSTANCE, value)
                        .getOrThrow(
                                false, msg -> {
                                    throw new JsonParseException(msg);
                                }
                        );
                gson.toJson(json, out);
            }

            @Override
            public T read(JsonReader in) throws IOException {
                if (in.peek() == JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                JsonElement json = JsonParser.parseReader(in);
                return codec.parse(JsonOps.INSTANCE, json)
                        .getOrThrow(
                                false, msg -> {
                                    throw new JsonParseException(msg);
                                }
                        );
            }
        };
    }
}