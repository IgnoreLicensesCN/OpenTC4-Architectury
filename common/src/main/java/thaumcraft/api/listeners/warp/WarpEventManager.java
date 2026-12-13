package thaumcraft.api.listeners.warp;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.IWarpingGear;
import thaumcraft.api.listeners.warp.consts.WarpEventsEnum;
import thaumcraft.api.listeners.warp.listeners.*;
import thaumcraft.api.warp.WarpInfo;
import thaumcraft.common.config.Config;
import thaumcraft.common.lib.network.misc.PacketMistEventS2C;


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static thaumcraft.api.listeners.warp.consts.AfterPickEventListeners.SPAWN_GUARD_IF_NO_EVENT;
import static thaumcraft.api.listeners.warp.consts.AfterWarpEventListeners.*;
import static thaumcraft.api.listeners.warp.consts.BeforePickEventListeners.*;
import static thaumcraft.api.listeners.warp.consts.WarpConditions.NO_WARP_WARD;
import static thaumcraft.api.listeners.warp.consts.WarpConditions.WARP_AND_COUNTER;
import static thaumcraft.api.listeners.warp.consts.WarpEvents.*;


public class WarpEventManager {
    /**
     * I may update those opentc4$register methods,so please don't access these lists directly.
     */
    public static final ListenerManager<WarpEvent> warpEventManager = new ListenerManager<>();
    public static final ListenerManager<WarpEventListenerBefore> warpEventListenerBeforeManager = new ListenerManager<>();
    public static final ListenerManager<WarpEventListenerAfter> warpEventListenerAfterManager = new ListenerManager<>();
    public static final ListenerManager<PickWarpEventListenerBefore> pickWarpEventListenerBeforeManager = new ListenerManager<>();
    public static final ListenerManager<PickWarpEventListenerAfter> pickWarpEventListenerAfterManager = new ListenerManager<>();
    public static final ListenerManager<WarpConditionChecker> warpConditionCheckerManager = new ListenerManager<>();
    public static final ListenerManager<GettingWarpDelayListener> gettingWarpDelayListenerManager = new ListenerManager<>();

    public static void init() {
        for (var eventEnum : WarpEventsEnum.values()) {
            warpEventManager.registerListener(eventEnum.event);
        }
//        pickWarpEventListenerBeforeManager.registerListener(THAUMIC_FORTRESS_MASK_DISCOUNT);
        pickWarpEventListenerBeforeManager.registerListener(CALCULATE_WARP_AND_COUNTER);
        pickWarpEventListenerAfterManager.registerListener(SPAWN_GUARD_IF_NO_EVENT);

        warpEventListenerAfterManager.registerListener(CHECK_RESEARCH);
        warpEventListenerAfterManager.registerListener(DECREASE_A_TEMP_WARP);
        warpEventListenerAfterManager.registerListener(DONT_SEND_MIST_FOR_EMPTY);

        warpConditionCheckerManager.registerListener(WARP_AND_COUNTER);
        warpConditionCheckerManager.registerListener(NO_WARP_WARD);

    }

    public static WarpEvent pickWarpEventWithListener(PickWarpEventContext warpContext, LivingEntity living) {
        for (PickWarpEventListenerBefore listener : pickWarpEventListenerBeforeManager.getListeners()) {
            listener.beforePickEvent(warpContext, living);
        }
        if (warpContext.warp <= 0 || warpContext.actualWarp <= 0) {
            return WarpEvent.EMPTY;
        }
        warpContext.randWithWarp = living.getRandom().nextInt(warpContext.warp);
        WarpEvent picked = WarpEvent.EMPTY;

        for (WarpEvent pickEvent : warpEventManager.getListeners()) {
            if (warpContext.actualWarp >= pickEvent.warpRequired) {
                if (warpContext.randWithWarp >= pickEvent.weight) {
                    warpContext.randWithWarp -= pickEvent.weight;
                } else {
                    picked = pickEvent;
                    break;
                }
            } else {
                break;
            }
        }

        for (PickWarpEventListenerAfter listener : pickWarpEventListenerAfterManager.getListeners()) {
            picked = listener.afterPickEvent(warpContext, picked, living);
        }
        return picked;
    }

    public static void triggerRandomWarpEvent(PickWarpEventContext warpContext, LivingEntity living) {
        triggerWarpEvent(warpContext, pickWarpEventWithListener(warpContext, living), living);
    }

    public static void triggerWarpEvent(PickWarpEventContext warpContext, WarpEvent e, LivingEntity living) {
        e.enable();
        for (WarpEventListenerBefore listener : warpEventListenerBeforeManager.getListeners()) {
            listener.onWarpEvent(warpContext, e, living);
        }
        if (e.enabledFlag) {
            e.onEventTriggered(warpContext, living);
            if (e.retryAnotherFlag) {
                triggerRandomWarpEvent(warpContext, living);
                return;
            }
            for (WarpEventListenerAfter listener : warpEventListenerAfterManager.getListeners()) {
                listener.onWarpEvent(warpContext, e, living);
            }
            if (e.sendMistPacket) {
                if (living instanceof ServerPlayer serverPlayer) {
                    new PacketMistEventS2C((short) 0).opentc4$sendTo(serverPlayer);
                }
            }
            var warpInfo =  WarpInfo.getFromLivingEntity(living);
            if (warpInfo != null) {
                warpInfo.syncWarpInfo(living);
            }
        }
    }

    public static void tryTriggerRandomWarpEvent(@NotNull LivingEntity living) {
        WarpInfo warpInfo = WarpInfo.getFromLivingEntity(living);
        if (warpInfo != null) {
            PickWarpEventContext warpContext = new PickWarpEventContext(
                    warpInfo.getTotalWarp()
                            + getWarpFromGear(living),
                    living,
                    warpInfo.getPermWarp()
                            + warpInfo.getStickyWarp(),
                    warpInfo.getWarpEventCounter()
            );
            for (WarpConditionChecker condition : warpConditionCheckerManager.getListeners()) {
                if (!condition.check(warpContext, living)) {
                    return;
                }
            }
            triggerRandomWarpEvent(warpContext, living);
        }
    }

    public static final int defaultCheckWarpEventDelay = 2000;

    //unit:tick
    public static int getWarpEventDelayFor(LivingEntity living) {
        int result = defaultCheckWarpEventDelay;
        for (GettingWarpDelayListener listener : gettingWarpDelayListenerManager.getListeners()) {
            result = listener.onGettingWarpEventDelayForLiving(living,result);
        }
        return result;
    }

    public static final Map<Item,IWarpingGear> warpingGearMap = new ConcurrentHashMap<>();
    public static int getFinalWarp(ItemStack stack,@Nullable Entity entityEquipped) {
        if (stack == null){
            return 0;
        }
        var item = stack.getItem();
        if (item instanceof IWarpingGear armor) {
            return armor.getWarp(stack, entityEquipped);
        }
        var warpingGearGot = warpingGearMap.get(item);
        if (warpingGearGot != null) {
            return warpingGearGot.getWarp(stack, entityEquipped);
        }
        return 0;
    }


    public static void addResearchWarpTo(LivingEntity living, int warp) {
        var info = WarpInfo.getFromLivingEntity(living);
        if (info == null) {
            return;
        }
        if (warp > 0 && !Config.wuss && !living.level().isClientSide) {
            if (warp > 1) {
                int w2 = warp / 2;
                if (warp - w2 > 0) {
                    info.addPermWarpAndSync(living,warp - w2);
                }

                info.addStickyWarpAndSync(living,warp - w2);
            } else {
                info.addPermWarpAndSync(living,warp);
            }
        }
    }
}
