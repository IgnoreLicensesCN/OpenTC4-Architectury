package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.jetbrains.annotations.Nullable;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;

public interface ISideBarCategory extends IFramedCategory, ICategoryIterable, ICategoryGeometryDataOwner, ICategoryResourcesOwner {


    @Override
    default boolean forEachCategoryWithCenterCoords(
            @Nullable("then your consumer will receive null") GuiGraphics guiGraphics,
            ForEachCategoryPositionAction action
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
        int sideWidth = sideCategoryIconWidth();
        int sideHeight = sideCategoryIconHeight();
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
                    (onLeft ? 0 : -1) + onLeftSign * (sideWidth + categoryFrameWidth()) / 2;
            int categoryAtY =
                    (remainingPixels * 2 + (sideHeight * heightIndex * 2) - categoryFrameHeight()) / 2;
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

    default void renderSideCategories(GuiGraphics guiGraphics, float partialTicks) {
        forEachCategoryWithCenterCoords(
                guiGraphics,
                (category, guiGraphics1, centerX, centerY, isOnLeft) -> {
                    int onLeftSign = isOnLeft ? -1 : 1;
                    int sideWidth = sideCategoryIconWidth();
                    int sideHeight = sideCategoryIconHeight();
                    blitWithCenteredCoords(
                            guiGraphics1,
                            categoryContainerIcon(),
                            centerX,
                            centerY,
                            onLeftSign * (-1) * sideWidth, onLeftSign * (-1) * sideHeight
                    );
                    category.renderCategoryIcon(guiGraphics1,centerX,centerY, Minecraft.getInstance().getFrameTime(), sideWidth,sideHeight);
                    if (CURRENT_CATEGORY == category) {
                        blitWithCenteredCoords(
                                guiGraphics1,
                                categoryContainerChosenMaskIcon(),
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
