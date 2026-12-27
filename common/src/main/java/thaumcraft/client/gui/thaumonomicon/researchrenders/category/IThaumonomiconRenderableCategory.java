package thaumcraft.client.gui.thaumonomicon.researchrenders.category;

import com.mojang.serialization.Codec;
import dev.architectury.registry.ReloadListenerRegistry;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.ICategoryIconRenderable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.resourcepackload.DispatchCodecBasedReloadListener;

import java.util.HashMap;
import java.util.Map;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.CATEGORIES;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.DEBUG_RESOURCE_PACK_LISTENERS;

public interface IThaumonomiconRenderableCategory extends ICategoryIconRenderable {

    static void initPageDebug() {
        DEBUG_RESOURCE_PACK_LISTENERS.add(
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/category",
                        IThaumonomiconRenderableCategory.DISPATCH_CODEC,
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


    Map<ResourceLocation, Codec<? extends IThaumonomiconRenderableCategory>>
            REGISTERED_CATEGORIES_TYPE =
            new HashMap<>();
    Codec<IThaumonomiconRenderableCategory> DISPATCH_CODEC = ResourceLocation.CODEC.dispatch(
            IThaumonomiconRenderableCategory::type,
            REGISTERED_CATEGORIES_TYPE::get
    );

    ResourceLocation type();

    static void init() {
        ReloadListenerRegistry.register(
                PackType.CLIENT_RESOURCES,
                new DispatchCodecBasedReloadListener<>(
                        "thaumcraft_researches/category",
                        IThaumonomiconRenderableCategory.DISPATCH_CODEC,
                        ThaumonomiconScreenManager::onCategoriesReloaded
                )
        );
        REGISTERED_CATEGORIES_TYPE.put(
                CommonResearchCategory.TYPE,CommonResearchCategory.CODEC
        );
    }
}
