package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class k0 extends AbstractList implements G, RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final F f10888a;

    public k0(F f9) {
        this.f10888a = f9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.G
    public final G b() {
        return this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.G
    public final Object c(int i9) {
        return this.f10888a.f10807b.get(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.G
    public final List d() {
        return Collections.unmodifiableList(this.f10888a.f10807b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        return (String) this.f10888a.get(i9);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        j0 j0Var = new j0();
        j0Var.f10879a = this.f10888a.iterator();
        return j0Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i9) {
        i0 i0Var = new i0();
        i0Var.f10871a = this.f10888a.listIterator(i9);
        return i0Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.G
    public final void p(AbstractC0593i abstractC0593i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f10888a.size();
    }
}
