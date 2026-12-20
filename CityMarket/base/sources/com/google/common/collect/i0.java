package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: compiled from: TransformedIterator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator<? extends F> f20853a;

    public i0(Iterator<? extends F> it) {
        it.getClass();
        this.f20853a = it;
    }

    public abstract T a(F f10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20853a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.f20853a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f20853a.remove();
    }
}
