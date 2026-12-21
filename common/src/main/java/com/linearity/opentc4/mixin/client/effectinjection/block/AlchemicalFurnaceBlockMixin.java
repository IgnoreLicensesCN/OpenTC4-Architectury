package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.AlchemicalFurnaceBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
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
        AlchemicalFurnaceBlockInjection.animateTick((AlchemicalFurnaceBlock) (Object) this, blockState, w, blockPos, r);
    }

}
