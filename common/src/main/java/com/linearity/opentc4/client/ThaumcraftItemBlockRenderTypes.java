package com.linearity.opentc4.client;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

import java.util.Map;

import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.*;

public class ThaumcraftItemBlockRenderTypes {
    public static void fillInBlocks(Map<Block, RenderType> byBlock) {
        byBlock.put(WARDED_GLASS(),RenderType.translucent());
        byBlock.put(GREATWOOD_SAPLING(),RenderType.cutout());
        byBlock.put(SILVERWOOD_SAPLING(),RenderType.cutout());
        byBlock.put(AIR_CRYSTAL(),RenderType.translucent());
        byBlock.put(EARTH_CRYSTAL(),RenderType.translucent());
        byBlock.put(FIRE_CRYSTAL(),RenderType.translucent());
        byBlock.put(WATER_CRYSTAL(),RenderType.translucent());
        byBlock.put(ORDER_CRYSTAL(),RenderType.translucent());
        byBlock.put(ENTROPY_CRYSTAL(),RenderType.translucent());
        byBlock.put(MIXED_CRYSTAL(),RenderType.translucent());
        byBlock.put(STRANGE_CRYSTALS(),RenderType.translucent());
    }
    public static void fillInFluids(Map<Fluid, RenderType> byFluid) {

    }
}
