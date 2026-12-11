package thaumcraft.api.research.impl.artifice;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class ArcaneBellowsResearch extends AspectUnlockableResearchWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"arcane_bellows");
    public ArcaneBellowsResearch() {
        super(ID,GIVEN_ASPECTS, List.of(INFERNAL_FURNACE.ID));
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.AIR, 6, Aspects.MECHANISM, 3, Aspects.MOTION, 3);
}
