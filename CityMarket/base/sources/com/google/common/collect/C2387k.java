package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.common.collect.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DescendingMultiset.java */
/* JADX INFO: loaded from: classes.dex */
public class C2387k extends N<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC2388l f20857a;

    public C2387k(AbstractC2388l abstractC2388l) {
        this.f20857a = abstractC2388l;
    }

    @Override // com.google.common.collect.N
    public final J<Object> b() {
        return this.f20857a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<J.a<Object>> iterator() {
        return this.f20857a.t();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20857a.v().entrySet().size();
    }
}
