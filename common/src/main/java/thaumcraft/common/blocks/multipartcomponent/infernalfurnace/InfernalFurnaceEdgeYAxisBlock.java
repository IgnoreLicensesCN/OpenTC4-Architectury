package thaumcraft.common.blocks.multipartcomponent.infernalfurnace;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.jetbrains.annotations.NotNull;

public class InfernalFurnaceEdgeYAxisBlock extends InfernalFurnaceEdgeBlock {

    public InfernalFurnaceEdgeYAxisBlock(Properties properties) {
        super(properties);
    }
    public InfernalFurnaceEdgeYAxisBlock() {
        super();

    }

    @Override
    public void checkMultipart(Level level, BlockState selfState, BlockPos selfBlockPos) {
        if (!(level.getBlockState(selfBlockPos.offset(0,-1,0)).getBlock() instanceof InfernalFurnaceCornerBlock)){
            level.setBlockAndUpdate(selfBlockPos,Blocks.NETHER_BRICKS.defaultBlockState());
        }
        if (!(level.getBlockState(selfBlockPos.offset(0,1,0)).getBlock() instanceof InfernalFurnaceCornerBlock)){
            level.setBlockAndUpdate(selfBlockPos,Blocks.NETHER_BRICKS.defaultBlockState());
        }
    }
}
