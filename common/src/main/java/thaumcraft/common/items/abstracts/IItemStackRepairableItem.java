package thaumcraft.common.items.abstracts;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

@InterfaceShouldAttachTo(Item.class)
public interface IItemStackRepairableItem {
    ItemStack getRepairedResult(ItemStack original,ItemStack repairWith);
}
