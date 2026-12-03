package thaumcraft.api.research.impl.artifice;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class FluxScrubberResearch extends AspectUnlockableResearchWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"flux_scrubber");
    public FluxScrubberResearch() {
        super(ID,GIVEN_ASPECTS, List.of(VIS_POWER.id, ARCANE_BELLOWS.id,TUBES.id,INFUSION.id));
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.MAGIC, 3, Aspects.TRAP, 3, Aspects.AIR, 3, Aspects.WATER, 3);
}
