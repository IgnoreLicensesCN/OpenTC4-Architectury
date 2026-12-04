package thaumcraft.api.research.impl.eldritch;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpWithParents;
import thaumcraft.api.research.implexample.ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class VoidWandCapResearch extends ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"void_wand_cap");
    public VoidWandCapResearch() {
        super(ID,3, List.of(THAUMIUM_WAND_CAP.id, VOID_METAL.id),1);
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.VOID, 5, Aspects.ELDRITCH, 5, Aspects.TOOL, 3, Aspects.MAGIC, 3, Aspects.AURA, 3);
    private static final Aspect THEMED_ASPECT = Aspects.VOID;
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
