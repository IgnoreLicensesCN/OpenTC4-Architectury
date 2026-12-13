package com.linearity.opentc4.mixin.client.packets;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.architectury.networking.NetworkManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.client.fx.migrated.beams.FXBeamGolemBoss;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.entities.championmod.abstracts.modifier.IClientTickableChampionModifier;
import thaumcraft.common.lib.network.fx.PacketFXBeamPulseGolemBossS2C;


@Environment(EnvType.CLIENT)
@Mixin(PacketFXBeamPulseGolemBossS2C.class)
public abstract class PacketFXBeamPulseGolemBossS2CMixin extends ThaumcraftBaseS2CMessage {
    @Shadow(remap=false)
    @Final
    private int source;

    @Shadow(remap=false)
    @Final
    private int target;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original) {


        Minecraft mc = Minecraft.getInstance();
        ClientLevel world = mc.level;
        if (world == null) return;

        Entity src = world.getEntity(source);
        Entity dst = world.getEntity(target);

        if (!(src instanceof LivingEntity s)) return;
        if (!(dst instanceof LivingEntity t)) return;

        // Beam 1
        FXBeamGolemBoss beam1 = new FXBeamGolemBoss(world, s, t,
                0.07F, 0.376F, 0.325F, 20);
        beam1.blendmode = 1;
        beam1.width = 3.0F;
        beam1.setType(2);
        beam1.setReverse(false);
        beam1.setPulse(true);
        mc.particleEngine.add(beam1);

        // Beam 2
        FXBeamGolemBoss beam2 = new FXBeamGolemBoss(world, s, t,
                1.0F, 0.5F, 0.5F, 20);
        beam2.blendmode = 1;
        beam2.width = 1.5F;
        beam2.setType(1);
        beam2.setReverse(false);
        beam2.setPulse(true);
        mc.particleEngine.add(beam2);
        original.call(context);

    }
}

