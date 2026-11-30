package thaumcraft.common.items.wands.render.waveanimations.impl;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.common.items.wands.render.waveanimations.AbstractWandWaveAnimation;
import thaumcraft.common.lib.resourcelocations.WandWaveAnimationResourceLocation;

public class WandChargeAnimation extends AbstractWandWaveAnimation {
    public static final WandChargeAnimation INSTANCE = new WandChargeAnimation(WandWaveAnimationResourceLocation.of(OpenTC4.MOD_ID,"charge"));
    protected WandChargeAnimation(WandWaveAnimationResourceLocation id) {
        super(id);
    }
}
