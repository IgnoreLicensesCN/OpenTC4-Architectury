package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableSetValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.crafting.arcane.AbstractArcaneRecipe;
import thaumcraft.api.crafting.arcane.ShapedArcaneRecipe;
import thaumcraft.api.crafting.arcane.ShapelessArcaneRecipe;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.common.lib.resourcelocations.AbstractArcaneRecipeResourceLocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.AbstractCraftingTableRecipePageElement.DisplayRecipe.EMPTY_SUPPLIER;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ArcaneCraftingTableRecipePageElementByID extends AbstractArcaneCraftingTableRecipePageElement {
    @SerializedName("recipes")
    @ImmutableSetValue
    private Set<AbstractArcaneRecipeResourceLocation> recipeResourceLocations = Set.of();

    public ArcaneCraftingTableRecipePageElementByID(
            AbstractCraftingTableRecipePageElement.AbstractCraftingTableRecipePageInfo info,
            Set<AbstractArcaneRecipeResourceLocation> recipeResourceLocations
    ) {
        super(info);
        this.recipeResourceLocations = recipeResourceLocations;
    }

    private final List<AbstractCraftingTableRecipePageElement.DisplayRecipe>
            recipesToShow = new ArrayList<>();

    @NoJsonSerialization
    private final List<CentiVisList<?>> cachedCentiVisList = new ArrayList<>();

    @Override
    public List<CentiVisList<?>> getCentiVisRequired() {
        return cachedCentiVisList;
    }


    @NoJsonSerialization
    private boolean triedRefreshFromEmpty = false;

    @Override
    protected List<AbstractCraftingTableRecipePageElement.DisplayRecipe> getRecipesToShow() {
        if (!triedRefreshFromEmpty) {
            triedRefreshFromEmpty = true;
            refreshFromEmpty();
        }
        return recipesToShow;
    }

    @Override
    public void refreshAsElement(IRenderableAsChildResearchPage.IParentProvidedContext ctx) {
        refreshFromEmpty();
    }

    protected void refreshFromEmpty() {
        try {
            if (recipesToShow.isEmpty()) {
                for (var resLoc : recipeResourceLocations) {
                    var recipe = AbstractArcaneRecipe.ARCANE_RECIPES_VIEW.get(resLoc);
                    if (recipe == null) {
                        OpenTC4.LOGGER.warn("could not find arcane recipe by id:{}", resLoc);
                        continue;
                    }
                    @SuppressWarnings("unchecked")
                    Supplier<ItemStack>[] grid = (Supplier<ItemStack>[]) new Supplier[9];
                    if (recipe instanceof ShapedArcaneRecipe shaped) {

                        int width = shaped.getWidth();
                        int height = shaped.getHeight();
                        var ingredients = shaped.input;

                        for (int y = 0; y < height; y++) {
                            for (int x = 0; x < width; x++) {
                                int compactIndex = y * width + x;
                                int gridIndex = y * 3 + x;

                                if (compactIndex < ingredients.size()) {
                                    grid[gridIndex] =
                                            () -> pickByTime(ingredients.get(compactIndex).opentc4$getAvailableItemStackSample());
                                }
                            }
                        }
                        recipesToShow.add(new DisplayRecipe(
                                grid,
                                () -> pickByTime(shaped.outMatcher.opentc4$getAvailableItemStackSample())
                        ));
                        cachedCentiVisList.add(
                                shaped.getCentiVisCostExample()
                        );
                    } else if (recipe instanceof ShapelessArcaneRecipe shapeless) {
                        var sample = shapeless.getInputSample();
                        for (int i = 0; i < 9; i++) {
                            if (i < sample.length) {
                                var t = i;
                                grid[i] = () -> sample[t];
                            } else {
                                grid[i] = EMPTY_SUPPLIER;
                            }
                        }
                        recipesToShow.add(new DisplayRecipe(
                                grid,
                                () -> pickByTime(shapeless.getOutputSample(sample))
                        ));
                        cachedCentiVisList.add(
                                shapeless.getCentiVisCostExample()
                        );
                    } else {
                        OpenTC4.LOGGER.warn(
                                "skipped not supported recipe type:{}",
                                recipe.getClass(),
                                new Exception()
                        );
                    }
                }
            }
        } catch (Exception e) {
            OpenTC4.RESOURCE_MANAGER_LOGGER.warn(
                    "Failed to refresh CraftingTableRecipePageElementByID",
                    e
            );
        }
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "arcane_crafting_recipe_by_id");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
