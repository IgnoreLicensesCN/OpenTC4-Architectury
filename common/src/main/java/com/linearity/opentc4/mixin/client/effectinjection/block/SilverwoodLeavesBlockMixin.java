package com.linearity.opentc4.mixin.client.effectinjection.block;


import com.linearity.opentc4.mixininjections.client.block.SilverwoodLeavesBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.worldgenerated.SilverwoodLeavesBlock;

@Environment(EnvType.CLIENT)
@Mixin(SilverwoodLeavesBlock.class)
public abstract class SilverwoodLeavesBlockMixin extends LeavesBlock {
    public SilverwoodLeavesBlockMixin(Properties properties) {
        super(properties);
    }

        @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        SilverwoodLeavesBlockInjection.animateTick((SilverwoodLeavesBlock) (Object) this, state, level, pos, random);
    }

}
