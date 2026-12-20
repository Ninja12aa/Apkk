package com.google.android.gms.internal.measurement;

import java.util.AbstractList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class V1<T> extends AbstractList<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T1 f17752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U1<T> f17753b;

    public V1(T1 t10, U1<T> u10) {
        this.f17752a = t10;
        this.f17753b = u10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int i10) {
        int iD = ((P1) this.f17752a).d(i10);
        ((C1815pb) this.f17753b).getClass();
        T t10 = (T) zzaea.zzb(iD);
        return t10 == null ? (T) zzaea.UNKNOWN : t10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17752a.size();
    }
}
