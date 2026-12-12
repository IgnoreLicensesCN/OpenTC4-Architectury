package thaumcraft.common.items.equipment.specialtool;

import thaumcraft.api.aspects.Aspects;

public class OrderArrowItem extends AspectArrowItem {
    public OrderArrowItem(Properties properties) {
        super(properties, Aspects.ORDER);
    }
    public OrderArrowItem() {
        this(new Properties());
    }
}
