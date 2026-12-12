package com.linearity.opentc4.mixin.client;

import com.linearity.opentc4.OpenTC4CommonProxy;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;

@Environment(EnvType.CLIENT)
@Mixin(OpenTC4CommonProxy.class)
public class OpenTC4CommonProxyMixin {
    @WrapMethod(
            method = "getLocalPlayer",
            remap = false
    )
    private Player opentc4$getLocalPlayer(Operation<Player> original){
        return Minecraft.getInstance().player;
    }
}
