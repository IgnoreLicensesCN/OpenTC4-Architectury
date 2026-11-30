package thaumcraft.api.research.impl.basics;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.research.implexample.AutoUnlockedResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

public final class AspectDisplayingResearch extends AutoUnlockedResearchItem {
    public AspectDisplayingResearch(){
        super(ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "aspect_displaying"));
    }
}
