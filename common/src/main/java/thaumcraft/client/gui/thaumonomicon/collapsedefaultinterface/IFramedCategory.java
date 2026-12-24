package thaumcraft.client.gui.thaumonomicon.collapsedefaultinterface;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconRenderableCategory.blitWithCenteredCoords;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.THAUMONOMICON_DEFAULT_BACKGROUND;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.THAUMONOMICON_DEFAULT_FRAME;

public interface IFramedCategory {
    default ResourceLocation getCategoryFrameIcon() {
        return THAUMONOMICON_DEFAULT_FRAME;
    }

    default ResourceLocation getCategoryBackground() {
        return THAUMONOMICON_DEFAULT_BACKGROUND;
    }

    default int getCategoryFrameWidth() {
        return 256;
    }

    default int getCategoryFrameHeight() {
        return 230;
    }

    default void renderBackground(GuiGraphics guiGraphics, float partialTicks) {
        var categoryWidth = getCategoryFrameWidth();
        var categoryHeight = getCategoryFrameHeight();
        blitWithCenteredCoords(
                guiGraphics,
                getCategoryBackground(),
                0,
                0,
                categoryWidth,
                categoryHeight
        );
    }

    default void renderCategoryFrame(GuiGraphics guiGraphics, float partialTicks) {
        var categoryWidth = getCategoryFrameWidth();
        var categoryHeight = getCategoryFrameHeight();
        blitWithCenteredCoords(
                guiGraphics,
                getCategoryFrameIcon(),
                0,
                0,
                categoryWidth,
                categoryHeight
        );
    }
}
