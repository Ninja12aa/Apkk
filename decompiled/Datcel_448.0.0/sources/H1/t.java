package H1;

import a1.AbstractC0350b;
import a1.C0349a;
import a1.K;
import java.util.Collections;
import v0.AbstractC1341D;
import v0.C1342E;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public final class t implements InterfaceC0051i {

    /* renamed from: a, reason: collision with root package name */
    public final String f2738a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2739b;

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f2740c;

    /* renamed from: d, reason: collision with root package name */
    public final K f2741d;

    /* renamed from: e, reason: collision with root package name */
    public a1.I f2742e;

    /* renamed from: f, reason: collision with root package name */
    public String f2743f;

    /* renamed from: g, reason: collision with root package name */
    public C1372o f2744g;

    /* renamed from: h, reason: collision with root package name */
    public int f2745h;

    /* renamed from: i, reason: collision with root package name */
    public int f2746i;

    /* renamed from: j, reason: collision with root package name */
    public int f2747j;

    /* renamed from: k, reason: collision with root package name */
    public int f2748k;
    public long l;
    public boolean m;

    /* renamed from: n, reason: collision with root package name */
    public int f2749n;

    /* renamed from: o, reason: collision with root package name */
    public int f2750o;

    /* renamed from: p, reason: collision with root package name */
    public int f2751p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2752q;

    /* renamed from: r, reason: collision with root package name */
    public long f2753r;

    /* renamed from: s, reason: collision with root package name */
    public int f2754s;

    /* renamed from: t, reason: collision with root package name */
    public long f2755t;

    /* renamed from: u, reason: collision with root package name */
    public int f2756u;

    /* renamed from: v, reason: collision with root package name */
    public String f2757v;

    public t(String str, int i9) {
        this.f2738a = str;
        this.f2739b = i9;
        C1521p c1521p = new C1521p(1024);
        this.f2740c = c1521p;
        byte[] bArr = c1521p.f17717a;
        this.f2741d = new K(bArr, bArr.length);
        this.l = -9223372036854775807L;
    }

    @Override // H1.InterfaceC0051i
    public final void a() {
        this.f2745h = 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019e, code lost:
    
        if (r23.m == false) goto L89;
     */
    @Override // H1.InterfaceC0051i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C1521p c1521p) {
        int i9;
        int i10;
        boolean h9;
        AbstractC1506a.j(this.f2742e);
        while (c1521p.a() > 0) {
            int i11 = this.f2745h;
            if (i11 != 0) {
                if (i11 != 1) {
                    C1521p c1521p2 = this.f2740c;
                    K k2 = this.f2741d;
                    if (i11 == 2) {
                        int x8 = ((this.f2748k & (-225)) << 8) | c1521p.x();
                        this.f2747j = x8;
                        if (x8 > c1521p2.f17717a.length) {
                            c1521p2.G(x8);
                            byte[] bArr = c1521p2.f17717a;
                            k2.getClass();
                            k2.p(bArr, bArr.length);
                        }
                        this.f2746i = 0;
                        this.f2745h = 3;
                    } else {
                        if (i11 != 3) {
                            throw new IllegalStateException();
                        }
                        int min = Math.min(c1521p.a(), this.f2747j - this.f2746i);
                        c1521p.i(k2.f8279b, this.f2746i, min);
                        int i12 = this.f2746i + min;
                        this.f2746i = i12;
                        if (i12 == this.f2747j) {
                            k2.q(0);
                            if (!k2.h()) {
                                this.m = true;
                                int i13 = k2.i(1);
                                int i14 = i13 == 1 ? k2.i(1) : 0;
                                this.f2749n = i14;
                                if (i14 != 0) {
                                    throw C1342E.a(null, null);
                                }
                                if (i13 == 1) {
                                    k2.i((k2.i(2) + 1) * 8);
                                }
                                if (!k2.h()) {
                                    throw C1342E.a(null, null);
                                }
                                this.f2750o = k2.i(6);
                                int i15 = k2.i(4);
                                int i16 = k2.i(3);
                                if (i15 != 0 || i16 != 0) {
                                    throw C1342E.a(null, null);
                                }
                                if (i13 == 0) {
                                    int g2 = k2.g();
                                    int b9 = k2.b();
                                    C0349a r9 = AbstractC0350b.r(k2, true);
                                    this.f2757v = r9.f8283a;
                                    this.f2754s = r9.f8284b;
                                    this.f2756u = r9.f8285c;
                                    int b10 = b9 - k2.b();
                                    k2.q(g2);
                                    byte[] bArr2 = new byte[(b10 + 7) / 8];
                                    k2.j(bArr2, b10);
                                    C1371n c1371n = new C1371n();
                                    c1371n.f16920a = this.f2743f;
                                    c1371n.l = AbstractC1341D.n("video/mp2t");
                                    c1371n.m = AbstractC1341D.n("audio/mp4a-latm");
                                    c1371n.f16929j = this.f2757v;
                                    c1371n.f16910E = this.f2756u;
                                    c1371n.f16911F = this.f2754s;
                                    c1371n.f16933p = Collections.singletonList(bArr2);
                                    c1371n.f16923d = this.f2738a;
                                    c1371n.f16925f = this.f2739b;
                                    C1372o c1372o = new C1372o(c1371n);
                                    if (!c1372o.equals(this.f2744g)) {
                                        this.f2744g = c1372o;
                                        this.f2755t = 1024000000 / c1372o.f16950G;
                                        this.f2742e.c(c1372o);
                                    }
                                } else {
                                    int b11 = k2.b();
                                    C0349a r10 = AbstractC0350b.r(k2, true);
                                    this.f2757v = r10.f8283a;
                                    this.f2754s = r10.f8284b;
                                    this.f2756u = r10.f8285c;
                                    k2.t(k2.i((k2.i(2) + 1) * 8) - (b11 - k2.b()));
                                }
                                int i17 = k2.i(3);
                                this.f2751p = i17;
                                if (i17 == 0) {
                                    k2.t(8);
                                } else if (i17 == 1) {
                                    k2.t(9);
                                } else if (i17 == 3 || i17 == 4 || i17 == 5) {
                                    k2.t(6);
                                } else {
                                    if (i17 != 6 && i17 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    k2.t(1);
                                }
                                boolean h10 = k2.h();
                                this.f2752q = h10;
                                this.f2753r = 0L;
                                if (h10) {
                                    if (i13 == 1) {
                                        this.f2753r = k2.i((k2.i(2) + 1) * 8);
                                    } else {
                                        do {
                                            h9 = k2.h();
                                            this.f2753r = (this.f2753r << 8) + k2.i(8);
                                        } while (h9);
                                    }
                                }
                                if (k2.h()) {
                                    k2.t(8);
                                }
                            }
                            if (this.f2749n != 0) {
                                throw C1342E.a(null, null);
                            }
                            if (this.f2750o != 0) {
                                throw C1342E.a(null, null);
                            }
                            if (this.f2751p != 0) {
                                throw C1342E.a(null, null);
                            }
                            int i18 = 0;
                            do {
                                i9 = k2.i(8);
                                i18 += i9;
                            } while (i9 == 255);
                            int g9 = k2.g();
                            if ((g9 & 7) == 0) {
                                c1521p2.J(g9 >> 3);
                                i10 = 0;
                            } else {
                                k2.j(c1521p2.f17717a, i18 * 8);
                                i10 = 0;
                                c1521p2.J(0);
                            }
                            this.f2742e.d(c1521p2, i18, i10);
                            AbstractC1506a.i(this.l != -9223372036854775807L);
                            this.f2742e.b(this.l, 1, i18, 0, null);
                            this.l += this.f2755t;
                            if (this.f2752q) {
                                k2.t((int) this.f2753r);
                            }
                            this.f2745h = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int x9 = c1521p.x();
                    if ((x9 & 224) == 224) {
                        this.f2748k = x9;
                        this.f2745h = 2;
                    } else if (x9 != 86) {
                        this.f2745h = 0;
                    }
                }
            } else if (c1521p.x() == 86) {
                this.f2745h = 1;
            }
        }
    }

    @Override // H1.InterfaceC0051i
    public final void d(a1.s sVar, H h9) {
        h9.a();
        h9.b();
        this.f2742e = sVar.w(h9.f2547d, 1);
        h9.b();
        this.f2743f = h9.f2548e;
    }

    @Override // H1.InterfaceC0051i
    public final void f(int i9, long j9) {
        this.l = j9;
    }

    @Override // H1.InterfaceC0051i
    public final void e(boolean z8) {
    }
}
