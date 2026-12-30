package thaumcraft.client.gui.thaumonomicon;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.ObjectIntPair;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.IThaumonomiconRenderableCategory;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem;
import thaumcraft.common.ThaumcraftSounds;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;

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

    public static @Nullable IRenderableResearchPage getCurrentPage() {
        if (CURRENT_VIEWING_RESEARCH_PAGES.isEmpty()) {
            return null;
        }
        try {
            return CURRENT_VIEWING_RESEARCH_PAGES.get((CURRENT_VIEWING_RESEARCH_PAGE_INDEX %=
                    CURRENT_VIEWING_RESEARCH_PAGES.size()));
        } catch (Exception e) {
            OpenTC4.LOGGER.error("", e);
            return null;
        }
    }

    public static @NotNull List<IRenderableResearchPage> CURRENT_VIEWING_RESEARCH_PAGES() {
        return CURRENT_VIEWING_RESEARCH_PAGES;
    }

    private static @NotNull List<IRenderableResearchPage> CURRENT_VIEWING_RESEARCH_PAGES =
            List.of();

    public static int CURRENT_VIEWING_RESEARCH_PAGE_INDEX() {
        return CURRENT_VIEWING_RESEARCH_PAGE_INDEX;
    }

    private static int CURRENT_VIEWING_RESEARCH_PAGE_INDEX = 0;
    private static final Stack<ObjectIntPair<List<IRenderableResearchPage>>>
            PRE_VIEWING_PAGES_AND_INDEX = new Stack<>();

    public static void tryBackToCategories() {
        if (PRE_VIEWING_PAGES_AND_INDEX.isEmpty()) {
            CURRENT_VIEWING_RESEARCH_PAGES = List.of();
            CURRENT_VIEWING_RESEARCH_PAGE_INDEX = 0;
        } else {
            var pair = PRE_VIEWING_PAGES_AND_INDEX.pop();
            CURRENT_VIEWING_RESEARCH_PAGES = pair.left();
            CURRENT_VIEWING_RESEARCH_PAGE_INDEX = pair.rightInt();
        }
    }

    public static void jumpToPages(List<IRenderableResearchPage> jumpTo, int pageIndex) {
        if (!CURRENT_VIEWING_RESEARCH_PAGES.isEmpty()) {
            PRE_VIEWING_PAGES_AND_INDEX.push(new ObjectIntPair<>(
                    CURRENT_VIEWING_RESEARCH_PAGES,
                    CURRENT_VIEWING_RESEARCH_PAGE_INDEX
            ));
        }
        var player = Minecraft.getInstance().player;
        if (player != null) {
            player.level().playLocalSound(
                    player.blockPosition(),
                    ThaumcraftSounds.PAGE,
                    player.getSoundSource(),
                    0.66F,
                    1.0F,
                    false
            );
        }
        CURRENT_VIEWING_RESEARCH_PAGES = jumpTo;
        CURRENT_VIEWING_RESEARCH_PAGE_INDEX = pageIndex;

        if (!CURRENT_VIEWING_RESEARCH_PAGES.isEmpty()) {
            CURRENT_VIEWING_RESEARCH_PAGES.forEach(IRenderableResearchPage::refresh);
        }
    }

    public static void prevPage() {
        var player = Minecraft.getInstance().player;
        if (player != null) {
            player.level().playLocalSound(
                    player.blockPosition(),
                    ThaumcraftSounds.PAGE,
                    player.getSoundSource(),
                    0.66F,
                    1.0F,
                    false
            );
        }
        CURRENT_VIEWING_RESEARCH_PAGE_INDEX = Math.clamp(
                CURRENT_VIEWING_RESEARCH_PAGE_INDEX - 1,
                0,
                CURRENT_VIEWING_RESEARCH_PAGES.size() - 1
        );
        if (!CURRENT_VIEWING_RESEARCH_PAGES.isEmpty()) {
            CURRENT_VIEWING_RESEARCH_PAGES.get(CURRENT_VIEWING_RESEARCH_PAGE_INDEX).refresh();
        }
    }

    public static void nextPage() {
        var player = Minecraft.getInstance().player;
        if (player != null) {
            player.level().playLocalSound(
                    player.blockPosition(),
                    ThaumcraftSounds.PAGE,
                    player.getSoundSource(),
                    0.66F,
                    1.0F,
                    false
            );
        }
        CURRENT_VIEWING_RESEARCH_PAGE_INDEX = Math.clamp(
                CURRENT_VIEWING_RESEARCH_PAGE_INDEX + 1,
                0,
                CURRENT_VIEWING_RESEARCH_PAGES.size() - 1
        );
        if (!CURRENT_VIEWING_RESEARCH_PAGES.isEmpty()) {
            CURRENT_VIEWING_RESEARCH_PAGES.get(CURRENT_VIEWING_RESEARCH_PAGE_INDEX).refresh();
        }
    }


    public static synchronized void refreshCategoriesToDisplay() {
        CATEGORIES_TO_DISPLAY.clear();
        for (var category : CATEGORIES.values()) {
            if (!category.categoryCanDisplay()) {
                continue;
            }
            CATEGORIES_TO_DISPLAY.add(category);
        }
        if (!CATEGORIES_TO_DISPLAY.isEmpty()) {
            CURRENT_CATEGORY = CATEGORIES_TO_DISPLAY.getFirst();
        }
        if (TEST_LOG_FLAG) {
            OpenTC4.LOGGER.warn("current categories:{},displaying:{}", CATEGORIES, CATEGORIES_TO_DISPLAY);
        }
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

    public static @Nullable IThaumonomiconRenderableCategory CURRENT_CATEGORY = null;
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

    public static boolean TEST_LOG_FLAG = true;

    public static void onCategoriesReloaded(Map<ResourceLocation, IThaumonomiconRenderableCategory> newCategories) {
        if (TEST_LOG_FLAG) {
            OpenTC4.LOGGER.warn(
                    "loaded categories:{}", newCategories, new Exception()
            );
        }
        CATEGORIES.clear();
        CATEGORIES.putAll(newCategories);
    }

    //=========================
    public static void initPageDebug() {
        IThaumonomiconRenderableCategory.initPageDebug();
        IRenderableResearchItem.initPageDebug();
//        startWatchingDebugPackFolder(DEBUG_RESOURCE_PACK_PATH.toFile(),
//                ThaumonomiconScreenManager::onDebugResourcePackShouldReload
//        );
    }
//    public static final AtomicReference<FileAlterationMonitor> DEBUG_PACK_MONITOR = new AtomicReference<>(null);

//    public static void startWatchingDebugPackFolder(File debugPackDir, Runnable onReload) {
//        DEBUG_PACK_MONITOR.updateAndGet(existing -> {
//            if (existing != null) {
//                return existing;
//            }
//
//            IOFileFilter dirFilter = FileFilterUtils.directoryFileFilter();
//            IOFileFilter jsonFilter = FileFilterUtils.suffixFileFilter(".json");
//            IOFileFilter pngFilter = FileFilterUtils.suffixFileFilter(".png");
//            IOFileFilter filter = FileFilterUtils.or(dirFilter, jsonFilter, pngFilter);
//
//            var observer = new FileAlterationObserver(debugPackDir, filter);
//            observer.addListener(new FileAlterationListenerAdaptor() {
//                private boolean dirty = false;
//
//                @Override public void onStart(FileAlterationObserver obs) { dirty = false; }
//                @Override public void onFileCreate(File file) { dirty = true; }
//                @Override public void onFileChange(File file) { dirty = true; }
//                @Override public void onFileDelete(File file) { dirty = true; }
//
//                @Override
//                public void onStop(FileAlterationObserver obs) {
//                    if (dirty) {
//                        dirty = false;
//                        Minecraft.getInstance().execute(onReload);
//                    }
//                }
//            });
//
//            FileAlterationMonitor monitor = new FileAlterationMonitor(300, observer);
//            monitor.setThreadFactory(r -> {
//                Thread t = new Thread(r, "opentc4_debug_pack_monitor");
//                t.setDaemon(true);
//                return t;
//            });
//
//            try {
//                monitor.start();
//                return monitor;
//            } catch (Exception e) {
//                OpenTC4.RESOURCE_MANAGER_LOGGER.error("failed to launch file monitor:", e);
//                return null;
//            }
//        });
//    }

//    public static boolean ENABLE_DEBUG_RESOURCE_PACK = true;

    //guys you can test your research pages with this now.
    //just change file and save for reload(or shift-use book)
    public static final Path DEBUG_RESOURCE_PACK_PATH =
            Paths.get("resourcepacks/thaumcraft_debug_pack/");
    public static final List<PreparableReloadListener> DEBUG_RESOURCE_PACK_LISTENERS =
            new ArrayList<>();
//    public static void onDebugResourcePackShouldReload() {
//        if (!ENABLE_DEBUG_RESOURCE_PACK){
//            return;
//        }
//        var resManager = new MultiPackResourceManager(
//                PackType.CLIENT_RESOURCES,
//                List.of(new PathPackResources(
//                                "thaumcraft_debug_resource_pack",
//                        DEBUG_RESOURCE_PACK_PATH, true
//                        )
//                )
//        );
//        var reloadInstance = SimpleDebugReloadInstance.create(
//                resManager,
//                DEBUG_RESOURCE_PACK_LISTENERS,
//                Util.backgroundExecutor(),
//                Minecraft.getInstance(),
//                CompletableFuture.completedFuture(Unit.INSTANCE),
//                false
//        );
//        reloadInstance.done().whenComplete((unused, err) -> {
//            if (err != null/*nil*/) {
//                OpenTC4.RESOURCE_MANAGER_LOGGER.error("", err);
//            }
//            Minecraft.getInstance().execute(() -> {
//                try {
//                    var textureManager = Minecraft.getInstance().getTextureManager();
//                    var pngs = resManager.listResources(
//                            "textures",
//                            location -> location.getPath().endsWith(".png")
//                    );
//                    pngs.forEach((location, resource) -> {
//                        try (var stream = resource.open()) {
//                            var image = NativeImage.read(stream);
//                            DynamicTexture dynamicTexture = new DynamicTexture(image);
//                            textureManager.register(location, dynamicTexture);
//                        } catch (Exception e) {
//                            OpenTC4.RESOURCE_MANAGER_LOGGER.error("Failed to load texture at {}", location, e);
//                        }
//                    });
//                } finally {
//                    resManager.close();
//                }
//            });
//        });
//    }

}