package thaumcraft.common.items.equipment.specialtool;

import thaumcraft.api.aspects.Aspects;

//TODO:[maybe wont finished]dispense behavior
public class EarthArrowItem extends AspectArrowItem {
    public EarthArrowItem(Properties properties) {
        super(properties, Aspects.EARTH);
    }
    public EarthArrowItem() {
        this(new Properties());
    }
}
