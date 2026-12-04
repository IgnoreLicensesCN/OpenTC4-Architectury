package thaumcraft.api.research.implexample;

import com.linearity.opentc4.OpenTC4;
import lombok.Getter;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Range;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.api.research.interfaces.IResearchParentsOwner;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

@Getter
public abstract class ResearchNoteUnlockedResearchWithParents
        extends ResearchNoteUnlockedResearch
        implements IResearchParentsOwner {
    private final List<ResearchItemResourceLocation> parents;
    public ResearchNoteUnlockedResearchWithParents(
            ResearchItemResourceLocation key,
            @Range(from = 1, to = 3) int complexity,
            List<ResearchItemResourceLocation> parents
            ) {
        super(key, complexity);
        this.parents = parents;
    }

    @Override
    public List<ResearchItemResourceLocation> getParents() {
        return parents;
    }

    @Override
    public boolean canLivingResearch(LivingEntity living) {
        return researchedAllParents(living);
    }

    protected boolean researchedAllParents(LivingEntity living) {
        for (ResearchItemResourceLocation researchKey : getParents()) {
            var researchParent = ResearchItem.getResearch(researchKey);
            if (researchParent == null) {
                OpenTC4.LOGGER.error("Research not found: {}",researchKey);
                return false;
            }
            if (!researchParent.isLivingEntityCompletedResearch(living)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void completeResearchFor(LivingEntity living) {
        for (ResearchItemResourceLocation researchKey : getParents()) {
            var parentResearch = ResearchItem.getResearch(researchKey);
            if (parentResearch != null) {
                parentResearch.completeResearchFor(living);
            }
        }
        super.completeResearchFor(living);
    }
}
