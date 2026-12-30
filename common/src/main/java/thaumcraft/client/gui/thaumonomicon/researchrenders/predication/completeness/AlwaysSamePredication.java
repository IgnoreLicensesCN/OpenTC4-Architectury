package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.completeness;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;

public class AlwaysSamePredication implements IResearchDisplayPredication {
    public static final Codec<AlwaysSamePredication> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    Codec.BOOL.fieldOf("value").forGetter(
                            AlwaysSamePredication::value)
            ).apply(i, AlwaysSamePredication::of)
    );
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"always");

    public final boolean value;
    public boolean value(){
        return value;
    }
    private AlwaysSamePredication(boolean value) {
        this.value = value;
    }

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        return value;
    }
    public static final AlwaysSamePredication TRUE = new AlwaysSamePredication(true);
    public static final AlwaysSamePredication FALSE = new AlwaysSamePredication(false);
    public static AlwaysSamePredication of(boolean value) {
        return value ? TRUE : FALSE;
    }
}
