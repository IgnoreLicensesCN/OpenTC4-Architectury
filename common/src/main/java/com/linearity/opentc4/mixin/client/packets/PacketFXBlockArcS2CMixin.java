package com.linearity.opentc4.mixin.client.packets;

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
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.entities.monster.boss.CultistPortalEntity;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.entities.championmod.abstracts.modifier.IClientTickableChampionModifier;
import thaumcraft.common.lib.network.fx.PacketFXBlockArcS2C;


@Environment(EnvType.CLIENT)
@Mixin(PacketFXBlockArcS2C.class)
public abstract class PacketFXBlockArcS2CMixin extends ThaumcraftBaseS2CMessage {
    @Shadow(remap=false)
    @Final
    private int sourceId;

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

        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        if (level == null) return;

        Entity source = level.getEntity(sourceId);
        if (source == null) return;

        // arc 颜色
        float r = 0.3F - level.random.nextFloat() * 0.1F;
        float g = 0.0F;
        float b = 0.5F + level.random.nextFloat() * 0.2F;

        if (source instanceof CultistPortalEntity) {
            r = 0.5F + level.random.nextFloat() * 0.2F;
            g = 0.0F;
            b = 0.0F;
        }

        double height = source.getBbHeight();

        ClientFXUtils.arcLightning(
                level,
                source.getX(),
                source.getBoundingBox().minY + (height / 2.0),
                source.getZ(),
                this.x + 0.5,
                this.x + 1,
                z + 0.5,
                r, g, b,
                0.5F
        );
        original.call(context);

    }
}

