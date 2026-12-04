package thaumcraft.api.research.impl.artifice;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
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

public final class MirrorResearch extends ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"mirror");
    public MirrorResearch() {
        super(ID,
                2,
                List.of(INFUSION.id),
                0,
                () ->   Set.of(EntityType.ENDERMAN.arch$registryName()),
                Set::of,
                () ->   Set.of(Items.ENDER_PEARL.arch$registryName(),Items.END_PORTAL_FRAME.arch$registryName())/*TODO:[maybe wont finished] scanned portal block*/
        );
    }
    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.TRAVEL, 6, Aspects.ELDRITCH, 3, Aspects.DARKNESS, 3, Aspects.CRYSTAL, 3);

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
