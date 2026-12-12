package thaumcraft.common.items.equipment.specialtool;

import thaumcraft.api.aspects.Aspects;

public class FireArrowItem extends AspectArrowItem {
    public FireArrowItem(Properties properties) {
        super(properties, Aspects.FIRE);
    }
    public FireArrowItem() {
        this(new Properties());
    }

}
