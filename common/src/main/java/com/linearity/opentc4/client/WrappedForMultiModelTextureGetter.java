package com.linearity.opentc4.client;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.Material;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class WrappedForMultiModelTextureGetter implements Function<Material, TextureAtlasSprite>, IWrappedForMultiModelTextureGetter {

    protected final Function<Material, TextureAtlasSprite> inner;
    public WrappedForMultiModelTextureGetter(Function<Material, TextureAtlasSprite> inner) {
        this.inner = inner;
    }

    @Override
    public TextureAtlasSprite apply(Material material) {
        if (material instanceof MultiMaterial multiMaterial) {
            List<TextureAtlasSprite> sprites = new ArrayList<>();
            multiMaterial.materials.stream().map(inner).forEach(sprites::add);
            return new MultiTextureAtlasSprite(sprites);
        }
        return inner.apply(material);
    }
}
