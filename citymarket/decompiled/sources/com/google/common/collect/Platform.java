package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.lang.reflect.Array;
import java.util.Map;
import java.util.Set;

@GwtCompatible(emulated = true)
/* loaded from: classes2.dex */
final class Platform {
    private Platform() {
    }

    static <T> T[] newArray(T[] tArr, int i10) {
        return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10));
    }

    static <K, V> Map<K, V> newHashMapWithExpectedSize(int i10) {
        return CompactHashMap.createWithExpectedSize(i10);
    }

    static <E> Set<E> newHashSetWithExpectedSize(int i10) {
        return CompactHashSet.createWithExpectedSize(i10);
    }

    static <K, V> Map<K, V> newLinkedHashMapWithExpectedSize(int i10) {
        return CompactLinkedHashMap.createWithExpectedSize(i10);
    }

    static <E> Set<E> newLinkedHashSetWithExpectedSize(int i10) {
        return CompactLinkedHashSet.createWithExpectedSize(i10);
    }

    static <E> Set<E> preservesInsertionOrderOnAddsSet() {
        return CompactHashSet.create();
    }

    static <K, V> Map<K, V> preservesInsertionOrderOnPutsMap() {
        return CompactHashMap.create();
    }

    static int reduceExponentIfGwt(int i10) {
        return i10;
    }

    static int reduceIterationsIfGwt(int i10) {
        return i10;
    }

    static MapMaker tryWeakKeys(MapMaker mapMaker) {
        return mapMaker.weakKeys();
    }
}
