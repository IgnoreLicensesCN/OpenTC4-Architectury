package thaumcraft.common.items.misc;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.IWarpingGear;

import java.util.List;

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

    @Override
    public void appendHoverText(ItemStack itemStack, @Nullable Level level, List<Component> list, TooltipFlag tooltipFlag) {
        super.appendHoverText(itemStack, level, list, tooltipFlag);
        addWarpTooltip(itemStack, level, list, tooltipFlag);
    }
}
