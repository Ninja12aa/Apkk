package com.google.android.gms.internal.mlkit_common;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2114n extends AbstractC2049g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2123o f18865c;

    public C2114n(C2123o c2123o) {
        this.f18865c = c2123o;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        C2123o c2123o = this.f18865c;
        D8.a(i10, c2123o.f18876e);
        int i11 = i10 + i10;
        Object[] objArr = c2123o.f18875d;
        Object obj = objArr[i11];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18865c.f18876e;
    }
}
