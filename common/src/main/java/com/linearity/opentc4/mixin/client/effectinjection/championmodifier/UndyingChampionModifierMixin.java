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
import thaumcraft.common.entities.championmod.impl.UndyingChampionModifier;

@Environment(EnvType.CLIENT)
@Mixin(UndyingChampionModifier.class)
public class UndyingChampionModifierMixin implements IClientTickableChampionModifier {

    @Override
    public void opentc4$onClientTick(LivingEntity living) {
        var level = living.level();
        if (level.isClientSide()) {
            if (level instanceof ClientLevel clientLevel){
                var random = living.getRandom();
                if (random.nextBoolean()) {
                    var width = living.getBbWidth();
                    var height = living.getBbHeight();
                    var boundingBox = living.getBoundingBox();
                    float w = random.nextFloat() * width;
                    float d = random.nextFloat() * width;
                    float h = random.nextFloat() * height;
                    ClientFXUtils.drawGenericParticles(
                            clientLevel,
                            boundingBox.minX + (double)w,
                            boundingBox.minY + (double)h,
                            boundingBox.minZ + (double)d,
                            0.0F, 0.03, 0.0F,
                            random.nextFloat() * 0.1F+0.1F,
                            random.nextFloat() * 0.8F+0.2F,
                            random.nextFloat() * 0.1F+0.1F,
                            0.9F, true, 21, 4, 1,
                            4 + random.nextInt(4),
                            0,
                            0.5F + random.nextFloat() * 0.2F
                    );
                }
            }
        }
    }
}

