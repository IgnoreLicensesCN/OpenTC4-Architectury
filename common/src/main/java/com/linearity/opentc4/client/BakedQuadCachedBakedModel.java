package com.linearity.opentc4.client;

import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BakedQuadCachedBakedModel implements BakedModel {
    public final BakedModel inner;

    public BakedQuadCachedBakedModel(BakedModel inner) {
        this.inner = inner;
    }

    @Override
    public @NotNull List<BakedQuad> getQuads(
            @Nullable BlockState blockState,
            @Nullable Direction direction,
            RandomSource randomSource
    ) {
        if (blockState == null && direction == null) {
            return getQuadsBothNull(randomSource);
        }
        if (blockState == null) {
            return getQuadsBlockStateNull(direction, randomSource);
        }
        if (direction == null) {
            return getQuadsDirectionNull(blockState, randomSource);
        }
        return getQuadsForBothArgs(blockState, direction, randomSource);
    }

    private final Map<BlockState, Map<Direction, List<BakedQuad>>> cachedQuadsForBothArgs =
            new ConcurrentHashMap<>();

    public List<BakedQuad> getQuadsForBothArgs(
            BlockState blockState,
            Direction direction,
            RandomSource randomSource
    ) {
        var innerMap = cachedQuadsForBothArgs.computeIfAbsent(
                blockState,
                key -> new ConcurrentHashMap<>()
        );
        var got = innerMap.get(direction);
        if (got == null) {
            got = inner.getQuads(blockState, direction, randomSource);
            innerMap.put(direction, got);
        }
        return got;
    }

    private List<BakedQuad> cachedQuadsForBothNullArgs = null;

    public List<BakedQuad> getQuadsBothNull(RandomSource randomSource) {
        if (cachedQuadsForBothNullArgs == null) {
            cachedQuadsForBothNullArgs = inner.getQuads(null, null, randomSource);
        }
        return cachedQuadsForBothNullArgs;
    }

    private final Map<Direction, List<BakedQuad>> cachedQuadsForBlockStateNull =
            new ConcurrentHashMap<>();

    public List<BakedQuad> getQuadsBlockStateNull(Direction direction, RandomSource randomSource) {
        var result = cachedQuadsForBlockStateNull.get(direction);
        if (result == null) {
            result = inner.getQuads(null, direction, randomSource);
            cachedQuadsForBlockStateNull.put(direction, result);
        }
        return result;
    }

    private final Map<BlockState, List<BakedQuad>> cachedQuadsForDirectionNull =
            new ConcurrentHashMap<>();

    public List<BakedQuad> getQuadsDirectionNull(BlockState blockState, RandomSource randomSource) {
        var result = cachedQuadsForDirectionNull.get(blockState);
        if (result == null) {
            result = inner.getQuads(blockState, null, randomSource);
            cachedQuadsForDirectionNull.put(blockState, result);
        }
        return result;
    }

    @Override
    public boolean useAmbientOcclusion() {
        return inner.useAmbientOcclusion();
    }

    @Override
    public boolean isGui3d() {
        return inner.isGui3d();
    }

    @Override
    public boolean usesBlockLight() {
        return inner.usesBlockLight();
    }

    @Override
    public boolean isCustomRenderer() {
        return inner.isCustomRenderer();
    }

    @Override
    public TextureAtlasSprite getParticleIcon() {
        return inner.getParticleIcon();
    }

    @Override
    public ItemTransforms getTransforms() {
        return inner.getTransforms();
    }

    @Override
    public ItemOverrides getOverrides() {
        return inner.getOverrides();
    }
}
