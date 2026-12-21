package com.linearity.opentc4.mixin.client.effectinjection.championmodifier;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.fx.migrated.particles.FXSpark;
import thaumcraft.common.entities.championmod.abstracts.modifier.IClientTickableChampionModifier;
import thaumcraft.common.entities.championmod.impl.BoldChampionModifier;

@Environment(EnvType.CLIENT)
@Mixin(BoldChampionModifier.class)
public class BoldChampionModifierMixin implements IClientTickableChampionModifier {

    @Override
    public void opentc4$onClientTick(LivingEntity living) {
        if (living.level().isClientSide()) {
            if (living.level() instanceof ClientLevel clientLevel){
                var random = living.getRandom();
                if (!random.nextBoolean()) {
                    var width = living.getBbWidth();
                    var height = living.getBbHeight();
                    float w = random.nextFloat() * width;
                    float d = random.nextFloat() * width;
                    float h = random.nextFloat() * height / 3.0F;
                    FXSpark ef = new FXSpark
                            (clientLevel,
                                    living.getBoundingBox().minX + (double)w,
                                    living.getBoundingBox().minY + (double)h,
                                    living.getBoundingBox().minZ + (double)d, 0.2F);
                    ef.setRGBColorF(0.3F - random.nextFloat() * 0.1F, 0.0F, 0.8F + random.nextFloat() * 0.2F);
                    Minecraft.getInstance().particleEngine.add(ef);

                }
            }
        }
    }
}
