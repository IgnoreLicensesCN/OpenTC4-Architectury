package thaumcraft.api.research.impl.eldritch;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

public final class EldritchMajorResearch extends ResearchItem {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"eldritch_major");
    public EldritchMajorResearch() {
        super(ID);
    }
}
