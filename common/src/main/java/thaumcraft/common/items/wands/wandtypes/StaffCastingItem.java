package thaumcraft.common.items.wands.wandtypes;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class StaffCastingItem extends WandCastingItem  {
    public StaffCastingItem() {
        super();
    }

    @Override
    public boolean canInsertIntoArcaneCraftingTable(ItemStack wandStack) {
        return false;
    }

    @Override
    public Component getComponentName() {
        return Component.translatable("item.Wand.staff.obj");
    }

    private static final ImmutableMultimap<Attribute, AttributeModifier> MODIFIER;
    static {
        var builder = ImmutableMultimap.<Attribute, AttributeModifier>builder();
        builder.put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Weapon modifier", 6.0, AttributeModifier.Operation.ADDITION));
        builder.put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Weapon modifier", -3, AttributeModifier.Operation.ADDITION));
        MODIFIER = builder.build();
    }

    @Override
    public @NotNull Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot equipmentSlot) {
        if (!equipmentSlot.equals(EquipmentSlot.MAINHAND)) {
            return ImmutableMultimap.of();
        }
        return MODIFIER;
    }


}
