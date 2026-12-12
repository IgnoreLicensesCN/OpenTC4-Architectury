package thaumcraft.common.entities.championmod.impl;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.common.entities.championmod.ChampionModifier;
import thaumcraft.common.entities.championmod.abstracts.modifier.IAttackListenerChampionModifier;
import thaumcraft.common.lib.resourcelocations.ChampionModifierResourceLocation;

import java.util.UUID;

public class SicklyChampionModifier extends ChampionModifier implements  IAttackListenerChampionModifier {

    public SicklyChampionModifier(UUID uuid, ChampionModifierResourceLocation id) {
        super(uuid, id);
    }



    @Override
    public void championModifierOnAttack(LivingEntity victim,LivingEntity attacker, DamageSource source, float amountNotReduced, float amount) {
        var random = attacker.getRandom();
        if (random.nextFloat() < 0.4F) {
            victim.addEffect(new MobEffectInstance(MobEffects.HUNGER,500));
        }
    }

}
