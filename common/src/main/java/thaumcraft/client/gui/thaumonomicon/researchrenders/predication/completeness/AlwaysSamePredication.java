package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.completeness;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;

public record AlwaysSamePredication(boolean value) implements IResearchDisplayPredication {
    public static final Codec<AlwaysSamePredication> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    Codec.BOOL.fieldOf("value").forGetter(
                            AlwaysSamePredication::value)
            ).apply(i, AlwaysSamePredication::new)
    );
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"always");

    @Override
    public ResourceLocation type() {
        return TYPE;
    }

    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        return value();
    }
}
