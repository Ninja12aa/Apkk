package com.google.android.gms.internal.mlkit_common;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2123o extends AbstractC2087k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient AbstractC2078j f18874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f18875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f18876e;

    public C2123o(AbstractC2078j abstractC2078j, Object[] objArr, int i10, int i11) {
        this.f18874c = abstractC2078j;
        this.f18875d = objArr;
        this.f18876e = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c
    public final int b(Object[] objArr) {
        return g().b(objArr);
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f18874c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c
    /* JADX INFO: renamed from: e */
    public final C2029e iterator() {
        return g().listIterator(0);
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2087k, com.google.android.gms.internal.mlkit_common.AbstractC2009c, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f18876e;
    }
}
