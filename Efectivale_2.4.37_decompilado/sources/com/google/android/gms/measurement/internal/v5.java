package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class v5 {
    private long A;
    private String B;
    private boolean C;
    private long D;
    private long E;

    /* renamed from: a, reason: collision with root package name */
    private final v4 f8757a;

    /* renamed from: b, reason: collision with root package name */
    private final String f8758b;

    /* renamed from: c, reason: collision with root package name */
    private String f8759c;

    /* renamed from: d, reason: collision with root package name */
    private String f8760d;

    /* renamed from: e, reason: collision with root package name */
    private String f8761e;

    /* renamed from: f, reason: collision with root package name */
    private String f8762f;

    /* renamed from: g, reason: collision with root package name */
    private long f8763g;

    /* renamed from: h, reason: collision with root package name */
    private long f8764h;

    /* renamed from: i, reason: collision with root package name */
    private long f8765i;

    /* renamed from: j, reason: collision with root package name */
    private String f8766j;

    /* renamed from: k, reason: collision with root package name */
    private long f8767k;

    /* renamed from: l, reason: collision with root package name */
    private String f8768l;

    /* renamed from: m, reason: collision with root package name */
    private long f8769m;

    /* renamed from: n, reason: collision with root package name */
    private long f8770n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f8771o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f8772p;

    /* renamed from: q, reason: collision with root package name */
    private String f8773q;

    /* renamed from: r, reason: collision with root package name */
    private Boolean f8774r;

    /* renamed from: s, reason: collision with root package name */
    private long f8775s;

    /* renamed from: t, reason: collision with root package name */
    private List f8776t;

    /* renamed from: u, reason: collision with root package name */
    private String f8777u;

    /* renamed from: v, reason: collision with root package name */
    private long f8778v;

    /* renamed from: w, reason: collision with root package name */
    private long f8779w;

    /* renamed from: x, reason: collision with root package name */
    private long f8780x;

    /* renamed from: y, reason: collision with root package name */
    private long f8781y;

    /* renamed from: z, reason: collision with root package name */
    private long f8782z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v5(v4 v4Var, String str) {
        t1.e.m(v4Var);
        t1.e.g(str);
        this.f8757a = v4Var;
        this.f8758b = str;
        v4Var.a().h();
    }

    public final long A() {
        this.f8757a.a().h();
        return 0L;
    }

    public final void B(long j6) {
        boolean z6;
        boolean z7 = false;
        if (j6 >= 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.a(z6);
        this.f8757a.a().h();
        boolean z8 = this.C;
        if (this.f8763g != j6) {
            z7 = true;
        }
        this.C = z8 | z7;
        this.f8763g = j6;
    }

    public final void C(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.f8764h != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.f8764h = j6;
    }

    public final void D(boolean z6) {
        boolean z7;
        this.f8757a.a().h();
        boolean z8 = this.C;
        if (this.f8771o != z6) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.C = z8 | z7;
        this.f8771o = z6;
    }

    public final void E(Boolean bool) {
        this.f8757a.a().h();
        this.C |= !x4.a(this.f8774r, bool);
        this.f8774r = bool;
    }

    public final void F(String str) {
        this.f8757a.a().h();
        this.C |= !x4.a(this.f8761e, str);
        this.f8761e = str;
    }

    public final void G(List list) {
        ArrayList arrayList;
        this.f8757a.a().h();
        if (!x4.a(this.f8776t, list)) {
            this.C = true;
            if (list != null) {
                arrayList = new ArrayList(list);
            } else {
                arrayList = null;
            }
            this.f8776t = arrayList;
        }
    }

    public final void H(String str) {
        this.f8757a.a().h();
        this.C |= !x4.a(this.f8777u, str);
        this.f8777u = str;
    }

    public final boolean I() {
        this.f8757a.a().h();
        return this.f8772p;
    }

    public final boolean J() {
        this.f8757a.a().h();
        return this.f8771o;
    }

    public final boolean K() {
        this.f8757a.a().h();
        return this.C;
    }

    public final long L() {
        this.f8757a.a().h();
        return this.f8767k;
    }

    public final long M() {
        this.f8757a.a().h();
        return this.D;
    }

    public final long N() {
        this.f8757a.a().h();
        return this.f8781y;
    }

    public final long O() {
        this.f8757a.a().h();
        return this.f8782z;
    }

    public final long P() {
        this.f8757a.a().h();
        return this.f8780x;
    }

    public final long Q() {
        this.f8757a.a().h();
        return this.f8779w;
    }

    public final long R() {
        this.f8757a.a().h();
        return this.A;
    }

    public final long S() {
        this.f8757a.a().h();
        return this.f8778v;
    }

    public final long T() {
        this.f8757a.a().h();
        return this.f8770n;
    }

    public final long U() {
        this.f8757a.a().h();
        return this.f8775s;
    }

    public final long V() {
        this.f8757a.a().h();
        return this.E;
    }

    public final long W() {
        this.f8757a.a().h();
        return this.f8769m;
    }

    public final long X() {
        this.f8757a.a().h();
        return this.f8765i;
    }

    public final long Y() {
        this.f8757a.a().h();
        return this.f8763g;
    }

    public final long Z() {
        this.f8757a.a().h();
        return this.f8764h;
    }

    public final String a() {
        this.f8757a.a().h();
        return this.f8761e;
    }

    public final Boolean a0() {
        this.f8757a.a().h();
        return this.f8774r;
    }

    public final String b() {
        this.f8757a.a().h();
        return this.f8777u;
    }

    public final String b0() {
        this.f8757a.a().h();
        return this.f8773q;
    }

    public final List c() {
        this.f8757a.a().h();
        return this.f8776t;
    }

    public final String c0() {
        this.f8757a.a().h();
        String str = this.B;
        y(null);
        return str;
    }

    public final void d() {
        this.f8757a.a().h();
        this.C = false;
    }

    public final String d0() {
        this.f8757a.a().h();
        return this.f8758b;
    }

    public final void e() {
        this.f8757a.a().h();
        long j6 = this.f8763g + 1;
        if (j6 > 2147483647L) {
            this.f8757a.b().w().b("Bundle index overflow. appId", m3.z(this.f8758b));
            j6 = 0;
        }
        this.C = true;
        this.f8763g = j6;
    }

    public final String e0() {
        this.f8757a.a().h();
        return this.f8759c;
    }

    public final void f(String str) {
        this.f8757a.a().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.C |= true ^ x4.a(this.f8773q, str);
        this.f8773q = str;
    }

    public final String f0() {
        this.f8757a.a().h();
        return this.f8768l;
    }

    public final void g(boolean z6) {
        boolean z7;
        this.f8757a.a().h();
        boolean z8 = this.C;
        if (this.f8772p != z6) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.C = z8 | z7;
        this.f8772p = z6;
    }

    public final String g0() {
        this.f8757a.a().h();
        return this.f8766j;
    }

    public final void h(String str) {
        this.f8757a.a().h();
        this.C |= !x4.a(this.f8759c, str);
        this.f8759c = str;
    }

    public final String h0() {
        this.f8757a.a().h();
        return this.f8762f;
    }

    public final void i(String str) {
        this.f8757a.a().h();
        this.C |= !x4.a(this.f8768l, str);
        this.f8768l = str;
    }

    public final String i0() {
        this.f8757a.a().h();
        return this.f8760d;
    }

    public final void j(String str) {
        this.f8757a.a().h();
        this.C |= !x4.a(this.f8766j, str);
        this.f8766j = str;
    }

    public final String j0() {
        this.f8757a.a().h();
        return this.B;
    }

    public final void k(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.f8767k != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.f8767k = j6;
    }

    public final void l(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.D != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.D = j6;
    }

    public final void m(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.f8781y != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.f8781y = j6;
    }

    public final void n(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.f8782z != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.f8782z = j6;
    }

    public final void o(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.f8780x != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.f8780x = j6;
    }

    public final void p(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.f8779w != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.f8779w = j6;
    }

    public final void q(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.A != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.A = j6;
    }

    public final void r(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.f8778v != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.f8778v = j6;
    }

    public final void s(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.f8770n != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.f8770n = j6;
    }

    public final void t(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.f8775s != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.f8775s = j6;
    }

    public final void u(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.E != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.E = j6;
    }

    public final void v(String str) {
        this.f8757a.a().h();
        this.C |= !x4.a(this.f8762f, str);
        this.f8762f = str;
    }

    public final void w(String str) {
        this.f8757a.a().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.C |= true ^ x4.a(this.f8760d, str);
        this.f8760d = str;
    }

    public final void x(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.f8769m != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.f8769m = j6;
    }

    public final void y(String str) {
        this.f8757a.a().h();
        this.C |= !x4.a(this.B, str);
        this.B = str;
    }

    public final void z(long j6) {
        boolean z6;
        this.f8757a.a().h();
        boolean z7 = this.C;
        if (this.f8765i != j6) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.C = z7 | z6;
        this.f8765i = j6;
    }
}
