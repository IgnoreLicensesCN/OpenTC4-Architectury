package com.linearity.opentc4.mixinattachments;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.minecraft.world.item.Item;

//goto BakedQuadCachedBakedModel (hint:a proxy)
@InterfaceShouldAttachTo(Item.class)
public interface BakedQuadCachedItem {
    default boolean shouldCacheBakedQuad(){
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
