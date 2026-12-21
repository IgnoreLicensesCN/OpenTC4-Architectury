package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.GlimmerOfLightBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.technique.GlimmerOfLightBlock;

@Environment(EnvType.CLIENT)
@Mixin(GlimmerOfLightBlock.class)
public class GlimmerOfLightBlockMixin extends Block {
    public GlimmerOfLightBlockMixin(Properties properties) {
        super(properties);
    }

        @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        GlimmerOfLightBlockInjection.animateTick((GlimmerOfLightBlock) (Object) this, blockState, level, blockPos, randomSource);
    }

}
