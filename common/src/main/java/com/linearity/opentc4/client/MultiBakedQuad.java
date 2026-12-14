package com.linearity.opentc4.client;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.BakedQuad;

import java.util.List;

public class MultiBakedQuad extends BakedQuad {
    public final List<BakedQuad> quads;

    public MultiBakedQuad(List<BakedQuad> quads) {
        super(quads.getFirst().getVertices(),
                quads.getFirst().getTintIndex(),
                quads.getFirst().getDirection(),
                quads.getFirst().getSprite(),
                quads.getFirst().isShade()
                );
        this.quads = ImmutableList.copyOf(quads);
    }
}
