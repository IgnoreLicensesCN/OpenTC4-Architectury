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
import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.BRAINY_ZOMBIE;
import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.GIANT_BRAINY_ZOMBIE;
import static thaumcraft.common.items.ThaumcraftItemInstances.QUICK_SILVER;

public final class BrainJarResearch extends ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"brain_jar");
    public BrainJarResearch() {
        super(ID,
                2,
                List.of(INFUSION.id),
                3,
                () -> Set.of(BRAINY_ZOMBIE().arch$registryName(),GIANT_BRAINY_ZOMBIE().arch$registryName()),
                Set::of,
                () -> Set.of(QUICK_SILVER().arch$registryName())
        );
    }
    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.HUNGER, 3, Aspects.MIND, 3, Aspects.UNDEAD, 3, Aspects.GREED, 3);

    private static final Aspect THEMED_ASPECT = Aspects.HUNGER;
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
