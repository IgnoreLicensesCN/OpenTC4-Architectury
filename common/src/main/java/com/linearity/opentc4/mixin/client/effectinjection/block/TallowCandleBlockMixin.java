package com.linearity.opentc4.mixin.client.effectinjection.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.crafted.TallowCandleBlock;

@Environment(EnvType.CLIENT)
@Mixin(TallowCandleBlock.class)
public class TallowCandleBlockMixin extends Block {
    public TallowCandleBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState arg, Level arg2, BlockPos arg3, RandomSource arg4) {
        double d = arg3.getX() + 0.5;
        double e = arg3.getY() + 0.7;
        double f = arg3.getZ() + 0.5;
        arg2.addParticle(ParticleTypes.SMOKE, d, e, f, 0.0, 0.0, 0.0);
        arg2.addParticle(ParticleTypes.FLAME, d, e, f, 0.0, 0.0, 0.0);
    }//torch

}

