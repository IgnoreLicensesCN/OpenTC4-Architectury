package com.linearity.opentc4.mixin.client.effectinjection.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.abstracts.SuppressedWarningBlock;
import thaumcraft.common.blocks.crafted.essentia.AlchemicalFurnaceBlock;

@Environment(EnvType.CLIENT)
@Mixin(AlchemicalFurnaceBlock.class)
public class AlchemicalFurnaceBlockMixin extends SuppressedWarningBlock {
    public AlchemicalFurnaceBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level w, BlockPos blockPos, RandomSource r) {
        var i = blockPos.getX();
        int j = blockPos.getY();
        int k = blockPos.getZ();
        float f = (float)i + 0.5F;
        float f1 = (float)j + 0.2F + r.nextFloat() * 5.0F / 16.0F;
        float f2 = (float)k + 0.5F;
        float f3 = 0.52F;
        float f4 = r.nextFloat() * 0.5F - 0.25F;
        w.addParticle(ParticleTypes.SMOKE, f - f3, f1, f2 + f4, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.FLAME, f - f3, f1, f2 + f4, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.SMOKE, f + f3, f1, f2 + f4, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.FLAME, f + f3, f1, f2 + f4, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.SMOKE, f + f4, f1, f2 - f3, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.FLAME, f + f4, f1, f2 - f3, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.SMOKE, f + f4, f1, f2 + f3, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.FLAME, f + f4, f1, f2 + f3, 0.0F, 0.0F, 0.0F);
    }
}
