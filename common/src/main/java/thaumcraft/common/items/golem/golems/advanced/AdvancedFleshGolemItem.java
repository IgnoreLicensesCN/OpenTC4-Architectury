
package thaumcraft.common.items.golem.golems.advanced;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.IWarpingGear;
import thaumcraft.common.entities.golems.typedgolems.advanced.AdvancedFleshGolemEntity;

import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.ADVANCED_FLESH_GOLEM;

public class AdvancedFleshGolemItem extends AbstractAdvancedGolemItem<AdvancedFleshGolemEntity> implements IWarpingGear {

    public AdvancedFleshGolemItem() {
        this(new Properties().stacksTo(1));
    }
    public AdvancedFleshGolemItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull EntityType<AdvancedFleshGolemEntity> getEntityTypeToPlace() {
        return ADVANCED_FLESH_GOLEM();
    }

    @Override
    public int getWarp(ItemStack itemstack, @Nullable Entity entityEquipped) {
        return 2;//note that flesh golem owns 1
    }
}
