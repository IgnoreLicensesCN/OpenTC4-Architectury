package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.ArcaneLevitatorBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.abstracts.ILevitatorBlock;
import thaumcraft.common.blocks.abstracts.SuppressedWarningBlock;
import thaumcraft.common.blocks.crafted.ArcaneLevitatorBlock;

@Environment(EnvType.CLIENT)
@Mixin(ArcaneLevitatorBlock.class)
public abstract class ArcaneLevitatorBlockMixin extends SuppressedWarningBlock implements ILevitatorBlock {

    public ArcaneLevitatorBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource r) {
        ArcaneLevitatorBlockInjection.animateTick((ArcaneLevitatorBlock) (Object) this, blockState, level, blockPos, r);
    }

}
