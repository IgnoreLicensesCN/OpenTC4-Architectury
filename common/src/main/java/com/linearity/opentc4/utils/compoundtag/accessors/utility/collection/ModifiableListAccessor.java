package com.linearity.opentc4.utils.compoundtag.accessors.utility.collection;

import com.linearity.annotations.Modifiable;
import com.linearity.opentc4.utils.compoundtag.accessors.*;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.ListCompoundTagAccessor;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ModifiableListAccessor<T> extends CompoundTagAccessor<List<T>> {
    protected final ListCompoundTagAccessor listAccessor;
    protected final CompoundTagWriter<T> listItemWriter;
    protected final CompoundTagReader<T> listItemReader;
    protected final CompoundTagRemover<T> listItemRemover;
    protected final CompoundTagExistenceChecker<T> listItemExistenceChecker;

    public <C extends CompoundTagExistenceChecker<T> &
            CompoundTagReader<T> &
            CompoundTagWriter<T> &
            CompoundTagRemover<T>
            > ModifiableListAccessor(String tagKey, C listItemAccessor) {
        super(tagKey);
        this.listAccessor = new ListCompoundTagAccessor(tagKey + "_list");
        this.listItemWriter = listItemAccessor;
        this.listItemReader = listItemAccessor;
        this.listItemRemover = listItemAccessor;
        this.listItemExistenceChecker = listItemAccessor;
    }

    @Override
    public List<T> readFromCompoundTag(CompoundTag tag) {
        List<T> list = new ArrayList<>();
        readFromCompoundTagInto(tag, list);
        return list;
    }

    public void readFromCompoundTagInto(CompoundTag tag, @Modifiable Collection<T> toAddIn) {
        var listTag = listAccessor.readFromCompoundTag(tag);
        var len = listTag.size();
        for (int i = 0; i < len; i++) {
            var compound = listTag.getCompound(i);
            var toAdd = listItemReader.readFromCompoundTag(compound);
            toAddIn.add(toAdd);
        }
    }

    @Override
    public void writeToCompoundTag(CompoundTag tag, @Modifiable List<T> value) {
        writeToCompoundTag(tag, (Collection<T>) value);
    }

    public void writeToCompoundTag(CompoundTag tag, Collection<T> collection) {
        var listTag = new ListTag();
        for (T t : collection) {
            var compound = new CompoundTag();
            listItemWriter.writeToCompoundTag(compound, t);
            listTag.add(compound);
        }
        listAccessor.writeToCompoundTag(tag, listTag);
    }

    @Override
    public boolean compoundTagHasKey(CompoundTag tag) {
        return listAccessor.compoundTagHasKey(tag);
    }

    @Override
    public void removeFromCompoundTag(CompoundTag tag) {
        listAccessor.removeFromCompoundTag(tag);
    }
}
