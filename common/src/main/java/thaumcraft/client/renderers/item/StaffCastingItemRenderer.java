package thaumcraft.client.renderers.item;

import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandComponentsOwnerItem;

import static thaumcraft.common.items.ThaumcraftItemInstances.PRIMAL_STAFF_ROD;

public class StaffCastingItemRenderer extends AbstractWandCastingItemRenderer{

    public static final StaffCastingItemRenderer INSTANCE = new StaffCastingItemRenderer();
    protected StaffCastingItemRenderer() {
        super(100);
    }
    @Override
    protected String getRodPathFromItemPath(String itemPath){
        return "models/misc/staff_rods/"+itemPath+"/staff_rod.json";
    }
    @Override
    protected String getCapTopPathFromItemPath(String itemPath){
        return "models/misc/staff_caps/"+itemPath+"/staff_cap_top.json";
    }
    @Override
    protected String getCapBottomPathFromItemPath(String itemPath){
        return "models/misc/staff_caps/"+itemPath+"/staff_cap_bottom.json";
    }

    @Override
    protected boolean renderAsLongWand() {
        return true;
    }

    @Override
    protected boolean shouldRenderRuneForRod(Context context) {
        return context.itemStack.getItem() instanceof IWandComponentsOwnerItem componentsOwnerItem && componentsOwnerItem.wandComponentsAnyMatch(
                context.itemStack,i -> i.getItem() == PRIMAL_STAFF_ROD()
        );
    }
}
