package thaumcraft.common.items.golem.golems.advanced;

import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.IWarpingGear;
import thaumcraft.common.entities.golems.typedgolems.advanced.AdvancedThaumiumGolemEntity;

import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.ADVANCED_THAUMIUM_GOLEM;

public class AdvancedThaumiumGolemItem extends AbstractAdvancedGolemItem<AdvancedThaumiumGolemEntity> implements IWarpingGear {

    public AdvancedThaumiumGolemItem() {
        this(new Properties().stacksTo(1));
    }
    public AdvancedThaumiumGolemItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull EntityType<AdvancedThaumiumGolemEntity> getEntityTypeToPlace() {
        return ADVANCED_THAUMIUM_GOLEM();
    }

}
