package com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.aspect;

import com.linearity.opentc4.utils.compoundtag.accessors.utility.CacheableCompoundTagAccessor;
import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
import net.minecraft.nbt.CompoundTag;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.baseimpl.centivis.LinkedHashCentiVisList;

public class CentiVisListAccessor extends AspectListLikeAccessor<
        LinkedHashCentiVisList<Aspect>,
        Object2IntLinkedOpenHashMap<Aspect>,
        CentiVisList<Aspect>
        > {

    public CentiVisListAccessor(String tagKey) {
        super(tagKey);
    }

    @Override
    protected LinkedHashCentiVisList<Aspect> mapToAspectList(Object2IntLinkedOpenHashMap<Aspect> map) {
        return LinkedHashCentiVisList.viewOf(map);
    }

    @Override
    protected Object2IntLinkedOpenHashMap<Aspect> createNewMap(int size) {
        return new Object2IntLinkedOpenHashMap<>(size);
    }

    public static class WrappedAndCopyForReturn extends
            CacheableCompoundTagAccessor.WrappedAndCopyForReturn<
                    LinkedHashCentiVisList<Aspect>,CentiVisList<Aspect>,
                    CentiVisListAccessor
                    > {
        public WrappedAndCopyForReturn(String key) {
            super(new CentiVisListAccessor(key));
        }

        @Override
        public LinkedHashCentiVisList<Aspect> copyResult(LinkedHashCentiVisList<Aspect> toCopy) {
            var result = new LinkedHashCentiVisList<>(toCopy.size());
            result.addAll(toCopy);
            return result;
        }


        public void readFromCompoundTagInto(CompoundTag tag, CentiVisList<Aspect> into) {
            accessorWrapped.readFromCompoundTagInto(tag, into);
        }
    }
}
