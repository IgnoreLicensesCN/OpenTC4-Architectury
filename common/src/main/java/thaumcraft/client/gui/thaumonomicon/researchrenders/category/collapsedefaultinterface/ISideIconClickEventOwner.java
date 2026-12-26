package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.ISwitchPageClickEventOwner.playClickedSound;

public interface ISideIconClickEventOwner {
    default void onSideIconClicked(){
        playClickedSound();
    }
}
