package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class w3 {

    /* renamed from: a, reason: collision with root package name */
    private final String f8795a;

    /* renamed from: b, reason: collision with root package name */
    private final long f8796b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8797c;

    /* renamed from: d, reason: collision with root package name */
    private long f8798d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ b4 f8799e;

    public w3(b4 b4Var, String str, long j6) {
        this.f8799e = b4Var;
        t1.e.g(str);
        this.f8795a = str;
        this.f8796b = j6;
    }

    public final long a() {
        if (!this.f8797c) {
            this.f8797c = true;
            this.f8798d = this.f8799e.o().getLong(this.f8795a, this.f8796b);
        }
        return this.f8798d;
    }

    public final void b(long j6) {
        SharedPreferences.Editor edit = this.f8799e.o().edit();
        edit.putLong(this.f8795a, j6);
        edit.apply();
        this.f8798d = j6;
    }
}
