package com.google.android.gms.common.api.internal;

import u3.C1285d;

/* renamed from: com.google.android.gms.common.api.internal.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0562v {

    /* renamed from: a, reason: collision with root package name */
    public final C1285d[] f10075a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10076b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10077c;

    public AbstractC0562v(C1285d[] c1285dArr, boolean z8, int i9) {
        this.f10075a = c1285dArr;
        boolean z9 = false;
        if (c1285dArr != null && z8) {
            z9 = true;
        }
        this.f10076b = z9;
        this.f10077c = i9;
    }

    public static O6.B a() {
        O6.B b9 = new O6.B();
        b9.f5047c = true;
        b9.f5046b = 0;
        return b9;
    }
}
