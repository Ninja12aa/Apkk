package com.google.common.collect;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMapEntry.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2379c<K, V> implements Map.Entry<K, V> {
    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return com.google.common.base.l.a(getKey(), entry.getKey()) && com.google.common.base.l.a(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        K key = getKey();
        V value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public V setValue(V v10) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        String strValueOf = String.valueOf(getKey());
        String strValueOf2 = String.valueOf(getValue());
        return androidx.camera.camera2.pipe.internal.j.k(strValueOf2.length() + strValueOf.length() + 1, strValueOf, ContainerUtils.KEY_VALUE_DELIMITER, strValueOf2);
    }
}
