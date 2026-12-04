package thaumcraft.api.research.impl.eldritch;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParentsWithWarp;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.PRIME_PEARL;

public final class PrimePearlNodeControlResearch extends AspectUnlockableResearchWithParentsWithWarp {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"prime_pearl_node_control");
    public PrimePearlNodeControlResearch() {
        super(ID, GIVEN_ASPECTS, List.of(PRIME_PEARL.id), 1);
    }
    private static final AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(
            Aspects.AURA,Aspects.MAGIC,Aspects.ORDER,Aspects.ENTROPY
    );
}
