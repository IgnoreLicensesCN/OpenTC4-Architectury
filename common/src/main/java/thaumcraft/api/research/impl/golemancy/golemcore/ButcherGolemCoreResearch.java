package thaumcraft.api.research.impl.golemancy.golemcore;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParents;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParentsWithWarp;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class ButcherGolemCoreResearch extends AspectUnlockableResearchWithParentsWithWarp {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"butcher_golem_core");
    public ButcherGolemCoreResearch() {
        super(ID,GIVEN_ASPECTS, List.of(GUARD_CORE.ID,HARVEST_CORE.ID),1);
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.WEAPON, 3, Aspects.BEAST, 3, Aspects.SENSES, 3, Aspects.HARVEST, 3);
}
