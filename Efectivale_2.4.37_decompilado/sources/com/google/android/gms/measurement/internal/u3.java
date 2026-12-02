package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class u3 {

    /* renamed from: a, reason: collision with root package name */
    private final String f8677a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f8678b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8679c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f8680d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ b4 f8681e;

    public u3(b4 b4Var, String str, boolean z6) {
        this.f8681e = b4Var;
        t1.e.g(str);
        this.f8677a = str;
        this.f8678b = z6;
    }

    public final void a(boolean z6) {
        SharedPreferences.Editor edit = this.f8681e.o().edit();
        edit.putBoolean(this.f8677a, z6);
        edit.apply();
        this.f8680d = z6;
    }

    public final boolean b() {
        if (!this.f8679c) {
            this.f8679c = true;
            this.f8680d = this.f8681e.o().getBoolean(this.f8677a, this.f8678b);
        }
        return this.f8680d;
    }
}
