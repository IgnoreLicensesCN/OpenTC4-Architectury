package thaumcraft.common.items.abstracts;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

@InterfaceShouldAttachTo(Item.class)
public interface IItemStackRepairableItem {
    @NotNull ItemStack getRepairedResult(ItemStack original, ItemStack repairWith);
}
