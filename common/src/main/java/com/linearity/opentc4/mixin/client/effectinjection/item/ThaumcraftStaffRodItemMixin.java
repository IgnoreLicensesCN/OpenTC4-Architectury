package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.linearity.opentc4.mixinattachments.BakedQuadCachedItem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import thaumcraft.common.items.abstracts.IRenderableComponentItem;
import thaumcraft.common.items.wands.componentbase.ThaumcraftStaffRodItem;

@Environment(EnvType.CLIENT)
@Mixin(ThaumcraftStaffRodItem.class)
public class ThaumcraftStaffRodItemMixin implements BakedQuadCachedItem, IRenderableComponentItem {

    @Unique
    private ResourceLocation opentc4$staffRodModelResLoc = null;

    @Override
    public ResourceLocation opentc4$initComponentModelResourceLocation(ItemStack stack, ItemStack parentStack,ResourceLocation parentExpectedType) {
        var item = (Item)(Object)this;
        return new ResourceLocation(item.arch$registryName().getNamespace(),"models/misc/staff_rods/" + item.arch$registryName().getPath() + "/staff_rod.json");
    }

    @Override
    public final ResourceLocation opentc4$getComponentModelResourceLocation(ItemStack stack,ItemStack parentStack,ResourceLocation parentExpectedType) {
        if (opentc4$staffRodModelResLoc == null) {
            opentc4$staffRodModelResLoc = opentc4$initComponentModelResourceLocation(stack, parentStack,parentExpectedType);
        }
        return opentc4$staffRodModelResLoc;
    }
}