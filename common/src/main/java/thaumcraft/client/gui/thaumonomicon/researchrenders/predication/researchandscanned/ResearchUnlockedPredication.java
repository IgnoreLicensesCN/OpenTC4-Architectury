package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.researchandscanned;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

public record ResearchUnlockedPredication(ResearchItemResourceLocation researchID) implements IResearchDisplayPredication {
    public static final Codec<ResearchUnlockedPredication> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ResearchItemResourceLocation.CODEC.fieldOf("research_id").forGetter(ResearchUnlockedPredication::researchID)
            ).apply(i,ResearchUnlockedPredication::new)
    );
    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        var research = ResearchItem.getResearch(researchID());
        if (research == null) {
            return true;
        }
        return research.isLivingEntityCompletedResearch(livingEntity);
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"require_research");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
