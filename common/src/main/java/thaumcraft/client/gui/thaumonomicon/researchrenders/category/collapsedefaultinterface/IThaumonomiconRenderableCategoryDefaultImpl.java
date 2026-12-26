package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

import com.linearity.annotations.UtilityLikeAbstraction;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.IThaumonomiconRenderableCategory;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CATEGORY_SCALE;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CATEGORY_SCALE_MAX;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CATEGORY_SCALE_MIN;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CURRENT_CATEGORY_ITEM_RENDER_AT_X;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CURRENT_CATEGORY_ITEM_RENDER_AT_Y;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CURRENT_CATEGORY_X_MIN_DISTANCE_TO_EDGE;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CURRENT_RESEARCHES_X_MAX;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CURRENT_RESEARCHES_X_MIN;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CURRENT_RESEARCHES_Y_MAX;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CURRENT_RESEARCHES_Y_MIN;

@UtilityLikeAbstraction
public interface IThaumonomiconRenderableCategoryDefaultImpl extends IClickableCategory, IResearchItemRenderableCategory, IThaumonomiconRenderableCategory {

    @Override
    default void renderCurrentCategory(
            GuiGraphics guiGraphics,
            int mouseXInt,
            int mouseYInt,
            float partialTicks
    ) {

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();
        poseStack.translate(guiGraphics.guiWidth() / 2F, guiGraphics.guiHeight() / 2F, 0.0D);


        {
            renderSideCategories(guiGraphics, partialTicks);
            renderPrevNextPage(guiGraphics, partialTicks);


            renderBackground(guiGraphics, partialTicks);
            enableResearchRenderScissor(guiGraphics);
            renderResearchItems(guiGraphics, partialTicks);

            {
                var mc = Minecraft.getInstance();
                var window = mc.getWindow();
                var mouseHandler = mc.mouseHandler;
                var guiWidth = guiGraphics.guiWidth();
                var guiHeight = guiGraphics.guiHeight();
                double mouseX = mouseHandler.xpos() * guiWidth / mc.getWindow().getScreenWidth();
                double mouseY = mouseHandler.ypos() * guiHeight / window.getScreenHeight();
                renderResearchItemsOnHover(guiGraphics, partialTicks, mouseX - guiWidth / 2F, mouseY - guiHeight / 2F);
            }

            disableResearchRenderScissor(guiGraphics);
            renderCategoryFrame(guiGraphics, partialTicks);
        }

        poseStack.popPose();
        RenderSystem.depthMask(true);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
    }

    static void blitWithCenteredCoords(
            GuiGraphics guiGraphics, ResourceLocation toRender,
            int centerCoordX, int centerCoordY,
            int wantedSizeWidth, int wantedSizeHeight
    ) {
        blitWithCenteredCoords(
                guiGraphics,
                toRender,
                centerCoordX,
                centerCoordY,
                wantedSizeWidth, wantedSizeHeight,
                wantedSizeWidth, wantedSizeHeight
        );
    }

    static void blitWithCenteredCoords(
            GuiGraphics guiGraphics, ResourceLocation toRender,
            int centerCoordX, int centerCoordY,
            int renderAsWidth, int renderAsHeight,
            int wantedSizeWidth, int wantedSizeHeight
    ) {
        guiGraphics.blit(
                toRender,
                ((centerCoordX * 2 - renderAsWidth) / 2),
                ((centerCoordY * 2 - renderAsHeight) / 2),
                0, 0,
                renderAsWidth, renderAsHeight,
                wantedSizeWidth, wantedSizeHeight
        );
    }

    @Override
    default boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (checkIfSwitchPageClicked(mouseX, mouseY, button)) {
            return true;
        }
        if (checkIfCategoryClicked(mouseX, mouseY, button)) {
            return true;
        }
        double clickedXInResearchPos, clickedYInResearchPos;

        clickedXInResearchPos = (CURRENT_CATEGORY_ITEM_RENDER_AT_X + mouseX) * CATEGORY_SCALE;
        clickedYInResearchPos = (CURRENT_CATEGORY_ITEM_RENDER_AT_Y + mouseY) * CATEGORY_SCALE;
        for (var research : getResearchesToRender()) {
            research.onClick(
                    mouseX, mouseY, button, clickedXInResearchPos, clickedYInResearchPos
            );
        }

        return false;
    }

    @Override
    default boolean mouseDragged(
            double mouseX,
            double mouseY,
            int button,
            double deltaX,
            double deltaY
    ) {
        if (button == 0) {
            CATEGORY_SCALE = Math.clamp(CATEGORY_SCALE, CATEGORY_SCALE_MIN, CATEGORY_SCALE_MAX);
            deltaX /= CATEGORY_SCALE;
            deltaY /= CATEGORY_SCALE;
            CURRENT_CATEGORY_ITEM_RENDER_AT_X += deltaX*(-1)*CATEGORY_SCALE;
            CURRENT_CATEGORY_ITEM_RENDER_AT_Y += deltaY*(-1)*CATEGORY_SCALE;
            recalculateAndLimitResearchItemRenderCenter();
        }
        return false;
    }

    default void recalculateResearchesWidth() {
        var researches = getResearchesToRender();
        int minX = 0;
        int maxX = 0;
        int minY = 0;
        int maxY = 0;
        int[] suggestedRenderAtCache = {0,0};
        for (var research : researches) {
            research.suggestedRenderAt(suggestedRenderAtCache);
            minX = Math.min(suggestedRenderAtCache[0], minX);
            maxX = Math.max(suggestedRenderAtCache[0], maxX);
            minY = Math.min(suggestedRenderAtCache[1], minY);
            maxY = Math.max(suggestedRenderAtCache[1], maxY);
        }
        CURRENT_RESEARCHES_X_MIN = minX;
        CURRENT_RESEARCHES_X_MAX = maxX;
        CURRENT_RESEARCHES_Y_MIN = minY;
        CURRENT_RESEARCHES_Y_MAX = maxY;
    }

    default void recalculateAndLimitResearchItemRenderCenter() {
        var width = categoryFrameInnerWidth();
        var height = categoryFrameInnerHeight();
        var scaledWidth = width * CATEGORY_SCALE;
        var scaledHeight = height * CATEGORY_SCALE;
        var currentXMin = (-scaledWidth / 2) + CURRENT_CATEGORY_X_MIN_DISTANCE_TO_EDGE;
        var currentXMax = -currentXMin;
        var currentYMin = (-scaledHeight / 2) + CURRENT_CATEGORY_X_MIN_DISTANCE_TO_EDGE;
        var currentYMax = -currentYMin;
        if (currentXMin >= currentXMax) {
            CURRENT_CATEGORY_ITEM_RENDER_AT_X = 0;
        } else {
            CURRENT_CATEGORY_ITEM_RENDER_AT_X =
                    Math.clamp(CURRENT_CATEGORY_ITEM_RENDER_AT_X, currentXMin, currentXMax);
        }
        if (currentYMin >= currentYMax) {
            CURRENT_CATEGORY_ITEM_RENDER_AT_Y = 0;
        } else {
            CURRENT_CATEGORY_ITEM_RENDER_AT_Y =
                    Math.clamp(CURRENT_CATEGORY_ITEM_RENDER_AT_Y, currentYMin, currentYMax);
        }
    }


    @Override
    default void refresh() {
        recalculateResearchesWidth();
        recalculateAndLimitResearchItemRenderCenter();
    }



}
