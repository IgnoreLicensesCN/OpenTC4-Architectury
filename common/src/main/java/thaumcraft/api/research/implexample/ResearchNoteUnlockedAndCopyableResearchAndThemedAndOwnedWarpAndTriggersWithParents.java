package thaumcraft.api.research.implexample;

import com.linearity.opentc4.utils.CacheInstanceSupplier;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Range;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.api.research.interfaces.IWarpOwnerResearch;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

import static thaumcraft.api.aspects.Aspects.ASPECT_SET_CODEC;
import static thaumcraft.api.scan.ThaumcraftScannedTypes.ENTITY;
import static thaumcraft.api.scan.ThaumcraftScannedTypes.ITEM;
import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.FIRE_BAT;

@Getter
public abstract class ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents extends ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents implements IWarpOwnerResearch {
    private final int warp;
    private final CacheInstanceSupplier<Set<ResourceLocation>> scannedEntities;
    private final CacheInstanceSupplier<Set<Aspect>> scannedAspects;
    private final CacheInstanceSupplier<Set<ResourceLocation>> scannedItems;
    public ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents(
            ResearchItemResourceLocation key,
            @Range(from = 1, to = 3) int complexity,
            List<ResearchItemResourceLocation> parents,
            int warp,
            Set<ResourceLocation> scannedEntities,
            Set<Aspect> scannedAspects,
            Set<ResourceLocation> scannedItems
    ) {
        this(key, complexity, parents,warp,
                () -> (scannedEntities),
                () -> (scannedAspects),
                () -> (scannedItems)
        );
    }
    public ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents(
            ResearchItemResourceLocation key,
            @Range(from = 1, to = 3) int complexity,
            List<ResearchItemResourceLocation> parents,
            int warp,
            Supplier<Set<ResourceLocation>> scannedEntities,
            Supplier<Set<Aspect>> scannedAspects,
            Supplier<Set<ResourceLocation>> scannedItems
    ) {
        this(key, complexity, parents,warp,
                new CacheInstanceSupplier<>(scannedEntities),
                new CacheInstanceSupplier<>(scannedAspects),
                new CacheInstanceSupplier<>(scannedItems)
        );
    }
    public ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents(
            ResearchItemResourceLocation key,
            @Range(from = 1, to = 3) int complexity,
            List<ResearchItemResourceLocation> parents,
            int warp,
            CacheInstanceSupplier<Set<ResourceLocation>> scannedEntities,
            CacheInstanceSupplier<Set<Aspect>> scannedAspects,
            CacheInstanceSupplier<Set<ResourceLocation>> scannedItems
    ) {
        super(key, complexity, parents);
        this.warp = warp;
        this.scannedEntities = scannedEntities;
        this.scannedAspects = scannedAspects;
        this.scannedItems = scannedItems;
    }

    @Override
    public boolean canLivingResearch(LivingEntity living) {
        if (checkNotMeetScanned(living,scannedEntities.get(),scannedAspects.get(),scannedItems.get())) {
            return false;
        }
        return super.canLivingResearch(living);
    }

    public static boolean checkNotMeetScanned(LivingEntity living,
                                               Set<ResourceLocation>scannedEntities,
                                               Set<Aspect> scannedAspects,
                                               Set<ResourceLocation> scannedItems) {
        ResearchAndScannedInfo info = ResearchAndScannedInfo.getFromLiving(living);
        if (info == null){
            return true;
        }
        boolean shouldReturn = !scannedEntities.isEmpty();
        for (var needScan:scannedEntities){
            if (info.hasScannedForType(ENTITY,needScan)){
                shouldReturn = false;
                break;
            }
        }
        if (shouldReturn){
            return true;
        }
        shouldReturn = !scannedItems.isEmpty();
        for (var needScan:scannedItems){
            if (!info.hasScannedForType(ITEM,needScan)){
                shouldReturn = false;
                break;
            }
        }
        if (shouldReturn){
            return true;
        }
        if (!scannedAspects.isEmpty()
                && !info.scannedHasAspect(
                scannedAspects,
                living.level().isClientSide,
                living.level().registryAccess())){
            return true;
        }
        return false;
    }

    @Override
    public int getWarp() {
        return warp;
    }
}
