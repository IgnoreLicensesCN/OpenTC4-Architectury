package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.FocalManipulatorBlockInjection;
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
        FocalManipulatorBlockInjection.animateTick((FocalManipulatorBlock) (Object) this, blockState, level, blockPos, randomSource);
    }

}
