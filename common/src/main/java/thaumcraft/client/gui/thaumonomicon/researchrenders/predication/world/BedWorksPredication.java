package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.world;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;

//well when i say "works" it means it wont explode...
//but if you're killing a dragon or something you may WANT it explode
public record BedWorksPredication(boolean bedWorks) implements IResearchDisplayPredication {
    public static final Codec<BedWorksPredication> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    Codec.BOOL.fieldOf("bed_works").forGetter(BedWorksPredication::bedWorks)//false->check night
            ).apply(i, BedWorksPredication::new)
    );
    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        var level = livingEntity.level();
        if (level == null) return false;
        return level.dimensionType().bedWorks() == bedWorks();//some level have no day or night so we get here.
    }

    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID,"bed_works_prediction");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
