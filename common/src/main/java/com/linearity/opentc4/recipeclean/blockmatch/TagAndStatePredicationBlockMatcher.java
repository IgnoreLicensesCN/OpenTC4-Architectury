package com.linearity.opentc4.recipeclean.blockmatch;

import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import lombok.NoArgsConstructor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Predicate;

import static thaumcraft.client.renderers.ThaumcraftRenderers.LAST_RELOAD_MODEL_TIMESTAMP;

@NoArgsConstructor
public class TagAndStatePredicationBlockMatcher implements IBlockMatcher,IStateToShowOwner {
    protected TagBlockMatcher tagBlockMatcher = TagBlockMatcher.EMPTY;
    protected Predicate<BlockState> filter = _ignored -> true;

    public TagAndStatePredicationBlockMatcher(
            TagBlockMatcher tagBlockMatcher,
            Predicate<BlockState> filter
    ) {
        this.tagBlockMatcher = tagBlockMatcher;
        this.filter = filter;
    }

    @Override
    public boolean opentc4$match(
            @Nullable Level atLevel,
            @NotNull BlockState state,
            @NotNull BlockPos pos
    ) {
        return tagBlockMatcher.opentc4$match(atLevel, state, pos) && filter.test(state);
    }

    @NoJsonSerialization
    private List<BlockState> statesToShow = null;
    @NoJsonSerialization
    private long lastReloadTimestamp = -1;

    @Override
    public List<BlockState> statesToShow() {
        var gotLastReloadTimestampFromOuter = LAST_RELOAD_MODEL_TIMESTAMP.get();
        if (statesToShow == null || gotLastReloadTimestampFromOuter != lastReloadTimestamp) {
            lastReloadTimestamp = gotLastReloadTimestampFromOuter;
            statesToShow = tagBlockMatcher.statesToShow().stream().filter(this.filter).toList();
        }
        return statesToShow;
    }
}
