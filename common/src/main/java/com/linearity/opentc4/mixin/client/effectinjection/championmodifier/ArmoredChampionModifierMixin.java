package com.linearity.opentc4.mixin.client.effectinjection.championmodifier;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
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
import thaumcraft.common.entities.championmod.impl.ArmoredChampionModifier;

@Environment(EnvType.CLIENT)
@Mixin(ArmoredChampionModifier.class)
public class ArmoredChampionModifierMixin implements IClientTickableChampionModifier {

    @Override
    public void opentc4$onClientTick(LivingEntity living) {
        var level = living.level();
        if (level.isClientSide()) {
            if (level instanceof ClientLevel clientLevel) {
                var random = living.getRandom();
                if (random.nextInt(4) == 0) {
                    var width = living.getBbWidth();
                    var height = living.getBbHeight();
                    float w = random.nextFloat() * width;
                    float d = random.nextFloat() * height;
                    float h = random.nextFloat() * height;
                    ClientFXUtils.drawGenericParticles(
                            clientLevel,
                            living.getBoundingBox().minX + (double) w,
                            living.getBoundingBox().minY + (double) h,
                            living.getBoundingBox().minZ + (double) d,
                            0.0F, 0.0F, 0.0F,
                            0.9F, 0.9F,
                            0.9F + random.nextFloat() * 0.1F, 0.7F,
                            false,
                            112,
                            9,
                            1,
                            5 + random.nextInt(4), 0, 0.6F + random.nextFloat() * 0.2F
                    );
                }
            }
        }
    }
}

