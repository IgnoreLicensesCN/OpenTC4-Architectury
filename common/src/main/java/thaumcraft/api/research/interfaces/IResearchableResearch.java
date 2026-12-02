package thaumcraft.api.research.interfaces;

import net.minecraft.world.entity.LivingEntity;

public interface IResearchableResearch {
    boolean canLivingResearch(LivingEntity living);
}
