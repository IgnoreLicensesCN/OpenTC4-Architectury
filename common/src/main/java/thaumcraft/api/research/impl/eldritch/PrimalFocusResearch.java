package thaumcraft.api.research.impl.eldritch;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.ResearchNoteUnlockedResearchWithParentsAndWarp;
import thaumcraft.api.research.interfaces.*;
import thaumcraft.common.lib.resourcelocations.ClueResourceLocation;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

public final class PrimalFocusResearch
        extends ResearchNoteUnlockedResearchWithParentsAndWarp
        implements
        IThemedAspectOwnerResearch,
        IResearchNoteCopyable,
        IStringBasedSingleResearchClueOwner {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"primal_focus");
    public PrimalFocusResearch() {
        super(ID,
                2,
                List.of(EldritchMinorResearch.ID),
                2
        );
    }

    public static final ClueResourceLocation CLUE = ID.convertToClueResLoc();
    @Override
    public ClueResourceLocation getNeededClue() {
        return CLUE;
    }

    @Override
    public boolean canLivingResearch(LivingEntity living) {
        return super.canLivingResearch(living) || livingHasClue(living);
    }

    private static final AspectList<Aspect> givenAspects = UnmodifiableAspectList.of(
            Aspects.AIR,6,
            Aspects.EARTH,6,
            Aspects.WATER,6,
            Aspects.FIRE,6,
            Aspects.ORDER,6,
            Aspects.ENTROPY,6,
            Aspects.MAGIC,6
    );
    @Override
    public AspectList<Aspect> getResearchGivenAspects() {
        return givenAspects;
    }

    @Override
    public @NotNull("null->empty") Aspect getResearchThemedAspect() {
        return Aspects.MAGIC;
    }

    @Override
    public boolean canLivingCopyResearch(LivingEntity living) {
        return true;
    }

    @Override
    public @UnmodifiableView AspectList<Aspect> getCopyResearchBaseAspects() {
        return givenAspects;
    }
}
