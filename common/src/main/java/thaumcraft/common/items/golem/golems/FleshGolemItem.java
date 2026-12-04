package thaumcraft.common.items.golem.golems;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.IWarpingGear;
import thaumcraft.common.entities.golems.typedgolems.FleshGolemEntity;

import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.FLESH_GOLEM;

public class FleshGolemItem extends BaseGolemPlacerItem<FleshGolemEntity> implements IWarpingGear {

    public FleshGolemItem() {
        this(new Properties().stacksTo(1));
    }
    public FleshGolemItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull EntityType<FleshGolemEntity> getEntityTypeToPlace() {
        return FLESH_GOLEM();
    }

    @Override
    public int getWarp(ItemStack itemstack, @Nullable Entity entityEquipped) {
        return 1;
    }
}
