package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.BrainJarBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.crafted.jars.BrainJarBlock;

@Environment(EnvType.CLIENT)
@Mixin(BrainJarBlock.class)
public class BrainJarBlockMixin extends Block {
    public BrainJarBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        BrainJarBlockInjection.animateTick((BrainJarBlock) (Object) this, blockState, level, blockPos, randomSource);
    }

}
