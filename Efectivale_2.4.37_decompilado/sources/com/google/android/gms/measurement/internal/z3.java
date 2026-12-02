package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class z3 {

    /* renamed from: a, reason: collision with root package name */
    final String f8857a;

    /* renamed from: b, reason: collision with root package name */
    private final String f8858b;

    /* renamed from: c, reason: collision with root package name */
    private final String f8859c;

    /* renamed from: d, reason: collision with root package name */
    private final long f8860d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ b4 f8861e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ z3(b4 b4Var, String str, long j6, y3 y3Var) {
        boolean z6;
        this.f8861e = b4Var;
        t1.e.g("health_monitor");
        if (j6 > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.a(z6);
        this.f8857a = "health_monitor:start";
        this.f8858b = "health_monitor:count";
        this.f8859c = "health_monitor:value";
        this.f8860d = j6;
    }

    private final long c() {
        return this.f8861e.o().getLong(this.f8857a, 0L);
    }

    private final void d() {
        this.f8861e.h();
        long a7 = this.f8861e.f8546a.c().a();
        SharedPreferences.Editor edit = this.f8861e.o().edit();
        edit.remove(this.f8858b);
        edit.remove(this.f8859c);
        edit.putLong(this.f8857a, a7);
        edit.apply();
    }

    public final Pair a() {
        long abs;
        this.f8861e.h();
        this.f8861e.h();
        long c7 = c();
        if (c7 == 0) {
            d();
            abs = 0;
        } else {
            abs = Math.abs(c7 - this.f8861e.f8546a.c().a());
        }
        long j6 = this.f8860d;
        if (abs < j6) {
            return null;
        }
        if (abs > j6 + j6) {
            d();
            return null;
        }
        String string = this.f8861e.o().getString(this.f8859c, null);
        long j7 = this.f8861e.o().getLong(this.f8858b, 0L);
        d();
        if (string != null && j7 > 0) {
            return new Pair(string, Long.valueOf(j7));
        }
        return b4.f8114x;
    }

    public final void b(String str, long j6) {
        this.f8861e.h();
        if (c() == 0) {
            d();
        }
        if (str == null) {
            str = "";
        }
        long j7 = this.f8861e.o().getLong(this.f8858b, 0L);
        if (j7 <= 0) {
            SharedPreferences.Editor edit = this.f8861e.o().edit();
            edit.putString(this.f8859c, str);
            edit.putLong(this.f8858b, 1L);
            edit.apply();
            return;
        }
        long nextLong = this.f8861e.f8546a.N().u().nextLong();
        long j8 = j7 + 1;
        long j9 = Long.MAX_VALUE / j8;
        SharedPreferences.Editor edit2 = this.f8861e.o().edit();
        if ((Long.MAX_VALUE & nextLong) < j9) {
            edit2.putString(this.f8859c, str);
        }
        edit2.putLong(this.f8858b, j8);
        edit2.apply();
    }
}
