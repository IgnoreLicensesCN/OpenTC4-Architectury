package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.usuallybackground;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.IRenderableResearchDisplayIcon;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;

/*both fore and background*/
@AllArgsConstructor
@NoArgsConstructor
public class ImageDisplayIcon implements IRenderableResearchDisplayIcon {
    @SerializedName("image")
    @NonNullParsedValue
    private ResourceLocation imageResourceLocation = Aspect.UNKNOWN.getTextureLoc();
    private int renderWidth = 20;
    private int renderHeight = 20;
//    public static final Codec<ImageDisplayIcon> CODEC = RecordCodecBuilder.create(
//            instance -> instance.group(
//                            ResourceLocation.CODEC
//                                    .fieldOf("image")
//                                    .forGetter(ImageDisplayIcon::imageResourceLocation),
//                            ExtraCodecs.POSITIVE_INT
//                                    .fieldOf("render_width")
//                                    .orElse(20)
//                                    .forGetter(ImageDisplayIcon::renderWidth),
//                            ExtraCodecs.POSITIVE_INT
//                                    .fieldOf("render_height")
//                                    .orElse(20)
//                                    .forGetter(ImageDisplayIcon::renderHeight)
//                    )
//                    .apply(instance, ImageDisplayIcon::of)
//    );

    private static final Long2ObjectMap<Map<ResourceLocation, ImageDisplayIcon>> cache =
            new Long2ObjectOpenHashMap<>();

    private static ImageDisplayIcon of(ResourceLocation resourceLocation, int width, int height) {
        var inner = cache.computeIfAbsent(packInt(width, height), (_ignored) -> new HashMap<>());
        var got = inner.get(resourceLocation);
        if (got == null) {
            got = new ImageDisplayIcon(resourceLocation, width, height);
            inner.put(resourceLocation, got);
        }
        return got;
    }

    private static long packInt(int x, int z) {
        return ((long) x << 32) | (z & 0xFFFFFFFFL);
    }

    @Override
    public void render(GuiGraphics graphics, double x, double y, float partialTicks) {
        graphics.pose().pushPose();
        graphics.pose().translate(x, y, 1);
        blitWithCenteredCoords(
                graphics,
                imageResourceLocation,
                0,
                0,
                renderWidth(),
                renderHeight()
        );
        graphics.pose().popPose();
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID, "image_icon");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    @SerializedName("image")
    public ResourceLocation imageResourceLocation() {
        return imageResourceLocation;
    }

    public int renderWidth() {
        return renderWidth;
    }

    public int renderHeight() {
        return renderHeight;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (ImageDisplayIcon) obj;
        return Objects.equals(this.imageResourceLocation, that.imageResourceLocation) &&
                this.renderWidth == that.renderWidth &&
                this.renderHeight == that.renderHeight;
    }

    @Override
    public int hashCode() {
        return Objects.hash(imageResourceLocation, renderWidth, renderHeight);
    }

    @Override
    public String toString() {
        return "ImageDisplayIcon[" +
                "imageResourceLocation=" + imageResourceLocation + ", " +
                "renderWidth=" + renderWidth + ", " +
                "renderHeight=" + renderHeight + ']';
    }

}
