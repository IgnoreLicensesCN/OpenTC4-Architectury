package com.linearity.opentc4.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.color.item.ItemColors;
import net.minecraft.core.IdMapper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import static thaumcraft.common.blocks.ThaumcraftBlockAndItemColors.handleItemColors;

@Mixin(ItemColors.class)
public class ItemColorMixin {
    @WrapMethod(
            method = "createDefault"
    )
    private static ItemColors createDefault(BlockColors blockColors, Operation<ItemColors> original) {
        var result = original.call(blockColors);
        handleItemColors(result,blockColors);
        return result;
    }
}
