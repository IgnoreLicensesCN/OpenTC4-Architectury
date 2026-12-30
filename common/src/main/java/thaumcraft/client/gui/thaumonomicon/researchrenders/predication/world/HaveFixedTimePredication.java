package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.world;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;

public record HaveFixedTimePredication(boolean haveFixedTime) implements IResearchDisplayPredication {
    public static final Codec<HaveFixedTimePredication> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    Codec.BOOL.fieldOf("have_fixed_night").forGetter(HaveFixedTimePredication::haveFixedTime)//false->check night
            ).apply(i, HaveFixedTimePredication::new)
    );
    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        var level = livingEntity.level();
        if (level == null) return false;
        return level.dimensionType().hasFixedTime() == haveFixedTime();//some level have no day or night so we get here.
    }

    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID,"have_fixed_night_prediction");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
