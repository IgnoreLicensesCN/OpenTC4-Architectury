package thaumcraft.api.research.implexample;

import com.linearity.opentc4.utils.CacheInstanceSupplier;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Range;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.interfaces.IWarpOwnerResearch;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

import static thaumcraft.api.aspects.Aspects.ASPECT_SET_CODEC;

public class UsualResearchItem extends ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents {

    private final @Unmodifiable AspectList<Aspect> givenAspects;

    private final Aspect themedAspect;
    private static final ResourceLocation[] EMPTY = new ResourceLocation[0];
    private static final Codec<Set<ResourceLocation>> RESOURCE_SET_CODEC = ResourceLocation.CODEC.listOf()
            .xmap(a -> Set.of(a.toArray(EMPTY)), List::copyOf);
    public static final Codec<UsualResearchItem> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            ResearchItemResourceLocation.CODEC.fieldOf("id").forGetter(a -> a.id),
                            Codec.INT.fieldOf("complexity").orElse(1).forGetter(UsualResearchItem::getComplexity),
                            ResearchItemResourceLocation.CODEC.listOf().fieldOf("parents").orElse(List.of()).forGetter(UsualResearchItem::getParents),
                            Codec.INT.fieldOf("warp").orElse(0).forGetter(IWarpOwnerResearch::getWarp),
                            RESOURCE_SET_CODEC.fieldOf("scanned_entities").orElse(Set.of()).forGetter(a -> a.getScannedEntities().get()),
                            ASPECT_SET_CODEC.fieldOf("scanned_aspects").orElse(Set.of()).forGetter(a -> a.getScannedAspects().get()),
                            RESOURCE_SET_CODEC.fieldOf("scanned_items").orElse(Set.of()).forGetter(a -> a.getScannedItems().get()),
                            UnmodifiableAspectList.CODEC.fieldOf("given_aspects").forGetter(UsualResearchItem::getResearchGivenAspects),
                            Aspects.CODEC.fieldOf("themed_aspect").forGetter(UsualResearchItem::getResearchThemedAspect)
                    )
                    .apply(instance, UsualResearchItem::new)
    );//should we make more codec?

    public UsualResearchItem(ResearchItemResourceLocation key, @Range(from = 1, to = 3) int complexity, List<ResearchItemResourceLocation> parents, int warp, Set<ResourceLocation> scannedEntities, Set<Aspect> scannedAspects, Set<ResourceLocation> scannedItems, @Unmodifiable AspectList<Aspect> givenAspects, Aspect themedAspect) {
        super(key, complexity, parents, warp, scannedEntities, scannedAspects, scannedItems);
        this.givenAspects = givenAspects;
        this.themedAspect = themedAspect;
    }

    public UsualResearchItem(ResearchItemResourceLocation key, @Range(from = 1, to = 3) int complexity, List<ResearchItemResourceLocation> parents, int warp, Supplier<Set<ResourceLocation>> scannedEntities, Supplier<Set<Aspect>> scannedAspects, Supplier<Set<ResourceLocation>> scannedItems, @Unmodifiable AspectList<Aspect> givenAspects, Aspect themedAspect) {
        super(key, complexity, parents, warp, scannedEntities, scannedAspects, scannedItems);
        this.givenAspects = givenAspects;
        this.themedAspect = themedAspect;
    }

    public UsualResearchItem(ResearchItemResourceLocation key, @Range(from = 1, to = 3) int complexity, List<ResearchItemResourceLocation> parents, int warp, CacheInstanceSupplier<Set<ResourceLocation>> scannedEntities, CacheInstanceSupplier<Set<Aspect>> scannedAspects, CacheInstanceSupplier<Set<ResourceLocation>> scannedItems, @Unmodifiable AspectList<Aspect> givenAspects, Aspect themedAspect) {
        super(key, complexity, parents, warp, scannedEntities, scannedAspects, scannedItems);
        this.givenAspects = givenAspects;
        this.themedAspect = themedAspect;
    }

    @Override
    public @NotNull Aspect getResearchThemedAspect() {
        return themedAspect;
    }

    @Override
    public AspectList<Aspect> getResearchGivenAspects() {
        return givenAspects;
    }

    @Override
    public @UnmodifiableView AspectList<Aspect> getCopyResearchBaseAspects() {
        return givenAspects;
    }
}
