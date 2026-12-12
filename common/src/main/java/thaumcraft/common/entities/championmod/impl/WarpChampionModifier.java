package thaumcraft.common.entities.championmod.impl;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.api.warp.WarpInfo;
import thaumcraft.common.entities.championmod.ChampionModifier;
import thaumcraft.common.entities.championmod.abstracts.modifier.IAttackListenerChampionModifier;
import thaumcraft.common.lib.resourcelocations.ChampionModifierResourceLocation;

import java.util.UUID;

public class WarpChampionModifier extends ChampionModifier implements IAttackListenerChampionModifier {

    public WarpChampionModifier(UUID uuid, ChampionModifierResourceLocation id) {
        super(uuid, id);
    }

    @Override
    public void championModifierOnAttack(LivingEntity victim,LivingEntity attacker, DamageSource source, float amountNotReduced, float amount) {
        var random = attacker.getRandom();
        if (random.nextFloat() < 0.33F) {
            var warpInfo = WarpInfo.getFromLivingEntity(victim);
            if (warpInfo != null) {
                warpInfo.addTempWarpAndSync(victim,1 + random.nextInt(3));
            }
        }
    }
}
