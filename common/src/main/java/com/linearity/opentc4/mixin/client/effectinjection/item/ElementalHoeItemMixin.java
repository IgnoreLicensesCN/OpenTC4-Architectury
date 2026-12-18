package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.items.equipment.elemental.ElementalHoeItem;

@Environment(EnvType.CLIENT)
@Mixin(ElementalHoeItem.class)
public class ElementalHoeItemMixin {
    @WrapMethod(
            method = "playClientSideHoeEffect",
            remap = false
    )
    private void opentc4$playClientSideHoeEffect(Level level, UseOnContext newUseOnContext, Operation<Void> original) {
        if (level instanceof ClientLevel clientLevel){
            var pos = newUseOnContext.getClickedPos();
            ClientFXUtils.blockSparkle(clientLevel, pos.getX(),pos.getY(),pos.getZ(), 0x803200, 2);
        }
        original.call(level,newUseOnContext);
    }
    @WrapMethod(
            method = "playClientSideBoneMealEffect"
    )
    private static void opentc4$playClientSideBoneMealEffect(Level level, BlockPos pickPos, Operation<Void> original) {

        if (level instanceof ClientLevel clientLevel) {
            ClientFXUtils.blockSparkle(clientLevel, pickPos.getX(), pickPos.getY(), pickPos.getZ(), 0, 2);
        }
    }
}
