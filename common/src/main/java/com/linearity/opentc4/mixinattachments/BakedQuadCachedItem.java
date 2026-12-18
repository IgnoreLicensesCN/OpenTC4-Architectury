package com.linearity.opentc4.mixinattachments;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

import java.util.*;

//goto BakedQuadCachedBakedModel (hint:a proxy)
@InterfaceShouldAttachTo(Item.class)
public interface BakedQuadCachedItem {
    default boolean shouldCacheBakedQuad(ItemStack stack){
        return true;
    }
//    public static class BakedModelCachedQuadFakeField implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<ItemStack> {
//        public final Map<BakedModel,List<BakedQuad>> cache = new WeakHashMap<>();
//    }
//    Map<BakedModel,List<BakedQuad>> cache = new WeakHashMap<>();
//    default List<BakedQuad> getCachedBakedQuadFrom(ItemStack stack, BakedModel model, BlockState state, Direction dir, RandomSource random){
//        var map = cache;
//        var got = map.get(model);
//        if (got == null){
//            got = model.getQuads(state,dir,random);
//            map.put(model,got);
//        }
//        return got;
//    }
}
