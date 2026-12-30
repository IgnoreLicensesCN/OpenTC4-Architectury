package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.world;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;
//well when i say "works" it means it wont explode...
//but if you're killing a dragon or something you may WANT it explode
public record RespawnAnchorWorksPredication(boolean respawnAnchorWorks) implements IResearchDisplayPredication {
    public static final Codec<RespawnAnchorWorksPredication> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    Codec.BOOL.fieldOf("respawn_anchor_works").forGetter(RespawnAnchorWorksPredication::respawnAnchorWorks)//false->check night
            ).apply(i, RespawnAnchorWorksPredication::new)
    );
    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        var level = livingEntity.level();
        if (level == null) return false;
        return level.dimensionType().respawnAnchorWorks() == respawnAnchorWorks();//some level have no day or night so we get here.
    }

    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID,"respawn_anchor_works_prediction");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
