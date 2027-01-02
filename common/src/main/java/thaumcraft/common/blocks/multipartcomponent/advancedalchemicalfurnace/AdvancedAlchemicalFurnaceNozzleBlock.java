package thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace;

import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.IValueContainerBasedComparatorSignalProviderBlockEntity;
import thaumcraft.common.blocks.ThaumcraftBlocks;
import thaumcraft.common.tiles.crafted.essentiabe.advancedalchemicalfurnace.AdvancedAlchemicalFurnaceNozzleBlockEntity;

import static com.linearity.opentc4.utils.directions.OrthogonalDirections.getOrthogonalHorizontal;

public class AdvancedAlchemicalFurnaceNozzleBlock extends AbstractAdvancedAlchemicalFurnaceComponent implements EntityBlock {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    public AdvancedAlchemicalFurnaceNozzleBlock() {
        super();
        this.registerDefaultState(
                this.stateDefinition.any().setValue(FACING, Direction.NORTH)
        );
    }

    @Override
    public void checkMultipart(Level level, BlockState selfState, BlockPos selfBlockPos) {

        for (var dir : getOrthogonalHorizontal(selfState.getValue(FACING))) {
            if (!(level.getBlockState(selfBlockPos.relative(dir)).getBlock() instanceof AdvancedAlchemicalFurnaceBaseCornerBlock)) {
                onMultipartDestroyed(level, selfState, selfBlockPos);
                return;
            }
        }
        if (!(level.getBlockState(selfBlockPos.relative(selfState.getValue(FACING).getOpposite())).getBlock() instanceof AdvancedAlchemicalFurnaceBaseBlock)) {
            onMultipartDestroyed(level, selfState, selfBlockPos);
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    @Override
    public @NotNull BlockState mirror(BlockState blockState, Mirror mirror) {
        var dir = blockState.getValue(FACING);
        return blockState.setValue(FACING, mirror.mirror(dir));
    }

    @Override
    public @NotNull BlockState rotate(BlockState blockState, Rotation rotation) {
        var dir = blockState.getValue(FACING);
        return blockState.setValue(FACING, rotation.rotate(dir));
    }

    public void onMultipartDestroyed(Level level, BlockState state, BlockPos pos) {
        level.setBlock(
                pos,
                ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_CONSTRUCT().defaultBlockState(),
                3
        );

    }

    @Override
    public boolean hasAnalogOutputSignal(BlockState arg) {
        return true;
    }

    @Override
    public int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        return !(LevelBlockEntityAccessing.getExistingBlockEntity(
                level,
                pos
        ) instanceof IValueContainerBasedComparatorSignalProviderBlockEntity signalProvider)
                ? 0 : signalProvider.getComparatorSignal();
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        if (blockState.getBlock() == this) {
            return new AdvancedAlchemicalFurnaceNozzleBlockEntity(blockPos, blockState);
        }
        return null;
    }
}
