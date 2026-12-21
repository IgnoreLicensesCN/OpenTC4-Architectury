package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.AdvancedAlchemicalFurnaceBaseBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace.AdvancedAlchemicalFurnaceBaseBlock;

@Environment(EnvType.CLIENT)
@Mixin(AdvancedAlchemicalFurnaceBaseBlock.class)
public class AdvancedAlchemicalFurnaceBaseBlockMixin extends Block {
    public AdvancedAlchemicalFurnaceBaseBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource rand) {
        AdvancedAlchemicalFurnaceBaseBlockInjection.animateTick((AdvancedAlchemicalFurnaceBaseBlock) (Object) this, blockState, level, blockPos, rand);
    }

}

