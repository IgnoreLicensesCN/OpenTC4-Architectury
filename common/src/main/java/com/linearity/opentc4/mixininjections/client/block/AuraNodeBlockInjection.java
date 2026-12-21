package com.linearity.opentc4.mixininjections.client.block;

import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import thaumcraft.common.blocks.worldgenerated.AuraNodeBlock;
import thaumcraft.common.tiles.node.NodeBlockEntity;

@Environment(EnvType.CLIENT)
public class AuraNodeBlockInjection {
    public static void animateTick(AuraNodeBlock block, BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        var bEntity = LevelBlockEntityAccessing.getExistingBlockEntity(level, blockPos);
        if (bEntity instanceof NodeBlockEntity node) {
            node.clientAnimateTickByBlockHandle();
        }
    }
}
