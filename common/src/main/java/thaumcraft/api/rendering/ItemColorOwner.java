package thaumcraft.api.rendering;

import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

//TODO:Leather Armor color and other vanilla things and tc4 dye-able
public interface ItemColorOwner {
    @Nullable("when no color set(like you just crafted a leather helmet without a dye)") Integer opentc4$getColorFromItemStack(ItemStack stack);
}
