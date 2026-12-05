package thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace;

import com.linearity.opentc4.VecTransformations;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.blocks.ThaumcraftBlocks;

import static thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace.AdvancedAlchemicalFurnaceBaseBlock.SELF_POS_1_0_1;

public class AdvancedAlchemicalFurnaceBaseCornerBlock extends AbstractAdvancedAlchemicalFurnaceComponent{
    //counterclockwise:45 degree
    public static final DirectionProperty AT_CORNER = HorizontalDirectionalBlock.FACING;//IntegerProperty.create("corner", 0, 3);

    public static final BlockPos POS_RELATED_NORTH_WEST = SELF_POS_1_0_1.north().west();
    public static final BlockPos POS_RELATED_NORTH_EAST = SELF_POS_1_0_1.north().east();
    public static final BlockPos POS_RELATED_SOUTH_EAST = SELF_POS_1_0_1.south().east();
    public static final BlockPos POS_RELATED_SOUTH_WEST = SELF_POS_1_0_1.south().west();

    public AdvancedAlchemicalFurnaceBaseCornerBlock(){
        super();
        this.registerDefaultState(
                this.stateDefinition.any().setValue(AT_CORNER, Direction.NORTH)
        );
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
    public @NotNull BlockPos findSelfPosRelatedInMultipart(Level level, BlockState state, BlockPos pos) {
        return switch (state.getValue(AT_CORNER)){
            case Direction.NORTH -> POS_RELATED_NORTH_WEST;
            case Direction.EAST -> POS_RELATED_NORTH_EAST;
            case Direction.SOUTH -> POS_RELATED_SOUTH_EAST;
            case Direction.WEST -> POS_RELATED_SOUTH_WEST;
            default -> throw new IllegalStateException("Unexpected corner value: " + state.getValue(AT_CORNER));
        };
    }

    @Override
    public void onMultipartDestroyed(Level level, BlockState state, BlockPos pos) {
        if (level instanceof ServerLevel serverLevel){
            serverLevel.setBlock(pos, ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_CONSTRUCT().defaultBlockState(), 3);
        }
    }
}
