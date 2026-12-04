package thaumcraft.api.research.implexample;

import com.linearity.opentc4.utils.CacheInstanceSupplier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Range;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.api.research.interfaces.IWarpOwnerResearch;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

import static thaumcraft.api.scan.ThaumcraftScannedTypes.ENTITY;
import static thaumcraft.api.scan.ThaumcraftScannedTypes.ITEM;
import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.FIRE_BAT;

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
        ResearchAndScannedInfo info = ResearchAndScannedInfo.getFromLiving(living);
        if (info == null){
            return false;
        }
        boolean shouldReturn = true;
        for (var needScan:scannedEntities.get()){
            if (info.hasScannedForType(ENTITY,needScan)){
                shouldReturn = false;
                break;
            }
        }
        if (shouldReturn){
            return false;
        }
        shouldReturn = true;
        for (var needScan:scannedItems.get()){
            if (!info.hasScannedForType(ITEM,needScan)){
                shouldReturn = false;
                break;
            }
        }
        if (shouldReturn){
            return false;
        }
        if (!info.scannedHasAspect(
                scannedAspects.get(),
                living.level().isClientSide,
                living.level().registryAccess())){
            return false;
        }
        return super.canLivingResearch(living);
    }
    @Override
    public int getWarp() {
        return warp;
    }
}
