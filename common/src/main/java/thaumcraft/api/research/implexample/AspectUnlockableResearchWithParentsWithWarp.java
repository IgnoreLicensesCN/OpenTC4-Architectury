package thaumcraft.api.research.implexample;

import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.api.research.interfaces.IAspectUnlockableResearch;
import thaumcraft.api.research.interfaces.IResearchParentsOwner;
import thaumcraft.api.research.interfaces.IWarpOwnerResearch;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

public class AspectUnlockableResearchWithParentsWithWarp extends AspectUnlockableResearchWithParents implements IWarpOwnerResearch {
    public final int warp;
    public AspectUnlockableResearchWithParentsWithWarp(
            ResearchItemResourceLocation key,
            @Unmodifiable AspectList<Aspect> aspectsCost,
            List<ResearchItemResourceLocation> parents,
            int warp
    ) {
        super(key, aspectsCost, parents);
        this.warp = warp;
    }

    @Override
    public int getWarp() {
        return warp;
    }
}
