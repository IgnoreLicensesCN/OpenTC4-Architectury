package com.linearity.opentc4.fabric.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.SwordItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import thaumcraft.common.items.abstracts.ISwordLikeItem;

@Mixin(Player.class)
public class PlayerMixin {
    @WrapOperation(
            method = "attack",
            constant = @Constant(classValue = SwordItem.class)
    )
    private boolean opentc4$bypassInstanceOfCheck(Object object, Operation<Boolean> original) {
        return original.call(object) || object instanceof ISwordLikeItem;
    }
}
