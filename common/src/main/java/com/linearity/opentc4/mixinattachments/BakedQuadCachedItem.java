package com.linearity.opentc4.mixinattachments;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.minecraft.world.item.Item;

//goto BakedQuadCachedBakedModel (hint:a proxy)
@InterfaceShouldAttachTo(Item.class)
public interface BakedQuadCachedItem/*maybe not so useful--behavior depends on renderer,it shows model should be cached or not to them*/ {
    default boolean shouldCacheBakedQuad() {
        return true;
    }

}
