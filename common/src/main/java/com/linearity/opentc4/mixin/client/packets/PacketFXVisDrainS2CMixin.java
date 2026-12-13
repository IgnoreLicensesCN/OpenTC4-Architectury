package com.linearity.opentc4.mixin.client.packets;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.architectury.networking.NetworkManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.client.fx.migrated.particles.FXVisSparkle;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.entities.championmod.abstracts.modifier.IClientTickableChampionModifier;
import thaumcraft.common.lib.network.fx.PacketFXVisDrainS2C;

import java.awt.*;
import java.util.Random;


@Environment(EnvType.CLIENT)
@Mixin(PacketFXVisDrainS2C.class)
public abstract class PacketFXVisDrainS2CMixin extends ThaumcraftBaseS2CMessage {
    @Shadow(remap=false)
    @Final
    private int dy;
    @Shadow(remap=false)
    @Final
    private int dx;
    @Shadow(remap=false)
    @Final
    private int dz;
    @Shadow(remap=false)
    @Final
    private int x;
    @Shadow(remap=false)
    @Final
    private int z;
    @Shadow(remap=false)
    @Final
    private int y;

    @Shadow(remap=false)
    @Final
    private int color;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original) {


        Minecraft mc = Minecraft.getInstance();
        ClientLevel world = mc.level;
        if (world == null) return;

        Random rand = new Random();
        FXVisSparkle fb = new FXVisSparkle(
                world,
                dx + 0.4 + rand.nextFloat() * 0.2f,
                dy + 0.4 + rand.nextFloat() * 0.2f,
                dz + 0.4 + rand.nextFloat() * 0.2f,
                x + rand.nextFloat(),
                y + rand.nextFloat(),
                z + rand.nextFloat()
        );

        Color c = new Color(color);
        fb.setRGBColorF(c.getRed() / 255f, c.getGreen() / 255f, c.getBlue() / 255f);

        mc.particleEngine.add(fb);
        original.call(context);

    }
}

