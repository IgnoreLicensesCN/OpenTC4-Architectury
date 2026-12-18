package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.linearity.opentc4.mixinattachments.BakedQuadCachedItem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.items.wands.componentbase.ThaumcraftWandCapItem;

@Environment(EnvType.CLIENT)
@Mixin(ThaumcraftWandCapItem.class)
public class ThaumcraftWandCapItemMixin implements BakedQuadCachedItem {
}
