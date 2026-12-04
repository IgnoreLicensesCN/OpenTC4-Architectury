package thaumcraft.api.research.impl.eldritch;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class EssentiaReservoirResearch extends ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"essentia_reservoir");
    public EssentiaReservoirResearch() {
        super(ID,2, List.of(VOID_METAL.id,ESSENTIA_CENTRIFUGE.id,INFUSION.id));
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.WATER, 5, Aspects.VOID, 3, Aspects.EXCHANGE, 3, Aspects.MAGIC, 5, Aspects.VOID, 5);
    private static final Aspect THEMED_ASPECT = Aspects.WATER;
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
