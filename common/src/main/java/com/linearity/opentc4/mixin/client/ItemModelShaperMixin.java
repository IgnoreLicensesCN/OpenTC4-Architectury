package com.linearity.opentc4.mixin.client;

import com.linearity.opentc4.client.BakedQuadCachedBakedModel;
import com.linearity.opentc4.mixinattachments.BakedQuadCachedItem;
import com.linearity.opentc4.mixinattachments.ItemModelShaperAccessor;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

import static com.ibm.icu.impl.locale.LocaleDistance.getIndex;

@Mixin(ItemModelShaper.class)
public abstract class ItemModelShaperMixin implements ItemModelShaperAccessor {
    @Shadow
    public abstract BakedModel getItemModel(ItemStack arg);

    @Override
    public BakedModel opentc4$getItemModelTryCache(ItemStack itemStack) {
        var result = getItemModel(itemStack);
        var item = itemStack.getItem();
        if (item instanceof BakedQuadCachedItem cachedItem && cachedItem.shouldCacheBakedQuad()){
            result = new BakedQuadCachedBakedModel(result);
            shapesCache.put(getIndex(item), result);
        }
        return result;
    }
    @Shadow
    @Final
    private Int2ObjectMap<BakedModel> shapesCache;

    @Shadow
    private static int getIndex(Item arg) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

//    @Unique
//    @WrapMethod(
//            method = "getItemModel(Lnet/minecraft/world/item/Item;)Lnet/minecraft/client/resources/model/BakedModel;"
//    )
//    private BakedModel opentc4$cacheableItemBakedModel(Item item, Operation<BakedModel> original) {
//        var result = original.call(item);
//        if (!(result instanceof BakedQuadCachedBakedModel)
//                && item instanceof BakedQuadCachedItem cachedItem
//                && cachedItem.shouldCacheBakedQuad()
//        ) {
//            result = new BakedQuadCachedBakedModel(result);
//            shapesCache.put(getIndex(item), result);
//        }
//        return result;
//    }
}
