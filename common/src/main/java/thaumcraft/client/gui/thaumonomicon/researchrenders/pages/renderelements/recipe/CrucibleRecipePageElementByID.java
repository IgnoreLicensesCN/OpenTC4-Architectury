package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.crafting.crucible.CrucibleRecipe;
import thaumcraft.api.crafting.crucible.SimpleCrucibleDuplicationRecipe;
import thaumcraft.api.crafting.crucible.SimpleCrucibleRecipe;
import thaumcraft.common.lib.resourcelocations.CrucibleRecipeResourceLocation;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.AbstractCraftingTableRecipePageElement.DisplayRecipe.SUPPLIER_EMPTY_ARR;

@AllArgsConstructor
@NoArgsConstructor
public class CrucibleRecipePageElementByID extends CrucibleRecipePageElement {

    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID, "crucible_recipe_by_id");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    @ImmutableListValue
    private List<CrucibleRecipeResourceLocation> recipes = List.of();
    @NoJsonSerialization
    private List<CrucibleDisplayRecipe> displayRecipes;

    protected @Nullable CrucibleDisplayRecipe fromRecipe(CrucibleRecipe recipe) {
        if (recipe instanceof SimpleCrucibleRecipe simpleCrucibleRecipe){
            var inSuppliers = simpleCrucibleRecipe.catalyst.opentc4$getAvailableItemStackSample()
                    .stream()
                    .<Supplier<ItemStack>>map(i -> () -> i)
                    .toList().toArray(SUPPLIER_EMPTY_ARR);
            return new CrucibleDisplayRecipe(
                    inSuppliers,
                    () -> simpleCrucibleRecipe.getRecipeOutput(pickByTime(inSuppliers).get()),
                    simpleCrucibleRecipe.aspectsRequiring
                    );
        }
        if (recipe instanceof SimpleCrucibleDuplicationRecipe duplicateRecipe){
            var inSuppliers = duplicateRecipe.catalyst.opentc4$getAvailableItemStackSample()
                    .stream()
                    .<Supplier<ItemStack>>map(i -> () -> i)
                    .toList().toArray(SUPPLIER_EMPTY_ARR);
            return new CrucibleDisplayRecipe(
                    inSuppliers,
                    () -> duplicateRecipe.getRecipeOutput(pickByTime(inSuppliers).get()),
                    duplicateRecipe.aspectsRequiring
            );
        }
        OpenTC4.LOGGER.error("not supported recipe to display:{}",recipe);
        return null;
    }

    @Override
    protected @Nullable CrucibleDisplayRecipe currentDisplayRecipe() {
        if (displayRecipes == null) {
            displayRecipes = recipes.stream()
                            .map(CrucibleRecipe.CRUCIBLE_RECIPES_VIEW::get)
                            .filter(Objects::nonNull)
                            .map(this::fromRecipe)
                            .filter(Objects::nonNull)
                            .toList();
        }
        return displayRecipes.isEmpty() ? null : pickByTime(displayRecipes);
    }
}
