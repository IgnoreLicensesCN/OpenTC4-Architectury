package thaumcraft.api.crafting;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;
import thaumcraft.api.crafting.infusion.InfusionRecipe;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

//well i didnt want this before so you may only use "simple_infusion" and "simple_enchantment_infusion" now
//you may want to add more codec?do it before datapack reload
public class InfusionRecipeReloadListener extends SimpleJsonResourceReloadListener {
    public static InfusionRecipeReloadListener CLIENT_INSTANCE = new InfusionRecipeReloadListener();
    private static final Logger LOGGER = LogUtils.getLogger();
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    public InfusionRecipeReloadListener() {
        super(GSON, "thaumcraft_recipes/infusion");
    }

    public static final Map<ResourceLocation, JsonElement> validJsons = new ConcurrentHashMap<>();

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> idToRecipeJson, ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        apply(idToRecipeJson);
    }

    public void apply(Map<ResourceLocation, JsonElement> idToRecipeJson) {
        validJsons.clear();
        for (var entry : idToRecipeJson.entrySet()) {
            var jsonID = entry.getKey();
            var json = entry.getValue();
//            LOGGER.error("loaded infusion recipe failed for json {}: {}", jsonID, error)
            var rOe = InfusionRecipe.DISPATCH_CODEC.parse(JsonOps.INSTANCE, json);
            var e = rOe.error().orElse(null);
            if (e != null) {
                LOGGER.error("loaded infusion recipe failed for json {}: {}", jsonID, e);
            }else {
                var r = rOe.result().orElse(null);//registered in constructor
                if (r != null) {
                    validJsons.put(jsonID,json);
                }
            }
        }
    }
}
