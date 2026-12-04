package thaumcraft.common.items.golem.golems.advanced;

import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.IWarpingGear;
import thaumcraft.common.entities.golems.typedgolems.advanced.AdvancedClayGolemEntity;

import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.ADVANCED_CLAY_GOLEM;

public class AdvancedClayGolemItem extends AbstractAdvancedGolemItem<AdvancedClayGolemEntity> implements IWarpingGear {

    public AdvancedClayGolemItem() {
        this(new Properties().stacksTo(1));
    }
    public AdvancedClayGolemItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull EntityType<AdvancedClayGolemEntity> getEntityTypeToPlace() {
        return ADVANCED_CLAY_GOLEM();
    }

}
