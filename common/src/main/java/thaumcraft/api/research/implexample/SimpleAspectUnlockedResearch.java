package thaumcraft.api.research.implexample;

import lombok.Getter;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.api.research.interfaces.IAspectUnlockableResearch;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

@Getter
public class SimpleAspectUnlockedResearch extends ResearchItem implements IAspectUnlockableResearch {
    private final AspectList<Aspect> aspects;

    public SimpleAspectUnlockedResearch(
            ResearchItemResourceLocation key,
            AspectList<Aspect> aspectsCost
    ) {
        super(key);
        this.aspects = UnmodifiableAspectList.of(aspectsCost);
    }

    @Override
    public boolean canLivingCompleteResearchWithAspect(LivingEntity living) {
        return true;
    }

    @Override
    public AspectList<Aspect> getAspectCost() {
        return aspects;
    }

    @Override
    public boolean canLivingResearch(LivingEntity living) {
        return true;
    }
}
