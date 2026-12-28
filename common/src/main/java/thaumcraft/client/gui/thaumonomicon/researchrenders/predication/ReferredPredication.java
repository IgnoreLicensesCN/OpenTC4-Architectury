package thaumcraft.client.gui.thaumonomicon.researchrenders.predication;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.architectury.registry.ReloadListenerRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.IThaumonomiconRenderableCategory;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem;
import thaumcraft.client.gui.thaumonomicon.researchrenders.resourcepackload.DispatchCodecBasedReloadListener;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.DEBUG_RESOURCE_PACK_LISTENERS;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.ENABLE_DEBUG_RESOURCE_PACK;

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
                        "thaumcraft_researches/predications",
                        IResearchDisplayPredication.DISPATCH_CODEC,
                        ReferredPredication::onReloaded
                )
        );
    }
    public static void initPageDebug(){
        DEBUG_RESOURCE_PACK_LISTENERS.add(
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/predications",
                        IResearchDisplayPredication.DISPATCH_CODEC,
                        COMPRESSED_PREDICTIONS::putAll
                )
        );
    }

    public static void onReloaded(Map<ResourceLocation, IResearchDisplayPredication> newData) {
        if (!ENABLE_DEBUG_RESOURCE_PACK){
            COMPRESSED_PREDICTIONS.clear();
        }
        COMPRESSED_PREDICTIONS.putAll(newData);
    }
}
