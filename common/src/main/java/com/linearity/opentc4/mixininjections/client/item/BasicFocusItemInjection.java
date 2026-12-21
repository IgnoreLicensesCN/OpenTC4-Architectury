package com.linearity.opentc4.mixininjections.client.item;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

@Environment(EnvType.CLIENT)
public class BasicFocusItemInjection {

    public static ResourceLocation opentc4$initComponentModelResourceLocation(Item item,ItemStack stack, ItemStack parentStack, ResourceLocation parentExpectedType) {
        ResourceLocation itemID = item.arch$registryName();
        assert itemID != null;
        return new ResourceLocation(itemID.getNamespace(),"models/misc/wand_focus/" + itemID.getPath() + "/wand_focus.json");
    }
}
