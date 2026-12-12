package thaumcraft.common.entities.championmod.impl;

import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.common.entities.championmod.ChampionModifier;
import thaumcraft.common.entities.championmod.abstracts.modifier.IDamageModifierChampionModifier;
import thaumcraft.common.lib.resourcelocations.ChampionModifierResourceLocation;

import java.util.UUID;

public class ArmoredChampionModifier extends ChampionModifier implements IDamageModifierChampionModifier {
    public ArmoredChampionModifier(UUID uuid, ChampionModifierResourceLocation id) {
        super(uuid, id);
    }

    @Override
    public float championModifierOnModifyDamage(LivingEntity victim, DamageSource damageSource, float amount) {
        if (
                !(
                        !(damageSource.is(DamageTypeTags.IS_EXPLOSION)
                                || damageSource.is(DamageTypeTags.IS_FIRE))
                                && damageSource.is(DamageTypeTags.BYPASSES_ARMOR)
                )
        ) {
            float f1 = amount * 19.0F;
            amount = f1 / 25.0F;
        }
        return amount;
    }

}
