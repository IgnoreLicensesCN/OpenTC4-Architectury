package thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.blocks.ThaumcraftBlocks;

import static com.linearity.opentc4.utils.directions.OrthogonalDirections.getOrthogonalHorizontal;

public class AdvancedAlchemicalFurnaceUpperFenceBlock extends AbstractAdvancedAlchemicalFurnaceComponent {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    public static final IntegerProperty LIGHT_LEVEL = IntegerProperty.create("light", 0, 15);

    public AdvancedAlchemicalFurnaceUpperFenceBlock() {
        super(Properties
                .copy(Blocks.IRON_BLOCK)
                .strength(3, 17)
                .lightLevel(state -> state.getValue(LIGHT_LEVEL))
        );
        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(LIGHT_LEVEL, 0)
                        .setValue(FACING, Direction.NORTH)
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LIGHT_LEVEL, FACING);
    }

    @Override
    public @NotNull BlockState rotate(BlockState blockState, Rotation rotation) {
        return blockState.setValue(FACING, rotation.rotate(blockState.getValue(FACING)));
    }

    @Override
    public @NotNull BlockState mirror(BlockState blockState, Mirror mirror) {
        return blockState.setValue(FACING, mirror.mirror(blockState.getValue(FACING)));
    }

    @Override
    public void checkMultipart(Level level, BlockState selfState, BlockPos selfBlockPos) {
        for (var dir : getOrthogonalHorizontal(selfState.getValue(FACING))) {
            if (!(level.getBlockState(selfBlockPos.relative(dir)).getBlock() instanceof AdvancedAlchemicalFurnaceAlembicBlock)) {
                onMultipartDestroyed(level, selfState, selfBlockPos);
                return;
            }
        }
    }

    public void onMultipartDestroyed(Level level, BlockState state, BlockPos pos) {
        level.setBlockAndUpdate(
                pos,
                ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_CONSTRUCT().defaultBlockState()
        );
    }
}
