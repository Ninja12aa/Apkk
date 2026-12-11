package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import Y2.C0562w;
import Y2.C0571x;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.s3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1164s3 implements ListIterator, Iterator {

    /* renamed from: S, reason: collision with root package name */
    public final ListIterator f7955S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ int f7956T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ AbstractList f7957U;

    public C1164s3(AbstractList abstractList, ListIterator listIterator, int i5) {
        this.f7956T = i5;
        this.f7957U = abstractList;
        listIterator.getClass();
        this.f7955S = listIterator;
    }

    public final Object a(Object obj) {
        switch (this.f7956T) {
            case 0:
                return ((InterfaceC1094j3) ((C0562w) this.f7957U).f4915U).c(obj);
            default:
                return ((InterfaceC1094j3) ((C0571x) this.f7957U).f4922U).c(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f7955S.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f7955S.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return a(this.f7955S.next());
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f7955S.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(this.f7955S.previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f7955S.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f7955S.remove();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
