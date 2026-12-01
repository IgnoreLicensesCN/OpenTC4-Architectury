package thaumcraft.api.research.implexample;

import org.jetbrains.annotations.Range;
import thaumcraft.api.research.interfaces.IThemedAspectOwnerResearch;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

public abstract class ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents
        extends ResearchNoteUnlockedAndCopyableResearchWithParents
        implements IThemedAspectOwnerResearch {
    public ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents(ResearchItemResourceLocation key, @Range(from = 1, to = 3) int complexity, List<ResearchItemResourceLocation> parents) {
        super(key, complexity, parents);
    }
}
