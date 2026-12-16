package com.linearity.opentc4.mixin.client.effectinjection.block;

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
        if (!level.isClientSide()) {
            return;
        }
        if (!(level instanceof ClientLevel clientLevel)){return;}

        var x = blockPos.getX();
        var y = blockPos.getY();
        var z = blockPos.getZ();
        var posAbove = blockPos.above();
        var posAboveAbove = posAbove.above();
        var blockStateAbove = clientLevel.getBlockState(posAbove);
        var blockStateAboveAbove = clientLevel.getBlockState(posAboveAbove);

        if (clientLevel.hasNeighborSignal(blockPos)) {
            for (int a = 0; a < ClientFXUtils.particleCount(2); ++a) {
                ClientFXUtils.blockRunes(
                        clientLevel,
                        x,
                        (float) y + 0.7F,
                        z,
                        0.2F + random.nextFloat() * 0.4F,
                        random.nextFloat() * 0.3F,
                        0.8F + random.nextFloat() * 0.2F,
                        20,
                        -0.02F
                );
            }
        } else if (
//                    (clientLevel.getBlock(x, y + 1, z) != ConfigBlocks.blockAiry
//                    && clientLevel.getBlock(x, y + 1, z).getBlocksMovement(clientLevel, x, y + 1, z) )
//                    || (clientLevel.getBlock(x, y + 2, z) != ConfigBlocks.blockAiry
//                    && clientLevel.getBlock(x, y + 1, z).getBlocksMovement(clientLevel, x, y + 1, z))
            //yeah render rule changed,
            // but i dont want to make a set called blockAirySet
            // and set some blocks seems no relations into it.
            // that SHOULD be called GARBAGE.
                blockStateAbove.getCollisionShape(clientLevel, posAboveAbove)
                        .isEmpty()
                        || blockStateAboveAbove.getCollisionShape(clientLevel, posAboveAbove)
                        .isEmpty()
        ) {
            for (int a = 0; a < ClientFXUtils.particleCount(3); ++a) {
                ClientFXUtils.blockRunes(
                        clientLevel,
                        x,
                        (float) y + 0.7F,
                        z,
                        0.9F + random.nextFloat() * 0.1F,
                        random.nextFloat() * 0.3F,
                        random.nextFloat() * 0.3F,
                        24,
                        -0.02F
                );
            }
        } else {
            AABB box = new AABB(
                    x, y, z,
                    x + 1, y + 1, z + 1
            ).inflate(1.0D);
            clientLevel.getEntitiesOfClass(
                            LivingEntity.class,
                            box,
                            e -> !(e instanceof Player)
                    )
                    .stream()
                    .findFirst()
                    .ifPresent(entity -> {
                        ClientFXUtils.blockRunes(
                                clientLevel, x,
                                (float) y + 0.6F + random.nextFloat() * Math.max(0.8F, entity.getEyeHeight()), z,
                                0.6F + random.nextFloat() * 0.4F, 0.0F, 0.3F + random.nextFloat() * 0.7F, 20, 0.0F
                        );
                    });
        }
    }

}
