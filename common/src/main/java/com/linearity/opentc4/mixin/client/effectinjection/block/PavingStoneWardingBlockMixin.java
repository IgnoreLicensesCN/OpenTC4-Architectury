package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.mixininjections.client.block.PavingStoneWardingBlockInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.abstracts.SuppressedWarningBlock;
import thaumcraft.common.blocks.crafted.pavingstone.PavingStoneWardingBlock;

@Environment(EnvType.CLIENT)
@Mixin(PavingStoneWardingBlock.class)
public class PavingStoneWardingBlockMixin extends SuppressedWarningBlock {
    public PavingStoneWardingBlockMixin(Properties properties) {
        super(properties);
    }


        @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource random) {
        PavingStoneWardingBlockInjection.animateTick((PavingStoneWardingBlock) (Object) this, blockState, level, blockPos, random);
    }


}
