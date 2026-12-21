package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.ManaShroomBlockInjection;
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
import thaumcraft.common.blocks.worldgenerated.decorations.ManaShroomBlock;

@Environment(EnvType.CLIENT)
@Mixin(ManaShroomBlock.class)
public class ManaShroomBlockMixin extends Block {
    public ManaShroomBlockMixin(Properties properties) {
        super(properties);
    }

        @Override
    public void animateTick(BlockState blockState, Level world, BlockPos blockPos, RandomSource random) {
        ManaShroomBlockInjection.animateTick((ManaShroomBlock) (Object) this, blockState, world, blockPos, random);
    }

}

