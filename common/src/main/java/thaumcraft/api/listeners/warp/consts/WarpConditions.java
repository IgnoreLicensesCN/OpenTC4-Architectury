package thaumcraft.api.listeners.warp.consts;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import thaumcraft.api.listeners.warp.PickWarpEventContext;
import thaumcraft.api.listeners.warp.WarpConditionChecker;
import thaumcraft.common.lib.effects.ThaumcraftEffects;

public class WarpConditions {

    private static final boolean TEST_FLAG = false;
    public static final WarpConditionChecker WARP_AND_COUNTER = new WarpConditionChecker(0) {
        @Override
        public boolean check(PickWarpEventContext context, LivingEntity living) {
            if (TEST_FLAG){
                var counter = context.warpCounter;
                var warp = context.warp;
                var r = living.getRandom().nextInt(100);
                var sqrt = Math.sqrt(counter);
                OpenTC4.LOGGER.warn("checking warp,{} {} {} {}",counter,warp,r,sqrt,new Exception());
                return counter > 0 && warp > 0 && r
                        <= sqrt;
            }
            return context.warpCounter > 0 && context.warp > 0 && living.getRandom().nextInt(100)
                    <= Math.sqrt(context.warpCounter);
        }
    };
    public static final WarpConditionChecker NO_WARP_WARD = new WarpConditionChecker(1) {
        @Override
        public boolean check(PickWarpEventContext context, LivingEntity living) {
            return !living.hasEffect(ThaumcraftEffects.ThaumcraftEffectTypeInstances.WARP_WARD());
        }
    };
}
