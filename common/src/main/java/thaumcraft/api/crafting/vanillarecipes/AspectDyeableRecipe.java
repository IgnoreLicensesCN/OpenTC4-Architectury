package thaumcraft.api.crafting.vanillarecipes;

import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.IAspectDyeableItem;
import thaumcraft.api.aspects.IEssentiaContainerItem;

import static thaumcraft.api.crafting.ThaumcraftRecipes.RecipeSerializers.ASPECT_DYEABLE_RECIPE;

//only dye one aspect
public class AspectDyeableRecipe extends CustomRecipe {
    public AspectDyeableRecipe(ResourceLocation resourceLocation, CraftingBookCategory craftingBookCategory) {
        super(resourceLocation, craftingBookCategory);
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        ItemStack wantedDyeable = ItemStack.EMPTY;
        ItemStack wantedAspectProvider = ItemStack.EMPTY;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stackInContainer = container.getItem(i);
            if (!stackInContainer.isEmpty()) {
                if (stackInContainer.getItem() instanceof IAspectDyeableItem) {
                    if (!wantedDyeable.isEmpty()) {
                        return false;
                    }

                    wantedDyeable = stackInContainer;
                } else {
                    if (!(stackInContainer.getItem() instanceof IEssentiaContainerItem<?> essentiaContainerItem)) {
                        return false;
                    }
                    if (!wantedAspectProvider.isEmpty()) {
                        return false;
                    }
                    var owning = essentiaContainerItem.getEssentiaOwning(stackInContainer);
                    if (owning.getFirstAspect().isEmpty()){
                        return false;
                    }

                    wantedAspectProvider = stackInContainer;
                }
            }
        }

        return !wantedDyeable.isEmpty() && !wantedAspectProvider.isEmpty();
    }

    @Override
    public @NotNull ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
        /*copied from above and changed*/
        ItemStack wantedDyeable = ItemStack.EMPTY;
        ItemStack wantedAspectProvider = ItemStack.EMPTY;
        IAspectDyeableItem dyeable = null;
        Aspect dyeWith = Aspect.EMPTY;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stackInContainer = container.getItem(i);
            if (!stackInContainer.isEmpty()) {
                if (stackInContainer.getItem() instanceof IAspectDyeableItem dyeableItem) {
                    if (!wantedDyeable.isEmpty()) {
                        return ItemStack.EMPTY;
                    }

                    wantedDyeable = stackInContainer.copyWithCount(1);
                    dyeable = dyeableItem;
                } else {
                    if (!(stackInContainer.getItem() instanceof IEssentiaContainerItem<?> essentiaContainerItem)) {
                        return ItemStack.EMPTY;
                    }
                    if (!wantedAspectProvider.isEmpty()) {
                        return ItemStack.EMPTY;
                    }
                    var owning = essentiaContainerItem.getEssentiaOwning(stackInContainer);
                    var firstAspect = owning.getFirstAspect();
                    if (firstAspect.isEmpty()){
                        return ItemStack.EMPTY;
                    }

                    wantedAspectProvider = stackInContainer;
                    dyeWith = firstAspect;
                }
            }
        }

        return !wantedDyeable.isEmpty()
                && !wantedAspectProvider.isEmpty()
                && dyeable != null
                && !dyeWith.isEmpty()
                ? dyeable.getAspectDyedResult(wantedDyeable,dyeWith)
                : ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int i, int j) {
        return i*j>=2;
    }

    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return ASPECT_DYEABLE_RECIPE.get();
    }
}
