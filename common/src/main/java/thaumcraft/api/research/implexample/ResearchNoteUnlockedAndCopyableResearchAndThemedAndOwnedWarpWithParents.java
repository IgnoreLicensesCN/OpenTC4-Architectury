package thaumcraft.api.research.implexample;

import org.jetbrains.annotations.Range;
import thaumcraft.api.research.interfaces.IWarpOwnerResearch;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

public abstract class ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpWithParents extends ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents implements IWarpOwnerResearch {
    private final int warp;
    public ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpWithParents(
            ResearchItemResourceLocation key,
            @Range(from = 1, to = 3) int complexity,
            List<ResearchItemResourceLocation> parents,
            int warp
    ) {
        super(key, complexity, parents);
        this.warp = warp;
    }

    @Override
    public int getWarp() {
        return warp;
    }
}
