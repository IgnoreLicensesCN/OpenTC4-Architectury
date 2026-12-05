package com.linearity.opentc4.mixin.entity;

import com.linearity.annotations.StoleFrom;
import com.linearity.opentc4.playerdata.AdditionalPlayerDataManager;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.api.listeners.warp.consts.WarpEvents;
import thaumcraft.common.lib.network.ThaumcraftSendNextTickS2CMessage;
import thaumcraft.common.runicshield.RunicShieldHandler;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;
import static thaumcraft.common.lib.events.EventHandlerEntity.repairInventoryItemsForPlayer;

@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {

    @Inject(method = "tick", at = @At("HEAD"))
    private void opentc4$beforeServerPlayerTick(CallbackInfo ci) {
        ServerPlayer serverPlayer = (ServerPlayer)(Object)this;

        WarpEvents.checkWarpEvent(serverPlayer);
        repairInventoryItemsForPlayer(serverPlayer);
        var nextTickMessages = opentc4$getOrCreateCachedObjectFrom(serverPlayer, ThaumcraftSendNextTickS2CMessage.SendToNextTickMessagesFakeField.class, ThaumcraftSendNextTickS2CMessage.SendToNextTickMessagesFakeField::new);
        nextTickMessages.collapseMessages();
        nextTickMessages.sendMessage(serverPlayer);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void opentc4$afterServerPlayerTick(CallbackInfo ci) {
        opentc4$runicShieldTickForPlayer();
    }

    @Unique
    private void opentc4$runicShieldTickForPlayer(){
        ServerPlayer player = (ServerPlayer)(Object)this;
        RunicShieldHandler.updateRunicShieldFor(player);
    }

    @StoleFrom("architectury")
    @Inject(method = "restoreFrom", at = @At("RETURN"))
    private void opentc4$restoreFrom(ServerPlayer serverPlayer, boolean cloningForTeleport, CallbackInfo ci) {
        var toPlayer = (ServerPlayer) (Object) this;
        AdditionalPlayerDataManager.syncDataFromBeingClonedToCloningServer(
                serverPlayer,toPlayer,cloningForTeleport
        );
    }

    @StoleFrom("architectury")
    @Inject(method = "addAdditionalSaveData", at = @At("RETURN"))
    private void opentc4$addAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        AdditionalPlayerDataManager.writePlayerDataIntoTag((ServerPlayer)(Object)this,tag);
    }
    @StoleFrom("architectury")
    @Inject(method = "readAdditionalSaveData", at = @At("RETURN"))
    private void opentc4$readAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        AdditionalPlayerDataManager.readPlayerDataFromTag((ServerPlayer)(Object)this,tag);
    }
}

