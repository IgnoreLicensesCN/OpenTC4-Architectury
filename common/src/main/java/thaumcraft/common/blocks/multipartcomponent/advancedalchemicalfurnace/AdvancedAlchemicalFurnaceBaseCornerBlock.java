package thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace;

import com.linearity.opentc4.utils.directions.ComplexHorizontalDirection;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.blocks.ThaumcraftBlocks;

public class AdvancedAlchemicalFurnaceBaseCornerBlock extends AbstractAdvancedAlchemicalFurnaceComponent {
    //counterclockwise:45 degree
    public static final EnumProperty<ComplexHorizontalDirection> AT_CORNER =
            ComplexHorizontalDirection.FACING;//IntegerProperty.create("corner", 0, 3);

    public AdvancedAlchemicalFurnaceBaseCornerBlock() {
        super();
        this.registerDefaultState(
                this.stateDefinition.any().setValue(
                        AT_CORNER,
                        ComplexHorizontalDirection.NORTH_WEST
                )
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(AT_CORNER);
    }

    @Override
    public @NotNull BlockState rotate(BlockState blockState, Rotation rotation) {
        return blockState.setValue(
                AT_CORNER,
                blockState.getValue(AT_CORNER).rotate(rotation)
        );
    }

    @Override
    public @NotNull BlockState mirror(BlockState blockState, Mirror mirror) {
        return blockState.setValue(
                AT_CORNER,
                blockState.getValue(AT_CORNER).mirror(mirror)
        );
    }

    @Override
    public void checkMultipart(Level level, BlockState selfState, BlockPos selfBlockPos) {
        for (var dir:selfState.getValue(AT_CORNER).getDirections()){
            if (!(level.getBlockState(selfBlockPos.relative(dir)).getBlock() instanceof AdvancedAlchemicalFurnaceNozzleBlock)){
                onMultipartDestroyed(level, selfState, selfBlockPos);
                return;
            }
        }
    }

    public void onMultipartDestroyed(Level level, BlockState state, BlockPos pos) {
        level.setBlock(
                pos,
                ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_CONSTRUCT().defaultBlockState(),
                3
        );

    }
}
