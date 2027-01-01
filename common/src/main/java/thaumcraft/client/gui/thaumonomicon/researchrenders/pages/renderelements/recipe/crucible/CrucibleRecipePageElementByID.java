package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.crucible;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.Class2FunctionInputMap;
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
import java.util.function.Function;
import java.util.function.Supplier;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.craftingtable.AbstractCraftingTableRecipePageElement.DisplayRecipe.SUPPLIER_EMPTY_ARR;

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

    public static final Class2FunctionInputMap<CrucibleDisplayRecipe> DISPLAY_RECIPE_GETTER = new Class2FunctionInputMap<>();
    static {
        DISPLAY_RECIPE_GETTER.put(SimpleCrucibleRecipe.class,CrucibleRecipePageElementByID::getDisplayFromSimpleCrucibleRecipe);
        DISPLAY_RECIPE_GETTER.put(SimpleCrucibleDuplicationRecipe.class,CrucibleRecipePageElementByID::getDisplayFromSimpleCrucibleDuplicationRecipe);
    }
    public static CrucibleDisplayRecipe getDisplayFromSimpleCrucibleRecipe(SimpleCrucibleRecipe recipe) {
        var inSuppliers = recipe.catalyst.opentc4$getAvailableItemStackSample()
                .stream()
                .<Supplier<ItemStack>>map(i -> () -> i)
                .toList().toArray(SUPPLIER_EMPTY_ARR);
        return new CrucibleDisplayRecipe(
                inSuppliers,
                () -> recipe.getRecipeOutput(pickByTime(inSuppliers).get()),
                recipe.aspectsRequiring
        );
    }
    public static CrucibleDisplayRecipe getDisplayFromSimpleCrucibleDuplicationRecipe(SimpleCrucibleDuplicationRecipe recipe) {
        var inSuppliers = recipe.catalyst.opentc4$getAvailableItemStackSample()
                .stream()
                .<Supplier<ItemStack>>map(i -> () -> i)
                .toList().toArray(SUPPLIER_EMPTY_ARR);
        return new CrucibleDisplayRecipe(
                inSuppliers,
                () -> recipe.getRecipeOutput(pickByTime(inSuppliers).get()),
                recipe.aspectsRequiring
        );
    }

    @SuppressWarnings("unchecked")
    protected <T extends CrucibleRecipe> @Nullable CrucibleDisplayRecipe fromRecipe(T recipe) {
        var clz = recipe.getClass();
        var func = DISPLAY_RECIPE_GETTER.getOrTryCast(clz);
        if (func == null) {
            OpenTC4.LOGGER.error("not supported recipe to display:{}",recipe);
            return null;
        }
        return ((Function<T,CrucibleDisplayRecipe>)func).apply(recipe);
    }

    @Override
    protected @Nullable CrucibleDisplayRecipe currentDisplayRecipe() {
        if (displayRecipes == null) {
            displayRecipes = recipes.stream()
                            .map(r -> {
                                var result = CrucibleRecipe.CRUCIBLE_RECIPES_VIEW.get(r);
                                if (result == null) {
                                    OpenTC4.RESOURCE_MANAGER_LOGGER.warn("recipe not found for {}",r,new Exception());
                                }
                                return result;
                            })
                            .filter(Objects::nonNull)
                            .map(this::fromRecipe)
                            .filter(Objects::nonNull)
                            .toList();
        }
        return displayRecipes.isEmpty() ? null : pickByTime(displayRecipes);
    }
}
