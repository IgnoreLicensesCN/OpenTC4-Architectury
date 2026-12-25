package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.mojang.serialization.Codec;
import net.minecraft.resources.ResourceLocation;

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
    static void init(){
        //TODO
    }
}
