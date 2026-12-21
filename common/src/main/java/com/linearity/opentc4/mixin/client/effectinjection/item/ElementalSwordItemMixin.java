package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.linearity.opentc4.mixininjections.client.item.ElementalSwordItemInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.items.equipment.elemental.ElementalSwordItem;

@Environment(EnvType.CLIENT)
@Mixin(ElementalSwordItem.class)
public class ElementalSwordItemMixin {
    @Inject(
            method = "elementalSwordPlayEffect",
            at = @At("HEAD"),
            remap = false
    )
    private static void opentc4$elementalSwordPlayEffect(Level level, LivingEntity user, CallbackInfo ci) {
        ElementalSwordItemInjection.opentc4$elementalSwordPlayEffect(level, user, ci);
    }
}
