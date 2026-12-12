package thaumcraft.common.items.misc;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.IWarpingGear;

//renderer only
public class CompassStoneItem extends Item implements IWarpingGear {
    public CompassStoneItem(Properties properties) {
        super(properties);
    }
    public CompassStoneItem() {
        this(new Properties().rarity(Rarity.RARE));
    }

    @Override
    public int getWarp(ItemStack itemstack, @Nullable Entity entityEquipped) {
        return 1;
    }

    
}
