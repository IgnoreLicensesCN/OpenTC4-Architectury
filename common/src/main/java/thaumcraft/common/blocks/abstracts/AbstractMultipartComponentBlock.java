package thaumcraft.common.blocks.abstracts;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public abstract class AbstractMultipartComponentBlock extends SuppressedWarningBlock implements IMultipartComponentBlock {

    public AbstractMultipartComponentBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void tick(
            BlockState blockState,
            ServerLevel serverLevel,
            BlockPos blockPos,
            RandomSource randomSource
    ) {
        var state = serverLevel.getBlockState(blockPos);
        this.checkMultipart(serverLevel, state, blockPos);
    }

    @Override
    public void neighborChanged(
            BlockState blockState,
            Level level,
            BlockPos pos,
            Block block,
            BlockPos fromPos,
            boolean bl
    ) {
        level.scheduleTick(pos, level.getBlockState(pos).getBlock(), 1);
    }

}
