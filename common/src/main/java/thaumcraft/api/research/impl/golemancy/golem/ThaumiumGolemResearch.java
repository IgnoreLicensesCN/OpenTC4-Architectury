package thaumcraft.api.research.impl.golemancy.golem;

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

public final class ThaumiumGolemResearch extends ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"thaumium_golem");
    public ThaumiumGolemResearch() {
        super(ID,2, List.of(IRON_GOLEM.id,THAUMIUM.id));
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.SOUL, 10, Aspects.MOTION, 10, Aspects.METAL, 3, Aspects.MAGIC, 3, Aspects.EXCHANGE, 3);
    private static final Aspect THEMED_ASPECT = Aspects.SOUL;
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
