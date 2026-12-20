package thaumcraft.api.research.impl.eldritch;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.mixin.accessors.PlayerAdvancementsAccessor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

public final class EnterOuterResearch extends ResearchItem {
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"enter_outer");
    public EnterOuterResearch() {
        super(ID);
    }

    public static final ResourceLocation ADVANCEMENT_ENTER_OUTER = new ResourceLocation(OpenTC4.MOD_ID,"story/enter_outer");
    @Override
    public boolean isLivingEntityCompletedResearch(@Nullable LivingEntity living) {
        var result = super.isLivingEntityCompletedResearch(living);
        if (result){
            return true;
        }
        if (living instanceof ServerPlayer serverPlayer){
            var adv = serverPlayer.serverLevel().getServer().getAdvancements().getAdvancement(ADVANCEMENT_ENTER_OUTER);
            var progress = ((PlayerAdvancementsAccessor)serverPlayer.getAdvancements()).getProgress();
            var advancementProgress = progress.get(adv);
            if (advancementProgress != null && advancementProgress.isDone()){
                completeResearchFor(living);
                return true;
            }
        }
        return false;
    }
}
