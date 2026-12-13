package com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.aspect;

import com.linearity.opentc4.utils.compoundtag.accessors.CompoundTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.IntTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.ListCompoundTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.utility.CacheableCompoundTagAccessor;
import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.LinkedHashAspectList;

public class ModifiableAspectListAccessor extends CompoundTagAccessor<AspectList<Aspect>> {
    protected final ListCompoundTagAccessor listTagAccessorInternal;
    protected final CompoundTagAccessor<Aspect> keyAccessor;
    protected final IntTagAccessor valueAccessor;
    public ModifiableAspectListAccessor(String tagKey) {
        super(tagKey);
        this.keyAccessor = new AspectAccessor(tagKey + "_aspect");
        this.valueAccessor = new IntTagAccessor(tagKey + "_amount");
        this.listTagAccessorInternal = new ListCompoundTagAccessor(tagKey);
    }

    @Override
    public AspectList<Aspect> readFromCompoundTag(CompoundTag tag) {
        var listTag = listTagAccessorInternal.readFromCompoundTag(tag);
        Object2IntLinkedOpenHashMap<Aspect> result = new Object2IntLinkedOpenHashMap<>(listTag.size());
        for (int i = 0; i < listTag.size(); i++) {
            var compoundTag = listTag.getCompound(i);
            var hexCoord = keyAccessor.readFromCompoundTag(compoundTag);
            var hexType = valueAccessor.readIntFromCompoundTag(compoundTag);
            result.put(hexCoord, hexType);
        }
        return LinkedHashAspectList.viewOf(result);
    }


    public void readFromCompoundTagInto(CompoundTag tag,AspectList<Aspect> readInto) {
        readInto.clear();
        var listTag = listTagAccessorInternal.readFromCompoundTag(tag);
        for (int i = 0; i < listTag.size(); i++) {
            var compoundTag = listTag.getCompound(i);
            var hexCoord = keyAccessor.readFromCompoundTag(compoundTag);
            var hexType = valueAccessor.readIntFromCompoundTag(compoundTag);
            readInto.put(hexCoord, hexType);
        }
    }

    @Override
    public void writeToCompoundTag(CompoundTag tag, AspectList<Aspect> toWrite) {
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
    public boolean compoundTagHasKey(CompoundTag tag) {
        return listTagAccessorInternal.compoundTagHasKey(tag);
    }
    public static class WrappedAndCopyForReturn
            extends CacheableCompoundTagAccessor.WrappedAndCopyForReturn<AspectList<Aspect>,
            ModifiableAspectListAccessor> {
        public WrappedAndCopyForReturn(String key) {
            super(new ModifiableAspectListAccessor(key));
        }

        @Override
        public AspectList<Aspect> copyResult(AspectList<Aspect> toCopy) {
            var result = new LinkedHashAspectList<>(toCopy.size());
            result.addAll(toCopy);
            return result;
        }


        public void readFromCompoundTagInto(CompoundTag tag, AspectList<Aspect> into) {
            accessorWrapped.readFromCompoundTagInto(tag,into);
        }
    }

    @Override
    public void removeFromCompoundTag(CompoundTag tag) {
        listTagAccessorInternal.removeFromCompoundTag(tag);
    }
}
