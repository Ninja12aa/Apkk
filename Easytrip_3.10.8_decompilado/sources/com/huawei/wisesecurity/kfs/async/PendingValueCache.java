package com.huawei.wisesecurity.kfs.async;

import java.util.Map;

/* loaded from: classes5.dex */
public class PendingValueCache<T> extends LruCache<PendingValue<T>> {
    public PendingValueCache(int i) {
        super(i);
    }

    public Map.Entry<Integer, PendingValue<T>> newCacheValue() {
        return newCacheValue(new PendingValue());
    }
}
