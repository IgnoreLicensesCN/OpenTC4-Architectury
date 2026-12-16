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
import thaumcraft.common.blocks.worldgenerated.decorations.ShimmerLeafBlock;

@Environment(EnvType.CLIENT)
@Mixin(ShimmerLeafBlock.class)
public class ShimmerLeafBlockMixin extends Block {
    public ShimmerLeafBlockMixin(Properties properties) {
        super(properties);
    }


    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        if (!(level instanceof ClientLevel clientLevel)) {return;}
        if (randomSource.nextInt(3) == 0) {
            float i = blockPos.getX();
            float j = blockPos.getY();
            float k = blockPos.getZ();
            float cr = 0.3F + randomSource.nextFloat() * 0.3F;
            float cg = 0.7F + randomSource.nextFloat() * 0.3F;
            float cb = 0.7F + randomSource.nextFloat() * 0.3F;
            float xr = i + 0.5F + (randomSource.nextFloat() - randomSource.nextFloat()) * 0.1F;
            float yr = j + 0.5F + (randomSource.nextFloat() - randomSource.nextFloat()) * 0.15F;
            float zr = k + 0.5F + (randomSource.nextFloat() - randomSource.nextFloat()) * 0.1F;
            FXWisp ef = new FXWisp(clientLevel, xr, yr, zr, 0.2F, cr, cg, cb);
            ef.tinkle = false;
            Minecraft.getInstance().particleEngine.add(ef);
        }
    }
}

