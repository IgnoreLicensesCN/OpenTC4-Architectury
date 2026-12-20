package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.client.IRenderTypeProvidedBlock;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.crafted.infusion.InfusionPillarBlock;

@Environment(EnvType.CLIENT)
@Mixin(InfusionPillarBlock.class)
public class InfusionPillarBlockMixin implements IRenderTypeProvidedBlock {
}
