package thaumcraft.common.blocks.multipartcomponent.infernalfurnace;

import com.linearity.opentc4.VecTransformations;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import org.jetbrains.annotations.NotNull;

public class InfernalFurnaceCornerBlock extends AbstractInfernalFurnaceComponent {
    public static final int CORNER_0_0_0 = 0;
    public static final int CORNER_0_0_2 = 1;
    public static final int CORNER_0_2_0 = 2;
    public static final int CORNER_0_2_2 = 3;
    public static final int CORNER_2_0_0 = 4;
    public static final int CORNER_2_0_2 = 5;
    public static final int CORNER_2_2_0 = 6;
    public static final int CORNER_2_2_2 = 7;
    public static final BlockPos SELF_POS_0_0_0 = new BlockPos(0, 0, 0);
    public static final BlockPos SELF_POS_0_0_2 = new BlockPos(0, 0, 2);
    public static final BlockPos SELF_POS_0_2_0 = new BlockPos(0, 2, 0);
    public static final BlockPos SELF_POS_0_2_2 = new BlockPos(0, 2, 2);
    public static final BlockPos SELF_POS_2_0_0 = new BlockPos(2, 0, 0);
    public static final BlockPos SELF_POS_2_0_2 = new BlockPos(2, 0, 2);
    public static final BlockPos SELF_POS_2_2_0 = new BlockPos(2, 2, 0);
    public static final BlockPos SELF_POS_2_2_2 = new BlockPos(2, 2, 2);
    public static final DirectionProperty CORNER_UP_OR_DOWN = BlockStateProperties.VERTICAL_DIRECTION;
    public static final DirectionProperty AT_CORNER = BlockStateProperties.HORIZONTAL_FACING;

    //    public static final IntegerProperty CORNER_TYPE = IntegerProperty.create("corner", 0, 7);
    public InfernalFurnaceCornerBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(CORNER_UP_OR_DOWN, Direction.DOWN)
                        .setValue(AT_CORNER, Direction.NORTH)
                        .setValue(ROTATION_Y_AXIS, 0)
        );
    }

    public InfernalFurnaceCornerBlock() {
        super(BlockBehaviour.Properties
                .copy(Blocks.STONE)
                .strength(10.0f, 500.f)
                .lightLevel(s -> 1)
                .requiresCorrectToolForDrops()
        );
        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(CORNER_UP_OR_DOWN, Direction.DOWN)
                        .setValue(AT_CORNER, Direction.NORTH)
                        .setValue(ROTATION_Y_AXIS, 0)
        );
    }

    @Override
    public @NotNull BlockPos findSelfPosRelatedInMultipart(Level level, BlockState state, BlockPos pos) {
        var upOrDown = state.getValue(CORNER_UP_OR_DOWN);
        var cornerAt = state.getValue(AT_CORNER);
        return switch (upOrDown) {
            case DOWN -> switch (cornerAt) {
                case NORTH -> SELF_POS_0_0_0;
                case EAST -> SELF_POS_0_0_2;
                case SOUTH -> SELF_POS_0_2_2;
                case WEST -> SELF_POS_0_2_0;
                default -> throw new IllegalStateException("cornerAt should be horizontal but got " + cornerAt);
            };
            case UP -> switch (cornerAt) {
                case NORTH -> SELF_POS_2_0_0;
                case EAST -> SELF_POS_2_0_2;
                case SOUTH -> SELF_POS_2_2_2;
                case WEST -> SELF_POS_2_2_0;
                default -> throw new IllegalStateException("cornerAt should be horizontal but got " + cornerAt);
            };
            default -> throw new IllegalStateException("upOrDown should be up or down but got " + upOrDown);
        };
    }


    @Override
    public @NotNull BlockState rotate(BlockState blockState, Rotation rotation) {
        return blockState.setValue(
                AT_CORNER,
                VecTransformations.ComplexHorizontalDirection.ofMainDirection(blockState.getValue(AT_CORNER)).rotate(rotation).mainDirecton
        );
    }

    @Override
    public @NotNull BlockState mirror(BlockState blockState, Mirror mirror) {
        return blockState.setValue(
                AT_CORNER,
                VecTransformations.ComplexHorizontalDirection.ofMainDirection(blockState.getValue(AT_CORNER)).mirror(mirror).mainDirecton
        );
    }

    @Override
    public void onMultipartDestroyed(Level level, BlockState state, BlockPos pos) {
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.setBlock(pos, Blocks.NETHER_BRICKS.defaultBlockState(), 3);
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(CORNER_UP_OR_DOWN);
        builder.add(AT_CORNER);
    }
}
