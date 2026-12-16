package com.linearity.opentc4.mixin.client.effectinjection.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceLavaBlock;

@Environment(EnvType.CLIENT)
@Mixin(InfernalFurnaceLavaBlock.class)
public class InfernalFurnaceLavaBlockMixin extends Block {
    public InfernalFurnaceLavaBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        BlockPos blockpos = blockPos.above();
        if (level.getBlockState(blockpos).isAir()) {
            if (randomSource.nextInt(100) == 0) {
                double d0 = blockPos.getX() + randomSource.nextDouble();
                double d1 = blockPos.getY() + 1.0;
                double d2 = blockPos.getZ() + randomSource.nextDouble();
                level.addParticle(ParticleTypes.LAVA, d0, d1, d2, 0.0, 0.0, 0.0);
                level.playLocalSound(d0, d1, d2, SoundEvents.LAVA_POP, SoundSource.BLOCKS, 0.2F + randomSource.nextFloat() * 0.2F, 0.9F + randomSource.nextFloat() * 0.15F, false);
            }

            if (randomSource.nextInt(200) == 0) {
                level.playLocalSound(
                        blockPos.getX(),
                        blockPos.getY(),
                        blockPos.getZ(),
                        SoundEvents.LAVA_AMBIENT,
                        SoundSource.BLOCKS,
                        0.2F + randomSource.nextFloat() * 0.2F,
                        0.9F + randomSource.nextFloat() * 0.15F,
                        false
                );
            }
            for (int i = 0; i < 3; i++) {
                double d0 = blockPos.getX() + randomSource.nextDouble();
                double d1 = blockPos.getY() + 1.0 + randomSource.nextDouble() * 0.5;
                double d2 = blockPos.getZ() + randomSource.nextDouble();
                level.addParticle(ParticleTypes.LARGE_SMOKE, d0, d1, d2, 0.0, 0.0, 0.0);
            }
        }
    }
}

