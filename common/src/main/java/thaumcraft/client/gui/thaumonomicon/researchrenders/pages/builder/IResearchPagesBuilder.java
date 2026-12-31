package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.builder;

import com.linearity.opentc4.utils.collectionlike.fakefilesys.IReadableSingleTypedFakeFileSystem;
import com.linearity.opentc4.utils.collectionlike.fakefilesys.SimpleSingleTypedFakeFileSystem;
import com.linearity.opentc4.utils.jsonparse.GsonDispatcher;
import dev.architectury.registry.ReloadListenerRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.elementfiller.IResearchPageElementsFiller;
import thaumcraft.client.gui.thaumonomicon.researchrenders.resourcepackload.DispatchCodecBasedReloadListener;

import java.util.List;
import java.util.Map;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.DEBUG_RESOURCE_PACK_LISTENERS;

public interface IResearchPagesBuilder extends GsonDispatcher.ResourceLocationTypeOwner {
    List<IRenderableResearchPage> buildResearchPages();

    GsonDispatcher<IResearchPagesBuilder> DISPATCHER = new GsonDispatcher<>(IResearchPagesBuilder.class);
    static void init(){
        IResearchPageElementsFiller.init();
        DISPATCHER.register(LeftRightPageBuilder.TYPE,LeftRightPageBuilder.class);

        ReloadListenerRegistry.register(
                PackType.CLIENT_RESOURCES,
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/research_pages_builder",
                        DISPATCHER.asDispatchCodec,
                        IResearchPagesBuilder::onReloaded
                )
        );
    }


    static void initPageDebug() {
        DEBUG_RESOURCE_PACK_LISTENERS.add(
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/research_pages_builder",
                        DISPATCHER.asDispatchCodec,
                        IResearchPagesBuilder::putAllPages
                )
        );
    }

    class Companion {
        private static final SimpleSingleTypedFakeFileSystem<IResearchPagesBuilder>
                LOADED_RESEARCH_PAGES_BUILDER = new SimpleSingleTypedFakeFileSystem<>();
        public static final IReadableSingleTypedFakeFileSystem<
                IResearchPagesBuilder,
                ? extends IReadableSingleTypedFakeFileSystem<IResearchPagesBuilder, ?>>
                LOADED_RESEARCH_PAGES_BUILDER_READABLE = LOADED_RESEARCH_PAGES_BUILDER;
    }
    static void putAllPages(Map<ResourceLocation, IResearchPagesBuilder> newData) {
        for (var entry : newData.entrySet()) {
            var key = entry.getKey();
            var value = entry.getValue();
            var namespace = key.getNamespace();
            var paths = key.getPath().split("/");

            if (paths.length == 0) {
                continue;
            }
            Companion.LOADED_RESEARCH_PAGES_BUILDER.getOrCreateFolderReadable(namespace).putFile(
                    paths, value
            );
        }
    }

    static void onReloaded(Map<ResourceLocation, IResearchPagesBuilder> newData) {
        Companion.LOADED_RESEARCH_PAGES_BUILDER.clear();
        putAllPages(newData);
    }
}
