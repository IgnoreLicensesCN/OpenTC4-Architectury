package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

import net.minecraft.client.gui.GuiGraphics;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;

public interface IFramedCategory extends ICategoryResourcesOwner, ICategoryGeometryDataOwner {

    default void renderBackground(GuiGraphics guiGraphics, float partialTicks) {
        var categoryWidth = categoryFrameWidth();
        var categoryHeight = categoryFrameHeight();
        blitWithCenteredCoords(
                guiGraphics,
                categoryBackground(),
                0,
                0,
                categoryWidth,
                categoryHeight
        );
    }

    default void enableResearchRenderScissor(GuiGraphics guiGraphics){
        int centerX = guiGraphics.guiWidth() / 2;
        int centerY = guiGraphics.guiHeight() / 2;

        int boxWidth = categoryFrameInnerWidth();
        int boxHeight = categoryFrameInnerHeight();

        int minX = centerX - (boxWidth / 2);
        int minY = centerY - (boxHeight / 2);
        int maxX = centerX + (boxWidth / 2);
        int maxY = centerY + (boxHeight / 2);
        guiGraphics.enableScissor(minX, minY, maxX, maxY);
    }
    default void disableResearchRenderScissor(GuiGraphics guiGraphics){
        guiGraphics.disableScissor();
    }

    default void renderCategoryFrame(GuiGraphics guiGraphics, float partialTicks) {
        var categoryWidth = categoryFrameWidth();
        var categoryHeight = categoryFrameHeight();
        blitWithCenteredCoords(
                guiGraphics,
                categoryFrameIcon(),
                0,
                0,
                categoryWidth,
                categoryHeight
        );
    }
}
