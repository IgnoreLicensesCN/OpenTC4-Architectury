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
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.worldgenerated.taint.CrustedTaintBlock;

@Environment(EnvType.CLIENT)
@Mixin(CrustedTaintBlock.class)
public class CrustedTaintBlockMixin extends Block {
    public CrustedTaintBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level world, BlockPos blockPos, RandomSource random) {
        if (world instanceof ClientLevel clientLevel && world.getBlockState(blockPos.below()).isAir()) {
            if (random.nextInt(10) == 0) {
                int i = blockPos.getX();
                int j = blockPos.getY();
                int k = blockPos.getZ();
                ClientFXUtils.dropletFX(clientLevel, (float)i + 0.1F + world.getRandom().nextFloat() * 0.8F, (float)j, (float)k + 0.1F + world.getRandom().nextFloat() * 0.8F, 0.3F, 0.1F, 0.8F);
            }
        }
    }
}
