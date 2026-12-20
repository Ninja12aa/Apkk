package com.google.common.cache;

import java.util.AbstractMap;

/* JADX INFO: compiled from: RemovalNotification.java */
/* JADX INFO: loaded from: classes.dex */
public final class l<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {
    private l(K k10, V v10, RemovalCause removalCause) {
        super(k10, v10);
        removalCause.getClass();
    }

    public static <K, V> l<K, V> a(K k10, V v10, RemovalCause removalCause) {
        return new l<>(k10, v10, removalCause);
    }
}
