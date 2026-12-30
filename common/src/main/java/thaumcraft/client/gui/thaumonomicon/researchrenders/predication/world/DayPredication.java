package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.world;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;

public record DayPredication(boolean checkDay) implements IResearchDisplayPredication {
    public static final Codec<DayPredication> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    Codec.BOOL.fieldOf("check_day").forGetter(DayPredication::checkDay)//false->check night
            ).apply(i,DayPredication::new)
    );
    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        var level = livingEntity.level();
        if (level == null) return false;
        if (checkDay()){
            return level.isDay();
        }
        return level.isNight();//some level have no day or night so we get here.
    }

    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID,"day_night_prediction");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
