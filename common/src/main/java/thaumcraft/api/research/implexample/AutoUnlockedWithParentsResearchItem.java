package thaumcraft.api.research.implexample;

import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.Set;

public class AutoUnlockedWithParentsResearchItem extends ResearchItem {
    private final Set<ResearchItemResourceLocation> parents;

    public AutoUnlockedWithParentsResearchItem(ResearchItemResourceLocation id,Set<ResearchItemResourceLocation> parents) {
        super(id);
        this.parents = parents;
    }

    @Override
    public boolean isLivingEntityCompletedResearch(@Nullable LivingEntity living) {
        for (var parent : this.parents) {
            var p = ResearchItem.getResearch(parent);
            if (p != null && !p.isLivingEntityCompletedResearch(living)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void completeResearchFor(LivingEntity living) {
        for (var parent : this.parents) {
            var p = ResearchItem.getResearch(parent);
            if (p != null && !p.isLivingEntityCompletedResearch(living)) {
                p.completeResearchFor(living);
            }
        }

    }
}
