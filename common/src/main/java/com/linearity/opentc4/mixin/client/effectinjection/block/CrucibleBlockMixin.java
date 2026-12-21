package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.CrucibleBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.crafted.CrucibleBlock;


@Environment(EnvType.CLIENT)
@Mixin(CrucibleBlock.class)
public class CrucibleBlockMixin extends Block {
    public CrucibleBlockMixin(Properties properties) {
        super(properties);
    }


    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        CrucibleBlockInjection.animateTick((CrucibleBlock) (Object) this, blockState, level, blockPos, randomSource);
    }


    @Override
    public boolean triggerEvent(BlockState blockState, Level level, BlockPos blockPos, int i, int j) {
        CrucibleBlockInjection.triggerEvent((CrucibleBlock) (Object) this, level, blockPos, i, j);
        return super.triggerEvent(blockState, level, blockPos, i, j);
    }
}

