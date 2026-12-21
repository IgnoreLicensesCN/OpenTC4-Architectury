package com.linearity.opentc4.mixin.client.effectinjection.packet;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.architectury.networking.NetworkManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.lib.network.fx.PacketFXEssentiaSourceS2C;


@Environment(EnvType.CLIENT)
@Mixin(PacketFXEssentiaSourceS2C.class)
public abstract class PacketFXEssentiaSourceS2CMixin extends ThaumcraftBaseS2CMessage {
    @Shadow(remap=false)
    @Final
    private int x;

    @Shadow(remap=false)
    @Final
    private byte dx;

    @Shadow(remap=false)
    @Final
    private int y;

    @Shadow(remap=false)
    @Final
    private int z;

    @Shadow(remap=false)
    @Final
    private byte dy;

    @Shadow(remap=false)
    @Final
    private byte dz;

    @Shadow(remap=false)
    @Final
    private byte mod;

    @Shadow(remap=false)
    @Final
    private int color;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original) {


        int tx = this.x - this.dx;
        int ty = this.y - this.dy;
        int tz = this.z - this.dz;
        var level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }

        ClientFXUtils.essentiaTrailFx(level, tx, ty, tz, x, y + mod, z, color);

        original.call(context);

    }
}

