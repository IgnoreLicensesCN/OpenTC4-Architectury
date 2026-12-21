package com.linearity.opentc4.mixin.client.effectinjection.hovertext;

import com.linearity.opentc4.OpenTC4CommonProxy;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.api.wands.WandUtils;

import java.util.List;

@Environment(EnvType.CLIENT)
@Mixin(WandUtils.class)
public class WandUtilsMixin {
    @WrapMethod(
            method = "appendWandHoverText"
    )
    private static void opentc4$appendWandHoverText(Item wandItem, ItemStack wandStack, @Nullable Level level, List<Component> list, TooltipFlag flag, LivingEntity livingEntity,boolean keyShiftDown, Operation<Void> original){
        if (livingEntity == null){
            livingEntity = OpenTC4CommonProxy.INSTANCE.getLocalPlayer();
        }
        keyShiftDown = Minecraft.getInstance().options.keyShift.isDown();
        original.call(wandItem, wandStack, level, list, flag, livingEntity,keyShiftDown);
    }
}
