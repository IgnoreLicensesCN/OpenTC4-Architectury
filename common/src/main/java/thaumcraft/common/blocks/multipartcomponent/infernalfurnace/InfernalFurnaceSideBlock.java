package thaumcraft.common.blocks.multipartcomponent.infernalfurnace;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.tiles.crafted.infernalfurnace.InfernalFurnaceNozzleBlockEntity;

import static thaumcraft.common.tiles.ThaumcraftBlockEntities.BlockEntityTypeInstances.INFERNAL_FURNACE_NOZZLE;

public class InfernalFurnaceSideBlock extends AbstractInfernalFurnaceComponent implements EntityBlock {

    public static final DirectionProperty FACING = DirectionProperty.create(
            "facing",
            Direction.NORTH,
            Direction.SOUTH,
            Direction.EAST,
            Direction.WEST,
            Direction.DOWN
    );

    public InfernalFurnaceSideBlock(Properties properties) {
        super(properties);
    }

    public InfernalFurnaceSideBlock() {
        this(Properties
                .copy(Blocks.STONE)
                .strength(10.0f, 500.f)
                .lightLevel(s -> 1)
                .requiresCorrectToolForDrops()
        );
    }


    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new InfernalFurnaceNozzleBlockEntity(blockPos, blockState);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level,
            BlockState blockState,
            BlockEntityType<T> blockEntityType
    ) {
        if (level.isClientSide() || blockEntityType != INFERNAL_FURNACE_NOZZLE()) {
            return null;
        }
        return (level1, blockPos, blockState1, blockEntity) -> {
            if (blockEntity instanceof InfernalFurnaceNozzleBlockEntity nozzleBlockEntity) {
                nozzleBlockEntity.serverTick();
            }
        };
    }


    protected void onMultipartDestroyed(Level level, BlockState selfState, BlockPos selfBlockPos) {
        level.setBlockAndUpdate(selfBlockPos, Blocks.OBSIDIAN.defaultBlockState());
    }

    @Override
    public void checkMultipart(Level level, BlockState selfState, BlockPos selfBlockPos) {
        Direction faceToLava = null;
        int edgeCount = 0;
        for (var dir : Direction.values()) {
            var state = level.getBlockState(selfBlockPos.relative(dir));
            if (state.getBlock() instanceof InfernalFurnaceLavaBlock) {
                if (faceToLava != null) {
                    onMultipartDestroyed(level, selfState, selfBlockPos);
                    return;
                } else {
                    faceToLava = dir;
                }
            } else if (state.getBlock() instanceof InfernalFurnaceEdgeBlock) {
                edgeCount++;
            }
        }
        if (edgeCount != 4) {
            onMultipartDestroyed(level, selfState, selfBlockPos);
            return;
        }
        if (faceToLava == null) {
            onMultipartDestroyed(level, selfState, selfBlockPos);
            return;
        }
        var newState = selfState.setValue(FACING, faceToLava.getOpposite());
        if (selfState != newState) {
            level.setBlockAndUpdate(selfBlockPos, newState);
        }
    }
}
