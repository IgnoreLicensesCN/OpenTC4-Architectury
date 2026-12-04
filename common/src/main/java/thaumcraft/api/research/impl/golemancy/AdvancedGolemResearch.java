package thaumcraft.api.research.impl.golemancy;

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

public final class AdvancedGolemResearch extends ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"advanced_golem");
    public AdvancedGolemResearch() {
        super(ID,2, List.of(INFUSION.id,AIR_GOLEM_UPGRADE.id,EARTH_GOLEM_UPGRADE.id,FIRE_GOLEM_UPGRADE.id,WATER_GOLEM_UPGRADE.id,ORDER_GOLEM_UPGRADE.id,ENTROPY_GOLEM_UPGRADE.id),5);
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.LIFE, 3, Aspects.ENERGY, 3, Aspects.MIND, 6, Aspects.SENSES, 3);
    private static final Aspect THEMED_ASPECT = Aspects.MIND;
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
