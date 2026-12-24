package thaumcraft.client.gui.thaumonomicon.collapsedefaultinterface;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconRenderableCategory.blitWithCenteredCoords;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.NEXT_PAGE_ICON;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.PREV_PAGE_ICON;

//if i keep all the things in category interface it would be loooooong.
public interface ISwitchPageCategory extends IFramedCategory,ISideBarCategory{
    default ResourceLocation prevPageIcon(){
        return PREV_PAGE_ICON;
    }
    default ResourceLocation nextPageIcon(){
        return NEXT_PAGE_ICON;
    }
    default int switchPageButtonWidth(){
        return 24;
    }
    default int switchPageButtonHeight(){
        return 8;
    }
    default int switchPageButtonXSpace(){
        return 20;
    }
    default int switchPageButtonYSpace(){
        return 0;
    }
    default int/*average center of two buttons*/ switchPageButtonCenterX(){
        return 0;
    }
    default int/*average center of two buttons*/ switchPageButtonCenterY(){
        return (getCategoryFrameHeight()/2) + 8;
    }
    default int getNextPageXCoord(){
        return switchPageButtonCenterX() + ((switchPageButtonWidth() + switchPageButtonXSpace())/2);
    }
    default int getNextPageYCoord(){
        return switchPageButtonCenterY() + ((switchPageButtonHeight() + switchPageButtonYSpace())/2);
    }
    default int getPrevPageXCoord(){
        return getNextPageXCoord() * -1;
    }
    default int getPrevPageYCoord(){
        return getNextPageYCoord();
    }
    default void renderPrevNextPage(GuiGraphics guiGraphics,float partialTicks){
        int prevPageX = getPrevPageXCoord();
        int prevPageY = getPrevPageYCoord();
        int nextPageX = getNextPageXCoord();
        int nextPageY = getNextPageYCoord();
        blitWithCenteredCoords(guiGraphics,prevPageIcon(),prevPageX,prevPageY,switchPageButtonWidth(),switchPageButtonHeight());
        blitWithCenteredCoords(guiGraphics,nextPageIcon(),nextPageX,nextPageY,switchPageButtonWidth(),switchPageButtonHeight());
    }
}
