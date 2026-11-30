package thaumcraft.api.research.impl.thaumaturgy;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.research.implexample.AutoUnlockedResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

public class BasicThaumaturgyResearch extends AutoUnlockedResearchItem {

    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "basic_thaumaturgy");

    public BasicThaumaturgyResearch(){
        super(ID);
    }
}
