package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.client.IRenderTypeProvidedBlock;
import com.linearity.opentc4.mixininjections.client.block.AbstractCrystalBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.common.blocks.abstracts.AbstractCrystalBlock;
import thaumcraft.common.blocks.abstracts.SuppressedWarningBlock;

@Environment(EnvType.CLIENT)
@Mixin(AbstractCrystalBlock.class)
public abstract class AbstractCrystalBlockMixin extends SuppressedWarningBlock implements IRenderTypeProvidedBlock {

    @Final
    @Shadow(remap = false)
    public int[] particleColors;

    public AbstractCrystalBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource random) {
        AbstractCrystalBlockInjection.animateTick((AbstractCrystalBlock) (Object) this, particleColors, blockState, level, blockPos, random);
    }

}
