package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.completeness;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;

import java.util.List;

public record ResearchDisplayPredicationOr(List<IResearchDisplayPredication> predications) implements IResearchDisplayPredication {
    public static final Codec<ResearchDisplayPredicationOr> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    IResearchDisplayPredication.DISPATCH_CODEC.listOf().fieldOf("conditions_or").forGetter(ResearchDisplayPredicationOr::predications)
            ).apply(i,ResearchDisplayPredicationOr::new)
    );
    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        if (predications.isEmpty()){
            return true;
        }
        for (var predicate : predications){
            if (predicate.entityPassesPredication(livingEntity)){
                return true;
            }
        }
        return false;
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"or");

    @Override
    public ResourceLocation type() {
        return TYPE;
    }
}
