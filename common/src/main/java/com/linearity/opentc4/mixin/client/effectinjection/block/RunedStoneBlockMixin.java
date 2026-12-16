package com.linearity.opentc4.mixin.client.effectinjection.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.worldgenerated.eldritch.RunedStoneBlock;

@Environment(EnvType.CLIENT)
@Mixin(RunedStoneBlock.class)
public class RunedStoneBlockMixin extends Block {
    public RunedStoneBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        if (!level.isClientSide) {return;}
        if (!(level instanceof ClientLevel clientLevel)) {
            return;
        }
        var randomOffsetPos = blockPos.offset(randomSource.nextInt(3)-1, randomSource.nextInt(3)-1, randomSource.nextInt(3)-1);
        if (level.getBlockState(randomOffsetPos).isAir()) {
            ClientFXUtils.blockRunes(clientLevel,
                    randomOffsetPos.getX() + randomSource.nextFloat(),
                    randomOffsetPos.getY() + randomSource.nextFloat(),
                    randomOffsetPos.getZ() + randomSource.nextFloat(),
                    0.5F + randomSource.nextFloat() * 0.5F, randomSource.nextFloat() * 0.3F, 0.9F + randomSource.nextFloat() * 0.1F, 16 + randomSource.nextInt(4), 0.0F);
        }
    }
}

