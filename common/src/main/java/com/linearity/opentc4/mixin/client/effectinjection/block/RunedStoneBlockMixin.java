package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.RunedStoneBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.worldgenerated.eldritch.RunedStoneBlock;

@Environment(EnvType.CLIENT)
@Mixin(RunedStoneBlock.class)
public class RunedStoneBlockMixin extends Block {
    public RunedStoneBlockMixin(Properties properties) {
        super(properties);
    }

        @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        RunedStoneBlockInjection.animateTick((RunedStoneBlock) (Object) this, blockState, level, blockPos, randomSource);
    }

}

