package com.linearity.opentc4.mixin.client.effectinjection.block;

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
        if (random.nextInt(3) == 0 && world instanceof ClientLevel clientLevel) {
            float i = blockPos.getX();
            float j = blockPos.getY();
            float k = blockPos.getZ();
            float xr = i + 0.5F + (world.getRandom().nextFloat() - world.getRandom().nextFloat()) * 0.4F;
            float yr = j + 0.3F;
            float zr = k + 0.5F + (world.getRandom().nextFloat() - world.getRandom().nextFloat()) * 0.4F;
            FXWisp ef = new FXWisp(clientLevel, xr, yr, zr, 0.1F, 0.5F, 0.3F, 0.8F);
            ef.tinkle = false;
            ef.shrink = true;
            ef.setGravity(0.015F);
            Minecraft.getInstance().particleEngine.add(ef);

        }
    }
}

