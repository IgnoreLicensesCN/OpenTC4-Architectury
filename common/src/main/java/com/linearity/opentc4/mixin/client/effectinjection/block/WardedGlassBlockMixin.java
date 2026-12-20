package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.client.IRenderTypeProvidedBlock;
import com.linearity.opentc4.client.IWardedBlockParticle;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.crafted.ownedblock.WardedGlassBlock;

@Environment(EnvType.CLIENT)
@Mixin(WardedGlassBlock.class)
public class WardedGlassBlockMixin extends Block implements IWardedBlockParticle, IRenderTypeProvidedBlock {

    public WardedGlassBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    protected void spawnDestroyParticles(Level level, Player player, BlockPos blockPos, BlockState blockState) {
        IWardedBlockParticle.super.opentc4$wardedBlockSpawnDestroyParticles(level, player, blockPos);
    }
}