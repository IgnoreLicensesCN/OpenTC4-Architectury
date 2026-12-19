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
    public static final ListenerManager<WarpEvent> WARP_EVENT_MANAGER = new ListenerManager<>();
    public static final ListenerManager<WarpEventListenerBefore> WARP_EVENT_LISTENER_BEFORE_MANAGER = new ListenerManager<>();
    public static final ListenerManager<WarpEventListenerAfter> WARP_EVENT_LISTENER_AFTER_MANAGER = new ListenerManager<>();
    public static final ListenerManager<PickWarpEventListenerBefore> PICK_WARP_EVENT_LISTENER_BEFORE_MANAGER = new ListenerManager<>();
    public static final ListenerManager<PickWarpEventListenerAfter> PICK_WARP_EVENT_LISTENER_AFTER_MANAGER = new ListenerManager<>();
    public static final ListenerManager<WarpConditionChecker> WARP_CONDITION_CHECKER_MANAGER = new ListenerManager<>();
    public static final ListenerManager<GettingWarpDelayListener> GETTING_WARP_DELAY_LISTENER_MANAGER = new ListenerManager<>();

    public static void init() {
        for (var eventEnum : WarpEventsEnum.values()) {
            WARP_EVENT_MANAGER.registerListener(eventEnum.event);
        }
//        pickWarpEventListenerBeforeManager.registerListener(THAUMIC_FORTRESS_MASK_DISCOUNT);
        PICK_WARP_EVENT_LISTENER_BEFORE_MANAGER.registerListener(CALCULATE_WARP_AND_COUNTER);
        PICK_WARP_EVENT_LISTENER_AFTER_MANAGER.registerListener(SPAWN_GUARD_IF_NO_EVENT);

        WARP_EVENT_LISTENER_AFTER_MANAGER.registerListener(CHECK_RESEARCH);
        WARP_EVENT_LISTENER_AFTER_MANAGER.registerListener(DECREASE_A_TEMP_WARP);
        WARP_EVENT_LISTENER_AFTER_MANAGER.registerListener(DONT_SEND_MIST_FOR_EMPTY);

        WARP_CONDITION_CHECKER_MANAGER.registerListener(WARP_AND_COUNTER);
        WARP_CONDITION_CHECKER_MANAGER.registerListener(NO_WARP_WARD);

    }

    public static WarpEvent pickWarpEventWithListener(PickWarpEventContext warpContext, LivingEntity living) {
        for (PickWarpEventListenerBefore listener : PICK_WARP_EVENT_LISTENER_BEFORE_MANAGER.getListeners()) {
            listener.beforePickEvent(warpContext, living);
        }
        if (warpContext.warp <= 0 || warpContext.actualWarp <= 0) {
            return WarpEvent.EMPTY;
        }
        warpContext.randWithWarp = living.getRandom().nextInt(warpContext.warp);
        WarpEvent picked = WarpEvent.EMPTY;

        for (WarpEvent pickEvent : WARP_EVENT_MANAGER.getListeners()) {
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

        for (PickWarpEventListenerAfter listener : PICK_WARP_EVENT_LISTENER_AFTER_MANAGER.getListeners()) {
            picked = listener.afterPickEvent(warpContext, picked, living);
        }
        return picked;
    }

    public static void triggerRandomWarpEvent(PickWarpEventContext warpContext, LivingEntity living) {
        triggerWarpEvent(warpContext, pickWarpEventWithListener(warpContext, living), living);
    }

    public static void triggerWarpEvent(PickWarpEventContext warpContext, WarpEvent e, LivingEntity living) {
        e.enable();
        for (WarpEventListenerBefore listener : WARP_EVENT_LISTENER_BEFORE_MANAGER.getListeners()) {
            listener.onWarpEvent(warpContext, e, living);
        }
        if (e.enabledFlag) {
            e.onEventTriggered(warpContext, living);
            if (e.retryAnotherFlag) {
                triggerRandomWarpEvent(warpContext, living);
                return;
            }
            for (WarpEventListenerAfter listener : WARP_EVENT_LISTENER_AFTER_MANAGER.getListeners()) {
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
            PickWarpEventContext warpContext = warpInfo.getCtx();
            warpContext.resetWith(living,warpInfo);
            for (WarpConditionChecker condition : WARP_CONDITION_CHECKER_MANAGER.getListeners()) {
                if (!condition.check(warpContext, living)) {
                    return;
                }
            }
            triggerRandomWarpEvent(warpContext, living);
        }
    }

    public static final int DEFAULT_CHECK_WARP_EVENT_DELAY = 2000;

    //unit:tick
    public static int getWarpEventDelayFor(LivingEntity living) {
        int result = DEFAULT_CHECK_WARP_EVENT_DELAY;
        for (GettingWarpDelayListener listener : GETTING_WARP_DELAY_LISTENER_MANAGER.getListeners()) {
            result = listener.onGettingWarpEventDelayForLiving(living,result);
        }
        return result;
    }

    public static final Map<Item,IWarpingGear> WARPING_GEAR_MAP = new ConcurrentHashMap<>();
    public static int getFinalWarp(ItemStack stack,@Nullable Entity entityEquipped) {
        if (stack == null){
            return 0;
        }
        var item = stack.getItem();
        if (item instanceof IWarpingGear armor) {
            return armor.getWarp(stack, entityEquipped);
        }
        var warpingGearGot = WARPING_GEAR_MAP.get(item);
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
