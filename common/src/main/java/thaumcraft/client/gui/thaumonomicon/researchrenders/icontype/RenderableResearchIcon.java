package thaumcraft.client.gui.thaumonomicon.researchrenders.icontype;

import com.mojang.serialization.Codec;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import thaumcraft.client.gui.thaumonomicon.researchrenders.icontype.usuallybackground.ImageIcon;
import thaumcraft.client.gui.thaumonomicon.researchrenders.icontype.usuallyforeground.ItemStackIcon;

import java.util.HashMap;
import java.util.Map;

public interface RenderableResearchIcon {
    void render(GuiGraphics graphics, int x, int y,float partialTicks);

    ResourceLocation type();

    Map<ResourceLocation, Codec<? extends RenderableResearchIcon>> REGISTERED_RESEARCH_ICONS =
            new HashMap<>();
    Codec<RenderableResearchIcon> DISPATCH_CODEC = ResourceLocation.CODEC.dispatch(
            RenderableResearchIcon::type,
            REGISTERED_RESEARCH_ICONS::get
    );
    static void init(){
        REGISTERED_RESEARCH_ICONS.put(ImageIcon.TYPE,ImageIcon.CODEC);
        REGISTERED_RESEARCH_ICONS.put(ItemStackIcon.TYPE,ItemStackIcon.CODEC);
    }
}
