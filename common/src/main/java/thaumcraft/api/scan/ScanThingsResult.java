package thaumcraft.api.scan;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspect.IScanDiscoverableAspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.common.lib.network.misc.PacketPlayerNotificationS2C;
import thaumcraft.common.lib.network.playerdata.updatedata.PacketAspectDiscoveryS2C;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;
import thaumcraft.common.lib.resourcelocations.ScannedTypeResourceLocation;

import java.util.List;

import static thaumcraft.api.aspects.Aspects.ALL_ASPECTS;

public record ScanThingsResult(ScannedTypeResourceLocation type,
                               ResourceLocation scannedThings,
                               AspectList<?> aspectsCanGain,
                               List<Component> providingInfo) {
    public boolean livingNotScanned(LivingEntity living) {
        var researchAndScannedInfo = ResearchAndScannedInfo.getFromLiving(living);
        if (researchAndScannedInfo == null) {
            return false;
        }
        return !researchAndScannedInfo.hasScannedForType(type, scannedThings);
    }
    public static void tryGainAspectFor(LivingEntity living, List<ScanThingsResult> scanThingsResultList) {
        for (var scanThingsResult : scanThingsResultList) {
            var researchAndScannedInfo = ResearchAndScannedInfo.getFromLiving(living);
            if (researchAndScannedInfo == null) {
                continue;
            }
            if (!scanThingsResult.livingNotScanned(living)){
                continue;
            }
            if (scanThingsResult.aspectsCanGain.isEmpty()) {
                onNoAspectCanGain(living);
                continue;
            }
            if (!scanThingsResult.scanAddAspects(living)) {
                onCantAddAspect(living, scanThingsResult);
                continue;
            }
            researchAndScannedInfo.addScannedForTypeAndTrySyncToPlayer(living,scanThingsResult.type,scanThingsResult.scannedThings);
        }
    }

    private static void onCantAddAspect(LivingEntity living, ScanThingsResult scanThingsResult) {
        var needToDiscover = scanThingsResult.getOneOfAspectNeedToDiscover(living);
        var aspectNeeded = ALL_ASPECTS.get(needToDiscover);
        if (needToDiscover != null && aspectNeeded != null && living instanceof ServerPlayer serverPlayer) {
            new PacketPlayerNotificationS2C(Component.translatable(
                    "tc.discoveryerror",
                    aspectNeeded.getLocalizedDescription()
            )).opentc4$sendTo(serverPlayer);
        }
    }

    private static void onNoAspectCanGain(LivingEntity living) {
        if (living instanceof ServerPlayer serverPlayer) {
            new PacketPlayerNotificationS2C(Component.translatable("tc.unknownobject")).opentc4$sendTo(
                    serverPlayer);
        }
    }

    public @Nullable AspectResourceLocation getOneOfAspectNeedToDiscover(LivingEntity living) {
        return ScanManager.getOneOfAspectNeedToDiscover(living, aspectsCanGain);
    }

    public boolean scanAddAspects(
            LivingEntity living
    ) {

        var info = ResearchAndScannedInfo.getFromLiving(living);
        if (info == null) {
            return false;
        }
        if (scanCanAddAspects(living)) {
            for (var pair : aspectsCanGain) {
                var aspect = pair.left();
                var amount = pair.rightInt();
                if (livingCanDiscoverAspect(living, aspect)) {
                    info.addResearchAspectAndTrySyncToPlayer(aspect, 2, living);
                    if (living instanceof ServerPlayer serverPlayer) {
                        new PacketAspectDiscoveryS2C(aspect).opentc4$sendTo(serverPlayer);
                    }
                }
                info.addResearchAspectAndTrySyncToPlayer(aspect, amount, living);
            }
            return true;
        }
        return false;
    }

    public boolean scanCanAddAspects(
            LivingEntity living
    ) {
        for (var aspect : aspectsCanGain.keySet()) {
            if (livingHasAspect(living, aspect)) {
                continue;
            }
            if (livingCanDiscoverAspect(living, aspect)) {
                continue;
            }
            return false;
        }
        return true;
    }

    public boolean livingCanDiscoverAspect(LivingEntity living, Aspect aspect) {
        ResearchAndScannedInfo info = ResearchAndScannedInfo.getFromLiving(living);
        if (info == null) {
            return false;
        }
        if (aspect.hasDiscoveredBy(living)) {
            return false;//already unlocked
        }
        if (aspect instanceof IScanDiscoverableAspect discoverableAspect) {
            return discoverableAspect.canLivingDiscover(living);
        }
        return false;
    }

    public boolean livingHasAspect(LivingEntity living, Aspect aspect) {
        return aspect.hasDiscoveredBy(living);
    }

}
