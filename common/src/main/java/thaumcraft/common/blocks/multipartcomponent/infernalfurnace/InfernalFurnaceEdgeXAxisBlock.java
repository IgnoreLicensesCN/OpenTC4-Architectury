package thaumcraft.common.blocks.multipartcomponent.infernalfurnace;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.jetbrains.annotations.NotNull;

import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_Z_AXIS;

public class InfernalFurnaceEdgeXAxisBlock extends InfernalFurnaceEdgeBlock {


    public InfernalFurnaceEdgeXAxisBlock(Properties properties) {
        super(properties);
    }
    public InfernalFurnaceEdgeXAxisBlock() {
        super();
    }

    @Override
    public void checkMultipart(Level level, BlockState selfState, BlockPos selfBlockPos) {
        boolean xAxisCondition = (level.getBlockState(selfBlockPos.offset(1,0,0)).getBlock() instanceof InfernalFurnaceCornerBlock)
                && (level.getBlockState(selfBlockPos.offset(-1,0,0)).getBlock() instanceof InfernalFurnaceCornerBlock);
        boolean zAxisCondition = (level.getBlockState(selfBlockPos.offset(0,0,-1)).getBlock() instanceof InfernalFurnaceCornerBlock)
                && (level.getBlockState(selfBlockPos.offset(0,0,1)).getBlock() instanceof InfernalFurnaceCornerBlock);

        if (!xAxisCondition){
            if (zAxisCondition){
                level.setBlockAndUpdate(selfBlockPos,INFERNAL_FURNACE_Z_AXIS().defaultBlockState());
            }else {
                level.setBlockAndUpdate(selfBlockPos,Blocks.OBSIDIAN.defaultBlockState());
            }
        }
    }
}
