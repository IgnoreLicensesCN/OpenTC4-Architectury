package thaumcraft.common.blocks.multipartcomponent.infernalfurnace;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.blocks.crafted.infusion.InfusionPillarBlock;

public class InfernalFurnaceCornerBlock extends AbstractInfernalFurnaceComponent {
    public static final BooleanProperty CORNER_UP = InfusionPillarBlock.ABOVE;
//    public static final EnumProperty<ComplexHorizontalDirection> AT_CORNER =
//            ComplexHorizontalDirection.FACING;

    //    public static final IntegerProperty CORNER_TYPE = IntegerProperty.create("corner", 0, 7);
    public InfernalFurnaceCornerBlock(Properties properties) {
        super(properties);
    }

    public InfernalFurnaceCornerBlock() {
        super(BlockBehaviour.Properties
                .copy(Blocks.STONE)
                .strength(10.0f, 500.f)
                .lightLevel(s -> 1)
                .requiresCorrectToolForDrops()
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.@NotNull Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(CORNER_UP);
    }

    protected void resetState(Level level, BlockState state, BlockPos pos) {
        level.setBlockAndUpdate(pos, Blocks.NETHER_BRICKS.defaultBlockState());
    }

    @Override
    public void checkMultipart(Level level, BlockState selfState, BlockPos selfBlockPos) {
        if (!(level.getBlockState(selfState.getValue(CORNER_UP) ? selfBlockPos.below() : selfBlockPos.above()).getBlock() instanceof InfernalFurnaceEdgeYAxisBlock)) {
            resetState(level, selfState, selfBlockPos);
        }
    }
}
