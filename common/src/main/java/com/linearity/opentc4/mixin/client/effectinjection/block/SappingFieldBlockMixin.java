package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.SappingFieldBlockInjection;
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
import thaumcraft.common.blocks.technique.SappingFieldBlock;

@Environment(EnvType.CLIENT)
@Mixin(SappingFieldBlock.class)
public class SappingFieldBlockMixin extends Block {
    public SappingFieldBlockMixin(Properties properties) {
        super(properties);
    }

        @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource random) {
        SappingFieldBlockInjection.animateTick((SappingFieldBlock) (Object) this, blockState, level, blockPos, random);
    }


}

