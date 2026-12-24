package thaumcraft.client.gui.thaumonomicon.collapsedefaultinterface;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.ThaumonomiconRenderableCategory;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconRenderableCategory.blitWithCenteredCoords;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;

public interface ISideBarCategory extends IFramedCategory {


    interface ForEachCategoryPositionAction {
        boolean accept(
                ThaumonomiconRenderableCategory category,
                GuiGraphics guiGraphics,
                int centerX,
                int centerY,
                boolean isOnLeft
        );
    }

    default boolean forEachCategoryWithCenterCoords(
            @Nullable("then your consumer will receive null") GuiGraphics guiGraphics,
            ThaumonomiconRenderableCategory.ForEachCategoryPositionAction action
    ) {
        int sideCanHoldCategories = getSideCanHoldCategories();
        int remainingPixels = getSideHoldCategoriesRemainingPixels();
        while (true) {
            int currentRoll = CURRENT_CATEGORIES_ROLL_INDEX;
            var categoriesSize = CATEGORIES_TO_DISPLAY.size();
            var shouldStartFromIndex = (sideCanHoldCategories * 2 * currentRoll);
            if (shouldStartFromIndex >= categoriesSize && CURRENT_CATEGORIES_ROLL_INDEX > 0) {
                CURRENT_CATEGORIES_ROLL_INDEX -= 1;
            } else {
                break;
            }
        }
        int currentRoll = CURRENT_CATEGORIES_ROLL_INDEX;
        var categoriesSize = CATEGORIES_TO_DISPLAY.size();
        var shouldStartFromIndex = (sideCanHoldCategories * 2 * currentRoll);
        int sideWidth = getSideCategoryIconWidth();
        int sideHeight = getSideCategoryIconHeight();
        for (int j = shouldStartFromIndex; j < Math.min(
                categoriesSize,
                (sideCanHoldCategories * 2 * (currentRoll + 1))
        ); j++) {
            var toRenderIconCategory = CATEGORIES_TO_DISPLAY.get(j);
            boolean onLeft = (j - shouldStartFromIndex) < sideCanHoldCategories;

            int heightIndex = (j - shouldStartFromIndex);
            if (heightIndex >= sideCanHoldCategories) {
                heightIndex -= sideCanHoldCategories;
            }
            int onLeftSign = onLeft ? -1 : 1;
            int categoryAtX =
                    (onLeft ? 0 : -1) + onLeftSign * (sideWidth + getCategoryFrameWidth()) / 2;
            int categoryAtY =
                    (remainingPixels * 2 + (sideHeight * heightIndex * 2) - getCategoryFrameHeight()) / 2;
            if (action.accept(
                    toRenderIconCategory,
                    guiGraphics,
                    categoryAtX,
                    categoryAtY,
                    onLeft
            )) {
                return true;
            }
        }
        return false;
    }

    default int getSideCanHoldCategories() {
        return getCategoryFrameHeight() / getSideCategoryIconHeight();
    }

    default int getSideHoldCategoriesRemainingPixels() {
        return getCategoryFrameHeight() % getSideCategoryIconHeight();
    }

    default ResourceLocation getCategoryContainerIcon() {
        return THAUMONOMICON_CATEGORY_CONTAINER_ICON;
    }

    default ResourceLocation getCategoryContainerChosenMaskIcon() {
        return THAUMONOMICON_CATEGORY_CONTAINER_MASK_ICON;
    }

    default int getSideCategoryIconWidth() {
        return 24;
    }

    default int getSideCategoryIconHeight() {
        return 24;
    }

    default ResourceLocation getCategoryIcon() {
        return THAUMONOMICON_CATEGORY_BASICS_ICON;
    }

    default void renderSideCategories(GuiGraphics guiGraphics, float partialTicks) {
        forEachCategoryWithCenterCoords(
                guiGraphics,
                (category, guiGraphics1, centerX, centerY, isOnLeft) -> {
                    int onLeftSign = isOnLeft ? -1 : 1;
                    int sideWidth = CURRENT_CATEGORY.getSideCategoryIconWidth();
                    int sideHeight = CURRENT_CATEGORY.getSideCategoryIconHeight();
                    blitWithCenteredCoords(
                            guiGraphics1,
                            getCategoryContainerIcon(),
                            centerX,
                            centerY,
                            onLeftSign * (-1) * sideWidth, onLeftSign * (-1) * sideHeight
                    );
                    blitWithCenteredCoords(
                            guiGraphics1,
                            category.getCategoryIcon(),
                            centerX,
                            centerY,
                            sideWidth, sideHeight
                    );
                    if (CURRENT_CATEGORY == category) {
                        blitWithCenteredCoords(
                                guiGraphics1,
                                getCategoryContainerChosenMaskIcon(),
                                centerX,
                                centerY,
                                onLeftSign * (-1) * sideWidth, onLeftSign * (-1) * sideHeight
                        );
                    }
                    return false;
                }
        );
    }
}
