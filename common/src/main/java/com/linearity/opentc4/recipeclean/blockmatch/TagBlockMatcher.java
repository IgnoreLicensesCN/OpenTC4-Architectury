package com.linearity.opentc4.recipeclean.blockmatch;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class TagBlockMatcher implements IBlockMatcher{
    public final TagKey<Block> tag;
    @Override
    public boolean match(@Nullable Level atLevel, @NotNull BlockState state, @NotNull BlockPos pos) {
        return false;
    }
    private static final Map<TagKey<Block>, TagBlockMatcher> tagBlockMatcher = new HashMap<>();
    public static TagBlockMatcher of(TagKey<Block> tag) {
        return tagBlockMatcher.computeIfAbsent(tag, TagBlockMatcher::new);
    }
}
