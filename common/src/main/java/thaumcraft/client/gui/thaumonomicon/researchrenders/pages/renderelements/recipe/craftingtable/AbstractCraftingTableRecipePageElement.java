package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.craftingtable;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.PositiveValue;
import com.mojang.blaze3d.systems.RenderSystem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage.IParentProvidedContext;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.*;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class AbstractCraftingTableRecipePageElement implements ResearchPageRenderableElement {
    public AbstractCraftingTableRecipePageElement(AbstractCraftingTableRecipePageInfo info) {
        this.info = info;
    }
    public record DisplayRecipe(Supplier<ItemStack>[] in, Supplier<ItemStack> out) {
        @SuppressWarnings("unchecked")
        public static final Supplier<ItemStack>[] SUPPLIER_EMPTY_ARR = (Supplier<ItemStack>[]) new Supplier[0];
        public static final Supplier<ItemStack> EMPTY_SUPPLIER = () -> ItemStack.EMPTY;

        public DisplayRecipe(Ingredient[] in, ItemStack out) {
            this(
                    Arrays.stream(in).map(ingredient -> {
                        var arr = ingredient.getItems();
                        if (arr.length == 0) {
                            return EMPTY_SUPPLIER;
                        }
                        return (Supplier<ItemStack>) () -> {
                            int currentSecond =
                                    Math.toIntExact(((System.currentTimeMillis() / 1000) % Integer.MAX_VALUE));
                            return arr[currentSecond % arr.length];
                        };
                    }).toList().toArray(SUPPLIER_EMPTY_ARR), () -> out
            );
        }
    }

    @SerializedName("geometry_info")
    private AbstractCraftingTableRecipePageInfo info = AbstractCraftingTableRecipePageInfo.DEFAULT;

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class AbstractCraftingTableRecipePageInfo {
        public static final ResourceLocation DEFAULT_ARCANE_CRAFTING_BACKGROUND_IMAGE =
                new ResourceLocation(
                        OpenTC4.MOD_ID,
                        "textures/gui/thaumonomicon/arcane_crafting_recipe_background.png"
                );
        public static final ResourceLocation DEFAULT_CRAFTING_BACKGROUND_IMAGE =
                new ResourceLocation(
                        OpenTC4.MOD_ID,
                        "textures/gui/thaumonomicon/crafing_table_grid.png"
                );
        public static final ResourceLocation DEFAULT_OUTPUT_BACKGROUND_IMAGE = new ResourceLocation(
                OpenTC4.MOD_ID,
                "textures/gui/thaumonomicon/crafting_result_background.png"
        );
        public static final int DEFAULT_INGREDIENT_OFFSET_X = 32;
        public static final int DEFAULT_INGREDIENT_OFFSET_Y = 32;
        public static final int DEFAULT_RESULT_X = 0;
        public static final int DEFAULT_RESULT_Y = 16;
        public static final int DEFAULT_OUTPUT_BACKGROUND_WIDTH = 32;
        public static final int DEFAULT_OUTPUT_BACKGROUND_HEIGHT = 32;
        public static final int DEFAULT_BACKGROUND_IMAGE_WIDTH = 104;
        public static final int DEFAULT_BACKGROUND_IMAGE_HEIGHT = 104;
        public static final int DEFAULT_BACKGROUND_IMAGE_X = DEFAULT_RESULT_X;
        public static final int DEFAULT_BACKGROUND_IMAGE_Y =
                (DEFAULT_BACKGROUND_IMAGE_HEIGHT / 2) + DEFAULT_RESULT_Y;
        public static final float DEFAULT_SCALE = 1F;

        @NonNullParsedValue
        private ResourceLocation backgroundImage = DEFAULT_CRAFTING_BACKGROUND_IMAGE;
        @NonNullParsedValue
        private ResourceLocation outputBackgroundImage = DEFAULT_OUTPUT_BACKGROUND_IMAGE;
//        @PositiveValue
//        private int backgroundImageX = DEFAULT_BACKGROUND_IMAGE_X;
        @PositiveValue
        private int backgroundImageY = DEFAULT_BACKGROUND_IMAGE_Y;
        @PositiveValue
        private int gridBackgroundImageWidth = DEFAULT_BACKGROUND_IMAGE_WIDTH;
        @PositiveValue
        private int gridBackgroundImageHeight = DEFAULT_BACKGROUND_IMAGE_HEIGHT;
        @PositiveValue
        private int ingredientOffsetX = DEFAULT_INGREDIENT_OFFSET_X;
        @PositiveValue
        private int ingredientOffsetY = DEFAULT_INGREDIENT_OFFSET_Y;
        @PositiveValue
        private int outputBackgroundWidth = DEFAULT_OUTPUT_BACKGROUND_WIDTH;
        @PositiveValue
        private int outputBackgroundHeight = DEFAULT_OUTPUT_BACKGROUND_HEIGHT;
        @PositiveValue
        private float scale = DEFAULT_SCALE;
        public static final AbstractCraftingTableRecipePageInfo DEFAULT =
                new AbstractCraftingTableRecipePageInfo();
        public static final AbstractCraftingTableRecipePageInfo DEFAULT_ARCANE =
                new AbstractCraftingTableRecipePageInfo();

        static {
            DEFAULT_ARCANE.backgroundImage = DEFAULT_ARCANE_CRAFTING_BACKGROUND_IMAGE;
        }
    }

    @Setter
    @NoJsonSerialization
    private ResearchPageRenderableElement outputBackgroundRender = null;

    public ResearchPageRenderableElement getOutputBackgroundRender() {
        if (outputBackgroundRender == null) {
            outputBackgroundRender = new ImageRenderableUpToDownElement(
                    (int) (getOutputBackgroundHeight()*getScale()),
                    (int) (getOutputBackgroundWidth()*getScale()),
                    getOutputBackgroundImage()
            );
        }
        return outputBackgroundRender;
    }

    private final ItemStackElement outputStackRender = new ItemStackElement();

    public ResourceLocation getOutputBackgroundImage() {
        return getInfo().getOutputBackgroundImage();
    }

//    public int getGridBackgroundImageX() {
//        return getInfo().getBackgroundImageX();
//    }

    public int getGridBackgroundImageY() {
        return getInfo().getBackgroundImageY();
    }

    public int getGridBackgroundImageWidth() {
        return getInfo().getGridBackgroundImageWidth();
    }

    public int getGridBackgroundImageHeight() {
        return getInfo().getGridBackgroundImageHeight();
    }

    public int getIngredientOffsetX() {
        return getInfo().getIngredientOffsetX();
    }

    public int getIngredientOffsetY() {
        return getInfo().getIngredientOffsetY();
    }

    public int getOutputBackgroundWidth() {
        return getInfo().getOutputBackgroundWidth();
    }

    public int getOutputBackgroundHeight() {
        return getInfo().getOutputBackgroundHeight();
    }

    public float getScale() {
        return getInfo().getScale();
    }

    protected abstract List<DisplayRecipe> getRecipesToShow();


    private static final ResearchPageRenderableElement DESC = new OneLineComponentPageElement(Component.translatable("recipe.type.workbench"));

    protected ResearchPageRenderableElement getDescriptionComponent() {
        return DESC;
    }
    protected int getRecipeDescriptionLineHeight() {
        return Minecraft.getInstance().font.lineHeight;
    }

    protected double getOccupiedWidth() {
        return getGridBackgroundImageWidth() * getScale();
    }

    protected double getOccupiedHeight() {
        return (getRecipeDescriptionLineHeight()
                + getGridBackgroundImageY()
                + (getGridBackgroundImageHeight()/2F)
        ) * getScale()/*result stack*/;
    }

    protected int tooltipDetectionRange() {
        return 8;
    }

    protected int spaceBelowOutputStack(){
        return 16;
    }

    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IParentProvidedContext ctx
    ) {
        var poseStack = guiGraphics.pose();
        float scale = getScale();
        var occupiedWidthBefore = ctx.getChildOccupiedWidth();
        getDescriptionComponent().renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
        ctx.setChildOccupiedWidth(occupiedWidthBefore);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);

        var resultAbsX = ctx.getProvidedCenterXForChild();
        var resultAbsY = ctx.getCurrentStartY() + getOutputBackgroundHeight()*scale/2F;

        var outBG = getOutputBackgroundRender();
        var heightBeforeRenderOutBG = ctx.getChildOccupiedHeight();
        outBG.renderCurrentElement(guiGraphics, resultAbsX, resultAbsY, partialTicks, ctx);
        ctx.setChildOccupiedHeight(heightBeforeRenderOutBG);

        ctx.setChildOccupiedWidth(occupiedWidthBefore);
        var outRender = getOutputStackRender();
        outRender.renderCurrentElement(guiGraphics, resultAbsX, resultAbsY, partialTicks, ctx);
        ctx.setChildOccupiedWidth(occupiedWidthBefore);
        ctx.addChildOccupiedHeight(spaceBelowOutputStack() * getScale());
        {
            poseStack.pushPose();
            poseStack.translate(
                    ctx.getProvidedCenterXForChild(),
                    ctx.getCurrentStartY() + getGridBackgroundImageY()*getScale(),
                    1
            );
            poseStack.scale(scale,scale,1);
            blitWithCenteredCoords(
                    guiGraphics, getBackgroundImage(),
                    0, 0,
                    getGridBackgroundImageWidth(), getGridBackgroundImageHeight()
            );
            poseStack.popPose();
            ctx.addChildOccupiedHeight(getGridBackgroundImageY()*getScale());
        }


        var recipes = getRecipesToShow();
        if (recipes.isEmpty()) {
            return;
        }
        int currentSecond =
                Math.toIntExact(((System.currentTimeMillis() / 1000) % Integer.MAX_VALUE));
        var recipe = recipes.get((currentSecond % recipes.size()));
        var ingredientCenterX = ctx.getProvidedCenterXForChild();
        var ingredientCenterY = ctx.getCurrentStartY();
        var ingredientOffsetX = getIngredientOffsetX() * scale;
        var ingredientOffsetY = getIngredientOffsetY() * scale;
        for (int xOffset = -1; xOffset <= 1; xOffset++) {
            for (int yOffset = -1; yOffset <= 1; yOffset++) {

                var ingredientAtX = ingredientCenterX + ingredientOffsetX * xOffset;
                var ingredientAtY = ingredientCenterY + ingredientOffsetY * yOffset;
                var inRecipeIndex = (xOffset + 1) + 3 * (yOffset + 1);
                var current = recipe.in()[inRecipeIndex].get();
                if (current.isEmpty()){
                    continue;
                }
                IRenderableAsChildResearchPage.renderItemStack(
                        guiGraphics,
                        current,
                        ingredientAtX,
                        ingredientAtY,
                        scale
                );
            }
        }
        IRenderableAsChildResearchPage.renderItemStackWithTooltip(
                guiGraphics,
                recipe.out().get(),
                mouseX,
                mouseY,
                tooltipDetectionRange(),
                resultAbsX,
                resultAbsY,
                scale
        );
        for (int xOffset = -1; xOffset <= 1; xOffset++) {
            for (int yOffset = -1; yOffset <= 1; yOffset++) {
                var ingredientAtX = ingredientCenterX + ingredientOffsetX * xOffset;
                var ingredientAtY = ingredientCenterY + ingredientOffsetY * yOffset;
                var inRecipeIndex = (xOffset + 1) + 3 * (yOffset + 1);
                var current = recipe.in()[inRecipeIndex].get();
                if (current.isEmpty()){
                    continue;
                }
                IRenderableAsChildResearchPage.renderItemStackTooltip(
                        guiGraphics,
                        current,
                        mouseX,
                        mouseY,
                        tooltipDetectionRange(),
                        ingredientAtX,
                        ingredientAtY
                );
            }
        }
        ctx.addChildOccupiedHeight(getGridBackgroundImageHeight()*scale/2F);
        ctx.addChildOccupiedWidth(getOccupiedWidth() * scale);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
    }

    private ResourceLocation getBackgroundImage() {
        return getInfo().getBackgroundImage();
    }

    @Override
    public double willOccupyHeight() {
        return getOccupiedHeight();
    }

    @Override
    public double willOccupyWidth() {
        return getOccupiedWidth();
    }
}
