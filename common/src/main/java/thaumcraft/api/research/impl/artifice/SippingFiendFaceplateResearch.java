package thaumcraft.api.research.impl.artifice;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParentsWithWarp;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class SippingFiendFaceplateResearch extends AspectUnlockableResearchWithParentsWithWarp {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"sipping_fiend_faceplate");
    public SippingFiendFaceplateResearch() {
        super(ID,GIVEN_ASPECTS, List.of(THAUMIUM_FORTRESS_ARMOR.ID),3);
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.UNDEAD, 5, Aspects.LIFE, 5, Aspects.ARMOR, 3);
}
