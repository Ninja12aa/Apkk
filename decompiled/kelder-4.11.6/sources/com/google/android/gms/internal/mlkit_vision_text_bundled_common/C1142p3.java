package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.p3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1142p3 extends T2.g implements ListIterator {

    /* renamed from: T, reason: collision with root package name */
    public final int f7938T;

    /* renamed from: U, reason: collision with root package name */
    public int f7939U;

    /* renamed from: V, reason: collision with root package name */
    public final AbstractC1157r3 f7940V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1142p3(AbstractC1157r3 abstractC1157r3, int i5) {
        super(5);
        int size = abstractC1157r3.size();
        if (i5 < 0 || i5 > size) {
            throw new IndexOutOfBoundsException(X2.W3.c(i5, FirebaseAnalytics.Param.INDEX, size));
        }
        this.f7938T = size;
        this.f7939U = i5;
        this.f7940V = abstractC1157r3;
    }

    public final Object a(int i5) {
        return this.f7940V.get(i5);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f7939U < this.f7938T;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f7939U > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f7939U;
        this.f7939U = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f7939U;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f7939U - 1;
        this.f7939U = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f7939U - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
