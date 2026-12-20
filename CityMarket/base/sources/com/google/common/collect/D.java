package com.google.common.collect;

import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Iterables.java */
/* JADX INFO: loaded from: classes.dex */
public final class D {
    private D() {
    }

    public static Object a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new NoSuchElementException();
        }
        return arrayList.get(arrayList.size() - 1);
    }
}
