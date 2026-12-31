package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.elementfiller;

import com.linearity.opentc4.utils.collectionlike.fakefilesys.IReadableSingleTypedFakeFileSystem;
import com.linearity.opentc4.utils.collectionlike.fakefilesys.SimpleSingleTypedFakeFileSystem;
import com.linearity.opentc4.utils.jsonparse.GsonDispatcher;
import dev.architectury.registry.ReloadListenerRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;
import thaumcraft.client.gui.thaumonomicon.researchrenders.resourcepackload.DispatchCodecBasedReloadListener;

import java.util.List;
import java.util.Map;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.DEBUG_RESOURCE_PACK_LISTENERS;

public interface IResearchPageElementsFiller extends GsonDispatcher.ResourceLocationTypeOwner {
    List<ResearchPageRenderableElement> getElements();

    GsonDispatcher<IResearchPageElementsFiller> DISPATCHER = new GsonDispatcher<>(IResearchPageElementsFiller.class);
    static void init(){
        DISPATCHER.register(ReferencedElementsFiller.TYPE,ReferencedElementsFiller.class);
        DISPATCHER.register(StoredRenderableElementsFiller.TYPE,StoredRenderableElementsFiller.class);
        DISPATCHER.register(AspectRenderableElementsFiller.TYPE,AspectRenderableElementsFiller.class);

        ReloadListenerRegistry.register(
                PackType.CLIENT_RESOURCES,
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/research_page_elements_filler",
                        DISPATCHER.asDispatchCodec,
                        IResearchPageElementsFiller::onReloaded
                )
        );
    }


    static void initPageDebug() {
        DEBUG_RESOURCE_PACK_LISTENERS.add(
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/research_page_elements_filler",
                        DISPATCHER.asDispatchCodec,
                        IResearchPageElementsFiller::putAll
                )
        );
    }

    class Companion {
        private static final SimpleSingleTypedFakeFileSystem<IResearchPageElementsFiller>
                LOADED_RESEARCH_ELEMENT_FILLER = new SimpleSingleTypedFakeFileSystem<>();
        public static final IReadableSingleTypedFakeFileSystem<
                IResearchPageElementsFiller,
                ? extends IReadableSingleTypedFakeFileSystem<IResearchPageElementsFiller, ?>>
                LOADED_RESEARCH_PAGE_ELEMENT_FILLER_READABLE = LOADED_RESEARCH_ELEMENT_FILLER;
    }
    static void putAll(Map<ResourceLocation, IResearchPageElementsFiller> newData) {
        for (var entry : newData.entrySet()) {
            var key = entry.getKey();
            var value = entry.getValue();
            var namespace = key.getNamespace();
            var paths = key.getPath().split("/");

            if (paths.length == 0) {
                continue;
            }
            Companion.LOADED_RESEARCH_ELEMENT_FILLER.getOrCreateFolderReadable(namespace).putFile(
                    paths, value
            );
        }
    }

    static void onReloaded(Map<ResourceLocation, IResearchPageElementsFiller> newData) {
        Companion.LOADED_RESEARCH_ELEMENT_FILLER.clear();
        putAll(newData);
    }
}
