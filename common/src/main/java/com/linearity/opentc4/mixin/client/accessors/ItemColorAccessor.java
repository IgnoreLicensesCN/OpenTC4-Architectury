package com.linearity.opentc4.mixin.client.accessors;

import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.color.item.ItemColors;
import net.minecraft.core.IdMapper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ItemColors.class)
public interface ItemColorAccessor {
    @Accessor("itemColors")
    IdMapper<ItemColor> opentc4$getInnerColors();
}
