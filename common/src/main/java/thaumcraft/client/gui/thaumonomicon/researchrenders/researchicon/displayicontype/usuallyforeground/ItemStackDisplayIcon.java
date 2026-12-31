package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.usuallyforeground;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.ItemStack;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.IRenderableResearchDisplayIcon;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ItemStackDisplayIcon implements IRenderableResearchDisplayIcon {
    @SerializedName("itemstack")
    @NonNullParsedValue
    public ItemStack itemStack = ItemStack.EMPTY;
    @SerializedName("render_scale_x")
    public float scaleX = 1;
    @SerializedName("render_scale_y")
    public float scaleY = 1;
//    public static final Codec<ItemStackDisplayIcon> CODEC = RecordCodecBuilder.create(
//            instance -> instance.group(
//                            ItemStack.CODEC.fieldOf("itemstack")
//                                    .forGetter(ItemStackDisplayIcon::getItemStack),
//                            ExtraCodecs.POSITIVE_FLOAT.fieldOf("render_scale_x")
//                                    .orElse(1F)
//                                    .forGetter(ItemStackDisplayIcon::getScaleX),
//                            ExtraCodecs.POSITIVE_FLOAT.fieldOf("render_scale_y")
//                                    .orElse(1F)
//                                    .forGetter(ItemStackDisplayIcon::getScaleY)
//                    )
//                    .apply(instance, ItemStackDisplayIcon::new)
//    );

    @Override
    public void render(GuiGraphics graphics, double x, double y, float partialTicks) {
        graphics.pose().pushPose();
        graphics.pose().translate((float) x-8, (float) y-8, 0);
        graphics.pose().scale(scaleX,scaleY,1);
        graphics.renderItem(itemStack, 0, 0);
        graphics.pose().popPose();
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"itemstack");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
