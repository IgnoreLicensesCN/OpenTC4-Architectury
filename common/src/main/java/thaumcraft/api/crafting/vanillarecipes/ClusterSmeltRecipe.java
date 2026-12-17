package thaumcraft.api.crafting.vanillarecipes;

import com.google.gson.JsonObject;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import thaumcraft.common.items.clusters.ClusterItem;

import static thaumcraft.api.crafting.ThaumcraftRecipes.RecipeSerializers.CLUSTER_SMELT_RECIPE;
import static thaumcraft.common.items.ThaumcraftItemsRegistry.CLUSTER_ITEMS;

public class ClusterSmeltRecipe extends SmeltingRecipe {
    public ClusterSmeltRecipe(ResourceLocation id,CookingBookCategory category) {
        super(id,
                "thaumcraft_ore_clusters_smelt",
                category,
                Ingredient.of(CLUSTER_ITEMS.values().stream().map(RegistrySupplier::get).toArray(Item[]::new)),
                ItemStack.EMPTY, 1.4F, 200);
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
        return CLUSTER_SMELT_RECIPE.get();
    }

    public static class SimplerCookingSerializer<T extends AbstractCookingRecipe> implements RecipeSerializer<T> {
        private final Factory<T> constructor;

        public SimplerCookingSerializer(Factory<T> factory) {
            this.constructor = factory;
        }

        public T fromJson(ResourceLocation resourceLocation, JsonObject jsonObject) {
            var craftingBookCategory = CookingBookCategory.CODEC
                    .byName(GsonHelper.getAsString(jsonObject, "category", null), CookingBookCategory.MISC);
            return this.constructor.create(resourceLocation, craftingBookCategory);
        }

        public T fromNetwork(ResourceLocation resourceLocation, FriendlyByteBuf friendlyByteBuf) {
            CookingBookCategory craftingBookCategory = friendlyByteBuf.readEnum(CookingBookCategory.class);
            return this.constructor.create(resourceLocation, craftingBookCategory);
        }

        public void toNetwork(FriendlyByteBuf friendlyByteBuf, T craftingRecipe) {
            friendlyByteBuf.writeEnum(craftingRecipe.category());
        }

        @FunctionalInterface
        public interface Factory<T extends AbstractCookingRecipe> {
            T create(ResourceLocation resourceLocation, CookingBookCategory craftingBookCategory);
        }
    }

}
