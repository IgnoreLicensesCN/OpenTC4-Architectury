package com.linearity.opentc4.recipeclean.blockmatch;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@InterfaceShouldAttachTo(Block.class)
public interface SimpleBlockMatcher extends IBlockMatcher {
    static @NotNull SimpleBlockMatcher of(@NotNull Block block) {
        return (SimpleBlockMatcher) block;
    }

    @Override
    default boolean opentc4$match(
            @Nullable Level atLevel,
            @NotNull BlockState state,
            @NotNull BlockPos pos
    ) {
        return state.getBlock() == (Block) this;
    }
}
