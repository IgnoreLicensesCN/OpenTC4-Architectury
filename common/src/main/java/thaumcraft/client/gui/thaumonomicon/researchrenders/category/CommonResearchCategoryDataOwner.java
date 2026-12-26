package thaumcraft.client.gui.thaumonomicon.researchrenders.category;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.ICategoryGeometryDataOwner;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.ICategoryResourcesOwner;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;

@Getter
@AllArgsConstructor
public class CommonResearchCategoryDataOwner implements ICategoryResourcesOwner, ICategoryGeometryDataOwner {
    public final CategoryGeometryData geometryData;
    public final CategoryResources categoryResources;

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

    public record CategoryGeometryData(int categoryFrameWidth, int categoryFrameHeight,
                                       int categoryFrameInnerWidth, int categoryFrameInnerHeight,
                                       int switchPageButtonWidth, int switchPageButtonHeight,
                                       int switchPageButtonXSpace, int switchPageButtonYSpace,
                                       int switchPageKeepDistanceSpace, int sideCategoryIconWidth,
                                       int sideCategoryIconHeight) implements ICategoryGeometryDataOwner {
        public static final CategoryGeometryData DEFAULT = new CategoryGeometryData(
                256, 230, 244, 196,
                24, 8, 20, 0, 8,
                24, 24
        );
        public static final Codec<CategoryGeometryData> CODEC = RecordCodecBuilder.create(
                i -> i.group(
                        ExtraCodecs.POSITIVE_INT.fieldOf("frame_width")
                                .orElse(DEFAULT.categoryFrameWidth())
                                .forGetter(CategoryGeometryData::categoryFrameWidth),
                        ExtraCodecs.POSITIVE_INT.fieldOf("frame_height")
                                .orElse(DEFAULT.categoryFrameHeight())
                                .forGetter(CategoryGeometryData::categoryFrameHeight),
                        ExtraCodecs.POSITIVE_INT.fieldOf("frame_inner_width")
                                .orElse(DEFAULT.categoryFrameInnerWidth())
                                .forGetter(CategoryGeometryData::categoryFrameInnerWidth),
                        ExtraCodecs.POSITIVE_INT.fieldOf("frame_inner_height")
                                .orElse(DEFAULT.categoryFrameInnerHeight())
                                .forGetter(CategoryGeometryData::categoryFrameInnerHeight),
                        ExtraCodecs.POSITIVE_INT.fieldOf("switch_page_button_width")
                                .orElse(DEFAULT.switchPageButtonWidth())
                                .forGetter(CategoryGeometryData::switchPageButtonWidth),
                        ExtraCodecs.POSITIVE_INT.fieldOf("switch_page_button_height")
                                .orElse(DEFAULT.switchPageButtonHeight())
                                .forGetter(CategoryGeometryData::switchPageButtonHeight),
                        ExtraCodecs.POSITIVE_INT.fieldOf("switch_page_button_x_space")
                                .orElse(DEFAULT.switchPageButtonXSpace())
                                .forGetter(CategoryGeometryData::switchPageButtonXSpace),
                        ExtraCodecs.POSITIVE_INT.fieldOf("switch_page_button_y_space")
                                .orElse(DEFAULT.switchPageButtonYSpace())
                                .forGetter(CategoryGeometryData::switchPageButtonYSpace),
                        ExtraCodecs.POSITIVE_INT.fieldOf("switch_page_button_keep_distance_space")
                                .orElse(DEFAULT.switchPageKeepDistanceSpace())
                                .forGetter(CategoryGeometryData::switchPageKeepDistanceSpace),
                        ExtraCodecs.POSITIVE_INT.fieldOf("side_category_icon_width")
                                .orElse(DEFAULT.sideCategoryIconWidth())
                                .forGetter(CategoryGeometryData::sideCategoryIconWidth),
                        ExtraCodecs.POSITIVE_INT.fieldOf("side_category_icon_height")
                                .orElse(DEFAULT.sideCategoryIconHeight())
                                .forGetter(CategoryGeometryData::sideCategoryIconHeight)
                ).apply(i, CategoryGeometryData::new)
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

    public record CategoryResources(ResourceLocation prevPageIcon, ResourceLocation nextPageIcon,
                                    ResourceLocation categoryFrameIcon,
                                    ResourceLocation categoryBackground,
                                    ResourceLocation categoryContainerIcon,
                                    ResourceLocation categoryContainerChosenMaskIcon) implements ICategoryResourcesOwner {
        public static final CategoryResources DEFAULT = new CategoryResources(
                PREV_PAGE_ICON,
                NEXT_PAGE_ICON,
                THAUMONOMICON_DEFAULT_FRAME,
                THAUMONOMICON_DEFAULT_BACKGROUND,
                THAUMONOMICON_CATEGORY_CONTAINER_ICON,
                THAUMONOMICON_CATEGORY_CONTAINER_MASK_ICON
        );
        public static final Codec<CategoryResources> CODEC = RecordCodecBuilder.create(
                i -> i.group(
                        ResourceLocation.CODEC.fieldOf("prev_page")
                                .orElse(DEFAULT.prevPageIcon())
                                .forGetter(CategoryResources::prevPageIcon),
                        ResourceLocation.CODEC.fieldOf("next_page")
                                .orElse(DEFAULT.nextPageIcon())
                                .forGetter(CategoryResources::nextPageIcon),
                        ResourceLocation.CODEC.fieldOf("category_frame")
                                .orElse(DEFAULT.categoryFrameIcon())
                                .forGetter(CategoryResources::categoryFrameIcon),
                        ResourceLocation.CODEC.fieldOf("category_bg")
                                .orElse(DEFAULT.categoryBackground())
                                .forGetter(CategoryResources::categoryBackground),
                        ResourceLocation.CODEC.fieldOf("category_container")
                                .orElse(DEFAULT.categoryContainerIcon())
                                .forGetter(CategoryResources::categoryContainerIcon),
                        ResourceLocation.CODEC.fieldOf("category_container_mask")
                                .orElse(DEFAULT.categoryContainerChosenMaskIcon())
                                .forGetter(CategoryResources::categoryContainerChosenMaskIcon)
                ).apply(i, CategoryResources::new)
        );
    }
}
