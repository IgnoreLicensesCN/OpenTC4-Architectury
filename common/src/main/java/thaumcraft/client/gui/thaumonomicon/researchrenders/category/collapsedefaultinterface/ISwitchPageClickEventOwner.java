package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

import net.minecraft.client.Minecraft;
import thaumcraft.common.ThaumcraftSounds;

public interface ISwitchPageClickEventOwner {

    default void playSwitchPageClickedSound(boolean isPrevPage/*or else->next page*/) {
        playClickedSound();
    }

    static void playClickedSound() {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        player.level().playLocalSound(
                player.blockPosition(),
                ThaumcraftSounds.CAMERA_CLACK,
                player.getSoundSource(),
                0.4F,
                1.0F,
                false
        );
    }
}
