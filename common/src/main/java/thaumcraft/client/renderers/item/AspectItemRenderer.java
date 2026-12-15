package thaumcraft.client.renderers.item;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.items.displayhelper.AspectItem;

import static thaumcraft.api.aspects.Aspects.ASPECT_RESOURCE_LOCATION_TO_ITEM_SUPPLIER_MAP;

public class AspectItemRenderer extends ItemRenderListener{
    public static final AspectItemRenderer INSTANCE = new AspectItemRenderer(100);
    protected AspectItemRenderer(int weight) {
        super(weight);
    }

    private ItemStack unknownAspectItemStack = null;
    @Override
    public boolean render(Context context) {
        var item = context.itemStack.getItem();
        if (item instanceof AspectItem aspectItem) {
            var p = Minecraft.getInstance().player;
            if (p != null) {
                if (!aspectItem.aspect.hasDiscoveredBy(p) && !p.isCreative()) {
                    if (unknownAspectItemStack == null) {
                        unknownAspectItemStack = ASPECT_RESOURCE_LOCATION_TO_ITEM_SUPPLIER_MAP.get(Aspect.UNKNOWN.aspectKey).get().getDefaultInstance();
                    }
                    context.bakedModel = Minecraft.getInstance().getItemRenderer().getModel(
                            unknownAspectItemStack,
                            p.level(),p,0
                    );
                }
            }
        }
        return false;
    }
}
