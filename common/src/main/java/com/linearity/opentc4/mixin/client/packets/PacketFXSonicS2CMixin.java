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
import thaumcraft.client.fx.migrated.other.FXSonic;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.entities.championmod.abstracts.modifier.IClientTickableChampionModifier;
import thaumcraft.common.lib.network.fx.PacketFXSonicS2C;


@Environment(EnvType.CLIENT)
@Mixin(PacketFXSonicS2C.class)
public abstract class PacketFXSonicS2CMixin extends ThaumcraftBaseS2CMessage {
    @Shadow(remap=false)
    @Final
    private int source;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original) {


        Minecraft mc = Minecraft.getInstance();
        Entity e = mc.level.getEntity(this.source);
        if (e != null) {
            FXSonic fx = new FXSonic(mc.level,
                    e.getX(), e.getY(), e.getZ(),
                    e, 10);
            mc.particleEngine.add(fx);
        }
        original.call(context);

    }
}

