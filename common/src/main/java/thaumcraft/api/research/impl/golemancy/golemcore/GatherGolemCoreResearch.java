package thaumcraft.api.research.impl.golemancy.golemcore;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.research.implexample.AutoUnlockedWithParentsResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.Set;

import static thaumcraft.api.research.ThaumcraftResearches.STRAW_GOLEM;

public final class GatherGolemCoreResearch extends AutoUnlockedWithParentsResearchItem {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "gather_golem_core");
    public GatherGolemCoreResearch() {
        super(ID, Set.of(STRAW_GOLEM.id));
    }
}
