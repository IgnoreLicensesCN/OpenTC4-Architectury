package thaumcraft.client.gui.thaumonomicon.researchrenders.category;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.ICategoryGeometryDataOwner;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.ICategoryResourcesOwner;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CommonResearchCategoryDataOwner implements ICategoryResourcesOwner, ICategoryGeometryDataOwner {

    public CategoryGeometryData geometryData = CategoryGeometryData.DEFAULT;
    public CategoryResources categoryResources = CategoryResources.DEFAULT;

    @Override
    public int categoryFrameWidth() {
        return geometryData.categoryFrameWidth;
    }

    @Override
    public int categoryFrameHeight() {
        return geometryData.categoryFrameHeight;
    }

    @Override
    public int categoryFrameInnerWidth() {
        return geometryData.categoryFrameInnerWidth;
    }

    @Override
    public int categoryFrameInnerHeight() {
        return geometryData.categoryFrameInnerHeight;
    }

    @Override
    public int switchPageButtonWidth() {
        return geometryData.switchPageButtonWidth;
    }

    @Override
    public int switchPageButtonHeight() {
        return geometryData.switchPageButtonHeight;
    }

    @Override
    public int switchPageButtonXSpace() {
        return geometryData.switchPageButtonXSpace;
    }

    @Override
    public int switchPageButtonYSpace() {
        return geometryData.switchPageButtonYSpace;
    }

    @Override
    public int switchPageKeepDistanceSpace() {
        return geometryData.switchPageKeepDistanceSpace;
    }

    @Override
    public int sideCategoryIconWidth() {
        return geometryData.sideCategoryIconWidth;
    }

    @Override
    public int sideCategoryIconHeight() {
        return geometryData.sideCategoryIconHeight;
    }

    public record CategoryGeometryData(
            int categoryFrameWidth, int categoryFrameHeight,
            int categoryFrameInnerWidth, int categoryFrameInnerHeight,
            int switchPageButtonWidth, int switchPageButtonHeight,
            int switchPageButtonXSpace, int switchPageButtonYSpace,
            int switchPageKeepDistanceSpace, int sideCategoryIconWidth,
            int sideCategoryIconHeight
    ) implements ICategoryGeometryDataOwner {
        public static final CategoryGeometryData DEFAULT = new CategoryGeometryData(
                256, 230, 244, 196,
                24, 8, 20, 0, 8,
                24, 24
        );
    }

    @Override
    public ResourceLocation prevPageIcon() {
        return categoryResources.prevPageIcon();
    }

    @Override
    public ResourceLocation nextPageIcon() {
        return categoryResources.nextPageIcon();
    }

    @Override
    public ResourceLocation categoryFrameIcon() {
        return categoryResources.categoryFrameIcon();
    }

    @Override
    public ResourceLocation categoryBackground() {
        return categoryResources.categoryBackground();
    }

    @Override
    public ResourceLocation categoryContainerIcon() {
        return categoryResources.categoryContainerIcon();
    }

    @Override
    public ResourceLocation categoryContainerChosenMaskIcon() {
        return categoryResources.categoryContainerChosenMaskIcon();
    }

    public record CategoryResources(
            ResourceLocation prevPageIcon, ResourceLocation nextPageIcon,
            ResourceLocation categoryFrameIcon,
            ResourceLocation categoryBackground,
            ResourceLocation categoryContainerIcon,
            ResourceLocation categoryContainerChosenMaskIcon
    ) implements ICategoryResourcesOwner {
        public static final CategoryResources DEFAULT = new CategoryResources(
                PREV_PAGE_ICON,
                NEXT_PAGE_ICON,
                THAUMONOMICON_DEFAULT_FRAME,
                THAUMONOMICON_DEFAULT_BACKGROUND,
                THAUMONOMICON_CATEGORY_CONTAINER_ICON,
                THAUMONOMICON_CATEGORY_CONTAINER_MASK_ICON
        );
    }
}
