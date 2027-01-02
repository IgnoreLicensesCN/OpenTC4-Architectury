package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.client.IRenderTypeProvidedBlock;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceBarBlock;

@Environment(EnvType.CLIENT)
@Mixin(InfernalFurnaceBarBlock.class)
public class InfernalFurnaceBarBlockMixin implements IRenderTypeProvidedBlock {
}
