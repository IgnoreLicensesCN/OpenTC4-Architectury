package com.linearity.opentc4.mixininjections.client.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.technique.GlimmerOfLightBlock;

@Environment(EnvType.CLIENT)
public class GlimmerOfLightBlockInjection {
    public static void animateTick(GlimmerOfLightBlock block, BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        if (level instanceof ClientLevel clientLevel && randomSource.nextInt(500) == 0) {
            var fromPos = blockPos.offset(
                    randomSource.nextInt(5) - 2,
                    randomSource.nextInt(5) - 2,
                    randomSource.nextInt(5) - 2
            );
            var toPos = fromPos.offset(
                    randomSource.nextInt(5) - 2,
                    randomSource.nextInt(5) - 2,
                    randomSource.nextInt(5) - 2
            );
            ClientFXUtils.wispFX3(
                    clientLevel,
                    fromPos,
                    toPos,
                    0.1F + randomSource.nextFloat() * 0.1F,
                    7,
                    false,
                    randomSource.nextBoolean() ? -0.033F : 0.033F
            );
        }
    }
}
