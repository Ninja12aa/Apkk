package com.google.android.gms.internal.mlkit_common;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class F8 extends AbstractC2167t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18635b;

    public F8(int i10, int i11) {
        D8.b(i11, i10);
        this.f18634a = i10;
        this.f18635b = i11;
    }

    public abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f18635b < this.f18634a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f18635b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f18635b;
        this.f18635b = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f18635b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f18635b - 1;
        this.f18635b = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f18635b - 1;
    }
}
