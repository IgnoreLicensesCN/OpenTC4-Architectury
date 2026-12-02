package thaumcraft.api.research.impl.basics;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.RESEARCH_MASTERY;

public final class ResearchDupeResearch
        extends ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpWithParents
{
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "research_dupe");

    public ResearchDupeResearch() {
        super(ID,
                3,
                List.of(RESEARCH_MASTERY.id),
                1);
    }
    private static final AspectList<Aspect> GIVEN_ASPECTS =
            UnmodifiableAspectList.of(
                    Aspects.MIND, 6,
                    Aspects.EXCHANGE, 3,
                    Aspects.SENSES, 3,
                    Aspects.GREED, 3,
                    Aspects.CRAFT, 3
            );
    private static final Aspect THEMED_ASPECT = Aspects.MIND;

    @Override
    public @NotNull("null->empty") Aspect getResearchThemedAspect() {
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
