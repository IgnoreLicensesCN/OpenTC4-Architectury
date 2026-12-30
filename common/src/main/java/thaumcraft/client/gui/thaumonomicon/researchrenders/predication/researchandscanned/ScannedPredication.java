package thaumcraft.client.gui.thaumonomicon.researchrenders.predication.researchandscanned;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;
import thaumcraft.common.lib.resourcelocations.ScannedTypeResourceLocation;

public record ScannedPredication(ScannedTypeResourceLocation scannedType,ResourceLocation scannedID) implements IResearchDisplayPredication {
    public static final Codec<ScannedPredication> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ScannedTypeResourceLocation.CODEC.fieldOf("scanned_type").forGetter(
                            ScannedPredication::scannedType),
                    ResourceLocation.CODEC.fieldOf("scanned_id").forGetter(ScannedPredication::scannedID)
            ).apply(i, ScannedPredication::new)
    );
    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        var scannedInfo = ResearchAndScannedInfo.getFromLiving(livingEntity);
        if (scannedInfo == null) {
            return false;
        }
        return scannedInfo.hasScannedForType(scannedType,scannedID);
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"scanned");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
