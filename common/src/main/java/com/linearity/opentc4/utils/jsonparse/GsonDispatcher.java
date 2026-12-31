package com.linearity.opentc4.utils.jsonparse;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.*;
import net.minecraft.resources.ResourceLocation;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

import static com.linearity.opentc4.utils.jsonparse.GsonUtil.THAUMCRAFT_GSON;

public class GsonDispatcher<T extends GsonDispatcher.ResourceLocationTypeOwner>
        implements TypeAdapterFactory {
    public interface ResourceLocationTypeOwner {
        ResourceLocation opentc4$type();
    }

    private final Class<T> baseClass;
    private final String typeKey;
    private final Map<ResourceLocation, Class<? extends T>> subTypes = new ConcurrentHashMap<>();
    public final Codec<T> asDispatchCodec;

    public GsonDispatcher(Class<T> baseClass) {
        this(baseClass, "type");
    }

    public GsonDispatcher(Class<T> baseClass, String typeKey) {
        this.baseClass = baseClass;
        this.typeKey = typeKey;
        asDispatchCodec = asCodec(() -> THAUMCRAFT_GSON);
    }

    public void register(ResourceLocation id, Class<? extends T> clazz) {
        subTypes.put(id, clazz);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <R> TypeAdapter<R> create(Gson gson, TypeToken<R> type) {
        if (type.getRawType() != baseClass) {
            return null;
        }

        var jsonElementAdapter = gson.getAdapter(JsonElement.class);

        return (TypeAdapter<R>) new TypeAdapter<T>() {
            @Override
            public void write(JsonWriter out, T value) throws IOException {
                if (value == null) {
                    out.nullValue();
                    return;
                }
                TypeAdapter<T> delegate = (TypeAdapter<T>) gson.getDelegateAdapter(
                        GsonDispatcher.this,
                        TypeToken.get(value.getClass())
                );
                JsonObject obj = delegate.toJsonTree(value).getAsJsonObject();
                obj.addProperty(typeKey, value.opentc4$type().toString());
                jsonElementAdapter.write(out, obj);
            }

            @Override
            public T read(JsonReader in) throws IOException {
                String path = in.getPath();
                JsonElement element = jsonElementAdapter.read(in);
                if (!element.isJsonObject()) {
                    throw new JsonParseException("[" + path + "] must be json object");
                }

                var obj = element.getAsJsonObject();
                if (!obj.has(typeKey)) {
                    throw new JsonParseException("[" + path + "] requires dispatch key : \"" + typeKey + "\" " + baseClass);
                }

                String rawId = obj.get(typeKey).getAsString();
                final ResourceLocation id;
                try {
                    id = new ResourceLocation(rawId);
                } catch (Exception e) {
                    throw new JsonParseException(
                            "failed to parse resourceLocation for [" + path + "." + typeKey + "] : \"" + rawId + "\" " + baseClass,
                            e
                    );
                }

                Class<? extends T> targetClass = subTypes.get(id);
                if (targetClass == null) {
                    throw new JsonParseException("failed to parse unregistered type for [" + path + "." + typeKey + "] : \"" + id + "\" " + baseClass);
                }

                try {
                    return gson.fromJson(obj, targetClass);
                } catch (JsonParseException e) {
                    throw new JsonParseException(
                            baseClass+"failed to parse [" + path + "] (" + id + ") -> " + e.getMessage(),
                            e
                    );
                }
            }
        };
    }


    public Codec<T> asCodec(Supplier<Gson> gsonSupplier) {
        return Codec.of(
                new Encoder<T>() {
                    @Override
                    public <U> DataResult<U> encode(T input, DynamicOps<U> ops, U prefix) {
                        try {
                            var json = gsonSupplier.get().toJsonTree(input, baseClass);
                            return DataResult.success(JsonOps.INSTANCE.convertTo(ops, json));
                        } catch (Exception e) {
                            throw new RuntimeException("Failed to encode " + baseClass.getSimpleName(), e);
                        }
                    }
                },
                new Decoder<T>() {
                    @Override
                    public <U> DataResult<Pair<T, U>> decode(DynamicOps<U> ops, U input) {
                        try {
                            JsonElement json = ops.convertTo(JsonOps.INSTANCE, input);
                            T result = gsonSupplier.get().fromJson(json, baseClass);
                            return DataResult.success(Pair.of(result, input));
                        } catch (Exception e) {
                            throw new RuntimeException("Failed to decode " + baseClass.getSimpleName(), e);
                        }
                    }
                }
        );
    }
}
