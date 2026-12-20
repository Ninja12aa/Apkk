package com.google.android.gms.internal.measurement;

import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Rf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rf f17678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f17679d = new HashMap(0);

    public Rf(int i10, int i11, Rf rf) {
        if (i10 > i11) {
            throw new IllegalArgumentException();
        }
        this.f17676a = i10;
        this.f17677b = i11;
        this.f17678c = null;
    }

    public final String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        return p183l7.h.i(new StringBuilder(String.valueOf(iIdentityHashCode).length() + 4), "Node", iIdentityHashCode);
    }
}
