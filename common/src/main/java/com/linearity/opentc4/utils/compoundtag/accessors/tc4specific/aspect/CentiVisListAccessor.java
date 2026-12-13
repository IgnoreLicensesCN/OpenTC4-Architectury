package com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.aspect;

import com.linearity.opentc4.utils.compoundtag.accessors.utility.CacheableCompoundTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.CompoundTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.IntTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.ListCompoundTagAccessor;
import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.baseimpl.centivis.LinkedHashCentiVisList;

public class CentiVisListAccessor extends CompoundTagAccessor<CentiVisList<Aspect>> {
    protected final ListCompoundTagAccessor listTagAccessorInternal;
    protected final CompoundTagAccessor<Aspect> keyAccessor;
    protected final IntTagAccessor valueAccessor;
    public CentiVisListAccessor(String tagKey) {
        super(tagKey);
        this.keyAccessor = new AspectAccessor(tagKey + "_aspect");
        this.valueAccessor = new IntTagAccessor(tagKey + "_amount");
        this.listTagAccessorInternal = new ListCompoundTagAccessor(tagKey);
    }

    @Override
    public CentiVisList<Aspect> readFromCompoundTag(CompoundTag tag) {
        var listTag = listTagAccessorInternal.readFromCompoundTag(tag);
        Object2IntLinkedOpenHashMap<Aspect> result = new Object2IntLinkedOpenHashMap<>(listTag.size());
        for (int i = 0; i < listTag.size(); i++) {
            var compoundTag = listTag.getCompound(i);
            var hexCoord = keyAccessor.readFromCompoundTag(compoundTag);
            var hexType = valueAccessor.readIntFromCompoundTag(compoundTag);
            result.put(hexCoord, hexType);
        }
        return new LinkedHashCentiVisList<>(result);
    }

    public void readFromCompoundTagInto(CompoundTag tag,CentiVisList<Aspect> into) {
        var listTag = listTagAccessorInternal.readFromCompoundTag(tag);
        for (int i = 0; i < listTag.size(); i++) {
            var compoundTag = listTag.getCompound(i);
            var hexCoord = keyAccessor.readFromCompoundTag(compoundTag);
            var hexType = valueAccessor.readIntFromCompoundTag(compoundTag);
            into.addAll(hexCoord, hexType);
        }
    }

    @Override
    public void writeToCompoundTag(CompoundTag tag, CentiVisList<Aspect> toWrite) {
        var listTag = new ListTag();
        toWrite.forEach((key,intValue) -> {
            var compound = new CompoundTag();
            keyAccessor.writeToCompoundTag(compound, key);
            valueAccessor.writeIntToCompoundTag(compound, intValue);
            listTag.add(compound);
        });
        listTagAccessorInternal.writeToCompoundTag(tag, listTag);
    }

    @Override
    public void removeFromCompoundTag(CompoundTag tag) {
        listTagAccessorInternal.removeFromCompoundTag(tag);
    }

    @Override
    public boolean compoundTagHasKey(CompoundTag tag) {
        return listTagAccessorInternal.compoundTagHasKey(tag);
    }

    public static class WrappedAndCopyForReturn extends CacheableCompoundTagAccessor.WrappedAndCopyForReturn<CentiVisList<Aspect>,CentiVisListAccessor> {
        public WrappedAndCopyForReturn(String key) {
            super(new CentiVisListAccessor(key));
        }

        @Override
        public CentiVisList<Aspect> copyResult(CentiVisList<Aspect> toCopy) {
            var result = new LinkedHashCentiVisList<>(toCopy.size());
            result.addAll(toCopy);
            return result;
        }


        public void readFromCompoundTagInto(CompoundTag tag, CentiVisList<Aspect> into) {
            accessorWrapped.readFromCompoundTagInto(tag,into);
        }
    }
}
