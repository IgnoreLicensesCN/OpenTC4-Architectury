package com.linearity.opentc4.mixin.client.effectinjection.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.ClientFXUtils;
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
        super.animateTick(blockState, level, blockPos, r);
        if (this.getLevitatorUpliftRange(level,blockPos,blockState) > 0){
            int i = blockPos.getX();
            int j = blockPos.getY();
            int k = blockPos.getZ();
            ClientFXUtils.sparkle(
                    (float)i + 0.2F + r.nextFloat() * 0.6F,
                    (float)(j + 1),
                    (float)k + 0.2F + r.nextFloat() * 0.6F,
                    1.0F,
                    3,
                    -0.3F
            );
        }
    }
}
