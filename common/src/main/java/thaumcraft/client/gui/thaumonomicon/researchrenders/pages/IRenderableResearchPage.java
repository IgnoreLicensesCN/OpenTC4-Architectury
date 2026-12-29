package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.linearity.opentc4.utils.collectionlike.fakefilesys.IReadableSingleTypedFakeFileSystem;
import com.linearity.opentc4.utils.collectionlike.fakefilesys.SimpleSingleTypedFakeFileSystem;
import com.mojang.serialization.Codec;
import dev.architectury.registry.ReloadListenerRegistry;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import thaumcraft.client.gui.thaumonomicon.researchrenders.resourcepackload.DispatchCodecBasedReloadListener;

import java.util.HashMap;
import java.util.Map;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.DEBUG_RESOURCE_PACK_LISTENERS;

public interface IRenderableResearchPage {

    ResourceLocation type();

    Map<ResourceLocation, Codec<? extends IRenderableResearchPage>> REGISTERED_RESEARCH_ITEM_TYPES =
            new HashMap<>();
    Codec<IRenderableResearchPage> DISPATCH_CODEC = ResourceLocation.CODEC.dispatch(
            IRenderableResearchPage::type,
            REGISTERED_RESEARCH_ITEM_TYPES::get
    );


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
                        DISPATCH_CODEC,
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
        REGISTERED_RESEARCH_ITEM_TYPES.put(LeftRightPairedPage.TYPE, LeftRightPairedPage.CODEC);
        REGISTERED_RESEARCH_ITEM_TYPES.put(ElementRenderingPage.TYPE, ElementRenderingPage.CODEC);
        REGISTERED_RESEARCH_ITEM_TYPES.put(CraftingTableRecipePageByID.TYPE, CraftingTableRecipePageByID.CODEC);

        ReloadListenerRegistry.register(
                PackType.CLIENT_RESOURCES,
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/research_pages",
                        DISPATCH_CODEC,
                        IRenderableResearchPage::onReloaded
                )
        );
    }
}
