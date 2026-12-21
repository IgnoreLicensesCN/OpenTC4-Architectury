package com.linearity.opentc4.mixin.client.effectinjection.packet;

import com.linearity.opentc4.Color;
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
import thaumcraft.client.fx.migrated.beams.FXBeam;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.lib.network.fx.PacketFXBeamPulseS2C;

@Environment(EnvType.CLIENT)
@Mixin(PacketFXBeamPulseS2C.class)
public abstract class PacketFXBeamPulseS2CMixin extends ThaumcraftBaseS2CMessage {

    @Shadow(remap = false)
    @Final
    private int sourceId;

    @Shadow(remap = false)
    @Final
    private int targetId;

    @Shadow(remap = false)
    @Final
    private int color;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original){
        Minecraft mc = Minecraft.getInstance();
        ClientLevel world = mc.level;
        if (world == null) return;

        Entity src = world.getEntity(sourceId);
        Entity dst = world.getEntity(targetId);
        if (src == null || dst == null) return;

        Color c = new Color(color);

        FXBeam beam = new FXBeam(
                world,
                src.getX(),
                src.getY() + src.getEyeHeight(),
                src.getZ(),
                dst,
                c.getRed() / 255f,
                c.getGreen() / 255f,
                c.getBlue() / 255f,
                20
        );

        beam.blendmode = 771;
        beam.width = 2.5F;
        beam.setType(1);
        beam.setReverse(true);
        beam.setPulse(true);

        mc.particleEngine.add(beam);
        original.call(context);
    }
}

