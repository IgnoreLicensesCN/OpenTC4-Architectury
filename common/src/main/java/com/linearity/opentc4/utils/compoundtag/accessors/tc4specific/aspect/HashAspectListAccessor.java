
package com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.aspect;

import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.HashAspectList;

public class HashAspectListAccessor extends AspectListLikeAccessor<HashAspectList<Aspect>, Object2IntOpenHashMap<Aspect>, AspectList<Aspect>> {
    public HashAspectListAccessor(String tagKey) {
        super(tagKey);
    }

    @Override
    protected HashAspectList<Aspect> mapToAspectList(Object2IntOpenHashMap<Aspect> map) {
        return HashAspectList.viewOf(map);
    }

    @Override
    protected Object2IntOpenHashMap<Aspect> createNewMap(int size) {
        return new Object2IntOpenHashMap<>(size);
    }

}
