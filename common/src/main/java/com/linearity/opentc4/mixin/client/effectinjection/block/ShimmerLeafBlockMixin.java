package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.ShimmerLeafBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.fx.migrated.particles.FXWisp;
import thaumcraft.common.blocks.worldgenerated.decorations.ShimmerLeafBlock;

@Environment(EnvType.CLIENT)
@Mixin(ShimmerLeafBlock.class)
public class ShimmerLeafBlockMixin extends Block {
    public ShimmerLeafBlockMixin(Properties properties) {
        super(properties);
    }


        @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        ShimmerLeafBlockInjection.animateTick((ShimmerLeafBlock) (Object) this, blockState, level, blockPos, randomSource);
    }

}

