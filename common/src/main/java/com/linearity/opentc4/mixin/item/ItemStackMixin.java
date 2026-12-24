package com.linearity.opentc4.mixin.item;

import com.google.common.collect.ClassToInstanceMap;
import com.google.common.collect.MutableClassToInstanceMap;
import com.linearity.opentc4.mixinattachments.ExtendedItemStack;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.*;
import thaumcraft.client.renderers.item.IExtendableFakeField;

import static net.minecraft.world.item.ItemStack.EMPTY;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin implements IObjectCacheableFakeFieldOwner, ExtendedItemStack {
    @Mutable
    @Shadow @Final /*@Deprecated*/ private @Nullable Item item;
    @Shadow private int count;
    @Shadow private @Nullable CompoundTag tag;

    @Shadow public abstract boolean isEmpty();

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

    @Override
    public ItemStack opentc4$splitAll() {
        if (item == null || isEmpty()){
            return EMPTY;
        }
        ItemStack newStack = new ItemStack(item,count);
        ((ExtendedItemStack)(Object)newStack).opentc4$forceSetTag(tag);
        this.count = 0;
        this.tag = null;
        return newStack;
    }

    @Override
    public ItemStack opentc4$splitAndShareTag(int amount) {
        var thiz = (ItemStack)(Object)this;
        int j = Math.min(amount, thiz.getCount());
        ItemStack itemStack = thiz.copyWithCount(j);
        thiz.shrink(j);
        return itemStack;
    }
    public ItemStack opentc4$copyAndShareTagWithCount(int i) {
        var thiz = (ItemStack)(Object)this;
        if (thiz.isEmpty()) {
            return EMPTY;
        }
        ItemStack itemStack = this.opentc4$copyAndShareTag();
        itemStack.setCount(i);
        return itemStack;

    }

    @Override
    public ItemStack opentc4$copyAndShareTag() {
        var thiz = (ItemStack)(Object)this;
        if (thiz.isEmpty()) {
            return EMPTY;
        }
        ItemStack itemStack = new ItemStack(item, this.count);
        itemStack.setPopTime(thiz.getPopTime());
        if (this.tag != null) {
            ((ExtendedItemStack)(Object)itemStack).opentc4$forceSetTag(this.tag);
        }

        return itemStack;

    }

    @Override
    public void opentc4$setTo(ItemStack stack) {
        this.opentc4$setToShareTag(stack);
        if (tag != null){
            tag = tag.copy();
        }
    }
    @Override
    public void opentc4$setToShareTag(ItemStack stack) {
        if ((Object)this == EMPTY){
            throw new IllegalStateException("EMPTY stack should not be modified,which will lead to chaos");
        }
        this.item = stack.getItem();
        this.count = stack.getCount();
        this.tag = stack.getTag();
    }

    @Override
    public void opentc4$forceSetTag(CompoundTag compoundTag) {
        this.tag = compoundTag;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    @Override
    public void opentc4$extendFakeFieldTo(Object toObj){
        if (this == toObj){
            return;
        }
        if (!(toObj instanceof ItemStack another)){
            return;
        }
        ItemStack thiz = (ItemStack)(Object)this;
        for (var entry:opentc4$objectCacheMap.entrySet()){
            if (entry.getValue() instanceof IExtendableFakeField<?> extendableFakeFieldNotCasted){
                IExtendableFakeField<ItemStack> extendableFakeField = (IExtendableFakeField<ItemStack>) extendableFakeFieldNotCasted;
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

