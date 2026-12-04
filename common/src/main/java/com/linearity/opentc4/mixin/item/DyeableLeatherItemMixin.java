package com.linearity.opentc4.mixin.item;

import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.api.rendering.ItemColorOwner;

@Mixin(DyeableLeatherItem.class)
public interface DyeableLeatherItemMixin extends ItemColorOwner {
    @Shadow boolean hasCustomColor(ItemStack itemStack);

    @Shadow int getColor(ItemStack itemStack);

    @Override
    @Nullable("when no color set(like you just crafted a leather helmet without a dye)")
    default Integer opentc4$getColorFromItemStack(ItemStack stack) {
        if (!hasCustomColor(stack)) {return null;}
        return getColor(stack);
    }
}
