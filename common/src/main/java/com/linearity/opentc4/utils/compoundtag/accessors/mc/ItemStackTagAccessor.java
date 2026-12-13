package com.linearity.opentc4.utils.compoundtag.accessors.mc;

import com.linearity.opentc4.utils.compoundtag.accessors.utility.CacheableCompoundTagAccessor;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

//TODO:[maybe wont finished]ItemStackUnmodifiableView and CompoundTagUnmodifiableView
public class ItemStackTagAccessor extends CacheableCompoundTagAccessor<ItemStack> {

    public ItemStackTagAccessor(String tagKey) {
        super(tagKey);
    }

    @Override
    public ItemStack readFromCompoundTag(CompoundTag tag) {
        var result = super.readFromCompoundTag(tag);
        return result.isEmpty() ? ItemStack.EMPTY : result.copy();
    }

    @Override
    public ItemStack readFromCompoundTagWithoutCache(CompoundTag tag) {
        return ItemStack.of(tag.getCompound(tagKey));
    }

    //PROMISE TO ME you WON'T modify it.
    public ItemStack readFromCompoundTagWithoutCopyCache(CompoundTag tag) {
        return super.readFromCompoundTag(tag);
    }

    @Override
    public void writeToCompoundTagWithoutCache(CompoundTag tag, ItemStack value) {
        if (value.isEmpty()) {
            value = ItemStack.EMPTY;
        }
        value = value.copy();
        tag.put(tagKey, value.save(new CompoundTag()));
    }

    @Override
    public void writeToCompoundTag(CompoundTag tag, ItemStack value) {
        if (value == null || value.isEmpty()) {
            value = ItemStack.EMPTY;
        }
        super.writeToCompoundTag(tag, value.copy());
    }

    @Override
    public boolean compoundTagHasKey(CompoundTag tag) {
        return tag.contains(tagKey);
    }

    @Override
    public void removeFromCompoundTag(CompoundTag tag) {
        super.removeFromCompoundTag(tag);
        tag.remove(tagKey);
    }
}
