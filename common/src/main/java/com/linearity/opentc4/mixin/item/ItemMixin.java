package com.linearity.opentc4.mixin.item;

import com.linearity.opentc4.recipeclean.itemmatch.ItemMatcher;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.api.IWarpingGear;
import thaumcraft.common.items.abstracts.IVisDiscountGearItem;
import thaumcraft.common.runicshield.IRunicShieldProviderItem;

import java.util.List;

@Mixin(Item.class)
public abstract class ItemMixin implements ItemMatcher {

    @Shadow
    public abstract ItemStack getDefaultInstance();

    @Inject(
            method = "appendHoverText",
            at = @At("HEAD")
    )
    private void opentc4$appendHoverText(ItemStack itemStack, Level level, List<Component> list, TooltipFlag tooltipFlag, CallbackInfo ci) {
        if (this instanceof IVisDiscountGearItem visDiscountGearItem){
            visDiscountGearItem.addVisDiscountToolTip(itemStack, level, list, tooltipFlag);
        }
        if (this instanceof IRunicShieldProviderItem shieldProvider){
            shieldProvider.addShieldToolTip(itemStack, level, list, tooltipFlag);
        }
        if (this instanceof IWarpingGear warpingGear){
            warpingGear.addWarpTooltip(itemStack, level, list, tooltipFlag);
        }
    }

    @Unique
    private List<ItemStack> opentc4$sample = null;

    @Override
    public @NotNull("empty -> not supported") List<ItemStack> opentc4$getAvailableItemStackSample() {
        if (opentc4$sample == null) {
            opentc4$sample = List.of(this.getDefaultInstance());
        }
        return opentc4$sample;
    }
}
