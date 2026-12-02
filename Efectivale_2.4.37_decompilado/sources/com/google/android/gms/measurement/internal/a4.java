package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a4 {

    /* renamed from: a, reason: collision with root package name */
    private final String f8036a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f8037b;

    /* renamed from: c, reason: collision with root package name */
    private String f8038c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ b4 f8039d;

    public a4(b4 b4Var, String str, String str2) {
        this.f8039d = b4Var;
        t1.e.g(str);
        this.f8036a = str;
    }

    public final String a() {
        if (!this.f8037b) {
            this.f8037b = true;
            this.f8038c = this.f8039d.o().getString(this.f8036a, null);
        }
        return this.f8038c;
    }

    public final void b(String str) {
        SharedPreferences.Editor edit = this.f8039d.o().edit();
        edit.putString(this.f8036a, str);
        edit.apply();
        this.f8038c = str;
    }
}
