package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: SortedIterables.java */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    private e0() {
    }

    public static boolean a(Comparator comparator, Collection collection) {
        Object objComparator;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            objComparator = ((SortedSet) collection).comparator();
            if (objComparator == null) {
                objComparator = Q.f20773a;
            }
        } else {
            if (!(collection instanceof d0)) {
                return false;
            }
            objComparator = ((d0) collection).comparator();
        }
        return comparator.equals(objComparator);
    }
}
