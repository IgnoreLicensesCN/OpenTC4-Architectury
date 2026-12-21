package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.CrustedTaintBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.worldgenerated.taint.CrustedTaintBlock;

@Environment(EnvType.CLIENT)
@Mixin(CrustedTaintBlock.class)
public class CrustedTaintBlockMixin extends Block {
    public CrustedTaintBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level world, BlockPos blockPos, RandomSource random) {
        CrustedTaintBlockInjection.animateTick((CrustedTaintBlock) (Object) this, blockState, world, blockPos, random);
    }

}
