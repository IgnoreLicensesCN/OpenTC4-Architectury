package thaumcraft.api.research.interfaces;

import net.minecraft.world.entity.LivingEntity;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;

public interface IAspectUnlockableResearch extends IResearchableResearch {
    //do not check if cost is enough here.
    boolean canLivingCompleteResearchWithAspect(LivingEntity living);
    AspectList<Aspect> getAspectCost();
}
