package thaumcraft.client.gui.thaumonomicon.researchrenders.predication;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.architectury.registry.ReloadListenerRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.resourcepackload.DispatchCodecBasedReloadListener;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public record ReferredPredication(ResourceLocation referred) implements IResearchDisplayPredication {
    public static final Codec<ReferredPredication> CODEC =  RecordCodecBuilder.create(instance -> instance.group(
            ResourceLocation.CODEC.fieldOf("refer_to").forGetter(ReferredPredication::referred)
    ).apply(instance, ReferredPredication::new));
    public static final Map<ResourceLocation, IResearchDisplayPredication> COMPRESSED_PREDICTIONS = new ConcurrentHashMap<>();
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"referred");
    @Override
    public ResourceLocation type() {
        return TYPE;
    }

    @Override
    public boolean entityPassesPredication(LivingEntity livingEntity) {
        var got = COMPRESSED_PREDICTIONS.get(referred());
        if (got == null) {
            return true;
        }
        return got.entityPassesPredication(livingEntity);
    }

    public static void init(){
        ReloadListenerRegistry.register(
                PackType.CLIENT_RESOURCES,
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/research_item_predications",
                        IResearchDisplayPredication.DISPATCH_CODEC,
                        ReferredPredication::onReloaded
                )
        );
    }

    public static void onReloaded(Map<ResourceLocation, IResearchDisplayPredication> newData) {
        COMPRESSED_PREDICTIONS.clear();
        COMPRESSED_PREDICTIONS.putAll(newData);
    }
}
