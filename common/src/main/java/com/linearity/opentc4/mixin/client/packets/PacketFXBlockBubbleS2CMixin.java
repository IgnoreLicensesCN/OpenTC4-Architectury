package com.linearity.opentc4.mixin.client.packets;

import com.linearity.opentc4.Color;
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
import thaumcraft.common.entities.championmod.abstracts.modifier.IClientTickableChampionModifier;
import thaumcraft.common.lib.network.fx.PacketFXBlockBubbleS2C;


@Environment(EnvType.CLIENT)
@Mixin(PacketFXBlockBubbleS2C.class)
public abstract class PacketFXBlockBubbleS2CMixin extends ThaumcraftBaseS2CMessage {
    @Shadow(remap=false)
    @Final
    private int color;

    @Shadow(remap=false)
    @Final
    private int x;

    @Shadow(remap=false)
    @Final
    private int y;

    @Shadow(remap=false)
    @Final
    private int z;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original) {

        context.queue(() -> {
            var world = Minecraft.getInstance().level;
            if (world == null) return;

            Color c = new Color(color);
            float r = c.getRed() / 255f;
            float g = c.getGreen() / 255f;
            float b = c.getBlue() / 255f;

            for (int a = 0; a < ClientFXUtils.particleCount(1); ++a) {

                ClientFXUtils.crucibleBubble(world,
                        this.x,
                        y + world.random.nextFloat(),
                        z + world.random.nextFloat(),
                        r, g, b);

                ClientFXUtils.crucibleBubble(world,
                        x + 1,
                        y + world.random.nextFloat(),
                        z + world.random.nextFloat(),
                        r, g, b);

                ClientFXUtils.crucibleBubble(world,
                        x + world.random.nextFloat(),
                        y + world.random.nextFloat(),
                        z,
                        r, g, b);

                ClientFXUtils.crucibleBubble(world,
                        x + world.random.nextFloat(),
                        y + world.random.nextFloat(),
                        z + 1,
                        r, g, b);
            }
        });
        original.call(context);

    }
}

