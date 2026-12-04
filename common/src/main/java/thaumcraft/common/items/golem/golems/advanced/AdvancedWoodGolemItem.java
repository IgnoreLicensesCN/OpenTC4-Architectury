package thaumcraft.common.items.golem.golems.advanced;

import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.IWarpingGear;
import thaumcraft.common.entities.golems.typedgolems.advanced.AdvancedWoodGolemEntity;

import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.ADVANCED_WOOD_GOLEM;

public class AdvancedWoodGolemItem extends AbstractAdvancedGolemItem<AdvancedWoodGolemEntity> implements IWarpingGear {

    public AdvancedWoodGolemItem() {
        this(new Properties().stacksTo(1));
    }
    public AdvancedWoodGolemItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull EntityType<AdvancedWoodGolemEntity> getEntityTypeToPlace() {
        return ADVANCED_WOOD_GOLEM();
    }

}
