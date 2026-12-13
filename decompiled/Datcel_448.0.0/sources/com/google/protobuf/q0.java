package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class q0 extends AbstractList implements I, RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final H f11389a;

    public q0(H h9) {
        this.f11389a = h9;
    }

    @Override // com.google.protobuf.I
    public final I b() {
        return this;
    }

    @Override // com.google.protobuf.I
    public final Object c(int i9) {
        return this.f11389a.f11305b.get(i9);
    }

    @Override // com.google.protobuf.I
    public final List d() {
        return Collections.unmodifiableList(this.f11389a.f11305b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i9) {
        return (String) this.f11389a.get(i9);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        p0 p0Var = new p0();
        p0Var.f11385a = this.f11389a.iterator();
        return p0Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i9) {
        o0 o0Var = new o0();
        o0Var.f11382a = this.f11389a.listIterator(i9);
        return o0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11389a.f11305b.size();
    }
}
