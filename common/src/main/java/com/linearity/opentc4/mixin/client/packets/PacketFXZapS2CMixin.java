package com.linearity.opentc4.mixin.client.packets;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.architectury.networking.NetworkManager;
import it.unimi.dsi.fastutil.ints.IntList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.client.fx.migrated.bolt.FXLightningBolt;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.lib.network.fx.PacketFXZapS2C;

@Environment(EnvType.CLIENT)
@Mixin(PacketFXZapS2C.class)
public abstract class PacketFXZapS2CMixin extends ThaumcraftBaseS2CMessage {
    @Shadow(remap = false)
    @Final
    private IntList sourcesAndTargets;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original) {


        Minecraft mc = Minecraft.getInstance();
        ClientLevel world = mc.level;
        if (world == null) return;
        var iter = sourcesAndTargets.iterator();
        if (!iter.hasNext()) {
            return;
        }
        int sourceId = -1;
        while (iter.hasNext()) {
            if (sourceId == -1){
                sourceId = iter.nextInt();
                continue;
            }
            var targetId = iter.nextInt();
            Entity source = world.getEntity(sourceId);
            Entity target = world.getEntity(targetId);
            if (source != null && target != null) {
                double y1 = source.getY() + source.getBbHeight() / 2.0;
                double y2 = target.getY() + target.getBbHeight() / 2.0;

                FXLightningBolt bolt = new FXLightningBolt(world,
                        source.getX(), y1, source.getZ(),
                        target.getX(), y2, target.getZ(),
                        world.getRandom().nextLong(),
                        6, 0.5f, 8);
                bolt.defaultFractal();
                bolt.setType(2);
                bolt.setWidth(0.125f);
                bolt.finalizeBolt();
            }
        }
        original.call(context);

    }
}

