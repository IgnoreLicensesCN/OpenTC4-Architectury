package com.linearity.opentc4.mixin.client.packets;

import com.linearity.opentc4.mixinattachments.client.clientbe.InfusionMatrixBlockEntityClientAccessor;
import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import com.linearity.opentc4.utils.collectionlike.ObjectIntPair;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.architectury.networking.NetworkManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.entities.championmod.abstracts.modifier.IClientTickableChampionModifier;
import thaumcraft.common.lib.network.fx.PacketFXInfusionSourceS2C;
import thaumcraft.common.tiles.abstracts.IInfusionComponentStackProvider;
import thaumcraft.common.tiles.crafted.infusion.InfusionMatrixBlockEntity;


@Environment(EnvType.CLIENT)
@Mixin(PacketFXInfusionSourceS2C.class)
public abstract class PacketFXInfusionSourceS2CMixin extends ThaumcraftBaseS2CMessage {
    @Shadow(remap=false)
    @Final
    private int x;
    @Shadow(remap=false)
    @Final
    private int y;
    @Shadow(remap=false)
    @Final
    private int z;
    @Shadow(remap=false)
    @Final
    private byte dx;
    @Shadow(remap=false)
    @Final
    private byte dy;
    @Shadow(remap=false)
    @Final
    private byte dz;

    @Shadow(remap=false)
    @Final
    private int color;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original) {


        var level = Minecraft.getInstance().level;
        if (level == null) return;

        int tx = x - dx;
        int ty = y - dy;
        int tz = z - dz;

        ObjectIntPair<BlockPos> key = new ObjectIntPair<>(new BlockPos(tx,ty,tz),color);

        BlockEntity be = LevelBlockEntityAccessing.getExistingBlockEntity(level, new BlockPos(x, y, z));
        if (!(be instanceof InfusionMatrixBlockEntity matrix)) return;

        int count = 15;

        BlockEntity srcTile = LevelBlockEntityAccessing.getExistingBlockEntity(level, new BlockPos(tx, ty, tz));
        if (srcTile instanceof IInfusionComponentStackProvider) {
            count = 60;
        }

        // SourceFX 更新或新建
        var map = ((InfusionMatrixBlockEntityClientAccessor)matrix).opentc4$getClientTickContext().sourceFX;
        if (map.containsKey(key)) {
            InfusionMatrixBlockEntity.ClientTickContext.SourceFX fx = map.get(key);
            fx.ticks = count;
            map.put(key, fx);
        } else {
            map.put(key, new InfusionMatrixBlockEntity.ClientTickContext.SourceFX(
                    new BlockPos(tx,ty, tz),
                    count,
                    color
            ));
        }
        original.call(context);

    }
}

