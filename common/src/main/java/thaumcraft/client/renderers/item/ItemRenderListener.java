package thaumcraft.client.renderers.item;

import com.google.common.collect.ClassToInstanceMap;
import com.google.common.collect.MutableClassToInstanceMap;
import com.linearity.opentc4.mixin.client.accessors.ItemRendererAccessor;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import lombok.AllArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.IdentityHashMap;

public abstract class ItemRenderListener implements Comparable<ItemRenderListener> {
    @AllArgsConstructor
    public static class Context {
        public final ItemStack itemStack;
        public final ItemDisplayContext itemDisplayContext;
        public final boolean bl;
        public final PoseStack poseStack;
        public final MultiBufferSource multiBufferSource;
        public final int light;
        public final int overlay;
        public @NotNull BakedModel bakedModel;
        public final Operation<Void> original;
        public final ClassToInstanceMap<?> additionalInfo = MutableClassToInstanceMap.create(new IdentityHashMap<>());
    }

    protected void callOriginal(Context ctx){
        ctx.original.call(
                ctx.itemStack,ctx.itemDisplayContext,ctx.bl,ctx.poseStack,ctx.multiBufferSource,ctx.light,ctx.overlay,ctx.bakedModel
        );
    }

    public final int weight;
    public ItemRenderListener(int weight) {
        this.weight = weight;
    }

    @Override
    public int compareTo(@NotNull ItemRenderListener o) {
        return Integer.compare(weight, o.weight);
    }

    //true if cancel further renderers and vanilla #render
    public abstract boolean render(
            Context context
    );

    public ItemRendererAccessor getItemRenderer() {
        return ((ItemRendererAccessor) Minecraft.getInstance().getItemRenderer());
    }
}
