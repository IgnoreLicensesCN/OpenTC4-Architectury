package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

import net.minecraft.resources.ResourceLocation;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.THAUMONOMICON_DEFAULT_BACKGROUND;

public interface ICategoryResourcesOwner {
    default ResourceLocation prevPageIcon(){
        return PREV_PAGE_ICON;
    }
    default ResourceLocation nextPageIcon(){
        return NEXT_PAGE_ICON;
    }
    default ResourceLocation categoryFrameIcon() {
        return THAUMONOMICON_DEFAULT_FRAME;
    }
    default ResourceLocation categoryBackground() {
        return THAUMONOMICON_DEFAULT_BACKGROUND;
    }

    default ResourceLocation categoryContainerIcon() {
        return THAUMONOMICON_CATEGORY_CONTAINER_ICON;
    }

    default ResourceLocation categoryContainerChosenMaskIcon() {
        return THAUMONOMICON_CATEGORY_CONTAINER_MASK_ICON;
    }
}
