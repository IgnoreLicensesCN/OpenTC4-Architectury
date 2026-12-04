package thaumcraft.api.research.impl.alchemy;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;
import java.util.Set;

public final class ThaumiumResearch extends ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"thaumium");
    public ThaumiumResearch() {
        super(ID,
                1,
                List.of(/*CRUCIBLE.id*/),
                0,
                Set::of,
                () ->  Set.of(Aspects.METAL),
                Set::of
        );
    }
    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.METAL, 3, Aspects.MAGIC, 3);

    private static final Aspect THEMED_ASPECT = Aspects.METAL;
    @Override
    public @NotNull Aspect getResearchThemedAspect() {
        return THEMED_ASPECT;
    }
    @Override
    public AspectList<Aspect> getResearchGivenAspects() {
        return GIVEN_ASPECTS;
    }
    
    @Override
    public @UnmodifiableView AspectList<Aspect> getCopyResearchBaseAspects() {
        return GIVEN_ASPECTS;
    }
}
