package thaumcraft.api.research.implexample;

import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Range;
import thaumcraft.api.research.interfaces.IResearchNoteCopyable;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

public abstract class ResearchNoteUnlockedAndCopyableResearchWithParents
        extends ResearchNoteUnlockedResearchWithParents
    implements IResearchNoteCopyable
{
    public ResearchNoteUnlockedAndCopyableResearchWithParents(ResearchItemResourceLocation key, @Range(from = 1, to = 3) int complexity, List<ResearchItemResourceLocation> parents) {
        super(key, complexity, parents);
    }
    @Override
    public boolean canLivingCopyResearch(LivingEntity living) {
        return canLivingResearch(living);
    }
}
