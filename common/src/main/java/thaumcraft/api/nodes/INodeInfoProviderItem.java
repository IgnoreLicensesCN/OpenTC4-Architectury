package thaumcraft.api.nodes;

import net.minecraft.world.item.ItemStack;

public interface INodeInfoProviderItem {
    NodeInfo getNodeInfo(ItemStack stack);
}
