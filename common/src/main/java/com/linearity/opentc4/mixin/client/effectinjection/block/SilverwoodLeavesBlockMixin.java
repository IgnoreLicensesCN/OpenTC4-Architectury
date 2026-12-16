package com.linearity.opentc4.mixin.client.effectinjection.block;


import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.worldgenerated.SilverwoodLeavesBlock;

@Environment(EnvType.CLIENT)
@Mixin(SilverwoodLeavesBlock.class)
public abstract class SilverwoodLeavesBlockMixin extends LeavesBlock {
    public SilverwoodLeavesBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(500) == 0) {
            ClientFXUtils.sparkle(
                    pos.getX() + 0.5f + random.nextFloat() - random.nextFloat(),
                    pos.getY() + 0.5f + random.nextFloat() - random.nextFloat(),
                    pos.getZ() + 0.5f + random.nextFloat() - random.nextFloat(),
                    2.0F, 7, 0.0F
            );
        }
    }
}
