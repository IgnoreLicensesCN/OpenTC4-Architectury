package thaumcraft.client.gui.thaumonomicon.collapsedefaultinterface;

import net.minecraft.client.gui.GuiGraphics;

public interface IResearchItemRenderableCategory extends IResearchItemOwnerCategory{
    default void renderResearchItems(GuiGraphics guiGraphics,float partialTicks){
        //TODO render research things here
    }
}
