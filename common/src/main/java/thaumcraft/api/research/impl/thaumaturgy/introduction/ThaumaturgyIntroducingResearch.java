package thaumcraft.api.research.impl.thaumaturgy.introduction;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.research.implexample.AutoUnlockedResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

public class ThaumaturgyIntroducingResearch extends AutoUnlockedResearchItem {

    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "introduction_thaumaturgy");

    public ThaumaturgyIntroducingResearch(){
        super(ID);
    }
}
