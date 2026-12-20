package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: Multisets.java */
/* JADX INFO: loaded from: classes.dex */
public class O<E> extends L<E> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f20765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20766b;

    public O(E e10, int i10) {
        this.f20765a = e10;
        this.f20766b = i10;
        C2385i.b(i10, "count");
    }

    @Override // com.google.common.collect.J.a
    public final E a() {
        return this.f20765a;
    }

    @Override // com.google.common.collect.J.a
    public final int getCount() {
        return this.f20766b;
    }
}
