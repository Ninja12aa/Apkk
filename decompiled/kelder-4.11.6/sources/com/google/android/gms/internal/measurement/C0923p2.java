package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.p2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0923p2 implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ Iterator f7488S;

    public C0923p2(Iterator it) {
        this.f7488S = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7488S.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new D2((String) this.f7488S.next());
    }
}
