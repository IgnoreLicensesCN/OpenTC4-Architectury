package thaumcraft.common.entities.championmod.impl;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import thaumcraft.common.entities.championmod.ChampionModifier;
import thaumcraft.common.lib.resourcelocations.ChampionModifierResourceLocation;

import java.util.UUID;

import static net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.MULTIPLY_BASE;
public class BoldChampionModifier extends ChampionModifier  {
    public BoldChampionModifier(UUID uuid, ChampionModifierResourceLocation id) {
        super(uuid, id);
    }

    public static final UUID BOLD_BUFF_MODIFIER_UUID = UUID.fromString("4b1edd33-caa9-47ae-a702-d86c05701037");

    public static AttributeModifier getNewBoldBuffModifier() {
        return new AttributeModifier(BOLD_BUFF_MODIFIER_UUID, "Bold speed boost", 0.3, MULTIPLY_BASE);
    }
    @Override
    public void attachToEntity(LivingEntity living) {
        super.attachToEntity(living);

        var attr = living.getAttribute(Attributes.MOVEMENT_SPEED);
        if (attr == null) {
            return;
        }
        attr.removeModifier(BOLD_BUFF_MODIFIER_UUID);
        attr.addPermanentModifier(getNewBoldBuffModifier());
    }

    @Override
    public void detachFromEntity(LivingEntity living) {
        super.detachFromEntity(living);
        var attr = living.getAttribute(Attributes.MOVEMENT_SPEED);
        if (attr == null) {
            return;
        }
        attr.removeModifier(BOLD_BUFF_MODIFIER_UUID);
    }
}
