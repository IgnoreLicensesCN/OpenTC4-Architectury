package thaumcraft.common.blocks.crafted.mirror;

import com.linearity.annotations.UtilityLikeAbstraction;
import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.blocks.abstracts.SuppressedWarningBlock;
import thaumcraft.common.tiles.crafted.mirror.AbstractMirrorBlockEntity;

import java.util.List;
import java.util.Map;

import static com.linearity.opentc4.utils.LevelBlockEntityAccessing.getExistingBlockEntity;
import static thaumcraft.common.blocks.crafted.jars.JarBlock.JAR_SOUND;

@UtilityLikeAbstraction(reason = "lazy writing")
public abstract class AbstractMirrorBlock extends SuppressedWarningBlock implements EntityBlock {
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public AbstractMirrorBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.DOWN).setValue(LINKED,false));
    }
    public AbstractMirrorBlock(){
        this(
                Properties.of()
                        .sound(JAR_SOUND)
                        .strength(1,10)
                        .noOcclusion()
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
        builder.add(FACING,LINKED);
    }

    public static final BooleanProperty LINKED =  BooleanProperty.create("linked");
    public static final Map<Direction, VoxelShape> SHAPES = Map.of(
            Direction.DOWN, Block.box(0, 15, 0, 16, 16, 16),
            Direction.UP, Block.box(0, 0, 0, 16, 1, 16),
            Direction.NORTH, Block.box(0, 0, 15, 16, 16, 16),
            Direction.SOUTH, Block.box(0, 0, 0, 16, 16, 1),
            Direction.WEST, Block.box(15, 0, 0, 16, 16, 16),
            Direction.EAST, Block.box(0, 0, 0, 1, 16, 16)
    );

    @Override
    public @NotNull VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return SHAPES.get(blockState.getValue(FACING));
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
        var clickedFace = blockPlaceContext.getClickedFace();
        return defaultBlockState().setValue(FACING, clickedFace);
    }

    @Override
    public boolean canSurvive(BlockState blockState, LevelReader levelReader, BlockPos blockPos) {
        return canSupportCenter(levelReader, blockPos.relative(blockState.getValue(FACING).getOpposite()), blockState.getValue(FACING));
    }

    @Override
    public @NotNull BlockState updateShape(BlockState prevState, Direction changeFromDirection, BlockState neighborState, LevelAccessor levelAccessor, BlockPos selfPos, BlockPos changedPos) {
        var facing = prevState.getValue(FACING);
        if (changeFromDirection != facing.getOpposite()) {
            return super.updateShape(prevState, changeFromDirection, neighborState, levelAccessor, selfPos, changedPos);
        }
        if (!this.canSurvive(prevState, levelAccessor, selfPos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(prevState, changeFromDirection, neighborState, levelAccessor, selfPos, changedPos);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos blockPos, BlockState blockState, @Nullable LivingEntity livingEntity, ItemStack itemStack) {
        super.setPlacedBy(level, blockPos, blockState, livingEntity, itemStack);
        if (!level.isClientSide()) {
            if (LevelBlockEntityAccessing.getExistingBlockEntity(level, blockPos) instanceof AbstractMirrorBlockEntity mirror && itemStack.hasTag()) {
                var tag = itemStack.getTag();
                if (tag != null) {
                    mirror.readLinkedFromTag(tag);
                    if (mirror.getValidLinkedMirror() instanceof AbstractMirrorBlockEntity anotherMirror) {
                        if (anotherMirror.getValidLinkedMirror() == null){
                            anotherMirror.linkedPos = blockPos;
                            anotherMirror.linkedDim = level.dimension();
                        }
                    }
                }
            }
        }
    }


    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> blockEntityType) {
        if (!level.isClientSide()) {
            return (level1, blockPos, blockState1, be) -> {
                if (be instanceof AbstractMirrorBlockEntity mirror) {
                    mirror.serverTick();
                }
            };
        }
        return null;
    }

    @Override
    public @NotNull List<ItemStack> getDrops(BlockState blockState, LootParams.Builder builder) {
        return List.of();//we will drop in BE
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!level.isClientSide && LevelBlockEntityAccessing.getExistingBlockEntity(level, pos) instanceof AbstractMirrorBlockEntity mirror
        && newState.getBlock() != this) {
            mirror.blockOnRemoved();
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }
}
