package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.linearity.opentc4.utils.vanilla1710.MathHelper;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.items.equipment.elemental.ElementalSwordItem;

@Environment(EnvType.CLIENT)
@Mixin(ElementalSwordItem.class)
public class ElementalSwordItemMixin {
    @Inject(
            method = "elementalSwordPlayEffect",
            at = @At("HEAD"),
            remap = false
    )
    private static void opentc4$elementalSwordPlayEffect(Level level, LivingEntity user, CallbackInfo ci) {
        if (level instanceof ClientLevel clientLevel){
            var boundingBoxMinY = user.getBoundingBox().minY;
            int miny = (int) (boundingBoxMinY/* - (double) 2.0F*/);
//            if (user.onGround()) {
//                miny = MathHelper.floor_double(boundingBoxMinY);
//            }

            for (int a = 0; a < 5; ++a) {
                ClientFXUtils.smokeSpiral(clientLevel,
                        user.position().x,
                        boundingBoxMinY + (double) (user.getEyeHeight() / 2.0F),
                        user.position().z, 1.5F,
                        user.level().random.nextInt(360),
                        miny,
                        0xdddddd);
            }

            if (user.onGround()) {
                float r1 = user.level().random.nextFloat() * 360.0F;
                float mx = -MathHelper.sin(r1 / 180.0F * (float) Math.PI) / 5.0F;
                float mz = MathHelper.cos(r1 / 180.0F * (float) Math.PI) / 5.0F;
                user.level().addParticle(ParticleTypes.SMOKE, user.position().x, boundingBoxMinY + (double) 0.1F, user.position().z, mx, 0.0F, mz);
            }
        }
    }
}
