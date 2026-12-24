package com.linearity.opentc4.mixin.client.effectinjection.hovertext;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.research.ResearchAndScannedInfo;

import java.util.List;

import static thaumcraft.api.listeners.aspects.item.bonus.ItemBonusAspectCalculator.getBonusAspects;
import static thaumcraft.api.scan.ThaumcraftScannedTypes.ITEM;

@Environment(EnvType.CLIENT)
@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Shadow
    public abstract Item getItem();

    @WrapOperation(
            method = "getTooltipLines",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/Item;appendHoverText(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/level/Level;Ljava/util/List;Lnet/minecraft/world/item/TooltipFlag;)V"
            )
    )
    private void opentc4$appendOwnedAspectHoverText(Item instance, ItemStack arg, Level arg2, List<Component> list, TooltipFlag arg3, Operation<Void> original) {
        var stack = (ItemStack)(Object)this;
        if (Screen.hasShiftDown()){
            var aspects = getBonusAspects(stack, arg2 != null && arg2.isClientSide);
            if (!aspects.isEmpty()
            ){
                if (Minecraft.getInstance().player instanceof Player player
                        && ResearchAndScannedInfo.getFromLiving(player).hasScannedForType(ITEM,this.getItem().arch$registryName())){
                    var result = Component.empty();
                    for (var pair:aspects){
                        var asp = pair.left();
                        var amt = pair.rightInt();
                        result.append(asp.getImageComponentWithMark(String.valueOf(amt)));
                    }
                    list.add(result);
                }else {
                    list.add(Aspect.UNKNOWN.getImageComponent());
                }
            }
        }
        original.call(instance,arg,arg2,list,arg3);
    }
}
