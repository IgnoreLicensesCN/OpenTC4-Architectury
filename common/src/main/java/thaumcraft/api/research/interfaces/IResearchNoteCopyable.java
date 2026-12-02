package thaumcraft.api.research.interfaces;

import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;

public interface IResearchNoteCopyable {
    boolean canLivingCopyResearch(LivingEntity living);
    @UnmodifiableView
    AspectList<Aspect> getCopyResearchBaseAspects();
}
