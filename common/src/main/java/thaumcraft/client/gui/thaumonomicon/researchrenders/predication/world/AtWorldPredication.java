package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.world;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;

public record AtWorldPredication(ResourceLocation dimensionID) implements IResearchDisplayPredication {
    public static final Codec<AtWorldPredication> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ResourceLocation.CODEC.fieldOf("dimension_id").forGetter(AtWorldPredication::dimensionID)
            ).apply(i,AtWorldPredication::new)
    );
    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        var level = livingEntity.level();
        if (level == null) return false;
        return level.dimension().location().equals(dimensionID);
    }

    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID,"at_level");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}

