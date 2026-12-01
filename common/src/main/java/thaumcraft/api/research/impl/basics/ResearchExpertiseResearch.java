package thaumcraft.api.research.impl.basics;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

public class ResearchExpertiseResearch
        extends ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "research_expertise");
    public ResearchExpertiseResearch(){
        super(
                ID,
                1, List.of(/*ResearchIntroducingResearch.ID*/)
        );
    }

    private final AspectList<Aspect> aspects = UnmodifiableAspectList.of(
            Aspects.MIND, 3,
            Aspects.SENSES, 3,
            Aspects.ORDER, 3
    );
    private final Aspect themedAspect = Aspects.MIND;
    @Override
    public @NotNull Aspect getResearchThemedAspect() {
        return themedAspect;
    }

    @Override
    public AspectList<Aspect> getResearchGivenAspects() {
        return aspects;
    }

    @Override
    public @UnmodifiableView AspectList<Aspect> getCopyResearchBaseAspects() {
        return aspects;
    }

}
