package com.linearity.opentc4.mixin.client.effectinjection.packet;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.architectury.networking.NetworkManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.lib.network.fx.PacketFXWispZapS2C;


@Environment(EnvType.CLIENT)
@Mixin(PacketFXWispZapS2C.class)
public abstract class PacketFXWispZapS2CMixin extends ThaumcraftBaseS2CMessage {
    @Shadow(remap = false)
    @Final
    private int sourceId;

    @Shadow(remap = false)
    @Final
    private int targetId;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original) {

        Minecraft mc = Minecraft.getInstance();
        ClientLevel world = mc.level;
        if (world == null) return;

        Entity source = world.getEntity(sourceId);
        Entity target = world.getEntity(targetId);
        if (source != null && target != null) {
            ClientFXUtils.bolt(world, source, target);
        }
        original.call(context);

    }
}

