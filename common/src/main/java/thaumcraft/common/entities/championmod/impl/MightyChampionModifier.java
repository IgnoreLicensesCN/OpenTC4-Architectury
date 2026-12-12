package thaumcraft.common.entities.championmod.impl;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import thaumcraft.common.entities.championmod.ChampionModifier;
import thaumcraft.common.lib.resourcelocations.ChampionModifierResourceLocation;

import java.util.UUID;

import static net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.MULTIPLY_TOTAL;

public class MightyChampionModifier extends ChampionModifier{
    public MightyChampionModifier(UUID uuid, ChampionModifierResourceLocation id) {
        super(uuid, id);
    }

    public static final UUID MIGHTY_BUFF_MODIFIER_UUID = UUID.fromString("7163897f-07f5-49b3-9ce4-b74beb83d2d3");

    public static AttributeModifier getNewMightyBuffModifier() {
        return new AttributeModifier(MIGHTY_BUFF_MODIFIER_UUID, "Mighty damage boost", 3.0F, MULTIPLY_TOTAL);
    }
    @Override
    public void attachToEntity(LivingEntity living) {
        super.attachToEntity(living);

        var attr = living.getAttribute(Attributes.ATTACK_DAMAGE);
        if (attr == null) {
            return;
        }
        attr.removeModifier(MIGHTY_BUFF_MODIFIER_UUID);
        attr.addPermanentModifier(getNewMightyBuffModifier());
    }

    @Override
    public void detachFromEntity(LivingEntity living) {
        super.detachFromEntity(living);
        var attr = living.getAttribute(Attributes.ATTACK_DAMAGE);
        if (attr == null) {
            return;
        }
        attr.removeModifier(MIGHTY_BUFF_MODIFIER_UUID);
    }

}
