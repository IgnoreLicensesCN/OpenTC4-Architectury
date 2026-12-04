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
import static thaumcraft.api.research.impl.golemancy.decorations.TinyFezResearch.WOOLS_SUPPLIER;

public final class TinyGlassesResearch extends AspectUnlockableResearchWithParentsWithWarpAndTriggers {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"tiny_glasses");
    public TinyGlassesResearch() {
        super(ID,GIVEN_ASPECTS, List.of(),0,
                Set::of,
                () -> Set.of(Aspects.CLOTH),
                WOOLS_SUPPLIER
        );
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.CLOTH, 2, Aspects.SENSES, 1, Aspects.GREED, 1);
}
