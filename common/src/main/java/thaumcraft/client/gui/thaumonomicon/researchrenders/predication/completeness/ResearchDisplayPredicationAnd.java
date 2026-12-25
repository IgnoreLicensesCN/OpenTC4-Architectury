package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.completeness;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;

import java.util.List;

public record ResearchDisplayPredicationAnd(List<IResearchDisplayPredication> predications) implements IResearchDisplayPredication {
    public static final Codec<ResearchDisplayPredicationAnd> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    IResearchDisplayPredication.DISPATCH_CODEC.listOf().fieldOf("conditions_and").forGetter(
                            ResearchDisplayPredicationAnd::predications)
            ).apply(i, ResearchDisplayPredicationAnd::new)
    );
    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        if (predications.isEmpty()){
            return true;
        }
        for (var predicate : predications){
            if (!predicate.entityPassesPredication(livingEntity)){
                return false;
            }
        }
        return true;
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"and");

    @Override
    public ResourceLocation type() {
        return TYPE;
    }
}
