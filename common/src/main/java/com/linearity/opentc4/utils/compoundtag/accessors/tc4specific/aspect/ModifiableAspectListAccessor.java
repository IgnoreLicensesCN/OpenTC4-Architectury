package com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.aspect;

import com.linearity.opentc4.utils.compoundtag.accessors.utility.CacheableCompoundTagAccessor;
import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
import net.minecraft.nbt.CompoundTag;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.LinkedHashAspectList;

public class ModifiableAspectListAccessor extends AspectListLikeAccessor<
        LinkedHashAspectList<Aspect>,
        Object2IntLinkedOpenHashMap<Aspect>,
        AspectList<Aspect>
        > {
    public ModifiableAspectListAccessor(String tagKey) {
        super(tagKey);
    }

    @Override
    protected LinkedHashAspectList<Aspect> mapToAspectList(Object2IntLinkedOpenHashMap<Aspect> map) {
        return LinkedHashAspectList.viewOf(map);
    }

    @Override
    protected Object2IntLinkedOpenHashMap<Aspect> createNewMap(int size) {
        return new Object2IntLinkedOpenHashMap<>(size);
    }


    public static class WrappedAndCopyForReturn
            extends CacheableCompoundTagAccessor.WrappedAndCopyForReturn<
            LinkedHashAspectList<Aspect>,
            AspectList<Aspect>,
            ModifiableAspectListAccessor
            > {
        public WrappedAndCopyForReturn(String key) {
            super(new ModifiableAspectListAccessor(key));
        }

        @Override
        public LinkedHashAspectList<Aspect> copyResult(LinkedHashAspectList<Aspect> toCopy) {
            var result = new LinkedHashAspectList<>(toCopy.size());
            result.addAll(toCopy);
            return result;
        }


        public void readFromCompoundTagInto(CompoundTag tag, AspectList<Aspect> into) {
            accessorWrapped.readFromCompoundTagInto(tag, into);
        }
    }

}
