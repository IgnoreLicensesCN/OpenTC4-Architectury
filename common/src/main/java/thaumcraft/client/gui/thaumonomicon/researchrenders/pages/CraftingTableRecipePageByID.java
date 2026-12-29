package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import com.mojang.serialization.*;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;

import java.util.*;

@Getter
@AllArgsConstructor
public class CraftingTableRecipePageByID extends AbstractCraftingTableRecipePage {

    public final ResourceLocation backgroundImage;
    public final ResourceLocation outputBackgroundImage;
    public final int backgroundImageX;
    public final int backgroundImageY;
    public final int backgroundImageWidth;
    public final int backgroundImageHeight;
    public final int ingredientOffsetX;
    public final int ingredientOffsetY;
    public final int centerIngredientX;
    public final int centerIngredientY;
    public final int resultX;
    public final int resultY;
    public final int outputBackgroundWidth;
    public final int outputBackgroundHeight;

    private final List<SimplePair<Ingredient[/*9*/],ItemStack>> recipesToShow = new ArrayList<>();

    public static final int DEFAULT_INGREDIENT_OFFSET_X = 35;
    public static final int DEFAULT_INGREDIENT_OFFSET_Y = 35;
    public static final ResourceLocation DEFAULT_CRAFTING_BACKGROUND_IMAGE = new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/thaumonomicon/crafing_table_grid.png");
    public static final ResourceLocation DEFAULT_OUTPUT_BACKGROUND_IMAGE = new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/thaumonomicon/crafting_result_background.png");

    public static final int DEFAULT_RESULT_X = 0;
    public static final int DEFAULT_RESULT_Y = 24;
    public static final int DEFAULT_OUTPUT_BACKGROUND_WIDTH = 32;
    public static final int DEFAULT_OUTPUT_BACKGROUND_HEIGHT = 32;
    public static final int DEFAULT_BACKGROUND_IMAGE_WIDTH = 104;
    public static final int DEFAULT_BACKGROUND_IMAGE_HEIGHT = 104;
    public static final int DEFAULT_BACKGROUND_IMAGE_X = DEFAULT_RESULT_X;
    public static final int DEFAULT_BACKGROUND_IMAGE_Y = (DEFAULT_BACKGROUND_IMAGE_HEIGHT/2) + DEFAULT_RESULT_Y + 16;
    public static final int DEFAULT_CENTER_INGREDIENT_X = DEFAULT_BACKGROUND_IMAGE_X;
    public static final int DEFAULT_CENTER_INGREDIENT_Y = DEFAULT_BACKGROUND_IMAGE_Y;


    public static final Codec<CraftingTableRecipePageByID> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ResourceLocation.CODEC
                            .optionalFieldOf("background_image", DEFAULT_CRAFTING_BACKGROUND_IMAGE)
                            .forGetter(CraftingTableRecipePageByID::getBackgroundImage),
                    ResourceLocation.CODEC
                            .optionalFieldOf("output_background_image", DEFAULT_OUTPUT_BACKGROUND_IMAGE)
                            .forGetter(CraftingTableRecipePageByID::getOutputBackgroundImage),
                    ExtraCodecs.POSITIVE_INT
                            .optionalFieldOf("background_image_x",DEFAULT_BACKGROUND_IMAGE_X)
                            .forGetter(CraftingTableRecipePageByID::getBackgroundImageX),
                    ExtraCodecs.POSITIVE_INT
                            .optionalFieldOf("background_image_y",DEFAULT_BACKGROUND_IMAGE_Y)
                            .forGetter(CraftingTableRecipePageByID::getBackgroundImageY),
                    ExtraCodecs.POSITIVE_INT
                            .optionalFieldOf("background_image_width",DEFAULT_BACKGROUND_IMAGE_WIDTH)
                            .forGetter(CraftingTableRecipePageByID::getBackgroundImageX),
                    ExtraCodecs.POSITIVE_INT
                            .optionalFieldOf("background_image_height",DEFAULT_BACKGROUND_IMAGE_HEIGHT)
                            .forGetter(CraftingTableRecipePageByID::getBackgroundImageHeight),
                    ExtraCodecs.POSITIVE_INT
                            .optionalFieldOf("ingredient_offset_x",DEFAULT_INGREDIENT_OFFSET_X)
                            .forGetter(CraftingTableRecipePageByID::getIngredientOffsetX),
                    ExtraCodecs.POSITIVE_INT
                            .optionalFieldOf("ingredient_offset_y",DEFAULT_INGREDIENT_OFFSET_Y)
                            .forGetter(CraftingTableRecipePageByID::getIngredientOffsetY),
                    ExtraCodecs.POSITIVE_INT
                            .optionalFieldOf("center_ingredient_x",DEFAULT_CENTER_INGREDIENT_X)
                            .forGetter(CraftingTableRecipePageByID::getCenterIngredientX),
                    ExtraCodecs.POSITIVE_INT
                            .optionalFieldOf("center_ingredient_y",DEFAULT_CENTER_INGREDIENT_Y)
                            .forGetter(CraftingTableRecipePageByID::getCenterIngredientY),
                    ExtraCodecs.POSITIVE_INT
                            .optionalFieldOf("result_x",DEFAULT_RESULT_X)
                            .forGetter(CraftingTableRecipePageByID::getResultX),
                    ExtraCodecs.POSITIVE_INT
                            .optionalFieldOf("result_y",DEFAULT_RESULT_Y)
                            .forGetter(CraftingTableRecipePageByID::getResultY),
                    ExtraCodecs.POSITIVE_INT
                            .optionalFieldOf("output_background_width",DEFAULT_OUTPUT_BACKGROUND_WIDTH)
                            .forGetter(CraftingTableRecipePageByID::getOutputBackgroundWidth),
                    ExtraCodecs.POSITIVE_INT
                            .optionalFieldOf("output_background_height",DEFAULT_OUTPUT_BACKGROUND_HEIGHT)
                            .forGetter(CraftingTableRecipePageByID::getOutputBackgroundHeight),
                    ResourceLocation.CODEC.listOf()
                            .xmap(Set::copyOf, List::copyOf)
                            .fieldOf("recipes")
                            .forGetter(CraftingTableRecipePageByID::getRecipeResourceLocations)
                    ).apply(i,CraftingTableRecipePageByID::new)
    );

    private static final Component DESC = Component.translatable("recipe.type.workbench");
    @Override
    protected Component getDescriptionComponent() {
        return DESC;
    }

    @Override
    protected List<SimplePair<Ingredient[], ItemStack>> getRecipesToShow() {
        return recipesToShow;
    }

    private final Set<ResourceLocation> recipeResourceLocations;

    @Override
    public void refreshAsChild(IParentProvidedContext ctx) {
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
    public ResourceLocation type() {
        return TYPE;
    }

}
