package thaumcraft.client.gui.thaumonomicon.researchrenders;

import com.mojang.serialization.Codec;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.icontype.RenderableResearchIcon;
import thaumcraft.client.gui.thaumonomicon.researchrenders.icontype.usuallyforeground.ItemStackIcon;

import java.util.HashMap;
import java.util.Map;

//dont always relate it to a ResearchItem instance.there could be just a render but no exact research related.
public interface RenderableResearchItem {
    void render(GuiGraphics graphics, int x, int y, float partialTicks);
    void renderOnHover(GuiGraphics graphics, int x, int y, float partialTicks);
    ResourceLocation type();
    Map<ResourceLocation, Codec<? extends RenderableResearchItem>> REGISTERED_RESEARCH_ITEM_TYPES =
            new HashMap<>();
    Codec<RenderableResearchItem> DISPATCH_CODEC = ResourceLocation.CODEC.dispatch(
            RenderableResearchItem::type,
            REGISTERED_RESEARCH_ITEM_TYPES::get
    );
    static void init(){
        RenderableResearchIcon.init();
        REGISTERED_RESEARCH_ITEM_TYPES.put(ThaumcraftRenderableResearchItem.TYPE,ThaumcraftRenderableResearchItem.CODEC);
    }
}
