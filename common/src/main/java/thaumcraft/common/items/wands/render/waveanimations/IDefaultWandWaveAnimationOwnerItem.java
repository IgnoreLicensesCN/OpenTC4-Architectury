package thaumcraft.common.items.wands.render.waveanimations;

import net.minecraft.world.item.ItemStack;

public interface IDefaultWandWaveAnimationOwnerItem {
    default AbstractWandWaveAnimation getDefaultWandWaveAnimation(ItemStack stack){
        return ThaumcraftWandWaveAnimations.CHARGE;
    }
}
