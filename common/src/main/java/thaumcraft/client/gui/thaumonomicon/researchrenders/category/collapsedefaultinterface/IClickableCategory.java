package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;

public interface IClickableCategory extends ISwitchPageCategory {

    default boolean checkIfCategoryClicked(double mouseX, double mouseY, int button) {
        return forEachCategoryWithCenterCoords(
                null, (category, guiGraphics, centerX, centerY, isOnLeft) -> {
                    if (button == 0) {
                        if (inRangeByCenterAndOffset(
                                mouseX,
                                centerX,
                                sideCategoryIconWidth() / 2F
                        )) {
                            if (inRangeByCenterAndOffset(
                                    mouseY,
                                    centerY,
                                    sideCategoryIconHeight() / 2F
                            )) {
                                CURRENT_CATEGORY = category;
                                if (category instanceof ISideIconClickEventOwner eventOwner){
                                    eventOwner.onSideIconClicked();
                                }
                                return true;
                            }
                        }
                    }
                    return false;
                }
        );
    }

    default boolean checkIfSwitchPageClicked(double mouseX, double mouseY, int button) {
        float halfWidth = switchPageButtonWidth() / 2F;
        float halfHeight = switchPageButtonHeight() / 2F;
        if (button == 0) {
            boolean clicked = false;
            if (inRangeByCenterAndOffset(mouseX, getPrevPageXCoord(), halfWidth)) {
                if (inRangeByCenterAndOffset(mouseY, getPrevPageYCoord(), halfHeight)) {
                    CURRENT_CATEGORIES_ROLL_INDEX -= 1;
                    if (CURRENT_CATEGORY instanceof ISwitchPageClickEventOwner switchPageClickEventOwner) {
                        switchPageClickEventOwner.playSwitchPageClickedSound(true);
                    }
                    clicked = true;
                }
            }

            if (!clicked) {
                if (inRangeByCenterAndOffset(mouseX, getNextPageXCoord(), halfWidth)) {
                    if (inRangeByCenterAndOffset(mouseY, getNextPageYCoord(), halfHeight)) {
                        CURRENT_CATEGORIES_ROLL_INDEX += 1;
                        if (CURRENT_CATEGORY instanceof ISwitchPageClickEventOwner switchPageClickEventOwner) {
                            switchPageClickEventOwner.playSwitchPageClickedSound(false);
                        }
                        clicked = true;
                    }
                }
            }
            CURRENT_CATEGORIES_ROLL_INDEX = Math.clamp(
                    CURRENT_CATEGORIES_ROLL_INDEX,
                    0,
                    CATEGORIES_TO_DISPLAY.size() / (2 * getSideCanHoldCategories())
            );
            return clicked;
        }
        return false;
    }

    static boolean inRange(double value, double min, double max) {
        return value >= min && value <= max;
    }

    static boolean inRangeByCenterAndOffset(double value, double center, double offset) {
        return center - offset <= value && value <= center + offset;
    }
}
