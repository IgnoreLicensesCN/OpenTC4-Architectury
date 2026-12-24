package thaumcraft.client.gui.thaumonomicon;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.collapsedefaultinterface.IClickableCategory;
import thaumcraft.common.ThaumcraftSounds;

public interface ThaumonomiconRenderableCategory extends IClickableCategory {
    default boolean categoryCanDisplay() {
        return true;//eldritch category might need this
    }


    default void renderCurrentCategory(
            GuiGraphics guiGraphics,
            int mouseX,
            int mouseY,
            float partialTicks
    ) {
        renderBackground(guiGraphics,partialTicks);
        renderSideCategories(guiGraphics,partialTicks);
        renderCategoryFrame(guiGraphics,partialTicks);
        renderPrevNextPage(guiGraphics,partialTicks);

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
                (-renderAsWidth / 2) + centerCoordX,
                (-renderAsHeight / 2) + centerCoordY,
                0, 0,
                renderAsWidth, renderAsHeight,
                wantedSizeWidth, wantedSizeHeight
        );
    }

    default boolean mouseClicked(double mouseX, double mouseY, int button) {
        return checkIfSwitchPageClicked(mouseX, mouseY, button)||checkIfCategoryClicked(mouseX, mouseY, button);
    }

}
