package thaumcraft.api.research.implexample;

import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.api.research.interfaces.IAspectUnlockableResearch;
import thaumcraft.api.research.interfaces.IResearchParentsOwner;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

public class AspectUnlockableResearchWithParents extends SimpleAspectUnlockedResearch
        implements IAspectUnlockableResearch, IResearchParentsOwner {

    private final List<ResearchItemResourceLocation> parents;
    public AspectUnlockableResearchWithParents(
            ResearchItemResourceLocation key,
            @Unmodifiable AspectList<Aspect> aspectsCost,
            List<ResearchItemResourceLocation> parents
    ) {
        super(key,aspectsCost);
        this.parents = parents;
    }

    @Override
    public boolean canLivingCompleteResearchWithAspect(LivingEntity living) {
        for (var parentKey : getParents()) {
            var parentResearch = ResearchItem.getResearch(parentKey);
            if (parentResearch != null) {
                if (!parentResearch.isLivingEntityCompletedResearch(living)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public List<ResearchItemResourceLocation> getParents() {
        return parents;
    }

    @Override
    public boolean canLivingResearch(LivingEntity living) {
        return canLivingCompleteResearchWithAspect(living);
    }
}
