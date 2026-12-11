package thaumcraft.api.research.impl.thaumaturgy.wandrod;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParents;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParentsWithWarp;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.GREATWOOD_WAND_ROD;
import static thaumcraft.api.research.ThaumcraftResearches.INFUSION;

public final class BoneWandRodResearch extends AspectUnlockableResearchWithParentsWithWarp {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "bone_wand_rod");

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(
            Aspects.TOOL, 3,
            Aspects.ENTROPY, 6,
            Aspects.UNDEAD, 3,
            Aspects.MAGIC, 3
    );
    public BoneWandRodResearch() {
        super(ID, GIVEN_ASPECTS, List.of(GREATWOOD_WAND_ROD.ID,INFUSION.ID),1);
    }
}
