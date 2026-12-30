package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.world;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;

//you may want to check fixed time and night
public record MoonIndexPredication(int index) implements IResearchDisplayPredication {
    public static final Codec<MoonIndexPredication> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ExtraCodecs.NON_NEGATIVE_INT.fieldOf("moon_index").forGetter(MoonIndexPredication::index)//false->check night
            ).apply(i, MoonIndexPredication::new)
    );
    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        var level = livingEntity.level();
        if (level == null) return false;
        return level.getMoonPhase() == index;//some level have no day or night so we get here.
    }

    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID,"moon_index_prediction");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
