package thaumcraft.client.renderers.item;

import net.minecraft.resources.ResourceLocation;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandComponentsOwnerItem;

import static thaumcraft.common.items.ThaumcraftItemInstances.PRIMAL_STAFF_ROD;

public class StaffCastingItemRenderer extends AbstractWandCastingItemRenderer{

    public static final StaffCastingItemRenderer INSTANCE = new StaffCastingItemRenderer();
    protected StaffCastingItemRenderer() {
        super(100);
    }

    @Override
    public ResourceLocation getWandFocusType() {
        return TYPE_STAFF_FOCUS;
    }

    @Override
    public ResourceLocation getCapTopType() {
        return TYPE_STAFF_CAP_TOP;
    }

    @Override
    public ResourceLocation getCapBottomType() {
        return TYPE_STAFF_CAP_BOTTOM;
    }

    @Override
    protected boolean renderAsLongWand() {
        return true;
    }

}
