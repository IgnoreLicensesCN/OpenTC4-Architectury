package thaumcraft.client.gui.thaumonomicon;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPages;

import java.util.ArrayList;
import java.util.List;

public class ThaumonomiconScreenManager {
    public static final ResourceLocation THAUMONOMICON_DEFAULT_FRAME = new ResourceLocation(OpenTC4.MOD_ID,"textures/gui/thaumonomicon/thaumonomicon_frame.png");
    public static final ResourceLocation THAUMONOMICON_DEFAULT_BACKGROUND = new ResourceLocation(OpenTC4.MOD_ID,"textures/gui/thaumonomicon/gui_researchback.png");
    public static final ResourceLocation THAUMONOMICON_ELDRITCH_BACKGROUND = new ResourceLocation(OpenTC4.MOD_ID,"textures/gui/thaumonomicon/gui_researchbackeldritch.png");
    public static final ResourceLocation THAUMONOMICON_CATEGORY_BASICS_ICON = new ResourceLocation(OpenTC4.MOD_ID,"textures/gui/thaumonomicon/category/basics/category_icon.png");
    public static final ResourceLocation THAUMONOMICON_CATEGORY_CONTAINER_ICON = new ResourceLocation(OpenTC4.MOD_ID,"textures/gui/thaumonomicon/gui_category_container.png");
    public static final ResourceLocation THAUMONOMICON_CATEGORY_CONTAINER_MASK_ICON = new ResourceLocation(OpenTC4.MOD_ID,"textures/gui/thaumonomicon/gui_category_mask.png");
    public static final ResourceLocation PREV_PAGE_ICON = new ResourceLocation(OpenTC4.MOD_ID,"textures/gui/thaumonomicon/prev_page.png");
    public static final ResourceLocation NEXT_PAGE_ICON = new ResourceLocation(OpenTC4.MOD_ID,"textures/gui/thaumonomicon/next_page.png");
    public static final List<ThaumonomiconRenderableCategory> CATEGORIES = new ArrayList<>();
    public static final List<ThaumonomiconRenderableCategory> CATEGORIES_TO_DISPLAY = new ArrayList<>();
    public static @Nullable IRenderableResearchPages CURRENT_VIEWING_RESEARCH = null;//TODO
    public static final int CURRENT_VIEWING_RESEARCH_PAGE_INDEX = 0;
    public static synchronized void refreshCategoriesToDisplay(){
        CATEGORIES_TO_DISPLAY.clear();
        for(var category : CATEGORIES){
            if (!category.categoryCanDisplay()){
                continue;
            }
            CATEGORIES_TO_DISPLAY.add(category);
        }
    }
    static {
        for (int i=0;i<100;i++){
            CATEGORIES.add(new ThaumonomiconRenderableCategory() {
                @Override
                public List<IRenderableResearchItem> getResearchesToRender() {
                    return List.of();
                }
            });//TEST ONLY
        }
    }
    public static ThaumonomiconRenderableCategory CURRENT_CATEGORY = CATEGORIES.isEmpty() ? null : CATEGORIES.getFirst();
    public static int CURRENT_CATEGORIES_ROLL_INDEX = 0;
    public static double CATEGORY_SCALE = 1F;
    public static final double CATEGORY_SCALE_STEP = 0.1F;
    public static double CATEGORY_SCALE_MIN = 0.1F;
    public static double CATEGORY_SCALE_MAX = 5F;
}
