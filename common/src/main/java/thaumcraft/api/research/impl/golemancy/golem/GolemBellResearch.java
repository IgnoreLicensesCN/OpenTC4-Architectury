package thaumcraft.api.research.impl.golemancy.golem;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.research.implexample.AutoUnlockedWithParentsResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.Set;

import static thaumcraft.api.research.ThaumcraftResearches.STRAW_GOLEM;

public final class GolemBellResearch extends AutoUnlockedWithParentsResearchItem {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "golem_bell");
    public GolemBellResearch() {
        super(ID, Set.of(STRAW_GOLEM.ID));
    }
}
