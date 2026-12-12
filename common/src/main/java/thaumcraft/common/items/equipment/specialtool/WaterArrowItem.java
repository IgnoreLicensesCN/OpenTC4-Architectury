package thaumcraft.common.items.equipment.specialtool;

import thaumcraft.api.aspects.Aspects;

public class WaterArrowItem extends AspectArrowItem {
    public WaterArrowItem(Properties properties) {
        super(properties, Aspects.WATER);
    }
    public WaterArrowItem() {
        this(new Properties());
    }
}
