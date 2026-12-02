package com.huawei.wisesecurity.kfs.async;

import j$.util.DesugarCollections;
import java.util.AbstractMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public class LruCache<T> {
    private final Map<Integer, T> cachedValues;
    private final AtomicInteger counter = new AtomicInteger();

    public LruCache(int i) {
        this.cachedValues = DesugarCollections.synchronizedMap(new LruMap(i));
    }

    public T getCachedValue(int i) {
        return this.cachedValues.get(Integer.valueOf(i));
    }

    public boolean hasCachedValue(int i) {
        return this.cachedValues.containsKey(Integer.valueOf(i));
    }

    public Map.Entry<Integer, T> newCacheValue(T t) {
        int andIncrement = this.counter.getAndIncrement();
        this.cachedValues.put(Integer.valueOf(andIncrement), t);
        return new AbstractMap.SimpleEntry(Integer.valueOf(andIncrement), t);
    }

    public T putCachedValue(int i, T t) {
        return this.cachedValues.put(Integer.valueOf(i), t);
    }

    public T removeCachedValue(int i) {
        return this.cachedValues.remove(Integer.valueOf(i));
    }
}
