package com.linearity.opentc4.mixinattachments;


import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemStack;

public interface ItemModelShaperAccessor {
    BakedModel opentc4$getItemModelTryCache(ItemStack itemStack);
}
