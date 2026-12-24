package com.linearity.opentc4.utils.collectionlike.iterator;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.ObjectIntPair;
import lombok.*;

import java.util.Iterator;

@AllArgsConstructor
public class WrappedObjIntEntryIterator<O> implements Iterator<ObjectIntPair<O>> {
    private final Iterator<Object2IntMap.Entry<O>> iterator;
    private final SetterLimitedObjIntEntryView<O> view = new SetterLimitedObjIntEntryView<>();

    @Override
    public boolean hasNext() {
        return iterator.hasNext();
    }

    @Override
    public SetterLimitedObjIntEntryView<O> next() {
        var gotNext = iterator.next();
        view.setKey(gotNext.getKey());
        view.setValue(gotNext.getIntValue());
        return view;
    }

    /*dont hold it for long.its value would be set when iterator owns it called "#next()"*/
    @Getter
    @Setter(AccessLevel.PACKAGE)
    public static class SetterLimitedObjIntEntryView<O> implements ObjectIntPair<O> {
        private int value;
        private O key;

        @Override
        public int rightInt() {
            return getValue();
        }

        @Override
        public O left() {
            return getKey();
        }
    }
}
