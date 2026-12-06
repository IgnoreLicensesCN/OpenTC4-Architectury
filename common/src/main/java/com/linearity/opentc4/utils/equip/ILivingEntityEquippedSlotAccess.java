package com.linearity.opentc4.utils.equip;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public interface ILivingEntityEquippedSlotAccess {
    @Nullable("if out of bound " +
            "or no such slot type " +
            "or livingEntity does not have bauble ability but it requires" +
            "or whatever")
    ItemStack getEquippedStack(LivingEntity living);
}
