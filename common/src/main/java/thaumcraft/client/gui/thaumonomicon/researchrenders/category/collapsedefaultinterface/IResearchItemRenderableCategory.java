package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

import net.minecraft.client.gui.GuiGraphics;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IHoverRangeProvidedResearchItem;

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
            research.render(guiGraphics,0,0,partialTicks,suggestedRenderAt[0],suggestedRenderAt[1]);
            poseStack.popPose();
        }
    }
    default void renderResearchItemsOnHover(GuiGraphics guiGraphics,float partialTicks,double mouseX, double mouseY){
        double mouseXInResearchPos, mouseYInResearchPos;
        mouseXInResearchPos = CURRENT_CATEGORY_ITEM_RENDER_AT_X + mouseX * CATEGORY_SCALE;
        mouseYInResearchPos = CURRENT_CATEGORY_ITEM_RENDER_AT_Y + mouseY * CATEGORY_SCALE;

        var poseStack = guiGraphics.pose();
        int[] suggestedRenderAt = COORD_PICKING_THREAD_LOCAL_ARRAY.get();
        for (var research:getResearchesToRender()){
            research.suggestedRenderAt(suggestedRenderAt);
            if (research instanceof IHoverRangeProvidedResearchItem hoverRanged){
                if (!(inRangeByCenterAndOffset(mouseXInResearchPos,suggestedRenderAt[0],hoverRanged.getHoverRange())
                        && inRangeByCenterAndOffset(mouseYInResearchPos,suggestedRenderAt[1],hoverRanged.getHoverRange()))){
                    continue;
                }
            }
            var offsetX = (suggestedRenderAt[0] - CURRENT_CATEGORY_ITEM_RENDER_AT_X);
            var offsetY = (suggestedRenderAt[1] - CURRENT_CATEGORY_ITEM_RENDER_AT_Y);
            poseStack.pushPose();
            poseStack.translate(offsetX,offsetY,1);
            poseStack.scale((float) CATEGORY_SCALE, (float) CATEGORY_SCALE,1);
            research.renderOnHover(guiGraphics,0,0,partialTicks,mouseXInResearchPos,mouseYInResearchPos);
            poseStack.popPose();
        }
    }
}
