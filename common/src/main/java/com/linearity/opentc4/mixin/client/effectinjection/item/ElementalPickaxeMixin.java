package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.linearity.opentc4.mixininjections.client.item.ElementalPickaxeItemInjection;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.items.equipment.elemental.ElementalPickaxeItem;

@Environment(EnvType.CLIENT)
@Mixin(ElementalPickaxeItem.class)
public class ElementalPickaxeMixin {
    @WrapMethod(
            method = "startRenderOresAround",
            remap = false
    )
    private static void opentc4$startRenderOresAround(Player player, BlockPos pos, int range, Operation<Void> original){
        ElementalPickaxeItemInjection.startRenderOresAround(player, pos, range);
    }
}
