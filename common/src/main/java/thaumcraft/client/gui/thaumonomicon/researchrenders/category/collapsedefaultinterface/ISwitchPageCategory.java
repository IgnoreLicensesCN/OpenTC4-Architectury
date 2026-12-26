package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

import net.minecraft.client.gui.GuiGraphics;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;

//if i keep all the things in category interface it would be loooooong.
public interface ISwitchPageCategory extends IFramedCategory,ISideBarCategory, ICategoryResourcesOwner, ICategoryGeometryDataOwner{
    default void renderPrevNextPage(GuiGraphics guiGraphics,float partialTicks){
        int prevPageX = getPrevPageXCoord();
        int prevPageY = getPrevPageYCoord();
        int nextPageX = getNextPageXCoord();
        int nextPageY = getNextPageYCoord();
        blitWithCenteredCoords(guiGraphics,
                prevPageIcon(),prevPageX,prevPageY,
                switchPageButtonWidth(), switchPageButtonHeight());
        blitWithCenteredCoords(guiGraphics,
                nextPageIcon(),nextPageX,nextPageY,
                switchPageButtonWidth(), switchPageButtonHeight());
    }
}
