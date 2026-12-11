package thaumcraft.api.research.impl.thaumaturgy.focus;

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

import static thaumcraft.api.research.ThaumcraftResearches.FIRE_FOCUS;
import static thaumcraft.api.research.ThaumcraftResearches.INFUSION;
import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.FIRE_BAT;

public final class HellBatFocusResearch extends ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"hell_bat_focus");
    public HellBatFocusResearch() {
        super(ID,
                2,
                List.of(FIRE_FOCUS.ID,INFUSION.ID),
                2,
                () ->  Set.of(FIRE_BAT().arch$registryName()),
                () ->  Set.of(Aspects.FIRE),
                Set::of
        );
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(
            Aspects.TRAVEL, 3,
            Aspects.BEAST, 3,
            Aspects.FIRE, 3,
            Aspects.MAGIC, 3
    );
    private static final Aspect THEMED_ASPECT = Aspects.TRAVEL;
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
