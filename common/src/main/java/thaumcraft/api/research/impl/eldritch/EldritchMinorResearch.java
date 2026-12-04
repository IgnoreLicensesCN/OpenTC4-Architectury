package thaumcraft.api.research.impl.eldritch;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

public final class EldritchMinorResearch extends ResearchItem {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"eldritch_minor");
    public EldritchMinorResearch() {
        super(ID);
    }
}
