package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.AncientLockInsertedBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.worldgenerated.eldritch.AncientLockInsertedBlock;

@Environment(EnvType.CLIENT)
@Mixin(AncientLockInsertedBlock.class)
public abstract class AncientLockInsertedBlockMixin extends Block {

    public AncientLockInsertedBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        AncientLockInsertedBlockInjection.animateTick((AncientLockInsertedBlock) (Object) this, blockState, level, blockPos, randomSource);
    }

}
