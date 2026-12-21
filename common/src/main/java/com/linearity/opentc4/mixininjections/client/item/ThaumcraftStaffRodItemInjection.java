package com.linearity.opentc4.mixininjections.client.item;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

@Environment(EnvType.CLIENT)
public class ThaumcraftStaffRodItemInjection {


    public static ResourceLocation opentc4$initComponentModelResourceLocation(Item item, ItemStack stack, ItemStack parentStack, ResourceLocation parentExpectedType) {
        ResourceLocation itemID = item.arch$registryName();
        assert itemID != null;
        return new ResourceLocation(item.arch$registryName().getNamespace(),"models/misc/staff_rods/" + item.arch$registryName().getPath() + "/staff_rod.json");
    }
}
