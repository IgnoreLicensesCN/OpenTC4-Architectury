package thaumcraft.api.aspects;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

@InterfaceShouldAttachTo(Item.class)
public interface IAspectDyeableItem {
    @NotNull("could be empty") ItemStack getAspectDyedResult(ItemStack original,Aspect dyeWith);
}
