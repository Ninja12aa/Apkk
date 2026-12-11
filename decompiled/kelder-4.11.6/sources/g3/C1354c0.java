package g3;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: g3.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1354c0 {

    /* renamed from: A, reason: collision with root package name */
    public Long f9457A;

    /* renamed from: B, reason: collision with root package name */
    public long f9458B;

    /* renamed from: C, reason: collision with root package name */
    public String f9459C;

    /* renamed from: D, reason: collision with root package name */
    public int f9460D;

    /* renamed from: E, reason: collision with root package name */
    public int f9461E;

    /* renamed from: F, reason: collision with root package name */
    public long f9462F;

    /* renamed from: G, reason: collision with root package name */
    public String f9463G;

    /* renamed from: H, reason: collision with root package name */
    public byte[] f9464H;

    /* renamed from: I, reason: collision with root package name */
    public int f9465I;

    /* renamed from: J, reason: collision with root package name */
    public long f9466J;

    /* renamed from: K, reason: collision with root package name */
    public long f9467K;

    /* renamed from: L, reason: collision with root package name */
    public long f9468L;

    /* renamed from: M, reason: collision with root package name */
    public long f9469M;

    /* renamed from: N, reason: collision with root package name */
    public long f9470N;

    /* renamed from: O, reason: collision with root package name */
    public long f9471O;

    /* renamed from: P, reason: collision with root package name */
    public long f9472P;

    /* renamed from: Q, reason: collision with root package name */
    public String f9473Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f9474R;

    /* renamed from: S, reason: collision with root package name */
    public long f9475S;

    /* renamed from: T, reason: collision with root package name */
    public long f9476T;

    /* renamed from: a, reason: collision with root package name */
    public final C1396q0 f9477a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9478b;

    /* renamed from: c, reason: collision with root package name */
    public String f9479c;

    /* renamed from: d, reason: collision with root package name */
    public String f9480d;

    /* renamed from: e, reason: collision with root package name */
    public String f9481e;

    /* renamed from: f, reason: collision with root package name */
    public String f9482f;

    /* renamed from: g, reason: collision with root package name */
    public long f9483g;

    /* renamed from: h, reason: collision with root package name */
    public long f9484h;

    /* renamed from: i, reason: collision with root package name */
    public long f9485i;
    public String j;

    /* renamed from: k, reason: collision with root package name */
    public long f9486k;

    /* renamed from: l, reason: collision with root package name */
    public String f9487l;

    /* renamed from: m, reason: collision with root package name */
    public long f9488m;

    /* renamed from: n, reason: collision with root package name */
    public long f9489n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f9490o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f9491p;

    /* renamed from: q, reason: collision with root package name */
    public Boolean f9492q;

    /* renamed from: r, reason: collision with root package name */
    public long f9493r;

    /* renamed from: s, reason: collision with root package name */
    public ArrayList f9494s;

    /* renamed from: t, reason: collision with root package name */
    public String f9495t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f9496u;

    /* renamed from: v, reason: collision with root package name */
    public long f9497v;

    /* renamed from: w, reason: collision with root package name */
    public long f9498w;

    /* renamed from: x, reason: collision with root package name */
    public int f9499x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f9500y;

    /* renamed from: z, reason: collision with root package name */
    public Long f9501z;

    public C1354c0(C1396q0 c1396q0, String str) {
        F2.C.h(c1396q0);
        F2.C.e(str);
        this.f9477a = c1396q0;
        this.f9478b = str;
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
    }

    public final void A(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9497v != j;
        this.f9497v = j;
    }

    public final void B(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9498w != j;
        this.f9498w = j;
    }

    public final void C(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9458B != j;
        this.f9458B = j;
    }

    public final String D() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.f9459C;
    }

    public final String E() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.f9478b;
    }

    public final String F() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.f9479c;
    }

    public final void G(String str) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= !Objects.equals(this.f9479c, str);
        this.f9479c = str;
    }

    public final String H() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.f9480d;
    }

    public final void I(String str) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f9474R |= true ^ Objects.equals(this.f9480d, str);
        this.f9480d = str;
    }

    public final void J(String str) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= !Objects.equals(this.f9481e, str);
        this.f9481e = str;
    }

    public final String K() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.f9482f;
    }

    public final void L(String str) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= !Objects.equals(this.f9482f, str);
        this.f9482f = str;
    }

    public final void M(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9484h != j;
        this.f9484h = j;
    }

    public final void N(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9485i != j;
        this.f9485i = j;
    }

    public final String O() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.j;
    }

    public final void P(String str) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= !Objects.equals(this.j, str);
        this.j = str;
    }

    public final long Q() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.f9486k;
    }

    public final void R(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9486k != j;
        this.f9486k = j;
    }

    public final void S(String str) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= !Objects.equals(this.f9487l, str);
        this.f9487l = str;
    }

    public final void T(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9488m != j;
        this.f9488m = j;
    }

    public final void a(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9489n != j;
        this.f9489n = j;
    }

    public final long b() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.f9493r;
    }

    public final void c(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9493r != j;
        this.f9493r = j;
    }

    public final void d(boolean z2) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9490o != z2;
        this.f9490o = z2;
    }

    public final void e(long j) {
        F2.C.a(j >= 0);
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9483g != j;
        this.f9483g = j;
    }

    public final void f(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9475S != j;
        this.f9475S = j;
    }

    public final void g(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9476T != j;
        this.f9476T = j;
    }

    public final void h(long j) {
        C1396q0 c1396q0 = this.f9477a;
        C1390o0 c1390o0 = c1396q0.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        long j6 = this.f9483g + j;
        String str = this.f9478b;
        X x6 = c1396q0.f9713X;
        if (j6 > 2147483647L) {
            C1396q0.i(x6);
            x6.f9398a0.b(X.K(str), "Bundle index overflow. appId");
            j6 = (-1) + j;
        }
        long j7 = this.f9462F + 1;
        if (j7 > 2147483647L) {
            C1396q0.i(x6);
            x6.f9398a0.b(X.K(str), "Delivery index overflow. appId");
            j7 = 0;
        }
        this.f9474R = true;
        this.f9483g = j6;
        this.f9462F = j7;
    }

    public final void i(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9467K != j;
        this.f9467K = j;
    }

    public final void j(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9468L != j;
        this.f9468L = j;
    }

    public final void k(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9469M != j;
        this.f9469M = j;
    }

    public final void l(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9470N != j;
        this.f9470N = j;
    }

    public final void m(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9472P != j;
        this.f9472P = j;
    }

    public final void n(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9471O != j;
        this.f9471O = j;
    }

    public final boolean o() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.f9474R;
    }

    public final void p(int i5) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9460D != i5;
        this.f9460D = i5;
    }

    public final void q(int i5) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9461E != i5;
        this.f9461E = i5;
    }

    public final void r(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9462F != j;
        this.f9462F = j;
    }

    public final String s() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.f9463G;
    }

    public final int t() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.f9465I;
    }

    public final void u(long j) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= this.f9466J != j;
        this.f9466J = j;
    }

    public final String v() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        String str = this.f9473Q;
        w(null);
        return str;
    }

    public final void w(String str) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        this.f9474R |= !Objects.equals(this.f9473Q, str);
        this.f9473Q = str;
    }

    public final Boolean x() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.f9492q;
    }

    public final void y(List list) {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        if (Objects.equals(this.f9494s, list)) {
            return;
        }
        this.f9474R = true;
        this.f9494s = list != null ? new ArrayList(list) : null;
    }

    public final boolean z() {
        C1390o0 c1390o0 = this.f9477a.f9714Y;
        C1396q0.i(c1390o0);
        c1390o0.C();
        return this.f9496u;
    }
}
