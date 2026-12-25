package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.completeness;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;

public record ResearchDisplayPredicationNot(IResearchDisplayPredication innerPredication) implements IResearchDisplayPredication {
    public static final Codec<ResearchDisplayPredicationNot> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    IResearchDisplayPredication.DISPATCH_CODEC.fieldOf("condition_not").forGetter(
                            ResearchDisplayPredicationNot::innerPredication)
            ).apply(i, ResearchDisplayPredicationNot::new)
    );
    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        return !innerPredication.entityPassesPredication(livingEntity);
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"not");

    @Override
    public ResourceLocation type() {
        return TYPE;
    }
}
