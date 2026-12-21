package com.linearity.opentc4.mixininjections.client.block;

import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.crafted.CrucibleBlock;
import thaumcraft.common.tiles.crafted.CrucibleBlockEntity;

@Environment(EnvType.CLIENT)
public class CrucibleBlockInjection {
    public static void animateTick(CrucibleBlock block, BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        if (randomSource.nextInt(10) == 0) {
            if (LevelBlockEntityAccessing.getExistingBlockEntity(level, blockPos) instanceof CrucibleBlockEntity crucible
                    && crucible.getFluidAmount() > 0
                    && crucible.boiled()) {
                level.playSound(
                        null,
                        blockPos,
                        SoundEvents.LAVA_POP,
                        SoundSource.BLOCKS,
                        0.1F + randomSource.nextFloat() * 0.1F,
                        1.2F + randomSource.nextFloat() * 0.2F
                );
            }
        }
    }

    public static boolean triggerEvent(CrucibleBlock crucibleBlock, Level level, BlockPos blockPos, int i, int j) {
        if (level.isClientSide) {
            if (level instanceof ClientLevel clientLevel) {
                if (i == 1) {
                    ClientFXUtils.blockSparkle(
                            clientLevel,
                            blockPos.getX(),
                            blockPos.getY(),
                            blockPos.getZ(),
                            -9999,
                            5
                    );
                    return true;
                } else if (i == 2) {
                    ClientFXUtils.crucibleBoilSound(
                            clientLevel,
                            blockPos.getX(),
                            blockPos.getY(),
                            blockPos.getZ()
                    );

                    if (LevelBlockEntityAccessing.getExistingBlockEntity(level, blockPos) instanceof CrucibleBlockEntity crucible) {
                        for (int q = 0; q < 10; ++q) {
                            ClientFXUtils.crucibleBoil(
                                    clientLevel,
                                    blockPos.getX(),
                                    blockPos.getY(),
                                    blockPos.getZ(),
                                    crucible,
                                    j
                            );
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
