package thaumcraft.api.research.impl.alchemy;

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

public final class TubesResearch extends AspectUnlockableResearchWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"tubes");
    public TubesResearch() {
        super(ID,GIVEN_ASPECTS, List.of(DISTILL_ESSENTIA.ID));
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.WATER, 3, Aspects.MAGIC, 3, Aspects.EXCHANGE, 3);
}
