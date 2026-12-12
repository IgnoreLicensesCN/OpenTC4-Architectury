package thaumcraft.common.items.equipment.armor.cultist;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.Rarity;
import thaumcraft.common.runicshield.IAugmentationRunicShieldProviderItem;

public class CultistLeaderPlateArmorItem extends ArmorItem implements IAugmentationRunicShieldProviderItem {
    public CultistLeaderPlateArmorItem(ArmorMaterial armorMaterial, Type type, Properties properties) {
        super(armorMaterial, type, properties);
    }
    public CultistLeaderPlateArmorItem(Type type) {
        this(ArmorMaterials.IRON, type, new Properties().stacksTo(1).rarity(Rarity.RARE));
    }

}
