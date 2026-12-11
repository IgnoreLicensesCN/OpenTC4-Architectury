package thaumcraft.common.blocks.worldgenerated.eldritch;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.blocks.ThaumcraftBlocks;
import thaumcraft.common.blocks.abstracts.SuppressedWarningBlock;

public class AncientLockEmptyBlock extends SuppressedWarningBlock {
    public static final DirectionProperty FACING = DirectionProperty.create("facing", Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST);
    public static final IntegerProperty BOSS_ROOM_INDEX = IntegerProperty.create("boss_room_index", 0, 3);
    //     0     1
    //   ----------
    // 7 |    |    | 2
    //   ----------
    // 6 |    |    | 3
    //   ----------
    //     5    4

    public AncientLockEmptyBlock(Properties properties) {
        super(properties);
    }

    public AncientLockEmptyBlock() {
        super(BlockBehaviour.Properties.of()
                .strength(-1, Float.MAX_VALUE)
                .sound(SoundType.STONE)
                .mapColor(MapColor.COLOR_BLACK)
                .lightLevel(s -> 5)
                .requiresCorrectToolForDrops());
        this.registerDefaultState(
                this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(BOSS_ROOM_INDEX, 0)
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING,BOSS_ROOM_INDEX);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
        return defaultBlockState().setValue(FACING, blockPlaceContext.getHorizontalDirection().getOpposite());
    }

    public void insertRunedTablet(Level level, BlockState state, BlockPos pos) {
        if (state.getBlock() != this) {
            return;
        }
        level.setBlock(
                pos,
                ThaumcraftBlocks.ThaumcraftBlockInstances.ANCIENT_LOCK_INSERTED()
                        .defaultBlockState()
                        .setValue(FACING, state.getValue(FACING))
                        .setValue(BOSS_ROOM_INDEX, state.getValue(BOSS_ROOM_INDEX))
                ,
                3
        );
    }
}
