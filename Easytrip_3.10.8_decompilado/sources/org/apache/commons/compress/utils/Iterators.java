package org.apache.commons.compress.utils;

import j$.util.Objects;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class Iterators {
    public static <T> boolean addAll(Collection<T> collection, Iterator<? extends T> it) {
        Objects.requireNonNull(collection);
        Objects.requireNonNull(it);
        boolean z = false;
        while (it.hasNext()) {
            z |= collection.add(it.next());
        }
        return z;
    }

    private Iterators() {
    }
}
