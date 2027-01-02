package thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace;

import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.blocks.ThaumcraftBlocks;
import thaumcraft.common.tiles.ThaumcraftBlockEntities;
import thaumcraft.common.tiles.crafted.essentiabe.advancedalchemicalfurnace.AdvancedAlchemicalFurnaceBlockEntity;

public class AdvancedAlchemicalFurnaceBaseBlock extends AbstractAdvancedAlchemicalFurnaceComponent
        implements EntityBlock {
    private static final VoxelShape SHAPE_FULL =
            Shapes.block();

    private static final VoxelShape SHAPE_LOW =
            Block.box(0, 0, 0, 16, 11.2, 16); // 0.7 * 16 = 11.2

    @Override
    public @NotNull VoxelShape getShape(
            BlockState blockState,
            BlockGetter blockGetter,
            BlockPos blockPos,
            CollisionContext collisionContext
    ) {
        if (collisionContext instanceof EntityCollisionContext entityCollisionContext) {
            if (entityCollisionContext.getEntity() instanceof ItemEntity) {
                return SHAPE_LOW;
            }
        }
        return SHAPE_FULL;
    }

    @Override
    public @NotNull VoxelShape getCollisionShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        if (collisionContext instanceof EntityCollisionContext entityCollisionContext) {
            if (entityCollisionContext.getEntity() instanceof ItemEntity) {
                return SHAPE_LOW;
            }
        }
        return SHAPE_FULL;
    }

    @Override
    public void checkMultipart(Level level, BlockState selfState, BlockPos selfBlockPos) {
        for (var dir: Direction.Plane.HORIZONTAL) {
            if (!(level.getBlockState(selfBlockPos.relative(dir)).getBlock() instanceof AdvancedAlchemicalFurnaceNozzleBlock)){
                onMultipartDestroyed(level, selfState, selfBlockPos);
                return;
            }
        }
    }

    public void onMultipartDestroyed(Level level, BlockState state, BlockPos pos) {
        level.setBlock(pos, ThaumcraftBlocks.ThaumcraftBlockInstances.ALCHEMICAL_FURNACE().defaultBlockState(), 3);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        if (blockState.getBlock() == this) {
            return new AdvancedAlchemicalFurnaceBlockEntity(blockPos, blockState);
        }
        return null;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> blockEntityType) {
        if (blockEntityType == ThaumcraftBlockEntities.BlockEntityTypeInstances.ADVANCED_ALCHEMICAL_FURNACE() && blockState.getBlock() == this && !level.isClientSide()) {
            return ((level1, blockPos, blockState1, blockEntity) -> {
                if (blockEntity instanceof AdvancedAlchemicalFurnaceBlockEntity furnace) {
                    furnace.serverTick();
                }
            });
        }
        return null;
    }

    @Override
    public void entityInside(BlockState blockState, Level level, BlockPos blockPos, Entity entity) {
        super.entityInside(blockState, level, blockPos, entity);
        if (entity instanceof ItemEntity itemEntity && LevelBlockEntityAccessing.getExistingBlockEntity(level, blockPos) instanceof AdvancedAlchemicalFurnaceBlockEntity furnace) {
            furnace.handleItemEntity(itemEntity);
        }
    }

}
