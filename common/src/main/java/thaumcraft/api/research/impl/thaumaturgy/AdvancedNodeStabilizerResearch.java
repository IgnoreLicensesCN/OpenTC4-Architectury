package thaumcraft.api.research.impl.thaumaturgy;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.NODE_STABILIZER;

public final class AdvancedNodeStabilizerResearch extends AspectUnlockableResearchWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"advanced_node_stabilizer");
    public AdvancedNodeStabilizerResearch() {
        super(ID,GIVEN_ASPECTS, List.of(NODE_STABILIZER.ID));
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.AURA, 9, Aspects.MAGIC, 6, Aspects.ORDER, 6, Aspects.ENERGY, 6);
}
