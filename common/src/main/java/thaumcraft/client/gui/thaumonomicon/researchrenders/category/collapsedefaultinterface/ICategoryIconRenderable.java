package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

import net.minecraft.client.gui.GuiGraphics;

public interface ICategoryIconRenderable {
    void renderCategoryIcon(GuiGraphics guiGraphics,int x,int y,float partialTicks,int sideIconWidth, int sideIconHeight);
//    ResourceLocation getCategoryIcon();
}
