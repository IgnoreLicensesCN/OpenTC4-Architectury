package thaumcraft.api.research.implexample;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

public class AutoUnlockedResearchItem extends ResearchItem {
    public AutoUnlockedResearchItem(ResearchItemResourceLocation key) {
        super(key);
    }

    @Override
    public boolean isLivingEntityCompletedResearch(@Nullable LivingEntity living) {
        return true;
    }

    @Override
    public void completeResearchFor(LivingEntity living) {

    }
}
