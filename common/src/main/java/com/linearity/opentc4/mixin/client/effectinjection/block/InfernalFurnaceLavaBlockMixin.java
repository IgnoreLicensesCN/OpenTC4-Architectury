package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.InfernalFurnaceLavaBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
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
        InfernalFurnaceLavaBlockInjection.animateTick((InfernalFurnaceLavaBlock) (Object) this, blockState, level, blockPos, randomSource);
    }

}

