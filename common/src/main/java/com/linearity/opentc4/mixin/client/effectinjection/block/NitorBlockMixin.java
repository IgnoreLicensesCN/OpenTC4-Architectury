package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.NitorBlockInjection;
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
import thaumcraft.client.fx.migrated.particles.FXSparkle;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.crafted.NitorBlock;

@Environment(EnvType.CLIENT)
@Mixin(NitorBlock.class)
public class NitorBlockMixin extends Block {
    public NitorBlockMixin(Properties properties) {
        super(properties);
    }

        @Override
    public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource rand) {
        NitorBlockInjection.animateTick((NitorBlock) (Object) this, state, world, pos, rand);
    }

}

