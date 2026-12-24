package thaumcraft.client.gui.thaumonomicon.researchrenders.icontype.usuallyforeground;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import thaumcraft.client.gui.thaumonomicon.researchrenders.icontype.RenderableResearchIcon;

@Getter
@AllArgsConstructor
public class ItemStackIcon implements RenderableResearchIcon {
    public final ItemStack itemStack;
    public static final Codec<ItemStackIcon> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            ItemStack.CODEC.fieldOf("itemstack").forGetter(ItemStackIcon::getItemStack)
                    )
                    .apply(instance, ItemStackIcon::new)
    );

    @Override
    public void render(GuiGraphics graphics, int x, int y,float partialTicks) {
        graphics.renderItem(itemStack, x-8, y-8);
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"itemstack");
    @Override
    public ResourceLocation type() {
        return TYPE;
    }
}
