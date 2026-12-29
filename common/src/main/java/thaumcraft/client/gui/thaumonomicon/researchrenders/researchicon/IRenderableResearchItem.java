package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon;

import com.linearity.opentc4.utils.collectionlike.fakefilesys.IReadableSingleTypedFakeFileSystem;
import com.linearity.opentc4.utils.collectionlike.fakefilesys.SimpleSingleTypedFakeFileSystem;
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

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;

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
                        IRenderableResearchItem::putAllItems
                )
        );

    }

    void suggestedRenderAt(int[]/*{x,y}*/ fillResultIn);
    default void renderPre(GuiGraphics graphics, double x, double y, float partialTicks){};
    void render(GuiGraphics graphics, double x, double y, float partialTicks);
    void renderOnHover(GuiGraphics graphics, double x, double y, float partialTicks);
    boolean onClick(double x, double y, float partialTicks);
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
        Companion.LOADED_RESEARCH_ITEMS.clear();
        putAllItems(newData);
    }
    static void putAllItems(Map<ResourceLocation, IRenderableResearchItem> newData) {
        for (var entry : newData.entrySet()) {
            var key = entry.getKey();
            var value = entry.getValue();
            var namespace = key.getNamespace();
            var paths = key.getPath().split("/");

            if (paths.length == 0) {
                continue;
            }
            Companion.LOADED_RESEARCH_ITEMS.getOrCreateFolderReadable(namespace).putFile(
                    paths, value
            );
        }
    }
    class Companion {
        private static final
        SimpleSingleTypedFakeFileSystem<IRenderableResearchItem> LOADED_RESEARCH_ITEMS = new SimpleSingleTypedFakeFileSystem<>();
        public static final IReadableSingleTypedFakeFileSystem<IRenderableResearchItem,? extends IReadableSingleTypedFakeFileSystem<IRenderableResearchItem,?>>
                LOADED_RESEARCH_ITEMS_READABLE = LOADED_RESEARCH_ITEMS;
    }
}
