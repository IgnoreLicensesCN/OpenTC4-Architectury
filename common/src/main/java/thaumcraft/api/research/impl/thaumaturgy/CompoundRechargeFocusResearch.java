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

import static thaumcraft.api.research.ThaumcraftResearches.WAND_RECHARGE_PEDESTAL;

public final class CompoundRechargeFocusResearch extends AspectUnlockableResearchWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"compound_recharge_focus");
    public CompoundRechargeFocusResearch() {
        super(ID,GIVEN_ASPECTS, List.of(WAND_RECHARGE_PEDESTAL.ID));
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.AURA, 6, Aspects.MAGIC, 6, Aspects.EXCHANGE, 6, Aspects.ENERGY, 3, Aspects.TOOL, 3);
}
