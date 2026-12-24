package com.linearity.opentc4.utils.compoundtag.accessors.utility.collection;

import com.linearity.opentc4.mixinattachments.IAccessorCacheableTag;
import com.linearity.opentc4.utils.compoundtag.accessors.*;
import com.linearity.opentc4.utils.compoundtag.accessors.utility.CacheableCompoundTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.IntTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.ListCompoundTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.utility.SimpleCacheableCompoundTagAccessor;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

import java.util.function.Consumer;

public class UnmodifiableObject2IntMapAccessor<K> extends SimpleCacheableCompoundTagAccessor<Object2IntMap<K>> {
    protected final ListCompoundTagAccessor listTagAccessorInternal;
    protected final CompoundTagWriter<K> keyWriter;
    protected final CompoundTagReader<K> keyReader;
    protected final CompoundTagRemover<K> keyRemover;
    protected final CompoundTagExistenceChecker<K> keyExistenceChecker;
    protected final IntTagAccessor valueAccessor;

    public <C extends CompoundTagExistenceChecker<K> &
            CompoundTagReader<K> &
            CompoundTagWriter<K> &
            CompoundTagRemover<K>
            > UnmodifiableObject2IntMapAccessor(String tagKey, C keyAccessor) {
        super(tagKey);
        this.valueAccessor = new IntTagAccessor(tagKey + "_value");
        this.listTagAccessorInternal = new ListCompoundTagAccessor(tagKey);
        this.keyWriter = keyAccessor;
        this.keyReader = keyAccessor;
        this.keyRemover = keyAccessor;
        this.keyExistenceChecker = keyAccessor;
    }

    @Override
    public Object2IntMap<K> readFromCompoundTagWithoutCache(CompoundTag tag) {
        var listTag = listTagAccessorInternal.readFromCompoundTag(tag);
        Object2IntMap<K> result = new Object2IntOpenHashMap<>(listTag.size());
        for (int i = 0; i < listTag.size(); i++) {
            var compoundTag = listTag.getCompound(i);
            var hexCoord = keyReader.readFromCompoundTag(compoundTag);
            var hexType = valueAccessor.readIntFromCompoundTag(compoundTag);
            result.put(hexCoord, hexType);
        }
        result = Object2IntMaps.unmodifiable(result);
        return result;
    }

    @Override
    public void writeToCompoundTagWithoutCache(CompoundTag tag, Object2IntMap<K> value) {
        var listTag = new ListTag();
        for (var entry : value.object2IntEntrySet()) {
            var coord = entry.getKey();
            var hexEntry = entry.getIntValue();
            var compound = new CompoundTag();
            keyWriter.writeToCompoundTag(compound, coord);
            valueAccessor.writeIntToCompoundTag(compound, hexEntry);
            listTag.add(compound);
        }
        listTagAccessorInternal.writeToCompoundTag(tag, listTag);
    }

    public void updateCacheAndValue(CompoundTag tag, Consumer<Object2IntMap<K>> updateAction){
        var cacheableTag = (IAccessorCacheableTag)tag;
        var result = cacheableTag.opentc4$getTagCache(this);
        if (result == null) {
            result = new Object2IntOpenHashMap<>();
        } else {
            result = new Object2IntOpenHashMap<>(result);
        }
        updateAction.accept(result);
        writeToCompoundTag(tag, result);
    }

    @Override
    public boolean compoundTagHasKey(CompoundTag tag) {
        return listTagAccessorInternal.compoundTagHasKey(tag);
    }

    @Override
    public void removeRealValueFromCompoundTag(CompoundTag tag) {
        listTagAccessorInternal.removeFromCompoundTag(tag);
    }
}
