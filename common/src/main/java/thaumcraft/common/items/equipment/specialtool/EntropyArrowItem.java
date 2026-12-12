package thaumcraft.common.items.equipment.specialtool;

import thaumcraft.api.aspects.Aspects;

public class EntropyArrowItem extends AspectArrowItem {
    public EntropyArrowItem(Properties properties) {
        super(properties, Aspects.ENTROPY);
    }
    public EntropyArrowItem() {
        this(new Properties());
    }
}
