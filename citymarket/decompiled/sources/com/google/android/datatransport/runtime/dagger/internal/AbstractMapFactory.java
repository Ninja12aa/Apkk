package com.google.android.datatransport.runtime.dagger.internal;

import g9.a;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
abstract class AbstractMapFactory<K, V, V2> implements Factory<Map<K, V2>> {
    private final Map<K, a> contributingMap;

    public static abstract class Builder<K, V, V2> {
        final LinkedHashMap<K, a> map;

        Builder(int i10) {
            this.map = DaggerCollections.newLinkedHashMapWithExpectedSize(i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        Builder<K, V, V2> put(K k10, a aVar) {
            this.map.put(Preconditions.checkNotNull(k10, "key"), Preconditions.checkNotNull(aVar, "provider"));
            return this;
        }

        Builder<K, V, V2> putAll(a aVar) {
            if (aVar instanceof DelegateFactory) {
                return putAll(((DelegateFactory) aVar).getDelegate());
            }
            this.map.putAll(((AbstractMapFactory) aVar).contributingMap);
            return this;
        }
    }

    AbstractMapFactory(Map<K, a> map) {
        this.contributingMap = Collections.unmodifiableMap(map);
    }

    final Map<K, a> contributingMap() {
        return this.contributingMap;
    }

    @Override // com.google.android.datatransport.runtime.dagger.internal.Factory, g9.a
    public abstract /* synthetic */ Object get();
}
