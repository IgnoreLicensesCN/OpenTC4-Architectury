package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.mojang.serialization.Codec;
import dev.architectury.registry.ReloadListenerRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem;
import thaumcraft.client.gui.thaumonomicon.researchrenders.resourcepackload.DispatchCodecBasedReloadListener;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public interface IRenderableResearchPages {
    ResourceLocation type();
    Map<ResourceLocation, Codec<? extends IRenderableResearchPages>> REGISTERED_RESEARCH_ITEM_TYPES =
            new HashMap<>();
    Codec<IRenderableResearchPages> DISPATCH_CODEC = ResourceLocation.CODEC.dispatch(
            IRenderableResearchPages::type,
            REGISTERED_RESEARCH_ITEM_TYPES::get
    );

    Map<ResourceLocation, IRenderableResearchPages> LOADED_RESEARCH_PAGES = new ConcurrentHashMap<>();
    static void onReloaded(Map<ResourceLocation, IRenderableResearchPages> newData) {
        LOADED_RESEARCH_PAGES.clear();
        LOADED_RESEARCH_PAGES.putAll(newData);
    }
    static void init(){
        //TODO

        ReloadListenerRegistry.register(
                PackType.CLIENT_RESOURCES,
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/research_pages",
                        DISPATCH_CODEC,
                        IRenderableResearchPages::onReloaded
                )
        );
    }
}
