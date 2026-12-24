package com.linearity.opentc4.client;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

//not used...well?
public class SimpleMultiBakedModel extends SimpleBakedModel {
    public final List<SimpleBakedModel> bakedModels;

    public SimpleMultiBakedModel(List<SimpleBakedModel> bakedModels) {
        super(
                bakedModels.getFirst().unculledFaces,
                bakedModels.getFirst().culledFaces,
                bakedModels.getFirst().useAmbientOcclusion(),
                bakedModels.getFirst().isGui3d(),
                bakedModels.getFirst().usesBlockLight(),
                bakedModels.getFirst().getParticleIcon(),
                bakedModels.getFirst().getTransforms(),
                bakedModels.getFirst().getOverrides()
        );
        this.bakedModels = ImmutableList.copyOf(bakedModels);
    }

    @Override
    public @NotNull List<BakedQuad> getQuads(
            @Nullable BlockState blockState,
            @Nullable Direction direction,
            RandomSource randomSource
    ) {
        var index = randomSource.nextInt(bakedModels.size());
        return bakedModels.get(index).getQuads(blockState, direction, randomSource);
    }

    @Override
    public boolean useAmbientOcclusion() {
        return bakedModels.getFirst().useAmbientOcclusion();
    }

    @Override
    public boolean isGui3d() {
        return bakedModels.getFirst().isGui3d();
    }

    @Override
    public boolean usesBlockLight() {
        return bakedModels.getFirst().usesBlockLight();
    }

    @Override
    public boolean isCustomRenderer() {
        return bakedModels.getFirst().isCustomRenderer();
    }

    @Override
    public TextureAtlasSprite getParticleIcon() {
        return bakedModels.getFirst().getParticleIcon();
    }

    @Override
    public ItemTransforms getTransforms() {
        return bakedModels.getFirst().getTransforms();
    }

    @Override
    public ItemOverrides getOverrides() {
        return bakedModels.getFirst().getOverrides();
    }
}
