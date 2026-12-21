package com.linearity.opentc4.mixininjections.client.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.worldgenerated.eldritch.RunedStoneBlock;

@Environment(EnvType.CLIENT)
public class RunedStoneBlockInjection {
    public static void animateTick(RunedStoneBlock block, BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        if (!level.isClientSide) {
            return;
        }
        if (!(level instanceof ClientLevel clientLevel)) {
            return;
        }
        var randomOffsetPos = blockPos.offset(randomSource.nextInt(3) - 1, randomSource.nextInt(3) - 1, randomSource.nextInt(3) - 1);
        if (level.getBlockState(randomOffsetPos).isAir()) {
            ClientFXUtils.blockRunes(
                    clientLevel,
                    randomOffsetPos.getX() + randomSource.nextFloat(),
                    randomOffsetPos.getY() + randomSource.nextFloat(),
                    randomOffsetPos.getZ() + randomSource.nextFloat(),
                    0.5F + randomSource.nextFloat() * 0.5F, randomSource.nextFloat() * 0.3F, 0.9F + randomSource.nextFloat() * 0.1F, 16 + randomSource.nextInt(4), 0.0F
            );
        }
    }
}
