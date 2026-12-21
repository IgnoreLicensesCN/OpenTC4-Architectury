package thaumcraft.common.items.abstracts;

import com.linearity.annotations.InterfaceShouldAttachTo;
import com.linearity.opentc4.client.BakedQuadCachedBakedModel;
import com.linearity.opentc4.mixin.client.accessors.ItemRendererAccessor;
import com.linearity.opentc4.mixin.client.accessors.ModelManagerAccessor;
import com.linearity.opentc4.mixinattachments.BakedQuadCachedItem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.renderers.item.ItemRenderListener;

@Environment(EnvType.CLIENT)
@InterfaceShouldAttachTo(Item.class)
public interface IRenderableComponentItem {
    ResourceLocation opentc4$getComponentModelResourceLocation(ItemStack stack,ItemStack parentStack,@Nullable ResourceLocation parentExpectedType);
    ResourceLocation opentc4$initComponentModelResourceLocation(ItemStack stack,ItemStack parentStack,@Nullable ResourceLocation parentExpectedType);
    default BakedModel opentc4$getBakedModel(ItemStack stack,ItemStack parentStack,@Nullable ResourceLocation parentExpectedType) {
        return IRenderableComponentItem.opentc4$getCacheableBakedModel(opentc4$getComponentModelResourceLocation(stack,parentStack,parentExpectedType),(Item)this);
    }
    default void opentc4$renderAsComponent(
            BakedModel model, ItemRendererAccessor renderer, ItemStack componentStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, @Nullable ResourceLocation renderType, ItemRenderListener.Context context) {
        renderModelListsAsComponent(model, renderer, componentStack, light, overlay, poseStack, consumer, renderType, context);
    }

    static void renderModelListsAsComponent(BakedModel model, ItemRendererAccessor renderer, ItemStack componentStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, @Nullable ResourceLocation renderType, ItemRenderListener.Context context) {
        renderer.opentc4$renderModelLists(model, componentStack, light, overlay, poseStack, consumer);
    }

    static BakedModel opentc4$getCacheableBakedModel(ResourceLocation modelID,Item item){
        var modelmanagerMap = ((ModelManagerAccessor) Minecraft.getInstance().getModelManager()).opentc4$bakedRegistry();
        var got = modelmanagerMap.get(modelID);

        if (got != null && item instanceof BakedQuadCachedItem cached
                && cached.shouldCacheBakedQuad()
                && !(got instanceof BakedQuadCachedBakedModel)
        ) {
            got = new BakedQuadCachedBakedModel(got);
            modelmanagerMap.put(modelID, got);
        }
        return got;
    }
}
