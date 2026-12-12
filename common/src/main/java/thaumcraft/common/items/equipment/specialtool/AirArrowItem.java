package thaumcraft.common.items.equipment.specialtool;

import thaumcraft.api.aspects.Aspects;

public class AirArrowItem extends AspectArrowItem {
    public AirArrowItem(Properties properties) {
        super(properties, Aspects.AIR);
    }
    public AirArrowItem() {
        this(new Properties());
    }
}
