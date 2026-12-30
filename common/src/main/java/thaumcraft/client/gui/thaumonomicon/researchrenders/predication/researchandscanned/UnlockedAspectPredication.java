package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.researchandscanned;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;

public record UnlockedAspectPredication(
        AspectResourceLocation aspectID) implements IResearchDisplayPredication {
    public static final Codec<UnlockedAspectPredication> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    AspectResourceLocation.CODEC.fieldOf("aspect_id").forGetter(
                            UnlockedAspectPredication::aspectID)
            ).apply(i, UnlockedAspectPredication::new)
    );

    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        var aspect = Aspect.getAspect(aspectID);
        if (aspect == null) {
            return true;
        }
        return aspect.hasDiscoveredBy(livingEntity);
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "unlocked_aspect");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
