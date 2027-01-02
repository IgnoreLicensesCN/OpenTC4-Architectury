package thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace;

import com.linearity.opentc4.utils.directions.ComplexHorizontalDirection;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.blocks.ThaumcraftBlocks;

public class AdvancedAlchemicalFurnaceAlembicBlock extends AbstractAdvancedAlchemicalFurnaceComponent{
    public static final EnumProperty<ComplexHorizontalDirection> AT_CORNER = ComplexHorizontalDirection.FACING;

    public AdvancedAlchemicalFurnaceAlembicBlock(){
        super();
        this.registerDefaultState(
                this.stateDefinition.any().setValue(AT_CORNER, ComplexHorizontalDirection.NORTH_WEST)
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
        if (!(level.getBlockState(selfBlockPos.below()).getBlock() instanceof AdvancedAlchemicalFurnaceBaseCornerBlock)){
            onMultipartDestroyed(level, selfState, selfBlockPos);
            return;
        }
        var atCorner = selfState.getValue(AT_CORNER);
        for (var dir:atCorner.getOpposite().getDirections()){
            if (!(level.getBlockState(selfBlockPos.relative(dir)).getBlock() instanceof AdvancedAlchemicalFurnaceUpperFenceBlock)){
                onMultipartDestroyed(level, selfState, selfBlockPos);
                return;
            }
        }
    }

    public void onMultipartDestroyed(Level level, BlockState state, BlockPos pos) {
        level.setBlockAndUpdate(pos, ThaumcraftBlocks.ThaumcraftBlockInstances.ARCANE_ALEMBIC().defaultBlockState());
    }
}
