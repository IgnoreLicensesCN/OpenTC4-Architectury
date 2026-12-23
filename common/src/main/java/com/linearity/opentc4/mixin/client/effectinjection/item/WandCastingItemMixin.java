package com.linearity.opentc4.mixin.client.effectinjection.item;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.renderers.IKeepItemStackOnHandRenderUpdateItem;
import thaumcraft.common.items.wands.wandtypes.WandCastingItem;

@Environment(EnvType.CLIENT)
@Mixin(WandCastingItem.class)
public class WandCastingItemMixin implements IKeepItemStackOnHandRenderUpdateItem {
}
