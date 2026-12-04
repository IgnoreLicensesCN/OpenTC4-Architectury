package thaumcraft.api.research.implexample;

import com.linearity.opentc4.utils.CacheInstanceSupplier;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.interfaces.IWarpOwnerResearch;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

import static thaumcraft.api.aspects.Aspects.ASPECT_SET_CODEC;
import static thaumcraft.api.research.implexample.ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents.checkNotMeetScanned;

@Getter
public class AspectUnlockableResearchWithParentsWithWarpAndTriggers extends AspectUnlockableResearchWithParentsWithWarp {

    private static final ResourceLocation[] EMPTY = new ResourceLocation[0];
    private static final Codec<Set<ResourceLocation>> RESOURCE_SET_CODEC = ResourceLocation.CODEC.listOf()
            .xmap(a -> Set.of(a.toArray(EMPTY)), List::copyOf);
    public static final Codec<AspectUnlockableResearchWithParentsWithWarpAndTriggers> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            ResearchItemResourceLocation.CODEC.fieldOf("id").forGetter(a -> a.id),
                            UnmodifiableAspectList.CODEC.fieldOf("required_aspects").forGetter(AspectUnlockableResearchWithParents::getAspects),
                            ResearchItemResourceLocation.CODEC.listOf().fieldOf("parents").orElse(List.of()).forGetter(AspectUnlockableResearchWithParents::getParents),
                            Codec.INT.fieldOf("warp").orElse(0).forGetter(IWarpOwnerResearch::getWarp),
                            RESOURCE_SET_CODEC.fieldOf("scanned_entities").orElse(Set.of()).forGetter(a -> a.getScannedEntities().get()),
                            ASPECT_SET_CODEC.fieldOf("scanned_aspects").orElse(Set.of()).forGetter(a -> a.getScannedAspects().get()),
                            RESOURCE_SET_CODEC.fieldOf("scanned_items").orElse(Set.of()).forGetter(a -> a.getScannedItems().get())
                    )
                    .apply(instance, AspectUnlockableResearchWithParentsWithWarpAndTriggers::new)
    );

    private final CacheInstanceSupplier<Set<ResourceLocation>> scannedEntities;
    private final CacheInstanceSupplier<Set<Aspect>> scannedAspects;
    private final CacheInstanceSupplier<Set<ResourceLocation>> scannedItems;


    public AspectUnlockableResearchWithParentsWithWarpAndTriggers(
            ResearchItemResourceLocation key,
            @Unmodifiable AspectList<Aspect> aspectsCost,
            List<ResearchItemResourceLocation> parents,
            int warp,
            CacheInstanceSupplier<Set<ResourceLocation>> scannedEntities,
            CacheInstanceSupplier<Set<Aspect>> scannedAspects,
            CacheInstanceSupplier<Set<ResourceLocation>> scannedItems
    ) {
        super(key, aspectsCost, parents, warp);
        this.scannedEntities = scannedEntities;
        this.scannedAspects = scannedAspects;
        this.scannedItems = scannedItems;
    }

    public AspectUnlockableResearchWithParentsWithWarpAndTriggers(
            ResearchItemResourceLocation key,
            @Unmodifiable AspectList<Aspect> aspectsCost,
            List<ResearchItemResourceLocation> parents,
            int warp,
            Supplier<Set<ResourceLocation>> scannedEntities,
            Supplier<Set<Aspect>> scannedAspects,
            Supplier<Set<ResourceLocation>> scannedItems
    ) {
        this(key, aspectsCost, parents, warp,
                new CacheInstanceSupplier<>(scannedEntities),
                new CacheInstanceSupplier<>(scannedAspects),
                new CacheInstanceSupplier<>(scannedItems)
        );
    }    public AspectUnlockableResearchWithParentsWithWarpAndTriggers(
            ResearchItemResourceLocation key,
            @Unmodifiable AspectList<Aspect> aspectsCost,
            List<ResearchItemResourceLocation> parents,
            int warp,
            Set<ResourceLocation> scannedEntities,
            Set<Aspect> scannedAspects,
            Set<ResourceLocation> scannedItems
    ) {
        this(key, aspectsCost, parents, warp,
                () -> (scannedEntities),
                () -> (scannedAspects),
                () -> (scannedItems)
        );
    }


    @Override
    public boolean canLivingResearch(LivingEntity living) {
        if (checkNotMeetScanned(living,scannedEntities.get(),scannedAspects.get(),scannedItems.get())) {
            return false;
        }
        return super.canLivingResearch(living);
    }


}
