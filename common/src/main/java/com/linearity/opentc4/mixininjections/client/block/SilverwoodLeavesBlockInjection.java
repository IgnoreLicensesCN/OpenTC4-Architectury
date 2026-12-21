package com.linearity.opentc4.mixininjections.client.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.worldgenerated.SilverwoodLeavesBlock;

@Environment(EnvType.CLIENT)
public class SilverwoodLeavesBlockInjection {
    public static void animateTick(SilverwoodLeavesBlock block, BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(500) == 0) {
            ClientFXUtils.sparkle(
                    pos.getX() + 0.5f + random.nextFloat() - random.nextFloat(),
                    pos.getY() + 0.5f + random.nextFloat() - random.nextFloat(),
                    pos.getZ() + 0.5f + random.nextFloat() - random.nextFloat(),
                    2.0F, 7, 0.0F
            );
        }
    }
}
