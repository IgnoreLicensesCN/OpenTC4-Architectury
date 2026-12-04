package thaumcraft.common.items.golem.golems.advanced;

import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.IWarpingGear;
import thaumcraft.common.entities.golems.typedgolems.advanced.AdvancedIronGolemEntity;

import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.ADVANCED_IRON_GOLEM;

public class AdvancedIronGolemItem extends AbstractAdvancedGolemItem<AdvancedIronGolemEntity> implements IWarpingGear {

    public AdvancedIronGolemItem() {
        this(new Properties().stacksTo(1));
    }
    public AdvancedIronGolemItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull EntityType<AdvancedIronGolemEntity> getEntityTypeToPlace() {
        return ADVANCED_IRON_GOLEM();
    }

}
