package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.linearity.opentc4.utils.collectionlike.fakefilesys.IReadableSingleTypedFakeFileSystem;
import com.linearity.opentc4.utils.collectionlike.fakefilesys.SimpleSingleTypedFakeFileSystem;
import com.linearity.opentc4.utils.jsonparse.GsonDispatcher;
import dev.architectury.registry.ReloadListenerRegistry;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import thaumcraft.client.gui.thaumonomicon.researchrenders.resourcepackload.DispatchCodecBasedReloadListener;

import java.util.Map;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.DEBUG_RESOURCE_PACK_LISTENERS;

public interface IRenderableResearchPage extends GsonDispatcher.ResourceLocationTypeOwner {
    GsonDispatcher<IRenderableResearchPage> DISPATCHER = new GsonDispatcher<>(IRenderableResearchPage.class);

    class Companion {
        private static final SimpleSingleTypedFakeFileSystem<IRenderableResearchPage>
                LOADED_RESEARCH_PAGES = new SimpleSingleTypedFakeFileSystem<>();
        public static final IReadableSingleTypedFakeFileSystem<
                IRenderableResearchPage,
                ? extends IReadableSingleTypedFakeFileSystem<IRenderableResearchPage, ?>>
                LOADED_RESEARCH_PAGES_READABLE = LOADED_RESEARCH_PAGES;
    }

    static void onReloaded(Map<ResourceLocation, IRenderableResearchPage> newData) {
        Companion.LOADED_RESEARCH_PAGES.clear();
        putAllPages(newData);
    }

    static void putAllPages(Map<ResourceLocation, IRenderableResearchPage> newData) {
        for (var entry : newData.entrySet()) {
            var key = entry.getKey();
            var value = entry.getValue();
            var namespace = key.getNamespace();
            var paths = key.getPath().split("/");

            if (paths.length == 0) {
                continue;
            }
            Companion.LOADED_RESEARCH_PAGES.getOrCreateFolderReadable(namespace).putFile(
                    paths, value
            );
        }
    }

    static void initPageDebug() {
        DEBUG_RESOURCE_PACK_LISTENERS.add(
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/research_pages",
                        DISPATCHER.asDispatchCodec,
                        IRenderableResearchPage::putAllPages
                )
        );
    }

    default void refresh() {
    }

    boolean mouseClicked(double mouseX, double mouseY, int button);

    boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY);

    void renderCurrentPage(
            GuiGraphics guiGraphics,
            int mouseXInt,
            int mouseYInt,
            float partialTicks
    );

    static void init() {
        ElementRenderingPage.init();
        DISPATCHER.register(LeftRightPairedPage.TYPE, LeftRightPairedPage.class);
        DISPATCHER.register(ElementRenderingPage.TYPE, ElementRenderingPage.class);
        DISPATCHER.register(CraftingTableRecipePageByID.TYPE, CraftingTableRecipePageByID.class);
        DISPATCHER.register(CraftingTableRecipePageHardcoded.TYPE, CraftingTableRecipePageHardcoded.class);
        DISPATCHER.register(AspectRenderableResearchPage.TYPE, AspectRenderableResearchPage.class);

        ReloadListenerRegistry.register(
                PackType.CLIENT_RESOURCES,
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/research_pages",
                        DISPATCHER.asDispatchCodec,
                        IRenderableResearchPage::onReloaded
                )
        );
    }
}
