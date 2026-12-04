package thaumcraft.api.research.impl.golemancy.golemcore;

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

public final class SortingGolemCoreResearch extends AspectUnlockableResearchWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"sorting_golem_core");
    public SortingGolemCoreResearch() {
        super(ID,GIVEN_ASPECTS, List.of(EMPTY_CORE.id,FILL_CORE.id,INFUSION.id));
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.VOID, 3, Aspects.EXCHANGE, 3, Aspects.GREED, 3, Aspects.HUNGER, 3);
}
