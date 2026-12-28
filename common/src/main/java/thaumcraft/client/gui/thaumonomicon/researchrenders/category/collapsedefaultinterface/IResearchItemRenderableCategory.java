package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.client.gui.GuiGraphics;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IHoverRangeProvidedResearchItem;

import java.util.Arrays;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CATEGORY_SCALE;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IClickableCategory.inRangeByCenterAndOffset;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem.COORD_PICKING_THREAD_LOCAL_ARRAY;

public interface IResearchItemRenderableCategory extends IResearchItemOwnerCategory {
    default void renderResearchItems(GuiGraphics guiGraphics,float partialTicks){
        for (var research:getResearchesToRender()){
            research.renderPre(guiGraphics,0,0,partialTicks);
        }
        for (var research:getResearchesToRender()){
            research.render(guiGraphics,0,0,partialTicks);
        }
    }
    default void renderResearchItemsOnHover(GuiGraphics guiGraphics,float partialTicks,double mouseXCentered, double mouseYCentered){
        for (var research:getResearchesToRender()){
            research.renderOnHover(guiGraphics,mouseXCentered,mouseYCentered,partialTicks);
        }
    }
}
