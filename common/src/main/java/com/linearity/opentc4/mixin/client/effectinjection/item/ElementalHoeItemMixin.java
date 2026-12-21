package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.linearity.opentc4.mixininjections.client.item.ElementalHoeItemInjection;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.items.equipment.elemental.ElementalHoeItem;

@Environment(EnvType.CLIENT)
@Mixin(ElementalHoeItem.class)
public class ElementalHoeItemMixin {
    @WrapMethod(
            method = "playClientSideHoeEffect",
            remap = false
    )
    private void opentc4$playClientSideHoeEffect(Level level, UseOnContext newUseOnContext, Operation<Void> original) {
        ElementalHoeItemInjection.opentc4$playClientSideHoeEffect(level,newUseOnContext,original);
    }
    @WrapMethod(
            method = "playClientSideBoneMealEffect",
            remap = false
    )
    private static void opentc4$playClientSideBoneMealEffect(Level level, BlockPos pickPos, Operation<Void> original) {
        ElementalHoeItemInjection.opentc4$playClientSideBoneMealEffect(level, pickPos, original);
    }
}
