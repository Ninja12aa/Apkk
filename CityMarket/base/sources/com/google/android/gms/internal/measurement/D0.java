package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E0 f17338b;

    public D0(E0 e10) {
        Objects.requireNonNull(e10);
        this.f17338b = e10;
        this.f17337a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f17337a;
        E0 e10 = this.f17338b;
        return i10 < e10.c() - e10.b();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f17337a;
        E0 e10 = this.f17338b;
        if (i10 >= e10.c() - e10.b()) {
            throw new NoSuchElementException();
        }
        Object obj = e10.f17371b.f17392a[e10.b() + i10];
        this.f17337a = i10 + 1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
