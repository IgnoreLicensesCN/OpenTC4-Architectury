package com.linearity.opentc4.client;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;

@Environment(EnvType.CLIENT)
@InterfaceShouldAttachTo(Block.class)
public interface IRenderTypeProvidedBlock {
    default RenderType opentc4$getRenderTypeForRendering(){
        return RenderType.translucent();
    }
}
