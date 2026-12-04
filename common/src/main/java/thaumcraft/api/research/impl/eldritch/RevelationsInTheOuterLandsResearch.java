package thaumcraft.api.research.impl.eldritch;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.api.scan.ThaumcraftScannedTypes;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import static thaumcraft.api.research.ThaumcraftResearches.ENTER_OUTER;
import static thaumcraft.common.items.ThaumcraftItemInstances.GLYPHED_STONE;

public final class RevelationsInTheOuterLandsResearch extends ResearchItem {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "revelations_in_the_outer_lands");
    public RevelationsInTheOuterLandsResearch() {
        super(ID);
    }

    @Override
    public boolean isLivingEntityCompletedResearch(@Nullable LivingEntity living) {
        var researchInfo = ResearchAndScannedInfo.getFromLiving(living);
        if (researchInfo == null) {
            return false;
        }
        return researchInfo.hasScannedForType(ThaumcraftScannedTypes.ITEM, GLYPHED_STONE().arch$registryName()) && ENTER_OUTER.isLivingEntityCompletedResearch(living);
    }

    @Override
    public void completeResearchFor(LivingEntity living) {
        var researchInfo = ResearchAndScannedInfo.getFromLiving(living);
        if (researchInfo == null) {
            return;
        }
        researchInfo.addScannedForType(ThaumcraftScannedTypes.ITEM, GLYPHED_STONE().arch$registryName());
    }
}
