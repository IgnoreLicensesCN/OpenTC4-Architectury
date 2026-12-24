package com.linearity.opentc4.mixin.block.blockentity;

import com.google.common.collect.ClassToInstanceMap;
import com.google.common.collect.MutableClassToInstanceMap;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import thaumcraft.client.renderers.item.IExtendableFakeField;

@Mixin(BlockEntity.class)
public class BlockEntityMixin implements IObjectCacheableFakeFieldOwner {

    @Unique
    private final ClassToInstanceMap<Object> opentc4$objectCacheMap = MutableClassToInstanceMap.create();

    @Override
    public <T> @Nullable T opentc4$getCachedObjectFrom(Class<T> clazz) {
        return opentc4$objectCacheMap.getInstance(clazz);
    }

    @Override
    public <T> void opentc4$putCachedObjectInto(Class<T> clazz, T object) {
        opentc4$objectCacheMap.putInstance(clazz, object);
    }

    @Override
    public void opentc4$removeCachedObjectFrom(Class<?> clazz) {
        opentc4$objectCacheMap.remove(clazz);
    }
    @SuppressWarnings({"unchecked", "rawtypes"})
    @Override
    public void opentc4$extendFakeFieldTo(Object toObj){
        if (this == toObj){
            return;
        }
        if (!(toObj instanceof BlockEntity another)){
            return;
        }
        BlockEntity thiz = (BlockEntity)(Object)this;
        for (var entry:opentc4$objectCacheMap.entrySet()){
            if (entry.getValue() instanceof IExtendableFakeField<?> extendableFakeFieldNotCasted){
                IExtendableFakeField<BlockEntity> extendableFakeField = (IExtendableFakeField<BlockEntity>) extendableFakeFieldNotCasted;
                if (extendableFakeField.canExtendTo(thiz,another)){
                    IObjectCacheableFakeFieldOwner.opentc4$putCachedObjectTo(
                            another,
                            (Class)entry.getKey(),
                            (IExtendableFakeField)entry.getValue()
                    );
                }
            }
        }
    }
}
