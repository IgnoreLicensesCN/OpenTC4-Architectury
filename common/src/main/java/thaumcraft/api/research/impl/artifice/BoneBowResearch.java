package thaumcraft.api.research.impl.artifice;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.api.research.implexample.ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents;
import thaumcraft.api.scan.ThaumcraftScannedTypes;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

public final class BoneBowResearch extends ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "bone_bow");

    public BoneBowResearch() {
        super(ID,
                1,
                List.of()
        );
    }

    private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of(
            Aspects.WEAPON, 3,
            Aspects.AIR, 3,
            Aspects.MOTION, 3
    );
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
    public boolean canLivingResearch(LivingEntity living) {
        ResearchAndScannedInfo info = ResearchAndScannedInfo.getFromLiving(living);
        if (info == null) {
            return false;
        }
        var scanned = info.getScannedForTypeView(ThaumcraftScannedTypes.ITEM);
        if (!scanned.contains(Items.BOW.arch$registryName())
                || !scanned.contains(Items.BONE.arch$registryName())) {
            return false;
        }
        return super.canLivingResearch(living);
    }

    @Override
    public @UnmodifiableView AspectList<Aspect> getCopyResearchBaseAspects() {
        return GIVEN_ASPECTS;
    }
}