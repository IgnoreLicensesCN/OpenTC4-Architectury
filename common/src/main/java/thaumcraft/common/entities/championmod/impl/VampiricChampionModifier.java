package thaumcraft.common.entities.championmod.impl;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.common.entities.championmod.ChampionModifier;
import thaumcraft.common.entities.championmod.abstracts.modifier.IAttackListenerChampionModifier;
import thaumcraft.common.lib.resourcelocations.ChampionModifierResourceLocation;

import java.util.UUID;

public class VampiricChampionModifier extends ChampionModifier implements IAttackListenerChampionModifier {

    public VampiricChampionModifier(UUID uuid, ChampionModifierResourceLocation id) {
        super(uuid, id);
    }


    @Override
    public void championModifierOnAttack(LivingEntity victim,LivingEntity attacker, DamageSource source, float amountNotReduced, float amount) {
        var random = attacker.getRandom();
        if (random.nextFloat() < 0.4F) {
            attacker.heal(Math.max(2,amount/2.F));
        }
    }

}
