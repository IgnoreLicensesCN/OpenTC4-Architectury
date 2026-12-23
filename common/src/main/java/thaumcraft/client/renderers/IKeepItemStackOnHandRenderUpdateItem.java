package thaumcraft.client.renderers;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.item.ItemStack;

@Environment(EnvType.CLIENT)
public interface IKeepItemStackOnHandRenderUpdateItem {
    default boolean shouldKeepItemStackOnHandRenderUpdate(ItemStack stack){
        return true;
    };
}
