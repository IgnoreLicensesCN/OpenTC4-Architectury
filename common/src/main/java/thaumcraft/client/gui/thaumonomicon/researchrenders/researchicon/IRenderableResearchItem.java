package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon;

import com.mojang.serialization.Codec;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPages;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.IRenderableResearchDisplayIcon;

import java.util.HashMap;
import java.util.Map;

//dont always relate it to a ResearchItem instance.there could be just a render but no exact research related.
public interface IRenderableResearchItem {
    public static final ThreadLocal<int[]> COORD_PICKING_THREAD_LOCAL_ARRAY = ThreadLocal.withInitial(() -> new int[2]);
    void render(GuiGraphics graphics, int x, int y, float partialTicks,double renderAtResearchItemX, double renderAtResearchItemY);
    void renderOnHover(GuiGraphics graphics, int x, int y, float partialTicks,double mouseAtResearchItemX, double mouseAtResearchItemY);
    void onClick(GuiGraphics graphics, int x, int y, float partialTicks,double clickedResearchItemX, double clickedResearchItemY);
    void suggestedRenderAt(int[]/*{x,y}*/ fillResultIn);
    ResourceLocation type();
    Map<ResourceLocation, Codec<? extends IRenderableResearchItem>> REGISTERED_RESEARCH_ITEM_TYPES =
            new HashMap<>();
    Codec<IRenderableResearchItem> DISPATCH_CODEC = ResourceLocation.CODEC.dispatch(
            IRenderableResearchItem::type,
            REGISTERED_RESEARCH_ITEM_TYPES::get
    );
    static void init(){
        IResearchDisplayPredication.init();
        IRenderableResearchDisplayIcon.init();
        IRenderableResearchPages.init();
        REGISTERED_RESEARCH_ITEM_TYPES.put(ThaumcraftRenderableResearchItem.TYPE,ThaumcraftRenderableResearchItem.CODEC);
        REGISTERED_RESEARCH_ITEM_TYPES.put(
                ChooseOneRenderableResearchItem.TYPE,
                ChooseOneRenderableResearchItem.CODEC);
    }
}
