package thaumcraft.client.gui.thaumonomicon.researchrenders.resourcepackload;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class DispatchCodecBasedReloadListener<T> extends SimpleJsonResourceReloadListener {
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    public final Codec<T> codec;
    public final Consumer<Map<ResourceLocation, T>> callback;

    public DispatchCodecBasedReloadListener(String path, Codec<T> dispatchCodec, Consumer<Map<ResourceLocation,T>> callback) {
        super(GSON, path);
        this.codec = dispatchCodec;
        this.callback = callback;
    }

    @Override
    protected void apply(
            Map<ResourceLocation, JsonElement> m,
            ResourceManager resourceManager,
            ProfilerFiller profilerFiller
    ) {
        Map<ResourceLocation, T> result = new HashMap<>();
        for (var entry : m.entrySet()) {
            var rl = entry.getKey();
            var researchCategoryJson = entry.getValue();
                var dataResult = codec.parse(JsonOps.INSTANCE, researchCategoryJson);
                var err = dataResult.error().orElse(null);
                if (err != null) {
                    OpenTC4.RESOURCE_MANAGER_LOGGER.error("failed to load research category {}:{}",rl,err.message());
                }
                var got = dataResult.result().orElse(null);
                if (got != null){
                    result.put(rl, got);
                }
        }
        callback.accept(result);
    }
}
