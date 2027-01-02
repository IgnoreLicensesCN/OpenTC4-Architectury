package thaumcraft.common.blocks.multipartcomponent.infernalfurnace;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.jetbrains.annotations.NotNull;

import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_X_AXIS;
import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_Z_AXIS;

public class InfernalFurnaceEdgeZAxisBlock extends InfernalFurnaceEdgeBlock {

    public InfernalFurnaceEdgeZAxisBlock(Properties properties) {
        super(properties);
    }
    public InfernalFurnaceEdgeZAxisBlock() {
        super();
    }

    @Override
    public void checkMultipart(Level level, BlockState selfState, BlockPos selfBlockPos) {
        boolean xAxisCondition = (level.getBlockState(selfBlockPos.offset(1,0,0)).getBlock() instanceof InfernalFurnaceCornerBlock)
                && (level.getBlockState(selfBlockPos.offset(-1,0,0)).getBlock() instanceof InfernalFurnaceCornerBlock);
        boolean zAxisCondition = (level.getBlockState(selfBlockPos.offset(0,0,-1)).getBlock() instanceof InfernalFurnaceCornerBlock)
                && (level.getBlockState(selfBlockPos.offset(0,0,1)).getBlock() instanceof InfernalFurnaceCornerBlock);

        if (!zAxisCondition){
            if (xAxisCondition){
                level.setBlockAndUpdate(selfBlockPos,INFERNAL_FURNACE_X_AXIS().defaultBlockState());
            }else {
                level.setBlockAndUpdate(selfBlockPos,Blocks.OBSIDIAN.defaultBlockState());
            }
        }
    }
}
