package com.linearity.opentc4.mixin.client.clienttickcontext.entity;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.entities.ThaumcraftEntityEvents;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;
import static thaumcraft.client.renderers.item.ItemStackHeldByEntityFakeField.setHandsItemStackHeldFor;

@Environment(EnvType.CLIENT)
@Mixin(ThaumcraftEntityEvents.TickEvents.class)
public class EntityEventInjection {
    @WrapMethod(
            method = "onLivingTickAfter"
    )
    private static void onLivingTickAfter(LivingEntity living, Operation<Void> original) {
        setHandsItemStackHeldFor(living);
        original.call(living);
    }

}
