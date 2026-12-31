package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.PositiveValue;
import com.mojang.blaze3d.systems.RenderSystem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage.IParentProvidedContext;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

import java.util.List;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class AbstractCraftingTableRecipePageElement implements ResearchPageRenderableElement {
    public record DisplayRecipe(Ingredient[] in,ItemStack out){}
    @SerializedName("geometry_info")
    private AbstractCraftingTableRecipePageInfo info = AbstractCraftingTableRecipePageInfo.DEFAULT;

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class AbstractCraftingTableRecipePageInfo {
        public static final ResourceLocation DEFAULT_CRAFTING_BACKGROUND_IMAGE = new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/thaumonomicon/crafing_table_grid.png");
        public static final ResourceLocation DEFAULT_OUTPUT_BACKGROUND_IMAGE = new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/thaumonomicon/crafting_result_background.png");
        public static final int DEFAULT_INGREDIENT_OFFSET_X = 35;
        public static final int DEFAULT_INGREDIENT_OFFSET_Y = 35;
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
        public static final float DEFAULT_SCALE = 1F;

        @NonNullParsedValue
        private ResourceLocation backgroundImage = DEFAULT_CRAFTING_BACKGROUND_IMAGE;
        @NonNullParsedValue
        private ResourceLocation outputBackgroundImage = DEFAULT_OUTPUT_BACKGROUND_IMAGE;
        @PositiveValue
        private int backgroundImageX = DEFAULT_BACKGROUND_IMAGE_X;
        @PositiveValue
        private int backgroundImageY = DEFAULT_BACKGROUND_IMAGE_Y;
        @PositiveValue
        private int backgroundImageWidth = DEFAULT_BACKGROUND_IMAGE_WIDTH;
        @PositiveValue
        private int backgroundImageHeight = DEFAULT_BACKGROUND_IMAGE_HEIGHT;
        @PositiveValue
        private int ingredientOffsetX = DEFAULT_INGREDIENT_OFFSET_X;
        @PositiveValue
        private int ingredientOffsetY = DEFAULT_INGREDIENT_OFFSET_Y;
        @PositiveValue
        private int centerIngredientX = DEFAULT_CENTER_INGREDIENT_X;
        @PositiveValue
        private int centerIngredientY = DEFAULT_CENTER_INGREDIENT_Y;
        @PositiveValue
        private int resultX = DEFAULT_RESULT_X;
        @PositiveValue
        private int resultY = DEFAULT_RESULT_Y;
        @PositiveValue
        private int outputBackgroundWidth = DEFAULT_OUTPUT_BACKGROUND_WIDTH;
        @PositiveValue
        private int outputBackgroundHeight = DEFAULT_OUTPUT_BACKGROUND_HEIGHT;
        @PositiveValue
        private float scale = DEFAULT_SCALE;
        public static final AbstractCraftingTableRecipePageInfo DEFAULT = new AbstractCraftingTableRecipePageInfo();
    }

    public ResourceLocation getBackgroundImage() {
        return info.backgroundImage;
    }

    public ResourceLocation getOutputBackgroundImage() {
        return info.outputBackgroundImage;
    }

    public int getBackgroundImageX() {
        return info.backgroundImageX;
    }

    public int getBackgroundImageY() {
        return info.backgroundImageY;
    }

    public int getBackgroundImageWidth() {
        return info.backgroundImageWidth;
    }

    public int getBackgroundImageHeight() {
        return info.backgroundImageHeight;
    }

    public int getIngredientOffsetX() {
        return info.ingredientOffsetX;
    }

    public int getIngredientOffsetY() {
        return info.ingredientOffsetY;
    }

    public int getCenterIngredientX() {
        return info.centerIngredientX;
    }

    public int getCenterIngredientY() {
        return info.centerIngredientY;
    }

    public int getResultX() {
        return info.resultX;
    }

    public int getResultY() {
        return info.resultY;
    }

    public int getOutputBackgroundWidth() {
        return info.outputBackgroundWidth;
    }

    public int getOutputBackgroundHeight() {
        return info.outputBackgroundHeight;
    }

    public float getScale() {
        return info.scale;
    }
    protected abstract List<DisplayRecipe> getRecipesToShow();
    protected abstract Component getDescriptionComponent();
//    protected abstract ResourceLocation getBackgroundImage();
//    protected abstract ResourceLocation getOutputBackgroundImage();
//    protected abstract int getCenterIngredientX();
//    protected abstract int getCenterIngredientY();
//    protected abstract int getResultX();
//    protected abstract int getResultY();
//    protected abstract int getIngredientOffsetX();
//    protected abstract int getIngredientOffsetY();
//    protected abstract int getBackgroundImageX();
//    protected abstract int getBackgroundImageY();
//    protected abstract int getBackgroundImageWidth();
//    protected abstract int getBackgroundImageHeight();
//    protected abstract int getOutputBackgroundWidth();
//    protected abstract int getOutputBackgroundHeight();
    protected int getRecipeDescriptionLineHeight(){
        return Minecraft.getInstance().font.lineHeight;
    }

    protected double getOccupiedWidth(){
        return getBackgroundImageWidth()*getScale();
    }
    protected double getOccupiedHeight(){
        return (getBackgroundImageHeight() + Math.abs(getResultY() - getCenterIngredientY()) + 8)*getScale()/*result stack*/;
    }
    protected int tooltipDetectionRange(){
        return 8;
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
        {
            poseStack.pushPose();
            var desc = getDescriptionComponent();
            poseStack.translate(ctx.getCurrentCenterX()-Minecraft.getInstance().font.width(desc)*getScale()/2F,ctx.getCurrentStartY(),1);
            guiGraphics.drawString(
                    Minecraft.getInstance().font,
                    desc,
                    0/*startX*/,
                    /*y*/ 0,
                    0xFF000000,
                    false
            );
            poseStack.popPose();
        }
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);

        {
            poseStack.pushPose();
            poseStack.translate(
                    getBackgroundImageAbsoluteX(ctx),
                    getBackgroundImageAbsoluteY(ctx),
                    1
            );
            blitWithCenteredCoords(
                    guiGraphics, getBackgroundImage(),
                    0, 0,
                    getBackgroundImageWidth(), getBackgroundImageHeight()
            );
            poseStack.popPose();
        }

        var resultAbsX = getResultAbsoluteCenterX(ctx);
        var resultAbsY = getResultAbsoluteCenterY(ctx);

        {
            poseStack.pushPose();
            poseStack.translate(
                    resultAbsX,
                    resultAbsY,
                    1
            );
            poseStack.scale(getScale(),getScale(),1);
            blitWithCenteredCoords(
                    guiGraphics, getOutputBackgroundImage(),
                    0, 0,
                    getOutputBackgroundWidth(), getOutputBackgroundHeight()
            );
            poseStack.popPose();
        }
        var recipes = getRecipesToShow();
        if (recipes.isEmpty()) {
            return;
        }
        int currentSecond = Math.toIntExact(((System.currentTimeMillis() / 1000) % Integer.MAX_VALUE));
        var recipe = recipes.get((currentSecond%recipes.size()));
        var ingredientCenterX = getIngredientAbsoluteCenterX(ctx);
        var ingredientCenterY = getIngredientAbsoluteCenterY(ctx);
        var ingredientOffsetX = getIngredientOffsetX()*getScale();
        var ingredientOffsetY = getIngredientOffsetY()*getScale();
        for (int xOffset = -1; xOffset <= 1; xOffset++){
            for (int yOffset = -1; yOffset <= 1; yOffset++){

                var ingredientAtX = ingredientCenterX + ingredientOffsetX*xOffset;
                var ingredientAtY = ingredientCenterY + ingredientOffsetY*yOffset;
                var inRecipeIndex = (xOffset+1) + 3*(yOffset+1);
                ItemStack[] itemsArr = recipe.in()[inRecipeIndex].getItems();
                if (itemsArr.length == 0){
                    continue;
                }
                IRenderableAsChildResearchPage.renderItemStack(
                        guiGraphics,
                        itemsArr[currentSecond % itemsArr.length],
                        ingredientAtX,
                        ingredientAtY,
                        getScale()
                );
            }
        }
        IRenderableAsChildResearchPage.renderItemStackWithTooltip(
                guiGraphics,
                recipe.out(),
                mouseX,
                mouseY,
                tooltipDetectionRange(),
                resultAbsX,
                resultAbsY,
                getScale()
        );
        for (int xOffset = -1; xOffset <= 1; xOffset++){
            for (int yOffset = -1; yOffset <= 1; yOffset++){
                var ingredientAtX = ingredientCenterX + ingredientOffsetX*xOffset;
                var ingredientAtY = ingredientCenterY + ingredientOffsetY*yOffset;
                var inRecipeIndex = (xOffset+1) + 3*(yOffset+1);
                ItemStack[] itemsArr = recipe.in()[inRecipeIndex].getItems();
                if (itemsArr.length == 0){
                    continue;
                }
                IRenderableAsChildResearchPage.renderItemStackTooltip(
                        guiGraphics,
                        itemsArr[currentSecond % itemsArr.length],
                        mouseX,
                        mouseY,
                        tooltipDetectionRange(),
                        ingredientAtX,
                        ingredientAtY
                );
            }
        }
        ctx.addChildOccupiedHeight(getOccupiedHeight()*getScale());
        ctx.addChildOccupiedWidth(getOccupiedWidth()*getScale());

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
    }
    protected double getBackgroundImageAbsoluteX(IParentProvidedContext ctx){
        return ctx.getCurrentCenterX() + getBackgroundImageX()*getScale();
    }
    protected double getBackgroundImageAbsoluteY(IParentProvidedContext ctx){
        return ctx.getCurrentStartY() + (getRecipeDescriptionLineHeight() + getBackgroundImageY())*getScale();
    }
    protected double getIngredientAbsoluteCenterX(IParentProvidedContext ctx) {
        return ctx.getCurrentCenterX() + getCenterIngredientX()*getScale();
    }
    protected double getIngredientAbsoluteCenterY(IParentProvidedContext ctx) {
        return getBackgroundImageAbsoluteY(ctx);
    }
    protected double getResultAbsoluteCenterX(IParentProvidedContext ctx) {
        return ctx.getCurrentCenterX() + getResultX()*getScale();
    }
    protected double getResultAbsoluteCenterY(IParentProvidedContext ctx) {
        return ctx.getCurrentStartY() + (getResultY() + getRecipeDescriptionLineHeight())*getScale();
    }

    @Override
    public double willOccupyHeight() {
        return getOccupiedHeight()*getScale();
    }
    @Override
    public double willOccupyWidth() {
        return getOccupiedWidth()*getScale();
    }
}
