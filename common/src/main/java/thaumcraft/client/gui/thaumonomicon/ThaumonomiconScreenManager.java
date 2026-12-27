package thaumcraft.client.gui.thaumonomicon;

import com.linearity.opentc4.OpenTC4;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.resources.CloseableResourceManager;
import net.minecraft.server.packs.resources.MultiPackResourceManager;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.SimpleReloadInstance;
import net.minecraft.util.Unit;
import net.minecraft.util.profiling.InactiveProfiler;
import org.apache.commons.io.filefilter.FileFilterUtils;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.monitor.FileAlterationListenerAdaptor;
import org.apache.commons.io.monitor.FileAlterationMonitor;
import org.apache.commons.io.monitor.FileAlterationObserver;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.IThaumonomiconRenderableCategory;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPages;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class ThaumonomiconScreenManager {
    public static final ResourceLocation THAUMONOMICON_DEFAULT_FRAME = new ResourceLocation(
            OpenTC4.MOD_ID,
            "textures/gui/thaumonomicon/thaumonomicon_frame.png"
    );
    public static final ResourceLocation THAUMONOMICON_DEFAULT_BACKGROUND =
            new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/thaumonomicon/gui_researchback.png");
    public static final ResourceLocation THAUMONOMICON_ELDRITCH_BACKGROUND = new ResourceLocation(
            OpenTC4.MOD_ID,
            "textures/gui/thaumonomicon/gui_researchbackeldritch.png"
    );
    public static final ResourceLocation THAUMONOMICON_CATEGORY_BASICS_ICON = new ResourceLocation(
            OpenTC4.MOD_ID,
            "textures/gui/thaumonomicon/category/basics/category_icon.png"
    );
    public static final ResourceLocation THAUMONOMICON_CATEGORY_CONTAINER_ICON =
            new ResourceLocation(
                    OpenTC4.MOD_ID,
                    "textures/gui/thaumonomicon/gui_category_container.png"
            );
    public static final ResourceLocation THAUMONOMICON_CATEGORY_CONTAINER_MASK_ICON =
            new ResourceLocation(
                    OpenTC4.MOD_ID,
                    "textures/gui/thaumonomicon/gui_category_mask.png"
            );
    public static final ResourceLocation PREV_PAGE_ICON =
            new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/thaumonomicon/prev_page.png");
    public static final ResourceLocation NEXT_PAGE_ICON =
            new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/thaumonomicon/next_page.png");
    public static final Map<ResourceLocation, IThaumonomiconRenderableCategory> CATEGORIES =
            new ConcurrentHashMap<>();
    public static final List<IThaumonomiconRenderableCategory> CATEGORIES_TO_DISPLAY =
            new ArrayList<>();
    public static @Nullable IRenderableResearchPages CURRENT_VIEWING_RESEARCH = null;
    public static final int CURRENT_VIEWING_RESEARCH_PAGE_INDEX = 0;

    public static synchronized void refreshCategoriesToDisplay() {
        CATEGORIES_TO_DISPLAY.clear();
        for (var category : CATEGORIES.values()) {
            if (!category.categoryCanDisplay()) {
                continue;
            }
            CATEGORIES_TO_DISPLAY.add(category);
        }
        if (TEST_FLAG) {
            OpenTC4.LOGGER.warn("current categories:{},{}", CATEGORIES, CATEGORIES_TO_DISPLAY);
        }
        System.out.println(CATEGORIES);
        System.out.println(CATEGORIES_TO_DISPLAY);
    }

//    static {
//        for (int i = 0; i < 100; i++) {
//            CATEGORIES.add(new IThaumonomiconRenderableCategory() {
//                @Override
//                public List<IRenderableResearchItem> getResearchesToRender() {
//                    return List.of();
//                }
//            });//TEST ONLY
//        }
//    }

    public static @Nullable IThaumonomiconRenderableCategory CURRENT_CATEGORY =
            CATEGORIES.isEmpty() ? null : CATEGORIES.values().iterator().next();
    public static int CURRENT_CATEGORIES_ROLL_INDEX = 0;
    public static double CATEGORY_SCALE = 1F;
    public static final double CATEGORY_SCALE_STEP = 0.1F;
    public static double CATEGORY_SCALE_MIN = 0.1F;
    public static double CATEGORY_SCALE_MAX = 5;
    public static double CURRENT_CATEGORY_ITEM_RENDER_AT_X = 0;
    public static double CURRENT_CATEGORY_ITEM_RENDER_AT_Y = 0;
    public static int CURRENT_CATEGORY_X_MIN_DISTANCE_TO_EDGE = 10;
    public static int CURRENT_CATEGORY_Y_MIN_DISTANCE_TO_EDGE = 10;
    public static int CURRENT_RESEARCHES_X_MIN = -100;
    public static int CURRENT_RESEARCHES_X_MAX = 100;
    public static int CURRENT_RESEARCHES_Y_MIN = -100;
    public static int CURRENT_RESEARCHES_Y_MAX = 100;

    public static void init() {
        IThaumonomiconRenderableCategory.init();
        IRenderableResearchItem.init();

        initPageDebug();
    }

    public static boolean TEST_FLAG = true;

    public static void onCategoriesReloaded(Map<ResourceLocation, IThaumonomiconRenderableCategory> newCategories) {
        if (TEST_FLAG) {
            OpenTC4.LOGGER.warn(
                    "loaded categories:{}", newCategories
            );
        }
        CATEGORIES.clear();
        CATEGORIES.putAll(newCategories);
    }

    //=========================
    public static void initPageDebug() {
        IThaumonomiconRenderableCategory.initPageDebug();
        IRenderableResearchItem.initPageDebug();
        startWatchingDebugPackFolder(DEBUG_RESOURCE_PACK_PATH.toFile(),
                ThaumonomiconScreenManager::onDebugResourcePackShouldReload
        );
    }
    public static final AtomicReference<FileAlterationMonitor> DEBUG_PACK_MONITOR = new AtomicReference<>(null);

    public static void startWatchingDebugPackFolder(File debugPackDir, Runnable onReload) {
        DEBUG_PACK_MONITOR.updateAndGet(existing -> {
            if (existing != null) {
                return existing;
            }

            IOFileFilter dirFilter = FileFilterUtils.directoryFileFilter();
            IOFileFilter jsonFilter = FileFilterUtils.suffixFileFilter(".json");
            IOFileFilter pngFilter = FileFilterUtils.suffixFileFilter(".png");
            IOFileFilter filter = FileFilterUtils.or(dirFilter, jsonFilter, pngFilter);

            var observer = new FileAlterationObserver(debugPackDir, filter);
            observer.addListener(new FileAlterationListenerAdaptor() {
                private boolean dirty = false;

                @Override public void onStart(FileAlterationObserver obs) { dirty = false; }
                @Override public void onFileCreate(File file) { dirty = true; }
                @Override public void onFileChange(File file) { dirty = true; }
                @Override public void onFileDelete(File file) { dirty = true; }

                @Override
                public void onStop(FileAlterationObserver obs) {
                    if (dirty) {
                        dirty = false;
                        Minecraft.getInstance().execute(onReload);
                    }
                }
            });

            FileAlterationMonitor monitor = new FileAlterationMonitor(300, observer);
            monitor.setThreadFactory(r -> {
                Thread t = new Thread(r, "opentc4_debug_pack_monitor");
                t.setDaemon(true);
                return t;
            });

            try {
                monitor.start();
                return monitor;
            } catch (Exception e) {
                OpenTC4.RESOURCE_MANAGER_LOGGER.error("failed to launch file monitor:", e);
                return null;
            }
        });
    }

    public static boolean ENABLE_DEBUG_RESOURCE_PACK = true;

    //guys you can test your research pages with this now.
    //just change file and save for reload(or shift-use book)
    public static final Path DEBUG_RESOURCE_PACK_PATH = Paths.get("resourcepacks/thaumcraft_debug_pack/");
    public static final List<PreparableReloadListener> DEBUG_RESOURCE_PACK_LISTENERS = new ArrayList<>();
    public static void onDebugResourcePackShouldReload() {
        if (!ENABLE_DEBUG_RESOURCE_PACK){
            return;
        }
        var resManager = new MultiPackResourceManager(
                PackType.CLIENT_RESOURCES,
                List.of(new PathPackResources(
                                "thaumcraft_debug_resource_pack",
                        DEBUG_RESOURCE_PACK_PATH, true
                        )
                )
        );
        var reloadInstance = SimpleReloadInstance.create(
                resManager,
                DEBUG_RESOURCE_PACK_LISTENERS,
                Util.backgroundExecutor(),
                Minecraft.getInstance(),
                CompletableFuture.completedFuture(Unit.INSTANCE),
                true
        );
        reloadInstance.done().whenComplete((unused, err) -> {
            if (err != null/*nil*/) {
                OpenTC4.RESOURCE_MANAGER_LOGGER.error("", err);
            }
            Minecraft.getInstance().execute(() -> {
                try {
                    var textureManager = Minecraft.getInstance().getTextureManager();
                    var pngs = resManager.listResources(
                            "textures",
                            location -> location.getPath().endsWith(".png")
                    );
                    pngs.forEach((location, resource) -> {
                        try (var stream = resource.open()) {
                            var image = NativeImage.read(stream);
                            DynamicTexture dynamicTexture = new DynamicTexture(image);
                            textureManager.register(location, dynamicTexture);

                        } catch (Exception e) {
                            OpenTC4.RESOURCE_MANAGER_LOGGER.error("Failed to load texture at {}", location, e);
                        }
                    });
                } finally {
                    resManager.close();
                }
            });
        });
    }

}