package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.craftingtable;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.utils.collectionlike.Class2FunctionInputMap;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableSetValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.api.crafting.arcane.AbstractArcaneRecipe;
import thaumcraft.api.crafting.arcane.ShapedArcaneRecipe;
import thaumcraft.api.crafting.arcane.ShapelessArcaneRecipe;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.common.lib.crafting.AbstractArcaneWandRecipe;
import thaumcraft.common.lib.resourcelocations.AbstractArcaneRecipeResourceLocation;

import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.craftingtable.AbstractCraftingTableRecipePageElement.DisplayRecipe.EMPTY_SUPPLIER;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.craftingtable.AbstractCraftingTableRecipePageElement.DisplayRecipe.SUPPLIER_EMPTY_ARR;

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

    public static final Class2FunctionInputMap<List<DisplayArcaneRecipe>> DISPLAY_RECIPE_GETTER =
            new Class2FunctionInputMap<>();

    static {
        DISPLAY_RECIPE_GETTER.put(
                ShapedArcaneRecipe.class,
                ArcaneCraftingTableRecipePageElementByID::getDisplayFromShaped
        );
        DISPLAY_RECIPE_GETTER.put(
                ShapelessArcaneRecipe.class,
                ArcaneCraftingTableRecipePageElementByID::getDisplayFromShapeless
        );
        DISPLAY_RECIPE_GETTER.put(
                AbstractArcaneWandRecipe.class,
                ArcaneCraftingTableRecipePageElementByID::getDisplayFromWandCrafting
        );
    }

    public static List<DisplayArcaneRecipe> getDisplayFromShaped(ShapedArcaneRecipe recipe) {
        @SuppressWarnings("unchecked")
        Supplier<ItemStack>[] grid = (Supplier<ItemStack>[]) new Supplier[9];
        int width = recipe.getWidth();
        int height = recipe.getHeight();
        var ingredients = recipe.input;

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
        return List.of(new DisplayArcaneRecipe(
                new DisplayRecipe(
                        grid,
                        () -> pickByTime(recipe.outMatcher.opentc4$getAvailableItemStackSample())
                ),
                recipe.getCentiVisCostExample()
        ));
    }

    public static List<DisplayArcaneRecipe> getDisplayFromShapeless(ShapelessArcaneRecipe recipe) {
        @SuppressWarnings("unchecked")
        Supplier<ItemStack>[] grid = (Supplier<ItemStack>[]) new Supplier[9];
        var sample = recipe.getInputSample();
        for (int i = 0; i < 9; i++) {
            if (i < sample.length) {
                var t = i;
                grid[i] = () -> sample[t];
            } else {
                grid[i] = EMPTY_SUPPLIER;
            }
        }
        return List.of(new DisplayArcaneRecipe(
                new DisplayRecipe(
                        grid,
                        () -> pickByTime(recipe.getOutputSample(sample))
                ),
                recipe.getCentiVisCostExample()
        ));
    }

    private static final int DISPLAY_MAX_INDEX = 16;
    private static final Map<AbstractArcaneWandRecipe, List<DisplayArcaneRecipe>>
            WAND_CRAFTIG_DISPLAY_CACHE_MAP = new HashMap<>();

    public static class WrappedDisplayArcaneRecipe extends DisplayArcaneRecipe {

        public WrappedDisplayArcaneRecipe(DisplayRecipe recipe, CentiVisList<?> cost) {
            super(recipe, cost);
        }
    }

    public static List<DisplayArcaneRecipe> getDisplayFromWandCrafting(AbstractArcaneWandRecipe recipe) {
        var cachedResult = WAND_CRAFTIG_DISPLAY_CACHE_MAP.get(recipe);
        if (cachedResult != null) {
            return cachedResult;
        }
        cachedResult = new ArrayList<>(DISPLAY_MAX_INDEX);
        for (var currentIndex = 0; currentIndex < DISPLAY_MAX_INDEX; currentIndex++) {
            Map<RecipeItemMatcher, ItemStack> matcherToItemStackMap = new HashMap<>();
            for (var m : Set.copyOf(recipe.getInMatchers())) {
                var samples = m.opentc4$getAvailableItemStackSample();
                var sample =
                        samples.get(((currentIndex + System.identityHashCode(recipe)) & Integer.MAX_VALUE) % samples.size());
                matcherToItemStackMap.put(m, sample);
            }
            var inList = recipe.getInMatchers().stream().map(matcherToItemStackMap::get).toList();
            Supplier<ItemStack>[] grid =
                    inList.stream().<Supplier<ItemStack>>map(i -> () -> i).toList().toArray(
                            SUPPLIER_EMPTY_ARR);

            var result = recipe.getResult(inList);
            cachedResult.add(new DisplayArcaneRecipe(
                            new DisplayRecipe(
                                    grid,
                                    result == null ? EMPTY_SUPPLIER : result::a
                            ),
                            result == null ? UnmodifiableCentiVisList.of() : result.b()
                    )
            );
        }
        WAND_CRAFTIG_DISPLAY_CACHE_MAP.put(recipe, cachedResult);
        return cachedResult;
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
                    var func = DISPLAY_RECIPE_GETTER.getOrTryCast(recipe.getClass());
                    if (func == null) {
                        OpenTC4.LOGGER.warn(
                                "skipped not supported recipe type:{}",
                                recipe.getClass(),
                                new Exception()
                        );
                        continue;
                    }
                    @SuppressWarnings("unchecked")
                    var displayList =
                            ((Function<AbstractArcaneRecipe, List<DisplayArcaneRecipe>>) func).apply(
                                    recipe);
                    for (var result : displayList) {
                        recipesToShow.add(result.recipe());
                        cachedCentiVisList.add(result.cost());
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
