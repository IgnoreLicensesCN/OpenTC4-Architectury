package thaumcraft.api.research.impl.thaumaturgy.staffrod;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class QuartzStaffRodResearch extends AspectUnlockableResearchWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"quartz_staff_rod");
    public QuartzStaffRodResearch() {
        super(ID,GIVEN_ASPECTS, List.of(QUARTZ_WAND_ROD.id, GREATWOOD_STAFF_ROD.id));
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.TOOL, 3, Aspects.ORDER, 6, Aspects.CRYSTAL, 3, Aspects.MAGIC, 3);
}
