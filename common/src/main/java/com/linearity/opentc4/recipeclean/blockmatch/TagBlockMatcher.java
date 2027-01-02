package com.linearity.opentc4.recipeclean.blockmatch;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static thaumcraft.client.renderers.ThaumcraftRenderers.LAST_RELOAD_MODEL_TIMESTAMP;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TagBlockMatcher implements IBlockMatcher,IStateToShowOwner{
    public static final TagBlockMatcher EMPTY = new TagBlockMatcher();

    public TagBlockMatcher(TagKey<Block> tag) {
        this.tag = tag;
    }

    public TagKey<Block> tag = TagKey.create(Registries.BLOCK,new ResourceLocation(OpenTC4.MOD_ID,"empty"));
    @Override
    public boolean opentc4$match(@Nullable Level atLevel, @NotNull BlockState state, @NotNull BlockPos pos) {
        return state.is(tag);
    }
    private static final Map<TagKey<Block>, TagBlockMatcher> tagBlockMatcher = new HashMap<>();
    public static TagBlockMatcher of(TagKey<Block> tag) {
        return tagBlockMatcher.computeIfAbsent(tag, TagBlockMatcher::new);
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
            statesToShow = BuiltInRegistries.BLOCK.getTag(this.getTag())
                    .map(n -> n.stream().map(Holder::value).toList())
                    .orElse(List.of())
                    .stream()
                    .map(Block::defaultBlockState)
                    .toList();
        }
        return statesToShow;
    }
}
