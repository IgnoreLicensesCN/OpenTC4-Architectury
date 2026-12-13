package com.linearity.opentc4.mixin.client.packets;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.architectury.networking.NetworkManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.entities.championmod.abstracts.modifier.IClientTickableChampionModifier;
import thaumcraft.common.lib.network.fx.PacketFXBlockZapS2C;

import static thaumcraft.common.ThaumcraftSounds.ZAP;


@Environment(EnvType.CLIENT)
@Mixin(PacketFXBlockZapS2C.class)
public abstract class PacketFXBlockZapS2CMixin extends ThaumcraftBaseS2CMessage {
    @Shadow(remap=false)
    @Final
    private float x;

    @Shadow(remap=false)
    @Final
    private float y;

    @Shadow(remap=false)
    @Final
    private float z;

    @Shadow(remap=false)
    @Final
    private float dx;

    @Shadow(remap=false)
    @Final
    private float dy;

    @Shadow(remap=false)
    @Final
    private float dz;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original) {

        var world = Minecraft.getInstance().level;
        if (world == null) return;

        // bolt effect
        ClientFXUtils.nodeBolt(world, this.x, y, z, dx, dy, dz);

        // play sound
        world.playLocalSound(
                x, y, z,
                ZAP,      // 推荐提前做 SoundEvent
                SoundSource.BLOCKS,
                0.1F,
                1.0F + world.random.nextFloat() * 0.2F,
                false
        );

        original.call(context);

    }
}

