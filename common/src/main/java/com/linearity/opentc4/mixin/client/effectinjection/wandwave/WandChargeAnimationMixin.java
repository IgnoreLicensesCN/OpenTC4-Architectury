package com.linearity.opentc4.mixin.client.effectinjection.wandwave;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.renderers.item.ItemRenderListener;
import thaumcraft.client.renderers.waveanimation.ChargingRenderableWandWaveAnimation;
import thaumcraft.common.items.wands.render.waveanimations.impl.WandChargeAnimation;

@Environment(EnvType.CLIENT)
@Mixin(WandChargeAnimation.class)
public class WandChargeAnimationMixin implements ChargingRenderableWandWaveAnimation {

}
