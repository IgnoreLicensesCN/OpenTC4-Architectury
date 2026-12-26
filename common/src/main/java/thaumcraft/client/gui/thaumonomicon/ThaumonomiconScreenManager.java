package thaumcraft.client.gui.thaumonomicon;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.IThaumonomiconRenderableCategory;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPages;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
    public static final Map<ResourceLocation, IThaumonomiconRenderableCategory> CATEGORIES = new ConcurrentHashMap<>();
    public static final List<IThaumonomiconRenderableCategory> CATEGORIES_TO_DISPLAY =
            new ArrayList<>();
    public static @Nullable IRenderableResearchPages CURRENT_VIEWING_RESEARCH = null;//TODO
    public static final int CURRENT_VIEWING_RESEARCH_PAGE_INDEX = 0;

    public static synchronized void refreshCategoriesToDisplay() {
        CATEGORIES_TO_DISPLAY.clear();
        for (var category : CATEGORIES.values()) {
            if (!category.categoryCanDisplay()) {
                continue;
            }
            CATEGORIES_TO_DISPLAY.add(category);
        }
        if (TEST_FLAG){
            OpenTC4.LOGGER.warn("current categories:{},{}",CATEGORIES,CATEGORIES_TO_DISPLAY);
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
    }

    public static boolean TEST_FLAG = true;
    public static void onCategoriesReloaded(Map<ResourceLocation, IThaumonomiconRenderableCategory> newCategories) {
        if (TEST_FLAG) {
            OpenTC4.LOGGER.warn(
                    "loaded categories:{}",newCategories
            );
        }
        CATEGORIES.clear();
        CATEGORIES.putAll(newCategories);
    }
}
