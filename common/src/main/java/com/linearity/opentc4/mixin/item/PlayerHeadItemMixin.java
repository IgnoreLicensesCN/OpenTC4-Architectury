package com.linearity.opentc4.mixin.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PlayerHeadItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.listeners.aspects.item.bonus.IBonusAspectOwnerItem;

import static thaumcraft.api.listeners.aspects.item.bonus.consts.BonusTagForItemListeners.getBonusAspectsForPlayerHead;

@Mixin(PlayerHeadItem.class)
public class PlayerHeadItemMixin implements IBonusAspectOwnerItem<Aspect> {
    @Override
    public @Unmodifiable @NotNull AspectList<Aspect> opentc4$getOwningBonusAspects(ItemStack stack) {
        return getBonusAspectsForPlayerHead(stack);
    }

}
