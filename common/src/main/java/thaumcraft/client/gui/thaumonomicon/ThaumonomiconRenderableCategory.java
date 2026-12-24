package thaumcraft.client.gui.thaumonomicon;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.collapsedefaultinterface.IClickableCategory;
import thaumcraft.client.gui.thaumonomicon.collapsedefaultinterface.IRenderableCategory;
import thaumcraft.common.ThaumcraftSounds;

public interface ThaumonomiconRenderableCategory extends IClickableCategory , IRenderableCategory {

    default void renderCurrentCategory(
            GuiGraphics guiGraphics,
            int mouseX,
            int mouseY,
            float partialTicks
    ) {
        renderSideCategories(guiGraphics, partialTicks);
        renderPrevNextPage(guiGraphics, partialTicks);


        renderBackground(guiGraphics, partialTicks);
        enableResearchRenderScissor(guiGraphics);
        renderResearchItems(guiGraphics,partialTicks);
        disableResearchRenderScissor(guiGraphics);
        renderCategoryFrame(guiGraphics, partialTicks);
    }

    default void playClickedSound() {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        player.level().playLocalSound(
                player.blockPosition(),
                ThaumcraftSounds.CAMERA_CLACK,
                player.getSoundSource(),
                0.4F,
                1.0F,
                false
        );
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
                ((centerCoordX*2-renderAsWidth) / 2) ,
                ((centerCoordY*2-renderAsHeight) / 2),
                0, 0,
                renderAsWidth, renderAsHeight,
                wantedSizeWidth, wantedSizeHeight
        );
    }

    default boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (checkIfSwitchPageClicked(mouseX, mouseY, button)) {
            return true;
        }
        return checkIfCategoryClicked(mouseX, mouseY, button);
    }

}
