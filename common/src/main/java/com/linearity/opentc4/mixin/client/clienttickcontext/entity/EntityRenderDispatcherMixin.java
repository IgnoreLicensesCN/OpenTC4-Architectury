package com.linearity.opentc4.mixin.client.clienttickcontext.entity;

import com.linearity.opentc4.OpenTC4;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderDispatcherMixin {
    @Shadow
    public abstract <T extends Entity> EntityRenderer<? super T> getRenderer(T arg);

    @WrapMethod(
            method = "shouldRender"
    )
    private <E extends Entity> boolean shouldRender(E entity, Frustum frustum, double d, double e, double f, Operation<Boolean> original){
        if (this.getRenderer(entity) == null){
            return false;
        }
        return original.call(entity,frustum,d,e,f);
    }

    @WrapMethod(
            method = "getPackedLightCoords"
    )
    private <E extends Entity> int getPackedLightCoords(E entity, float f, Operation<Integer> original){
        if (this.getRenderer(entity) == null){
            OpenTC4.LOGGER.error("entity {} {} has no renderer",entity,entity.getType());
            return 0;
        }
        return original.call(entity,f);
    }
}
