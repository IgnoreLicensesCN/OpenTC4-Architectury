package thaumcraft.api.warp;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.listeners.warp.PickWarpEventContext;
import thaumcraft.common.lib.network.playerdata.syncdata.PacketSyncWarpS2C;
import thaumcraft.common.lib.network.playerdata.updatedata.PacketChangeWarpS2C;

//instance should bind to entity
public class WarpInfo {
    @Getter
    @Setter
    private int tempWarp = 0;
    @Getter
    @Setter
    private int permWarp = 0;
    @Getter
    @Setter
    private int stickyWarp = 0;
    @Setter
    private int warpEventCounter = 0;

    public int getWarpEventCounter() {
        if (this.warpEventCounter <= 0){
            this.warpEventCounter = getTotalWarp();
        }
        return warpEventCounter;
    }

    @Getter
    private final PickWarpEventContext ctx = new PickWarpEventContext();

    public int getTotalWarp() {
        return tempWarp + permWarp + stickyWarp;
    }

    public void addTempWarp(int amount) {
        tempWarp += amount;
    }
    public void addPermWarp(int amount) {
        permWarp += amount;
    }

    public void addStickyWarp(int amount){
        stickyWarp += amount;
    }
    public void addTempWarpAndSync(LivingEntity living,int amount) {
        addTempWarp(amount);
        if (living instanceof ServerPlayer serverPlayer) {
            new PacketChangeWarpS2C((byte) 2, amount).opentc4$sendTo(serverPlayer);
        }
    }
    public void addPermWarpAndSync(LivingEntity living,int amount) {
        addPermWarp(amount);
        if (living instanceof ServerPlayer serverPlayer) {
            new PacketChangeWarpS2C((byte) 0, amount).opentc4$sendTo(serverPlayer);
        }
    }
    public void addStickyWarpAndSync(LivingEntity living,int amount){
        addStickyWarp(amount);
        if (living instanceof ServerPlayer serverPlayer) {
            new PacketChangeWarpS2C((byte) 1, amount).opentc4$sendTo(serverPlayer);
        }
    }
    public void syncWarpInfo(LivingEntity living) {
        if (living instanceof ServerPlayer serverPlayer) {
            new PacketSyncWarpS2C(this).opentc4$sendTo(serverPlayer);
        }
    }

    public static @Nullable WarpInfo getFromLivingEntity(LivingEntity livingEntity){
        if (livingEntity instanceof IWarpInfoOwnerLivingEntity warpInfoOwner){
            return warpInfoOwner.opentc4$getWarpInfo();
        }
        return null;
    }
    public static void setForLivingEntity(LivingEntity living, WarpInfo info){
        if (living instanceof IWarpInfoOwnerLivingEntity warpInfoOwner){
            warpInfoOwner.opentc4$setWarpInfo(info);
        }
    }
}
