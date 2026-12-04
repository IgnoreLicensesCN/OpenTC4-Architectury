package thaumcraft.api.research.impl.alchemy;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.research.implexample.AutoUnlockedWithParentsResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.Set;

import static thaumcraft.api.research.ThaumcraftResearches.DISTILL_ESSENTIA;

public class JarLabelResearch extends AutoUnlockedWithParentsResearchItem
{
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"jar_label");

    public JarLabelResearch() {
        super(ID, Set.of(DISTILL_ESSENTIA.id));
    }

}
