package thaumcraft.common.blocks.crafted.mirror;

import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.tiles.crafted.mirror.MirrorBlockEntity;

public class MirrorBlock extends AbstractMirrorBlock implements EntityBlock {
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new MirrorBlockEntity(blockPos, blockState);
    }

    @Override
    public boolean triggerEvent(BlockState blockState, Level level, BlockPos blockPos, int i, int j) {
        if (i != 1) {
            return super.triggerEvent(blockState, level, blockPos, i, j);
        }

        if (level.isClientSide()) {
            triggerEventClientSide(blockState, level, blockPos);
        }
        return true;

    }

    private static void triggerEventClientSide(BlockState blockState, Level level, BlockPos blockPos) {
        Direction facing = blockState.getValue(FACING);
        var x = blockPos.getX();
        var y = blockPos.getY();
        var z = blockPos.getZ();
        for (int q = 0; q < ClientFXUtils.particleCount(1); ++q) {
            double xx = x + 0.33 + (double) (level.random.nextFloat() * 0.33F) - (double) facing.getStepX() / (double) 2.0F;
            double yy = y + 0.33 + (double) (level.random.nextFloat() * 0.33F) - (double) facing.getStepY() / (double) 2.0F;
            double zz = z + 0.33 + (double) (level.random.nextFloat() * 0.33F) - (double) facing.getStepZ() / (double) 2.0F;
            var particleEngine = Minecraft.getInstance().particleEngine;
            var particle = particleEngine.createParticle(
                    ParticleTypes.WITCH,
                    xx, yy, zz,
                    facing.getStepX() * 0.05, facing.getStepY() * 0.05, facing.getStepZ() * 0.05
            );
            if (particle != null) {
                particle.setColor(0, 0, 0);
                particleEngine.add(particle);
            }
        }
    }

    @Override
    public void entityInside(BlockState blockState, Level level, BlockPos blockPos, Entity entity) {
        super.entityInside(blockState, level, blockPos, entity);
        if (!level.isClientSide && entity instanceof ItemEntity itemEntity
                && LevelBlockEntityAccessing.getExistingBlockEntity(level, blockPos) instanceof MirrorBlockEntity mirror) {
            mirror.transportItemEntity(itemEntity);
        }
    }

    @Override
    public @NotNull VoxelShape getCollisionShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        if (collisionContext instanceof EntityCollisionContext entityCollisionContext){
            if (entityCollisionContext.getEntity() instanceof ItemEntity itemEntity) {
                return Shapes.empty();
            }
        }
        return super.getCollisionShape(blockState, blockGetter, blockPos, collisionContext);
    }
}
