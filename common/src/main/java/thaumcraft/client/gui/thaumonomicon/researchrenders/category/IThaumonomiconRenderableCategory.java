package thaumcraft.client.gui.thaumonomicon.researchrenders.category;

import com.linearity.opentc4.utils.jsonparse.GsonDispatcher;
import dev.architectury.registry.ReloadListenerRegistry;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.ICategoryIconRenderable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.resourcepackload.DispatchCodecBasedReloadListener;

import java.util.Map;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CATEGORIES;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.DEBUG_RESOURCE_PACK_LISTENERS;

public interface IThaumonomiconRenderableCategory extends ICategoryIconRenderable,GsonDispatcher.ResourceLocationTypeOwner {

    static void initPageDebug() {
        DEBUG_RESOURCE_PACK_LISTENERS.add(
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/category",
                        DISPATCHER.asDispatchCodec,
                        IThaumonomiconRenderableCategory::onCategoriesForceAdd
                )
        );
    }

    static void onCategoriesForceAdd(Map<ResourceLocation, IThaumonomiconRenderableCategory> newlyAdd) {
        CATEGORIES.putAll(newlyAdd);
    }
    void refresh();
    void renderCurrentCategory(
            GuiGraphics guiGraphics,
            int mouseXInt,
            int mouseYInt,
            float partialTicks
    );
    boolean mouseClicked(double mouseX, double mouseY, int button);
    boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY);
    default boolean categoryCanDisplay() {
        return true;//eldritch category might need this
    }


    GsonDispatcher<IThaumonomiconRenderableCategory> DISPATCHER = new GsonDispatcher<>(IThaumonomiconRenderableCategory.class);

    static void init() {
        ReloadListenerRegistry.register(
                PackType.CLIENT_RESOURCES,
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/category",
                        DISPATCHER.asDispatchCodec,
                        ThaumonomiconScreenManager::onCategoriesReloaded
                )
        );
        DISPATCHER.register(CommonResearchCategory.TYPE,CommonResearchCategory.class);
    }
}
