package thaumcraft.api.research.implexample;

import lombok.Getter;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Range;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.api.research.interfaces.IResearchNoteCreatableResearch;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

@Getter
public abstract class ResearchNoteUnlockedResearch extends ResearchItem implements IResearchNoteCreatableResearch {

    private final @Range(from = 1, to = 3) int complexity;

    public ResearchNoteUnlockedResearch(
            ResearchItemResourceLocation key,
            @Range(from = 1, to = 3) int complexity
    ) {
        super(key);
        this.complexity = complexity;
    }

    @Override
    public boolean canLivingCreateResearchNote(LivingEntity living) {
        return canLivingResearch(living);
    }

    @Override
    public @Range(from = 1, to = 3) int getComplexity() {
        return complexity;
    }
}
