package thaumcraft.common.items.equipment.armor.thaumaturge;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import thaumcraft.common.runicshield.IAugmentationRunicShieldProviderItem;

public class ThaumiumArmorItem extends ArmorItem implements IAugmentationRunicShieldProviderItem {
    public ThaumiumArmorItem(ArmorMaterial armorMaterial, Type type, Properties properties) {
        super(armorMaterial, type, properties);
    }


}
