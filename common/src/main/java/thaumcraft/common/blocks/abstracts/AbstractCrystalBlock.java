package thaumcraft.common.blocks.abstracts;

import com.linearity.colorannotation.annotation.RGBColor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.ThaumcraftSounds;

import java.util.EnumMap;

public abstract class AbstractCrystalBlock extends SuppressedWarningBlock implements IInfusionStabilizerBlock  {
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final @RGBColor int[] CRYSTAL_COLORS = {
            0xffff7e,//air
            0xff3c01,//fire
            0x0090ff,//water
            0x00a000,//earth
            0xeeccff,//order
            0x555577,//entropy
            //mixed:6 above
            0xffffff,
    };
    public static final SoundType CRYSTAL_SOUND = new SoundType(
            1.f,1.f,
            ThaumcraftSounds.CRYSTAL,
            ThaumcraftSounds.CRYSTAL,
            ThaumcraftSounds.CRYSTAL,
            ThaumcraftSounds.CRYSTAL,
            ThaumcraftSounds.CRYSTAL
    );//TODO:[sound]are we done?
    public final int[] particleColors;
    public AbstractCrystalBlock(Properties properties,@RGBColor int[] particleColors) {
        super(properties);
        assert particleColors.length > 0;
        this.particleColors = particleColors;
    }
    public AbstractCrystalBlock(@RGBColor int[] particleColors) {
        super(
                BlockBehaviour.Properties.copy(Blocks.GLASS)
                        .lightLevel(s -> 1)//cant set .5f
                        .strength(0.7F,1.f)
                        .sound(CRYSTAL_SOUND)
        );
        assert particleColors.length > 0;
        this.particleColors = particleColors;

        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(FACING, Direction.DOWN)
        );
    }

    @Override
    public boolean propagatesSkylightDown(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    @Override
    public boolean useShapeForLightOcclusion(BlockState blockState) {
        return false;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }


    @Override
    public boolean isCollisionShapeFullBlock(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        Direction dir = state.getValue(FACING);
        BlockPos supportPos = pos.relative(dir.getOpposite());
        return world.getBlockState(supportPos).isFaceSturdy(world, supportPos, dir);
    }
    @Override
    public void neighborChanged(BlockState state, Level world, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
        if (!state.canSurvive(world, pos)) {
            world.destroyBlock(pos, true);
        }
    }
    public static final EnumMap<Direction,VoxelShape> SHAPE_MAP = new EnumMap<>(Direction.class);
    static {
        for (var dir: Direction.values()) {
            SHAPE_MAP.put(dir, Block.box(
                    1 + (dir.getStepX() > 0 ? -1 : 0),
                    1 + (dir.getStepY() > 0 ? -1 : 0),
                    1 + (dir.getStepZ() > 0 ? -1 : 0),
                    15 + (dir.getStepX() < 0 ? 1 : 0),
                    15 + (dir.getStepY() < 0 ? 1 : 0),
                    15 + (dir.getStepZ() < 0 ? 1 : 0)
            ));
        }
    }

    @Override
    public @NotNull VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return SHAPE_MAP.get(blockState.getValue(FACING));
    }

    @Override
    public @NotNull VoxelShape getCollisionShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return SHAPE_MAP.get(blockState.getValue(FACING));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level world = context.getLevel();
        BlockPos pos = context.getClickedPos();
        for (Direction dir : context.getNearestLookingDirections()) {
            dir = dir.getOpposite();
            BlockState state = this.defaultBlockState().setValue(FACING, dir);
            if (state.canSurvive(world, pos)) {
                return state;
            }
        }
        return null;
    }


}
