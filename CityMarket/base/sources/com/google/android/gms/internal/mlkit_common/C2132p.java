package com.google.android.gms.internal.mlkit_common;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2132p extends AbstractC2087k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient AbstractC2078j f18891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient AbstractC2049g f18892d;

    public C2132p(AbstractC2078j abstractC2078j, AbstractC2049g abstractC2049g) {
        this.f18891c = abstractC2078j;
        this.f18892d = abstractC2049g;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c
    public final int b(Object[] objArr) {
        return this.f18892d.b(objArr);
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f18891c.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c
    /* JADX INFO: renamed from: e */
    public final C2029e iterator() {
        return this.f18892d.listIterator(0);
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2087k, com.google.android.gms.internal.mlkit_common.AbstractC2009c, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.f18892d.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f18891c.size();
    }
}
