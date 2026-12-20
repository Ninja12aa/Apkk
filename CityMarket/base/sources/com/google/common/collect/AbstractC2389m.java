package com.google.common.collect;

import com.google.common.base.C2364a;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.common.collect.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FluentIterable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2389m<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.common.base.m<Iterable<E>> f20864a;

    public AbstractC2389m() {
        this.f20864a = C2364a.f20516a;
    }

    public AbstractC2389m(Iterable<E> iterable) {
        iterable.getClass();
        this.f20864a = new com.google.common.base.t(iterable);
    }

    public final String toString() {
        Iterator it = ((Iterable) this.f20864a.d(this)).iterator();
        StringBuilder sb2 = new StringBuilder("[");
        boolean z10 = true;
        while (it.hasNext()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(it.next());
            z10 = false;
        }
        sb2.append(']');
        return sb2.toString();
    }
}
