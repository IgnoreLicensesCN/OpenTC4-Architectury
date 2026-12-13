package thaumcraft.api.warp;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IWarpInfoOwnerLivingEntity {
    @Nullable WarpInfo opentc4$getWarpInfo();
    void opentc4$setWarpInfo(@NotNull WarpInfo warpInfo);
}
