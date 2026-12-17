package com.linearity.opentc4.mixin.client.entity;

import com.linearity.opentc4.mixinattachments.SelfWeakReferenceOwner;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.renderers.item.ThaumometerItemRenderer;
import thaumcraft.common.entities.ThaumcraftEntityEvents;

import java.lang.ref.WeakReference;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;

@Environment(EnvType.CLIENT)
@Mixin(ThaumcraftEntityEvents.TickEvents.class)
public class EntityEventInjection {
    @WrapMethod(
            method = "onLivingTickAfter"
    )
    private static void onLivingTickAfter(LivingEntity living, Operation<Void> original) {
        var mainHand = living.getMainHandItem();
        var offHand = living.getOffhandItem();
        var ref = (WeakReference<LivingEntity>) ((SelfWeakReferenceOwner) living).opentc4$getSelfWeakRef();
        if (!mainHand.isEmpty()){
            var fakeField = opentc4$getOrCreateCachedObjectFrom(mainHand, ThaumometerItemRenderer.ItemStackHeldByEntityFakeField.class, ThaumometerItemRenderer.ItemStackHeldByEntityFakeField::new);
            if (fakeField.holderRef.get() != living){
                fakeField.holderRef = ref;
            }
        }
        if (!offHand.isEmpty()){
            var fakeField = opentc4$getOrCreateCachedObjectFrom(offHand, ThaumometerItemRenderer.ItemStackHeldByEntityFakeField.class, ThaumometerItemRenderer.ItemStackHeldByEntityFakeField::new);
            if (fakeField.holderRef.get() != living){
                fakeField.holderRef = ref;
            }
        }
    }

}
