package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon;

import com.mojang.serialization.Codec;
import dev.architectury.registry.ReloadListenerRegistry;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.IRenderableResearchDisplayIcon;
import thaumcraft.client.gui.thaumonomicon.researchrenders.resourcepackload.DispatchCodecBasedReloadListener;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.DEBUG_RESOURCE_PACK_LISTENERS;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.ENABLE_DEBUG_RESOURCE_PACK;

//dont always relate it to a ResearchItem instance.there could be just a render but no exact research related.
public interface IRenderableResearchItem {
    ThreadLocal<int[]> COORD_PICKING_THREAD_LOCAL_ARRAY = ThreadLocal.withInitial(() -> new int[2]);

    static void initPageDebug() {
        IResearchDisplayPredication.initPageDebug();
        IRenderableResearchDisplayIcon.initPageDebug();
        IRenderableResearchPage.initPageDebug();
        DEBUG_RESOURCE_PACK_LISTENERS.add(
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/research_item",
                        IRenderableResearchItem.DISPATCH_CODEC,
                        IRenderableResearchItem::onCategoriesForceAdd
                )
        );

    }
    static void onCategoriesForceAdd(Map<ResourceLocation, IRenderableResearchItem> newlyAdd) {
        LOADED_RESEARCH_ITEMS.putAll(newlyAdd);
    }

    void suggestedRenderAt(int[]/*{x,y}*/ fillResultIn);
    default void renderPre(GuiGraphics graphics, double x, double y, float partialTicks, double renderAtResearchItemX, double renderAtResearchItemY){};
    void render(GuiGraphics graphics, double x, double y, float partialTicks, double renderAtResearchItemX, double renderAtResearchItemY);
    void renderOnHover(GuiGraphics graphics, double x, double y, float partialTicks, double mouseAtResearchItemX, double mouseAtResearchItemY);
    boolean onClick(double x, double y, float partialTicks, double clickedResearchItemX, double clickedResearchItemY);
    ResourceLocation type();
    Map<ResourceLocation, Codec<? extends IRenderableResearchItem>> REGISTERED_RESEARCH_ITEM_TYPES = new ConcurrentHashMap<>();
    Codec<IRenderableResearchItem> DISPATCH_CODEC = ResourceLocation.CODEC.dispatch(
            IRenderableResearchItem::type,
            REGISTERED_RESEARCH_ITEM_TYPES::get
    );
    static void init(){
        IResearchDisplayPredication.init();
        IRenderableResearchDisplayIcon.init();
        IRenderableResearchPage.init();
        REGISTERED_RESEARCH_ITEM_TYPES.put(
                ThaumcraftRenderableResearchItem.TYPE,
                ThaumcraftRenderableResearchItem.CODEC
        );
        REGISTERED_RESEARCH_ITEM_TYPES.put(
                AspectsResearchItem.TYPE,
                AspectsResearchItem.CODEC
        );
        REGISTERED_RESEARCH_ITEM_TYPES.put(
                ChooseOneRenderableResearchItem.TYPE,
                ChooseOneRenderableResearchItem.CODEC
        );
        REGISTERED_RESEARCH_ITEM_TYPES.put(
                MultiRenderableResearchItem.TYPE,
                MultiRenderableResearchItem.CODEC
        );
        ReloadListenerRegistry.register(
                PackType.CLIENT_RESOURCES,
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/research_item",
                        DISPATCH_CODEC,
                        IRenderableResearchItem::onReloaded
                )
        );
    }
    static void onReloaded(Map<ResourceLocation, IRenderableResearchItem> newData) {
        if (!ENABLE_DEBUG_RESOURCE_PACK) {
            LOADED_RESEARCH_ITEMS.clear();
        }
        LOADED_RESEARCH_ITEMS.putAll(newData);
    }
    Map<ResourceLocation,IRenderableResearchItem> LOADED_RESEARCH_ITEMS = new ConcurrentHashMap<>();
}
