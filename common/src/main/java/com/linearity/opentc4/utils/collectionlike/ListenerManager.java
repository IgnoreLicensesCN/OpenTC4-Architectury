package com.linearity.opentc4.utils.collectionlike;

import java.util.Collections;
import java.util.List;

//so it maybe just a AutoSortThreadSafeList
//but if you add listener during game i still want to kick your ass
public class ListenerManager<T extends Comparable<T>> {
    private final List<T> listeners = AutoSortThreadSafeList.ofComparable();
    public ListenerManager() {

    }
    public boolean registerListener(T o) {
        return listeners.add(o);
    }
    public boolean unregisterListener(T o) {
        return listeners.remove(o);
    }

    public List<T> getListeners() {
        return Collections.unmodifiableList(listeners);
    }

    @Override
    public String toString() {
        return "ListenerManager{" +
                "listeners=" + listeners +
                '}';
    }
}
