package thaumcraft.api.research.impl.eldritch;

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
import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.PRIMAL_ORB;
import static thaumcraft.common.items.ThaumcraftItemInstances.PRIMAL_FOCUS;

public final class PrimalStaffRodResearch extends ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"primal_staff_rod");
    public PrimalStaffRodResearch() {
        super(ID,
                3,
                List.of(FOCUS_PRIMAL.ID,SILVERWOOD_STAFF_ROD.ID,BONE_STAFF_ROD.ID,GREATWOOD_STAFF_ROD.ID,BLAZE_STAFF_ROD.ID,REED_STAFF_ROD.ID,OBSIDIAN_STAFF_ROD.ID,QUARTZ_STAFF_ROD.ID,ICE_STAFF_ROD.ID),
                3,
                () -> Set.of(PRIMAL_ORB().arch$registryName()),
                Set::of,
                () -> Set.of(PRIMAL_FOCUS().arch$registryName())
        );
    }
    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.AIR, 9, Aspects.EARTH, 9, Aspects.FIRE, 9, Aspects.WATER, 9, Aspects.ORDER, 9, Aspects.ENTROPY, 9, Aspects.TOOL, 9, Aspects.MAGIC, 12);

    private static final Aspect THEMED_ASPECT = Aspects.MAGIC;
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
