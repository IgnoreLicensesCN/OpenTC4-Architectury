package thaumcraft.api.research.impl.artifice;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;
import java.util.Set;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class GrowthLampResearch extends ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"growth_lamp");
    public GrowthLampResearch() {
        super(ID,
                2,
                List.of(ARCANE_LAMP.id,INFUSION.id),
                0,
                Set::of,
                () ->  Set.of(Aspects.LIGHT,Aspects.CROP),
                Set::of
        );
    }
    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.LIGHT, 3, Aspects.PLANT, 6, Aspects.LIFE, 3, Aspects.CROP, 3);

    private static final Aspect THEMED_ASPECT = Aspects.PLANT;
    @Override
    public @NotNull Aspect getResearchThemedAspect() {
        return THEMED_ASPECT;
    }
    @Override
    public AspectList<Aspect> getResearchGivenAspects() {
        return GIVEN_ASPECTS;
    }
    
    @Override
    public @UnmodifiableView AspectList<Aspect> getCopyResearchBaseAspects() {
        return GIVEN_ASPECTS;
    }
}
