package thaumcraft.common.items.wands.render.waveanimations.impl;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.common.items.wands.render.waveanimations.AbstractWandWaveAnimation;
import thaumcraft.common.lib.resourcelocations.WandWaveAnimationResourceLocation;

public class WandWaveAnimation extends AbstractWandWaveAnimation {
    public static final WandWaveAnimation INSTANCE = new WandWaveAnimation(WandWaveAnimationResourceLocation.of(OpenTC4.MOD_ID,"wave"));
    protected WandWaveAnimation(WandWaveAnimationResourceLocation id) {
        super(id);
    }
}
