package thaumcraft.common.blocks.multipartcomponent.infernalfurnace;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.ClientFXUtils;

import java.util.EnumMap;

import static com.linearity.opentc4.utils.directions.OrthogonalDirections.getOrthogonal;

public class InfernalFurnaceBarBlock extends AbstractInfernalFurnaceComponent {

    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

    public static final EnumMap<Direction, VoxelShape> SHAPE_MAP = new EnumMap<>(Direction.class);

    static {
        for (Direction facing : Direction.values()) {
            double minX = 7, minY = 7, minZ = 7;
            double maxX = 9, maxY = 9, maxZ = 9;

            for (Direction ortho : getOrthogonal(facing)) {
                switch (ortho.getAxis()) {
                    case X -> { minX = 0; maxX = 16; }
                    case Y -> { minY = 0; maxY = 16; }
                    case Z -> { minZ = 0; maxZ = 16; }
                }
            }

            SHAPE_MAP.put(facing, Block.box(minX, minY, minZ, maxX, maxY, maxZ));
        }
    }
    public InfernalFurnaceBarBlock(Properties properties) {
        super(properties);
    }

    public InfernalFurnaceBarBlock() {
        super(Properties
                .copy(Blocks.STONE)
                .strength(10.0f, 500.f)
                .lightLevel(s -> 13)
                .requiresCorrectToolForDrops()
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    @Override
    public void checkMultipart(Level level, BlockState selfState, BlockPos selfBlockPos) {
        Direction lavaDirOpp = null;
        for (var dir:Direction.Plane.HORIZONTAL) {
            if (level.getBlockState(selfBlockPos.relative(dir.getOpposite())).getBlock() instanceof InfernalFurnaceLavaBlock) {
                if (lavaDirOpp == null) {
                    lavaDirOpp = dir;
                }else {
                    level.setBlockAndUpdate(selfBlockPos, Blocks.IRON_BARS.defaultBlockState());
                    return;
                }
            }
        }
        if (lavaDirOpp == null){
            level.setBlockAndUpdate(selfBlockPos, Blocks.IRON_BARS.defaultBlockState());
            return;
        }
        var newState = selfState.setValue(FACING, lavaDirOpp);
        if (selfState != newState) {
            level.setBlockAndUpdate(selfBlockPos, newState);
        }
    }

    @Override
    public boolean triggerEvent(
            BlockState state,
            Level level,
            BlockPos pos,
            int id,
            int param
    ) {
        if (!level.isClientSide) {
            return super.triggerEvent(state, level, pos, id, param);
        }
        if (id == 1) {
            if (level instanceof ClientLevel clientLevel) {
                ClientFXUtils.blockSparkle(
                        clientLevel,
                        pos.getX(), pos.getY(), pos.getZ(),
                        16736256,
                        5
                );
            }
            return true;
        }
        return super.triggerEvent(state, level, pos, id, param);
    }



    protected @NotNull VoxelShape shapeByState(@NotNull BlockState blockState) {
        return SHAPE_MAP.get(blockState.getValue(FACING));
    }

    @Override
    public @NotNull VoxelShape getShape(
            BlockState blockState,
            BlockGetter blockGetter,
            BlockPos blockPos,
            CollisionContext collisionContext
    ) {
        return shapeByState(blockState);
    }

    @Override
    public @NotNull VoxelShape getCollisionShape(
            BlockState blockState,
            BlockGetter blockGetter,
            BlockPos blockPos,
            CollisionContext collisionContext
    ) {
        return shapeByState(blockState);
    }

    @Override
    public @NotNull VoxelShape getVisualShape(
            BlockState blockState,
            BlockGetter blockGetter,
            BlockPos blockPos,
            CollisionContext collisionContext
    ) {
        return shapeByState(blockState);
    }

    @Override
    public boolean propagatesSkylightDown(
            BlockState blockState,
            BlockGetter blockGetter,
            BlockPos blockPos
    ) {
        return false;
    }
}
