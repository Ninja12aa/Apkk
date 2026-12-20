package com.huawei.hms.common.data;

import io.reactivex.internal.operators.observable.C2913f1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class FreezableUtils {
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(ArrayList<E> arrayList) {
        return freezeIterable(arrayList);
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freeze(E[] eArr) {
        return freezeIterable(Arrays.asList(eArr));
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(Iterable<E> iterable) {
        C2913f1.p pVar = (ArrayList<T>) new ArrayList();
        if (iterable == null) {
            return pVar;
        }
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            pVar.add(it.next().freeze());
        }
        return pVar;
    }
}
