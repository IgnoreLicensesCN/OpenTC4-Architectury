package com.linearity.opentc4.mixininjections.client.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.crafted.ArcaneLevitatorBlock;

@Environment(EnvType.CLIENT)
public class ArcaneLevitatorBlockInjection {
    public static void animateTick(ArcaneLevitatorBlock block, BlockState blockState, Level level, BlockPos blockPos, RandomSource r) {
//        super.animateTick(blockState, level, blockPos, r);
        if (block.getLevitatorUpliftRange(level, blockPos, blockState) > 0) {
            int i = blockPos.getX();
            int j = blockPos.getY();
            int k = blockPos.getZ();
            ClientFXUtils.sparkle(
                    (float) i + 0.2F + r.nextFloat() * 0.6F,
                    (float) (j + 1),
                    (float) k + 0.2F + r.nextFloat() * 0.6F,
                    1.0F,
                    3,
                    -0.3F
            );
        }
    }
}
