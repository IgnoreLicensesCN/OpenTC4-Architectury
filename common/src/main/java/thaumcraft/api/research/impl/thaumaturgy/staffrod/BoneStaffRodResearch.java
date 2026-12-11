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

public final class BoneStaffRodResearch extends AspectUnlockableResearchWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"bone_staff_rod");
    public BoneStaffRodResearch() {
        super(ID,GIVEN_ASPECTS, List.of(BONE_WAND_ROD.ID, GREATWOOD_STAFF_ROD.ID));
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.TOOL, 3, Aspects.ENTROPY, 6, Aspects.UNDEAD, 3, Aspects.MAGIC, 3);
}
