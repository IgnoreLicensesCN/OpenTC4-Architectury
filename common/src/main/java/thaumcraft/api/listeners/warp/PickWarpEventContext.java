package thaumcraft.api.listeners.warp;

import lombok.NoArgsConstructor;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.warp.WarpInfo;

import static thaumcraft.api.listeners.warp.consts.WarpEvents.getWarpFromGear;

@NoArgsConstructor
public class PickWarpEventContext {
    public PickWarpEventContext(int warp,
                                @NotNull LivingEntity living,
                                int actualWarp,
                                int warpCounter
    ) {
        this.warp = warp;
        this.living = living;
        this.actualWarp = actualWarp;
        this.warpCounter = warpCounter;
    }

    public int warp = 0;
    public LivingEntity living = null;
    public int actualWarp = 0;
    public int warpCounter = 0;
    public int randWithWarp = Integer.MIN_VALUE;

    public void resetWith(LivingEntity living, WarpInfo warpInfo){
        this.warp = warpInfo.getTotalWarp()
                + getWarpFromGear(living);
        this.living = living;
        this.actualWarp = warpInfo.getPermWarp()
                + warpInfo.getStickyWarp();
        this.warpCounter = warpInfo.getWarpEventCounter();
    }
}
