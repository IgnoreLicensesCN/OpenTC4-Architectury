package com.linearity.opentc4.client;

import com.google.common.collect.ImmutableList;
import com.linearity.opentc4.OpenTC4;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

import java.util.List;

public class MultiMaterial extends Material {
    public final @Unmodifiable List<Material> materials;
    public MultiMaterial(List<Material> materials, ResourceLocation atlas) {
        super(atlas, materials.getFirst().texture());
        this.materials = ImmutableList.copyOf(materials);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof MultiMaterial another)) {
            return false;
        }
        return materials.equals(another.materials);
    }

    @Override
    public int hashCode() {
        return materials.hashCode();
    }

    public ResourceLocation texture() {
        return materials.getFirst().texture();
    }
//
//    public VertexConsumer buffer(MultiBufferSource multiBufferSource, Function<ResourceLocation, RenderType> function) {
//        return this.sprite().wrap(multiBufferSource.getBuffer(this.renderType(function)));
//    }
//
//    public VertexConsumer buffer(MultiBufferSource multiBufferSource, Function<ResourceLocation, RenderType> function, boolean bl) {
//        return this.sprite().wrap(ItemRenderer.getFoilBufferDirect(multiBufferSource, this.renderType(function), true, bl));
//    }


    @Override
    public @NotNull String toString() {
        return "MultiMaterial{" +
                "materials=" + materials +
                '}';
    }
}
