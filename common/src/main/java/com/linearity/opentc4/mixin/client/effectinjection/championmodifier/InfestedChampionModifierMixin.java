package com.linearity.opentc4.mixin.client.effectinjection.championmodifier;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.entities.championmod.abstracts.modifier.IClientTickableChampionModifier;
import thaumcraft.common.entities.championmod.impl.InfestedChampionModifier;

@Environment(EnvType.CLIENT)
@Mixin(InfestedChampionModifier.class)
public class InfestedChampionModifierMixin implements IClientTickableChampionModifier {


    @Override
    public void opentc4$onClientTick(LivingEntity living) {
        if (living.getRandom().nextBoolean()) {
            ClientFXUtils.slimeJumpFX(living, 0);
        }
    }
}

