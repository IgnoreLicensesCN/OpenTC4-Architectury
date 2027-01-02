package com.linearity.opentc4.utils.jsonparse;

import com.google.gson.*;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;

import java.io.IOException;
import java.lang.reflect.Modifier;

public class GsonUtil {
    public static class GsonExclusionStrategy implements ExclusionStrategy {
        public static final GsonExclusionStrategy INSTANCE = new GsonExclusionStrategy();

        protected GsonExclusionStrategy() {
        }

        @Override
        public boolean shouldSkipField(FieldAttributes f) {
            return f.getAnnotation(NoJsonSerialization.class) != null;
        }

        @Override
        public boolean shouldSkipClass(Class<?> clazz) {
            return false;
        }
    }

    public static class IngredientTypeAdapter extends TypeAdapter<Ingredient> {
        public static final IngredientTypeAdapter INSTANCE = new IngredientTypeAdapter();

        protected IngredientTypeAdapter() {
        }

        @Override
        public void write(JsonWriter out, Ingredient value) throws IOException {
            if (value == null) {
                out.nullValue();
                return;
            }
            Streams.write(value.toJson(), out);
        }

        @Override
        public Ingredient read(JsonReader in) throws IOException {
            if (in.peek() == JsonToken.NULL) {
                in.nextNull();
                return null;
            }
            JsonElement element = JsonParser.parseReader(in);
            return Ingredient.fromJson(element);
        }
    }

    public static @NotNull Gson THAUMCRAFT_GSON = new GsonBuilder()
            .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
            .registerTypeAdapterFactory(ThaumcraftValidationAdapterFactory.INSTANCE)
            .registerTypeAdapter(Aspect.class, codecAdapter(Aspects.CODEC))
            .registerTypeAdapter(ResourceLocation.class, codecAdapter(ResourceLocation.CODEC))
            .registerTypeAdapter(ItemStack.class, codecAdapter(ItemStack.CODEC))
            .registerTypeAdapter(BlockState.class, codecAdapter(BlockState.CODEC))
            .registerTypeAdapter(Component.class, codecAdapter(ExtraCodecs.COMPONENT))
            .registerTypeAdapter(Ingredient.class, IngredientTypeAdapter.INSTANCE)
            .registerTypeAdapter(
                    Enchantment.class,
                    codecAdapter(BuiltInRegistries.ENCHANTMENT.byNameCodec())
            )
            .excludeFieldsWithModifiers(Modifier.STATIC, Modifier.TRANSIENT, Modifier.FINAL)
            .setExclusionStrategies(GsonExclusionStrategy.INSTANCE)
            .create();

    public static <T> TypeAdapter<T> codecAdapter(Codec<T> codec) {
        return new TypeAdapter<>() {
            @Override
            public void write(JsonWriter out, T value) throws IOException {
                if (value == null) {
                    out.nullValue();
                    return;
                }
                var dataResult = codec.encodeStart(JsonOps.INSTANCE, value);
                var err = dataResult.error().orElse(null);
                if (err != null) {
                    throw new JsonParseException("Failed to encode value: " + err.message());
                }
                Streams.write(dataResult.result().orElseThrow(), out);
            }

            @Override
            public T read(JsonReader in) throws IOException {
                if (in.peek() == JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                String path = in.getPath();
                JsonElement el = Streams.parse(in);
                var dataResult = codec.parse(JsonOps.INSTANCE, el);

                var err = dataResult.error().orElse(null);
                if (err != null) {
                    throw new JsonParseException("Failed to parse field [" + path + "]: " + err.message());
                }
                return dataResult.result().orElseThrow();
            }
        };
    }
}
