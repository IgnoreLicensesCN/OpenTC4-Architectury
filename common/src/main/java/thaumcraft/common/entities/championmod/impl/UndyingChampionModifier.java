package thaumcraft.common.entities.championmod.impl;

import net.minecraft.world.entity.LivingEntity;
import thaumcraft.common.entities.championmod.ChampionModifier;
import thaumcraft.common.entities.championmod.abstracts.modifier.ITickableChampionModifier;
import thaumcraft.common.lib.resourcelocations.ChampionModifierResourceLocation;

import java.util.UUID;

public class UndyingChampionModifier extends ChampionModifier implements ITickableChampionModifier {

    public UndyingChampionModifier(UUID uuid, ChampionModifierResourceLocation id) {
        super(uuid, id);
    }



    @Override
    public void onTick(LivingEntity living) {
        if (living.tickCount % 20 == 0) {
            living.heal(1);
        }
    }
}
