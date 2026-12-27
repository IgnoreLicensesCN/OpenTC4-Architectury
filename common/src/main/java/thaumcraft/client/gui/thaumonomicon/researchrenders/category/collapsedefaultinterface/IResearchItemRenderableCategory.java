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
        int[] suggestedRenderAt = COORD_PICKING_THREAD_LOCAL_ARRAY.get();
        var poseStack = guiGraphics.pose();
        for (var research:getResearchesToRender()){
            research.suggestedRenderAt(suggestedRenderAt);
            var offsetX = (suggestedRenderAt[0] - CURRENT_CATEGORY_ITEM_RENDER_AT_X);
            var offsetY = (suggestedRenderAt[1] - CURRENT_CATEGORY_ITEM_RENDER_AT_Y);
            poseStack.pushPose();
            poseStack.translate(offsetX,offsetY,1);
            poseStack.scale((float) CATEGORY_SCALE, (float) CATEGORY_SCALE,1);
            research.renderPre(guiGraphics,0,0,partialTicks,suggestedRenderAt[0],suggestedRenderAt[1]);
            poseStack.popPose();
        }
        for (var research:getResearchesToRender()){
            research.suggestedRenderAt(suggestedRenderAt);
            var offsetX = (suggestedRenderAt[0] - CURRENT_CATEGORY_ITEM_RENDER_AT_X);
            var offsetY = (suggestedRenderAt[1] - CURRENT_CATEGORY_ITEM_RENDER_AT_Y);
            poseStack.pushPose();
            poseStack.translate(offsetX,offsetY,1);
            poseStack.scale((float) CATEGORY_SCALE, (float) CATEGORY_SCALE,1);
            research.render(guiGraphics,0,0,partialTicks,suggestedRenderAt[0],suggestedRenderAt[1]);
            poseStack.popPose();
        }
    }
    default void renderResearchItemsOnHover(GuiGraphics guiGraphics,float partialTicks,double mouseXCentered, double mouseYCentered){
        double mouseXInResearchPos, mouseYInResearchPos;
        mouseXInResearchPos = (CURRENT_CATEGORY_ITEM_RENDER_AT_X + mouseXCentered) * CATEGORY_SCALE;
        mouseYInResearchPos = (CURRENT_CATEGORY_ITEM_RENDER_AT_Y + mouseYCentered) * CATEGORY_SCALE;

        int[] suggestedRenderAt = COORD_PICKING_THREAD_LOCAL_ARRAY.get();
        for (var research:getResearchesToRender()){
            var offsetX = (suggestedRenderAt[0] + CURRENT_CATEGORY_ITEM_RENDER_AT_X);
            var offsetY = (suggestedRenderAt[1] + CURRENT_CATEGORY_ITEM_RENDER_AT_Y);
            research.renderOnHover(guiGraphics,offsetX,offsetY,partialTicks,mouseXInResearchPos,mouseYInResearchPos);
        }
    }
}
