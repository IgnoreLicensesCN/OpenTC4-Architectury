package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.mojang.serialization.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;

import java.util.*;

@Getter
@NoArgsConstructor
public class CraftingTableRecipePageByID extends AbstractCraftingTableRecipePage {
    @SerializedName("recipes")
    private Set<ResourceLocation> recipeResourceLocations = Set.of();

    public CraftingTableRecipePageByID(
            AbstractCraftingTableRecipePageInfo info,
            Set<ResourceLocation> recipeResourceLocations
    ) {
        super(info);
        this.recipeResourceLocations = recipeResourceLocations;
    }
    private final List<SimplePair<Ingredient[/*9*/],ItemStack>> recipesToShow = new ArrayList<>();


    private static final Component DESC = Component.translatable("recipe.type.workbench");
    @Override
    protected Component getDescriptionComponent() {
        return DESC;
    }

    @NoJsonSerialization
    private boolean triedRefreshFromEmpty = false;

    @Override
    protected List<SimplePair<Ingredient[], ItemStack>> getRecipesToShow() {
        if (!triedRefreshFromEmpty) {
            triedRefreshFromEmpty = true;
            refreshFromEmpty();
        }

        return recipesToShow;
    }


    @Override
    public void refreshAsChild(IParentProvidedContext ctx) {
        refreshFromEmpty();
    }

    protected void refreshFromEmpty() {
        try {
            var mc = Minecraft.getInstance();
            if (mc.level != null && recipesToShow.isEmpty()) {

                var result = mc.level.getRecipeManager()
                        .getAllRecipesFor(RecipeType.CRAFTING)
                        .stream()
                        .filter(r -> recipeResourceLocations.contains(r.getId()))
                        .map(
                                r -> {
                            var grid = new Ingredient[9];
                            Arrays.fill(grid, Ingredient.EMPTY);
                            var ingredients = r.getIngredients();

                            if (r instanceof ShapedRecipe shaped) {
                                int width = shaped.getWidth();
                                int height = shaped.getHeight();

                                for (int y = 0; y < height; y++) {
                                    for (int x = 0; x < width; x++) {
                                        int compactIndex = y * width + x;   // 在紧凑列表中的索引
                                        int gridIndex = y * 3 + x;          // 在 3x3 网格中的索引 (0~8)

                                        if (compactIndex < ingredients.size()) {
                                            grid[gridIndex] = ingredients.get(compactIndex);
                                        }
                                    }
                                }
                            } else {
                                // ShapelessRecipe 或其他常规配方，直接顺序填充
                                for (int i = 0; i < Math.min(ingredients.size(), 9); i++) {
                                    grid[i] = ingredients.get(i);
                                }
                            }
                            return new SimplePair<>(grid,r.getResultItem(Minecraft.getInstance().level.registryAccess()));
                        }
                        ).toList();
                recipesToShow.clear();
                recipesToShow.addAll(result);
            }
        }catch (Exception e){
            OpenTC4.RESOURCE_MANAGER_LOGGER.warn("Failed to refresh CraftingTableRecipePageByID",e);
        }
    }

    @Override
    public boolean mouseClickedAsChild(
            double mouseX,
            double mouseY,
            int button,
            IParentProvidedContext ctx
    ) {
        return false;
    }

    @Override
    public boolean mouseDraggedAsChild(
            double mouseX,
            double mouseY,
            int button,
            double deltaX,
            double deltaY,
            IParentProvidedContext ctx
    ) {
        return false;
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID, "crafting_recipe_by_id");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

}
