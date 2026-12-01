package thaumcraft.api.research.impl.basics.introduction;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.research.implexample.AutoUnlockedResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

public class ThaumonomiconIntroducingResearch extends AutoUnlockedResearchItem {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "introduction_thaumonomicon");
    public ThaumonomiconIntroducingResearch(){
        super(ID);
    }
}
