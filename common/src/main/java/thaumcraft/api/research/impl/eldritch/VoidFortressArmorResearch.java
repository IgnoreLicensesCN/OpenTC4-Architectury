package thaumcraft.api.research.impl.eldritch;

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

public final class VoidFortressArmorResearch extends AspectUnlockableResearchWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"void_fortress_armor");
    public VoidFortressArmorResearch() {
        super(ID,GIVEN_ASPECTS, List.of(VOID_METAL.id,ENCHANTED_FABRIC.id,ELDRITCH_MAJOR.id));
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(Aspects.ARMOR, 5, Aspects.ELDRITCH, 3, Aspects.CLOTH, 3, Aspects.DARKNESS, 3, Aspects.VOID, 5);
}
