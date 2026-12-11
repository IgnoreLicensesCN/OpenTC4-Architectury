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
import thaumcraft.common.items.abstracts.IItemStackRepairableItem;

import static thaumcraft.api.crafting.ThaumcraftRecipes.RecipeSerializers.REPAIR_WITH_INGREDIENT_RECIPE;

//only dye one aspect
public class RepairWithIngredientRecipe extends CustomRecipe {
    public RepairWithIngredientRecipe(ResourceLocation resourceLocation, CraftingBookCategory craftingBookCategory) {
        super(resourceLocation, craftingBookCategory);
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        return !getResult(container).isEmpty();
    }

    private static ItemStack getResult(CraftingContainer container) {
        ItemStack a = null;
        ItemStack b = null;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack stackInContainer = container.getItem(i);
            if (!stackInContainer.isEmpty()){
                if (a == null){
                    a = stackInContainer;
                }else if(b == null){
                    b = stackInContainer;
                }else {
                    return ItemStack.EMPTY;
                }
            }
        }
        if (a == null || b == null){
            return ItemStack.EMPTY;
        }
        if (a.getItem() instanceof IItemStackRepairableItem repairable){
            var repaired = repairable.getRepairedResult(a,b);
            if (!repaired.isEmpty()){
                return repaired;
            }
        }
        if (b.getItem() instanceof IItemStackRepairableItem repairable){
            var repaired = repairable.getRepairedResult(b,a);
            if (!repaired.isEmpty()){
                return repaired;
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public @NotNull ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
        return getResult(container);
    }

    @Override
    public boolean canCraftInDimensions(int i, int j) {
        return i*j>=2;
    }

    @Override
    public @NotNull RecipeSerializer<?> getSerializer() {
        return REPAIR_WITH_INGREDIENT_RECIPE.get();
    }
}
