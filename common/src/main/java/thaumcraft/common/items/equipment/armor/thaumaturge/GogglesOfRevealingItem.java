package thaumcraft.common.items.equipment.armor.thaumaturge;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.items.ThaumcraftToolAndArmorMaterial;
import thaumcraft.common.items.abstracts.IVisDiscountGearItem;
import thaumcraft.common.items.abstracts.armorcomponents.IGogglesComponent;
import thaumcraft.common.runicshield.IAugmentationRunicShieldProviderItem;

public class GogglesOfRevealingItem extends ArmorItem implements IVisDiscountGearItem, IGogglesComponent, IAugmentationRunicShieldProviderItem {
    public GogglesOfRevealingItem(ArmorMaterial armorMaterial, Properties properties) {
        super(armorMaterial, Type.HELMET, properties);
    }
    public GogglesOfRevealingItem() {
        this(ThaumcraftToolAndArmorMaterial.SPECIAL,
                new Properties().durability(350).rarity(Rarity.RARE)
        );
    }

    @Override
    public int getVisCostPercentDecrease(ItemStack stack, @Nullable LivingEntity living, @Nullable Aspect aspect) {
        return 5;
    }


    @Override
    public @NotNull EquipmentSlot getEquipmentSlot() {
        return EquipmentSlot.HEAD;
    }
}
