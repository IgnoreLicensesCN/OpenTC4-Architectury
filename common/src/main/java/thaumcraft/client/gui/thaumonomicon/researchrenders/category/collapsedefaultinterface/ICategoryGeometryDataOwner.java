package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

public interface ICategoryGeometryDataOwner {
    default int categoryFrameWidth() {
        return 256;
    }
    default int categoryFrameHeight() {
        return 230;
    }
    default int categoryFrameInnerWidth() {
        return 224;
    }
    default int categoryFrameInnerHeight() {
        return 196;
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

    default int switchPageKeepDistanceSpace(){
        return 8;
    }

    default int/*average center of two buttons*/ switchPageButtonCenterX(){
        return switchPageButtonYSpace() == 0 ? 0 : (categoryFrameWidth()/2) + switchPageKeepDistanceSpace();
    }
    default int/*average center of two buttons*/ switchPageButtonCenterY(){
        return switchPageButtonXSpace() == 0 ? 0 : (categoryFrameHeight()/2) + switchPageKeepDistanceSpace();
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

    default int sideCategoryIconWidth() {
        return 24;
    }

    default int sideCategoryIconHeight() {
        return 24;
    }

    default int getSideCanHoldCategories() {
        return categoryFrameHeight() / sideCategoryIconHeight();
    }

    default int getSideHoldCategoriesRemainingPixels() {
        return categoryFrameHeight() % sideCategoryIconHeight();
    }
}
