package thaumcraft.client.renderers.item;

import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import thaumcraft.common.items.abstracts.IRenderableComponentItem;

public record RenderableComponentInfo(
        IRenderableComponentItem componentItem,
        ItemStack componentStack,
        ResourceLocation renderType,
        BakedModel model
) {
    public RenderableComponentInfo(
            IRenderableComponentItem componentItem,
            ItemStack stack,
            ItemStack parentStack,
            ResourceLocation renderType
    ) {
        this(
                componentItem,
                stack,
                renderType,
                componentItem.opentc4$getBakedModel(stack, parentStack, renderType)
        );
    }
}
