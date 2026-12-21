package com.linearity.opentc4.mixininjections.client.item;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import thaumcraft.common.ClientFXUtils;

@Environment(EnvType.CLIENT)
public class ElementalHoeItemInjection {
    public static void opentc4$playClientSideHoeEffect(Level level, UseOnContext newUseOnContext, Operation<Void> original) {
        if (level instanceof ClientLevel clientLevel){
            var pos = newUseOnContext.getClickedPos();
            ClientFXUtils.blockSparkle(clientLevel, pos.getX(),pos.getY(),pos.getZ(), 0x803200, 2);
        }
    }
    public static void opentc4$playClientSideBoneMealEffect(Level level, BlockPos pickPos, Operation<Void> original) {
        if (level instanceof ClientLevel clientLevel) {
            ClientFXUtils.blockSparkle(clientLevel, pickPos.getX(), pickPos.getY(), pickPos.getZ(), 0, 2);
        }
    }
}
