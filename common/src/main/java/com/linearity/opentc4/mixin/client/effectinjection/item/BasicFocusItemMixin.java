package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.linearity.opentc4.mixinattachments.BakedQuadCachedItem;
import com.linearity.opentc4.mixininjections.client.item.BasicFocusItemInjection;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import thaumcraft.common.items.abstracts.IRenderableComponentItem;
import thaumcraft.common.items.wands.foci.BasicFocusItem;

@Environment(EnvType.CLIENT)
@Mixin(BasicFocusItem.class)
public class BasicFocusItemMixin implements BakedQuadCachedItem, IRenderableComponentItem {

    @Unique
    private ResourceLocation opentc4$modelResLoc = null;

    @Override
    public ResourceLocation opentc4$initComponentModelResourceLocation(ItemStack stack,ItemStack parentStack,ResourceLocation parentExpectedType) {
        var item = (Item)(Object)this;
        return BasicFocusItemInjection.opentc4$initComponentModelResourceLocation(item,stack,parentStack,parentExpectedType);
    }

    @Override
    public final ResourceLocation opentc4$getComponentModelResourceLocation(ItemStack stack,ItemStack parentStack,ResourceLocation parentExpectedType) {
        if (opentc4$modelResLoc == null) {
            opentc4$modelResLoc = opentc4$initComponentModelResourceLocation(stack, parentStack,parentExpectedType);
        }
        return opentc4$modelResLoc;
    }

}
