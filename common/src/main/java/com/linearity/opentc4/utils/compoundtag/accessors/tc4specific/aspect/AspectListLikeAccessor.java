package com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.aspect;

import com.linearity.opentc4.utils.compoundtag.accessors.*;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.IntTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.ListCompoundTagAccessor;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;

public abstract class AspectListLikeAccessor<L extends AspectList<Aspect>,M extends Object2IntMap<Aspect>,BasicAspectListType extends AspectList<Aspect>>
        implements CompoundTagReader<L>,
        CompoundTagWriter<BasicAspectListType>,
        CompoundTagRemover<L>,
        CompoundTagExistenceChecker<L>
{
    protected final ListCompoundTagAccessor listTagAccessorInternal;
    protected final CompoundTagAccessor<Aspect> keyAccessor;
    protected final IntTagAccessor valueAccessor;
    private final String tagKey;

    @Override
    public String getKey() {
        return tagKey;
    }

    public AspectListLikeAccessor(
            String tagKey
    ) {
        this.tagKey = tagKey;
        this.keyAccessor = new AspectAccessor(tagKey + "_aspect");
        this.valueAccessor = new IntTagAccessor(tagKey + "_amount");
        this.listTagAccessorInternal = new ListCompoundTagAccessor(tagKey);
    }

    protected abstract L mapToAspectList(M map);
    protected abstract M createNewMap(int size);

    @Override
    public L readFromCompoundTag(CompoundTag tag) {
        var listTag = listTagAccessorInternal.readFromCompoundTag(tag);
        var resultMap = createNewMap(listTag.size());
        for (int i = 0; i < listTag.size(); i++) {
            var compoundTag = listTag.getCompound(i);
            var hexCoord = keyAccessor.readFromCompoundTag(compoundTag);
            var hexType = valueAccessor.readIntFromCompoundTag(compoundTag);
            resultMap.put(hexCoord, hexType);
        }
        return mapToAspectList(resultMap);
    }

    public void readFromCompoundTagInto(CompoundTag tag,AspectList<Aspect> into) {
        var listTag = listTagAccessorInternal.readFromCompoundTag(tag);
        for (int i = 0; i < listTag.size(); i++) {
            var compoundTag = listTag.getCompound(i);
            var hexCoord = keyAccessor.readFromCompoundTag(compoundTag);
            var hexType = valueAccessor.readIntFromCompoundTag(compoundTag);
            into.addAll(hexCoord, hexType);
        }
    }

    @Override
    public void writeToCompoundTag(CompoundTag tag, BasicAspectListType toWrite) {
        var listTag = new ListTag();
        for (var pair: toWrite) {
            var key = pair.left();
            var intValue = pair.rightInt();
            var compound = new CompoundTag();
            keyAccessor.writeToCompoundTag(compound, key);
            valueAccessor.writeIntToCompoundTag(compound, intValue);
            listTag.add(compound);
        }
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
}
