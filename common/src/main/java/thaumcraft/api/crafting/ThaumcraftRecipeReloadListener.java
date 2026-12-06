package thaumcraft.api.crafting;

import com.google.gson.*;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public abstract class ThaumcraftRecipeReloadListener extends SimpleJsonResourceReloadListener {
    public static final Logger RECIPE_LOAD_LOGGER = LogUtils.getLogger();
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    public ThaumcraftRecipeReloadListener(String directory) {
        super(GSON, directory);
    }
    @Override
    protected final void apply(Map<ResourceLocation, JsonElement> idToRecipeJson, ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        apply(idToRecipeJson);
    }
    public abstract void apply(Map<ResourceLocation, JsonElement> idToRecipeJson);
    public static String sha512Hex(Map<ResourceLocation, JsonElement> recipes) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-512");
            Map<ResourceLocation, JsonElement> sorted = new TreeMap<>(recipes);

            for (var entry : sorted.entrySet()) {
                byte[] idBytes = entry.getKey().toString().getBytes(StandardCharsets.UTF_8);
                byte[] jsonBytes = GSON.toJson(entry.getValue()).getBytes(StandardCharsets.UTF_8);

                // 写入长度前缀 + 分隔字节，防止边界拼接歧义（如 "ab"+"c" vs "a"+"bc"）
                digest.update(intToBytes(idBytes.length));
                digest.update(idBytes);
                digest.update((byte) '\n');
                digest.update(intToBytes(jsonBytes.length));
                digest.update(jsonBytes);
                digest.update((byte) '\n');
            }

            return HexFormat.of().formatHex(digest.digest());
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-512 not available", e);
        }
    }

    private static byte[] intToBytes(int value) {
        return new byte[] {
                (byte) (value >>> 24),
                (byte) (value >>> 16),
                (byte) (value >>> 8),
                (byte) value
        };
    }
    public static JsonElement canonicalizeJson(JsonElement element) {
        if (element == null || element.isJsonNull() || element.isJsonPrimitive()) {
            return element;
        }
        if (element.isJsonArray()) {
            JsonArray copy = new JsonArray();
            for (JsonElement item : element.getAsJsonArray()) {
                copy.add(canonicalizeJson(item));
            }
            return copy;
        }
        // JsonObject：按 key 排序重建
        JsonObject sortedObj = new JsonObject();
        List<String> keys = new ArrayList<>(element.getAsJsonObject().keySet());
        Collections.sort(keys);
        for (String key : keys) {
            sortedObj.add(key, canonicalizeJson(element.getAsJsonObject().get(key)));
        }
        return sortedObj;
    }
}
