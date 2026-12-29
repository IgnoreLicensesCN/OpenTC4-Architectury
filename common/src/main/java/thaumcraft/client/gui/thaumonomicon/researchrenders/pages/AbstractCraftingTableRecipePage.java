package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.linearity.opentc4.utils.collectionlike.SimplePair;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;

public abstract class AbstractCraftingTableRecipePage implements IRenderableAsChildResearchPage{
    protected abstract List<SimplePair<Ingredient[/*9*/], ItemStack>> getRecipesToShow();
    protected abstract ResourceLocation getBackgroundImage();
    protected abstract ResourceLocation getOutputBackgroundImage();
    protected abstract int getCenterIngredientX();
    protected abstract int getCenterIngredientY();
    protected abstract int getResultX();
    protected abstract int getResultY();
    protected abstract int getIngredientOffsetX();
    protected abstract int getIngredientOffsetY();
    protected abstract int getBackgroundImageX();
    protected abstract int getBackgroundImageY();
    protected abstract int getBackgroundImageWidth();
    protected abstract int getBackgroundImageHeight();
    protected abstract int getOutputBackgroundWidth();
    protected abstract int getOutputBackgroundHeight();

    protected int getOccupiedWidth(){
        return getBackgroundImageWidth();
    }
    protected int getOccupiedHeight(){
        return getBackgroundImageHeight() + Math.abs(getResultY() - getCenterIngredientY()) + 8/*result stack*/;
    }
    protected int tooltipRange(){
        return 8;
    }
    @Override
    public void renderCurrentPagesAsChild(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IParentProvidedContext ctx
    ) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        {
            var poseStack = guiGraphics.pose();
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
            var poseStack = guiGraphics.pose();
            poseStack.pushPose();
            poseStack.translate(
                    resultAbsX,
                    resultAbsY,
                    1
            );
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
        var ingredientOffsetX = getIngredientOffsetX();
        var ingredientOffsetY = getIngredientOffsetY();
        for (int xOffset = -1; xOffset <= 1; xOffset++){
            for (int yOffset = -1; yOffset <= 1; yOffset++){

                var ingredientAtX = ingredientCenterX + ingredientOffsetX*xOffset;
                var ingredientAtY = ingredientCenterY + ingredientOffsetY*yOffset;
                var inRecipeIndex = (xOffset+1) + 3*(yOffset+1);
                ItemStack[] itemsArr = recipe.a()[inRecipeIndex].getItems();
                if (itemsArr.length == 0){
                    continue;
                }
                IRenderableAsChildResearchPage.renderItemStack(
                        guiGraphics,
                        itemsArr[currentSecond % itemsArr.length],
                        ingredientAtX,
                        ingredientAtY,
                        1
                );
            }
        }
        IRenderableAsChildResearchPage.renderItemStackWithTooltip(
                guiGraphics,
                recipe.b(),
                mouseX,
                mouseY,
                tooltipRange(),
                resultAbsX,
                resultAbsY,
                1
        );
        for (int xOffset = -1; xOffset <= 1; xOffset++){
            for (int yOffset = -1; yOffset <= 1; yOffset++){
                var ingredientAtX = ingredientCenterX + ingredientOffsetX*xOffset;
                var ingredientAtY = ingredientCenterY + ingredientOffsetY*yOffset;
                var inRecipeIndex = (xOffset+1) + 3*(yOffset+1);
                ItemStack[] itemsArr = recipe.a()[inRecipeIndex].getItems();
                if (itemsArr.length == 0){
                    continue;
                }
                IRenderableAsChildResearchPage.renderItemStackTooltip(
                        guiGraphics,
                        itemsArr[currentSecond % itemsArr.length],
                        mouseX,
                        mouseY,
                        tooltipRange(),
                        ingredientAtX,
                        ingredientAtY
                );
            }
        }
        ctx.addChildOccupiedHeight(getOccupiedHeight());
        ctx.addChildOccupiedWidth(getOccupiedWidth());

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
    }
    protected double getBackgroundImageAbsoluteX(IParentProvidedContext ctx){
        return ctx.getCurrentCenterX() + getBackgroundImageX();
    }
    protected double getBackgroundImageAbsoluteY(IParentProvidedContext ctx){
        return ctx.getCurrentStartY() + getBackgroundImageY();
    }
    protected double getIngredientAbsoluteCenterX(IParentProvidedContext ctx) {
        return ctx.getCurrentCenterX() + getCenterIngredientX();
    }
    protected double getIngredientAbsoluteCenterY(IParentProvidedContext ctx) {
        return getBackgroundImageAbsoluteY(ctx);
    }
    protected double getResultAbsoluteCenterX(IParentProvidedContext ctx) {
        return ctx.getCurrentCenterX() + getResultX();
    }
    protected double getResultAbsoluteCenterY(IParentProvidedContext ctx) {
        return ctx.getCurrentStartY() + getResultY();
    }
}
