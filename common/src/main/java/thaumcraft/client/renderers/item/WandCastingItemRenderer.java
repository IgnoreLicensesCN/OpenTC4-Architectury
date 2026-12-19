package thaumcraft.client.renderers.item;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.resources.ResourceLocation;

public class WandCastingItemRenderer extends AbstractWandCastingItemRenderer {
    public static final WandCastingItemRenderer INSTANCE = new WandCastingItemRenderer();
    protected WandCastingItemRenderer() {
        super(100);
    }
    public static final ResourceLocation TYPE_CAP_TOP = new ResourceLocation(OpenTC4.MOD_ID, "wand_cap_top");
    public static final ResourceLocation TYPE_CAP_BOTTOM = new ResourceLocation(OpenTC4.MOD_ID, "wand_cap_top");
}
