package thaumcraft.common.items.golem.golems.advanced;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.IWarpingGear;
import thaumcraft.common.entities.golems.BaseGolemEntity;
import thaumcraft.common.entities.golems.typedgolems.advanced.AdvancedWoodGolemEntity;
import thaumcraft.common.items.golem.golems.BaseGolemPlacerItem;

public abstract class AbstractAdvancedGolemItem<E extends BaseGolemEntity> extends BaseGolemPlacerItem<E> implements IWarpingGear {
    public AbstractAdvancedGolemItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getWarp(ItemStack itemstack, @Nullable Entity entityEquipped) {
        return 1;
    }
}
