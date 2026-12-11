package com.linearity.opentc4.mixin.client.render;

import com.linearity.opentc4.mixinattachments.ItemCooldownOwnerEntity;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.item.ClampedItemPropertyFunction;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ItemProperties.class)
public class ItemPropertiesMixin {

    @WrapMethod(
            method = "registerGeneric"
    )
    private static ClampedItemPropertyFunction opentc4$modifyCooldownProperty(ResourceLocation resourceLocation, ClampedItemPropertyFunction before, Operation<ClampedItemPropertyFunction> original){
        if (resourceLocation.getPath().equals("cooldown")) {
            ClampedItemPropertyFunction replaceWith = ((itemStack, clientLevel, livingEntity, i) -> {
                if (livingEntity instanceof ItemCooldownOwnerEntity cooldownOwner){
                    return cooldownOwner.opentc4$getItemCooldowns().getCooldownPercent(itemStack.getItem(),0);
                }
                return before.unclampedCall(itemStack,clientLevel,livingEntity,i);
            });
            return original.call(resourceLocation,replaceWith);
        }
        return original.call(resourceLocation,before);
    }
}
