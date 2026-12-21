package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.StaticFieldBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.fx.migrated.particles.FXSpark;
import thaumcraft.common.ThaumcraftSounds;
import thaumcraft.common.blocks.technique.StaticFieldBlock;

@Environment(EnvType.CLIENT)
@Mixin(StaticFieldBlock.class)
public class StaticFieldBlockMixin extends Block {
    public StaticFieldBlockMixin(Properties properties) {
        super(properties);
    }

        @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource random) {
        StaticFieldBlockInjection.animateTick((StaticFieldBlock) (Object) this, blockState, level, blockPos, random);
    }

}

