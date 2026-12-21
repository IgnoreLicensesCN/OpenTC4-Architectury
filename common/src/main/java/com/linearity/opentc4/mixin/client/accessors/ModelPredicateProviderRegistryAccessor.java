package com.linearity.opentc4.mixin.client.accessors;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.item.ClampedItemPropertyFunction;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static thaumcraft.common.blocks.ThaumcraftBlockAndItemColors.registerModelPredicateProviders;

@Mixin(ItemProperties.class)
public interface ModelPredicateProviderRegistryAccessor {
    @Invoker("register")
    static void opentc4$register(Item item, ResourceLocation resourceLocation, ClampedItemPropertyFunction clampedItemPropertyFunction) {
        throw new AssertionError("how did we get here?");
    }
    @Environment(EnvType.CLIENT)
    @Mixin(ItemProperties.class)
    public static class ItemPropertiesMixin{
        @Inject(
                method = "<clinit>",
                at = @At("TAIL")
        )
        private static void opentc4$clinitHook(CallbackInfo ci){
            registerModelPredicateProviders();
        }
    }
}