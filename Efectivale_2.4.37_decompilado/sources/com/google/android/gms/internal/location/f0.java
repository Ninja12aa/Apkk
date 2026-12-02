package com.google.android.gms.internal.location;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class f0 extends m0 {

    /* renamed from: b, reason: collision with root package name */
    private final int f7645b;

    /* renamed from: e, reason: collision with root package name */
    private int f7646e;

    /* JADX INFO: Access modifiers changed from: protected */
    public f0(int i6, int i7) {
        d0.b(i7, i6, "index");
        this.f7645b = i6;
        this.f7646e = i7;
    }

    protected abstract Object a(int i6);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        if (this.f7646e < this.f7645b) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f7646e > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i6 = this.f7646e;
            this.f7646e = i6 + 1;
            return a(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f7646e;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i6 = this.f7646e - 1;
            this.f7646e = i6;
            return a(i6);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f7646e - 1;
    }
}
