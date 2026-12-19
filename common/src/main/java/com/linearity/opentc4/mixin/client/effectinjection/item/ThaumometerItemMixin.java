package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.linearity.opentc4.mixinattachments.BakedQuadCachedItem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.items.research.ThaumometerItem;
import thaumcraft.common.items.wands.componentbase.ThaumcraftStaffRodItem;

@Environment(EnvType.CLIENT)
@Mixin(ThaumometerItem.class)
public class ThaumometerItemMixin implements BakedQuadCachedItem {
}
