package thaumcraft.common.items.abstracts.wandabstraction.focus;

import com.linearity.annotations.Modifiable;
import com.linearity.annotations.ModifiableCopy;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public interface IWandFocusBagItem {
    ItemStack extractStackAtFocusBag(ItemStack bagStack,int slot);
    void insertStackToFocusBag(ItemStack bagStack, @Modifiable /*the count will be modified*/ ItemStack stackToInsert);
    @ModifiableCopy
    List<ItemStack> getStacksWithSlotOrder(ItemStack bagStack);//TODO:Change focus action C2S with packet BaubleSlot and InventorySlot
    int getBagSize(ItemStack bagStack);
}
