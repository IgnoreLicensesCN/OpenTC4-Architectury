package thaumcraft.api.research.impl.basics;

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

import static thaumcraft.api.research.ThaumcraftResearches.NODE_PRESERVE;
import static thaumcraft.api.research.ThaumcraftResearches.NODE_TAKE_IT_ALL;

public class NodeJarResearch
        extends ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"node_jar");
    public NodeJarResearch() {
        super(ID,3, List.of(NODE_PRESERVE.key));
    }

    public static final @Unmodifiable AspectList<Aspect> givenAspects = UnmodifiableAspectList.of(
            Aspects.AURA, 6,
            Aspects.GREED, 3,
            Aspects.MOTION, 3
    );
    private final Aspect themedAspect = Aspects.AURA;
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
