package thaumcraft.common.entities.championmod.impl;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.common.entities.championmod.ChampionModifier;
import thaumcraft.common.entities.championmod.abstracts.modifier.IDamageListenerChampionModifier;
import thaumcraft.common.lib.resourcelocations.ChampionModifierResourceLocation;

import java.util.UUID;

public class SpineChampionModifier extends ChampionModifier implements IDamageListenerChampionModifier {
    public SpineChampionModifier(UUID uuid, ChampionModifierResourceLocation id) {
        super(uuid, id);
    }

    @Override
    public void championModifierOnDamage(LivingEntity victim, DamageSource source, float amountNotReduced, float amount) {
        var target = source.getEntity();
        if (target instanceof LivingEntity && !source.is(DamageTypes.THORNS)) {
            target.hurt(target.level().damageSources().thorns(victim), (float)(1 + victim.getRandom().nextInt(3)));
            target.playSound(SoundEvents.THORNS_HIT, 0.5F, 1.0F);
        }
    }

}
