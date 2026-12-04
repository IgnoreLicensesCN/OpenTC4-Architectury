package thaumcraft.api.research.impl.golemancy.decorations;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParentsWithWarpAndTriggers;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;
import java.util.Set;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class TinyHammerResearch extends AspectUnlockableResearchWithParentsWithWarpAndTriggers {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"tiny_hammer");
    public TinyHammerResearch() {
        super(ID,GIVEN_ASPECTS, List.of(),0,
                Set::of,
                () -> Set.of(Aspects.WEAPON),
                Set::of);
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.METAL, 1, Aspects.WEAPON, 2, Aspects.GREED, 1);
}
