package com.linearity.opentc4.mixin.client.packets;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.architectury.networking.NetworkManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.client.fx.migrated.other.FXShieldRunes;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.entities.championmod.abstracts.modifier.IClientTickableChampionModifier;
import thaumcraft.common.lib.network.fx.PacketFXShieldS2C;


@Environment(EnvType.CLIENT)
@Mixin(PacketFXShieldS2C.class)
public abstract class PacketFXShieldS2CMixin extends ThaumcraftBaseS2CMessage {
    @Shadow(remap=false)
    @Final
    private int target;

    @Shadow(remap=false)
    @Final
    private int source;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original) {


        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) return;

        Entity p = mc.level.getEntity(this.source);
        if (p == null) return;

        float pitch = 0.0F;
        float yaw = 0.0F;

        // ---- TARGET >= 0: 有目标实体，计算方向 ----
        if (this.target >= 0) {
            Entity t = mc.level.getEntity(this.target);

            if (t != null) {
                double dx = p.getX() - t.getX();
                double dy = (p.getBoundingBox().minY + p.getBoundingBox().maxY) * 0.5
                        - (t.getBoundingBox().minY + t.getBoundingBox().maxY) * 0.5;
                double dz = p.getZ() - t.getZ();
                double dh = Math.sqrt(dx * dx + dz * dz);

                yaw = (float)(Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
                pitch = (float)(-Math.toDegrees(Math.atan2(dy, dh)));
            } else {
                pitch = 90.0F;
                yaw = 0.0F;
            }

            FXShieldRunes fx = new FXShieldRunes(mc.level, p.getX(), p.getY(), p.getZ(), p, 8, yaw, pitch);
            mc.particleEngine.add(fx);
        }

        else if (this.target == -1) {
            FXShieldRunes fx1 = new FXShieldRunes(mc.level, p.getX(), p.getY(), p.getZ(), p, 8, 0.0F, 90.0F);
            mc.particleEngine.add(fx1);

            FXShieldRunes fx2 = new FXShieldRunes(mc.level, p.getX(), p.getY(), p.getZ(), p, 8, 0.0F, 270.0F);
            mc.particleEngine.add(fx2);
        }

        else if (this.target == -2) {
            FXShieldRunes fx = new FXShieldRunes(mc.level, p.getX(), p.getY(), p.getZ(), p, 8, 0.0F, 270.0F);
            mc.particleEngine.add(fx);
        }

        else if (this.target == -3) {
            FXShieldRunes fx = new FXShieldRunes(mc.level, p.getX(), p.getY(), p.getZ(), p, 8, 0.0F, 90.0F);
            mc.particleEngine.add(fx);
        }
        original.call(context);

    }
}

