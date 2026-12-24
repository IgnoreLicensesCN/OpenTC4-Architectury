package com.linearity.opentc4.client;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import thaumcraft.common.blocks.ThaumcraftBlocks;

import java.util.Map;

import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.*;

public class ThaumcraftItemBlockRenderTypes {


    public static void fillInBlocks(Map<Block, RenderType> byBlock) {
        byBlock.put(GREATWOOD_SAPLING(),RenderType.cutout());
        byBlock.put(SILVERWOOD_SAPLING(),RenderType.cutout());
        for (var b:ThaumcraftBlocks.Registry.BLOCKS){
            if (b.get() instanceof IRenderTypeProvidedBlock provided){
                byBlock.put(b.get(),provided.opentc4$getRenderTypeForRendering());
            }
        }

    }
    public static void fillInFluids(Map<Fluid, RenderType> byFluid) {

    }
}
