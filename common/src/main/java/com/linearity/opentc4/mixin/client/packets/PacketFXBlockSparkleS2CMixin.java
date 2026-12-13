package com.linearity.opentc4.mixin.client.packets;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.architectury.networking.NetworkManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.entities.championmod.abstracts.modifier.IClientTickableChampionModifier;
import thaumcraft.common.lib.network.fx.PacketFXBlockSparkleS2C;

import java.util.List;


@Environment(EnvType.CLIENT)
@Mixin(PacketFXBlockSparkleS2C.class)
public abstract class PacketFXBlockSparkleS2CMixin extends ThaumcraftBaseS2CMessage {
    @Shadow(remap=false)
    @Final
    private List<BlockPos> pos;

    @Shadow(remap=false)
    @Final
    private int color;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original) {
        context.queue(() -> {
            for (var p:pos){
                var world = Minecraft.getInstance().level;
                if (world != null) {
                    ClientFXUtils.blockSparkle(world, p.getX(),p.getY(),p.getZ(), color, 7);
                }
            }
        });
        original.call(context);

    }
}

