package thaumcraft.api.research.impl.basics;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.research.implexample.AutoUnlockedResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

public final class ResearchBasicResearch extends AutoUnlockedResearchItem {

    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "research_basic");

    public ResearchBasicResearch(){
        super(ID);
    }
}
