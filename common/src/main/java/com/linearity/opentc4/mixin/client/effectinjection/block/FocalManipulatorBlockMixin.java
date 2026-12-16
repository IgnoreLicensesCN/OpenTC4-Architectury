package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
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
import thaumcraft.common.blocks.crafted.visdevice.FocalManipulatorBlock;
import thaumcraft.common.tiles.crafted.vis.FocalManipulatorBlockEntity;

@Environment(EnvType.CLIENT)
@Mixin(FocalManipulatorBlock.class)
public class FocalManipulatorBlockMixin extends Block {

    public FocalManipulatorBlockMixin(Properties properties) {
        super(properties);
    }


    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        super.animateTick(blockState, level, blockPos, randomSource);
        if (!level.isClientSide){
            return;
        }
        if ((level instanceof ClientLevel clientLevel && LevelBlockEntityAccessing.getExistingBlockEntity(level, blockPos) instanceof FocalManipulatorBlockEntity be)) {
            if (!be.centiVisListView.isEmpty()) {
                var pos = be.getBlockPos().getCenter();
                ClientFXUtils.drawGenericParticles(
                        clientLevel,
                        pos.x + ((randomSource.nextFloat() - randomSource.nextFloat()) * 0.3F),
                        pos.y + 0.75 +  ((randomSource.nextFloat() - randomSource.nextFloat()) * 0.3F),
                        pos.z +  ((randomSource.nextFloat() - randomSource.nextFloat()) * 0.3F),
                        0.0F, 0.0F, 0.0F,
                        0.5F + randomSource.nextFloat() * 0.4F,
                        1.0F - randomSource.nextFloat() * 0.4F,
                        1.0F - randomSource.nextFloat() * 0.4F,
                        0.8F,
                        false,
                        112,
                        9,
                        1,
                        6 + randomSource.nextInt(5),
                        0,
                        0.7F + randomSource.nextFloat() * 0.4F
                );
            }
        }
    }
}
