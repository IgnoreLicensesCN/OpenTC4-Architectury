package thaumcraft.api.crafting.vanillarecipes;

import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.BlastingRecipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import thaumcraft.common.items.clusters.ClusterItem;

import static thaumcraft.api.crafting.ThaumcraftRecipes.RecipeSerializers.CLUSTER_BLAST_RECIPE;
import static thaumcraft.common.items.ThaumcraftItemsRegistry.CLUSTER_ITEMS;

public class ClusterBlastRecipe extends BlastingRecipe {
    public ClusterBlastRecipe(ResourceLocation id, CookingBookCategory category) {
        super(id,
                "thaumcraft_ore_clusters_blast",
                category,
                Ingredient.of(CLUSTER_ITEMS.values().stream().map(RegistrySupplier::get).toArray(Item[]::new)),
                ItemStack.EMPTY, 1.4F, 100);
    }

    @Override
    public boolean matches(Container container, Level level) {
        var in = container.getItem(0);
        if (in.getItem() instanceof ClusterItem clusterItem) {
            return !clusterItem.willBurnInto.get().isEmpty();
        }
        return false;
    }

    @Override
    public ItemStack assemble(Container container, RegistryAccess registryAccess) {
        var in = container.getItem(0);
        if (in.getItem() instanceof ClusterItem clusterItem) {
            return clusterItem.willBurnInto.get();
        }
        return ItemStack.EMPTY;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registryAccess) {
        return Items.IRON_NUGGET.getDefaultInstance();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return CLUSTER_BLAST_RECIPE.get();
    }
}
