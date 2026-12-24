
package com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.aspect;

import com.linearity.opentc4.utils.compoundtag.accessors.CompoundTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.IntTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.ListCompoundTagAccessor;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.HashAspectList;

public class HashAspectListAccessor extends AspectListLikeAccessor<HashAspectList<Aspect>,Object2IntOpenHashMap<Aspect>> {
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
