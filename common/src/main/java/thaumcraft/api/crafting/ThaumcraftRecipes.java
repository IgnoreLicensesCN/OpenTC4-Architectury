package thaumcraft.api.crafting;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.TagItemMatcher;
import com.linearity.opentc4.utils.FastCrucibleRecipeMatcher;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import thaumcraft.api.crafting.arcane.AbstractArcaneRecipe;
import thaumcraft.api.crafting.crucible.CrucibleRecipe;
import thaumcraft.api.crafting.infusion.InfusionRecipe;
import thaumcraft.api.crafting.vanillarecipes.*;
import thaumcraft.common.items.clusters.ClusterItem;
import thaumcraft.common.lib.network.gamedata.PacketSyncRecipesS2C;

import static com.linearity.opentc4.OpenTC4.platformUtils;
import static thaumcraft.api.crafting.ThaumcraftRecipes.RecipeSerializers.RECIPE_SERIALIZERS;
import static thaumcraft.api.crafting.arcane.AbstractArcaneRecipe.registerArcaneRecipes;
import static thaumcraft.api.crafting.crucible.CrucibleRecipe.registerCrucibleRecipes;
import static thaumcraft.api.crafting.infusion.InfusionRecipes.registerInfusionRecipes;

public class ThaumcraftRecipes {
    public static class RecipeSerializers {
        public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(OpenTC4.MOD_ID, Registries.RECIPE_SERIALIZER);
        public static final RegistrySupplier<SimpleCraftingRecipeSerializer<AspectDyeableRecipe>> ASPECT_DYEABLE_RECIPE = RECIPE_SERIALIZERS.register("aspect_dyeable",() -> new SimpleCraftingRecipeSerializer<>(AspectDyeableRecipe::new));
        public static final RegistrySupplier<SimpleCraftingRecipeSerializer<RepairWithIngredientRecipe>> REPAIR_WITH_INGREDIENT_RECIPE = RECIPE_SERIALIZERS.register("repair_with_ingredient", () -> new SimpleCraftingRecipeSerializer<>(RepairWithIngredientRecipe::new));
        public static final RegistrySupplier<SimpleCraftingRecipeSerializer<IronCapWoodWandRodRecipe>> IRON_CAP_WOOD_ROD = RECIPE_SERIALIZERS.register("iron_cap_wood_rod",() -> new SimpleCraftingRecipeSerializer<>(IronCapWoodWandRodRecipe::new));
        public static final RegistrySupplier<RecipeSerializer<ClusterSmeltRecipe>> CLUSTER_SMELT_RECIPE = RECIPE_SERIALIZERS.register("cluster_smelt",() -> new ClusterSmeltRecipe.SimplerCookingSerializer<>(ClusterSmeltRecipe::new));
        public static final RegistrySupplier<RecipeSerializer<ClusterBlastRecipe>> CLUSTER_BLAST_RECIPE = RECIPE_SERIALIZERS.register("cluster_blast",() -> new ClusterSmeltRecipe.SimplerCookingSerializer<>(ClusterBlastRecipe::new));
    }


    public static void init(){
        RECIPE_SERIALIZERS.register();
        RecipeItemMatcher.init();
        InfusionRecipe.init();

        ThaumcraftSimpleRecipesReloadListeners.init();
    }

    public static void onDatapackReload() {
        var server = platformUtils.getServer();
        if (server != null) {
            server.getAllLevels().forEach(
                    level -> new PacketSyncRecipesS2C().sendTo(level.players())
            );
        }

        TagItemMatcher.onDatapackReload();
        CrucibleRecipe.onDatapackReload();
        InfusionRecipe.onDatapackReload();
        AbstractArcaneRecipe.onDatapackReload();
    }
    public static void registerRecipesClient(){
        registerCrucibleRecipes();
        FastCrucibleRecipeMatcher.onDatapackReload();
        registerInfusionRecipes();
        registerArcaneRecipes();
    }

}
