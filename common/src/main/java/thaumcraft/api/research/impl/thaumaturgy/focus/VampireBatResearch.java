package thaumcraft.api.research.impl.thaumaturgy.focus;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.FOCAL_MANIPULATION;
import static thaumcraft.api.research.ThaumcraftResearches.HELL_BAT_FOCUS;

public final class VampireBatResearch extends AspectUnlockableResearchWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"vampire_bat");
    public VampireBatResearch() {
        super(ID,GIVEN_ASPECTS, List.of(HELL_BAT_FOCUS.id,FOCAL_MANIPULATION.id));
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.HUNGER, 5, Aspects.LIFE, 5, Aspects.MAGIC, 5);
}
