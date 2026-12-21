package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.TallowCandleBlockInjection;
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
        TallowCandleBlockInjection.animateTick((TallowCandleBlock) (Object) this, arg, arg2, arg3, arg4);
    }
//torch

}

