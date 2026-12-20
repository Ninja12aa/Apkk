package com.google.android.gms.internal.identity;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17231b;

    public g0(int i10, int i11) {
        if (i11 < 0 || i11 > i10) {
            throw new IndexOutOfBoundsException(e0.c(i11, i10, "index"));
        }
        this.f17230a = i10;
        this.f17231b = i11;
    }

    public abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f17231b < this.f17230a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f17231b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f17231b;
        this.f17231b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f17231b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f17231b - 1;
        this.f17231b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f17231b - 1;
    }
}
