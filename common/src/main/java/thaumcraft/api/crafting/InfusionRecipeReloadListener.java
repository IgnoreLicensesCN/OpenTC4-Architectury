package thaumcraft.api.crafting;

import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;
import thaumcraft.api.crafting.infusion.InfusionRecipe;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

//well i didnt want this before so you may only use "simple_infusion" and "simple_enchantment_infusion" now
//you may want to add more codec?do it before datapack reload
//keep as example.
public class InfusionRecipeReloadListener extends ThaumcraftRecipeReloadListener {
    public static InfusionRecipeReloadListener CLIENT_INSTANCE = new InfusionRecipeReloadListener();
    private static final Logger LOGGER = LogUtils.getLogger();
    public InfusionRecipeReloadListener() {
        super("thaumcraft_recipes/infusion");
    }

    public static final Map<ResourceLocation, JsonElement> validJsons = new ConcurrentHashMap<>();

    @Override
    public void apply(Map<ResourceLocation, JsonElement> idToRecipeJson) {
        validJsons.clear();
        for (var entry : idToRecipeJson.entrySet()) {
            var jsonID = entry.getKey();
            var json = canonicalizeJson(entry.getValue());
//            LOGGER.error("loaded infusion recipe failed for json {}: {}", jsonID, error)
            var rOe = InfusionRecipe.DISPATCH_CODEC.parse(JsonOps.INSTANCE, json);
            var e = rOe.error().orElse(null);
            if (e != null) {
                LOGGER.error("loaded recipe failed for json {}: {}", jsonID, e);
            }else {
                var r = rOe.result().orElse(null);//registered in constructor
                if (r != null) {
                    validJsons.put(jsonID,json);
                }
            }
        }
    }
}
