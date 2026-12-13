package H1;

import a1.AbstractC0350b;
import a1.C0351c;
import a1.K;
import java.util.Objects;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.C1521p;

/* renamed from: H1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0044b implements InterfaceC0051i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2552a;

    /* renamed from: b, reason: collision with root package name */
    public final K f2553b;

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f2554c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2555d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2556e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2557f;

    /* renamed from: g, reason: collision with root package name */
    public String f2558g;

    /* renamed from: h, reason: collision with root package name */
    public a1.I f2559h;

    /* renamed from: i, reason: collision with root package name */
    public int f2560i;

    /* renamed from: j, reason: collision with root package name */
    public int f2561j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2562k;
    public long l;
    public C1372o m;

    /* renamed from: n, reason: collision with root package name */
    public int f2563n;

    /* renamed from: o, reason: collision with root package name */
    public long f2564o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0044b(String str) {
        this(null, 0, 0, str);
        this.f2552a = 0;
    }

    @Override // H1.InterfaceC0051i
    public final void a() {
        switch (this.f2552a) {
            case 0:
                this.f2560i = 0;
                this.f2561j = 0;
                this.f2562k = false;
                this.f2564o = -9223372036854775807L;
                break;
            default:
                this.f2560i = 0;
                this.f2561j = 0;
                this.f2562k = false;
                this.f2564o = -9223372036854775807L;
                break;
        }
    }

    @Override // H1.InterfaceC0051i
    public final void c(C1521p c1521p) {
        switch (this.f2552a) {
            case 0:
                AbstractC1506a.j(this.f2559h);
                while (c1521p.a() > 0) {
                    int i9 = this.f2560i;
                    C1521p c1521p2 = this.f2554c;
                    if (i9 == 0) {
                        while (true) {
                            if (c1521p.a() <= 0) {
                                break;
                            }
                            if (this.f2562k) {
                                int x8 = c1521p.x();
                                if (x8 == 119) {
                                    this.f2562k = false;
                                    this.f2560i = 1;
                                    byte[] bArr = c1521p2.f17717a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.f2561j = 2;
                                } else {
                                    this.f2562k = x8 == 11;
                                }
                            } else {
                                this.f2562k = c1521p.x() == 11;
                            }
                        }
                    } else if (i9 == 1) {
                        byte[] bArr2 = c1521p2.f17717a;
                        int min = Math.min(c1521p.a(), 128 - this.f2561j);
                        c1521p.i(bArr2, this.f2561j, min);
                        int i10 = this.f2561j + min;
                        this.f2561j = i10;
                        if (i10 == 128) {
                            K k2 = this.f2553b;
                            k2.q(0);
                            C0351c p9 = AbstractC0350b.p(k2);
                            C1372o c1372o = this.m;
                            int i11 = p9.f8310b;
                            int i12 = p9.f8311c;
                            String str = p9.f8309a;
                            if (c1372o == null || i12 != c1372o.f16949F || i11 != c1372o.f16950G || !Objects.equals(str, c1372o.f16970n)) {
                                C1371n c1371n = new C1371n();
                                c1371n.f16920a = this.f2558g;
                                c1371n.l = AbstractC1341D.n(this.f2557f);
                                c1371n.m = AbstractC1341D.n(str);
                                c1371n.f16910E = i12;
                                c1371n.f16911F = i11;
                                c1371n.f16923d = this.f2555d;
                                c1371n.f16925f = this.f2556e;
                                int i13 = p9.f8314f;
                                c1371n.f16928i = i13;
                                if ("audio/ac3".equals(str)) {
                                    c1371n.f16927h = i13;
                                }
                                C1372o c1372o2 = new C1372o(c1371n);
                                this.m = c1372o2;
                                this.f2559h.c(c1372o2);
                            }
                            this.f2563n = p9.f8312d;
                            this.l = (p9.f8313e * 1000000) / this.m.f16950G;
                            c1521p2.J(0);
                            this.f2559h.d(c1521p2, 128, 0);
                            this.f2560i = 2;
                        }
                    } else if (i9 == 2) {
                        int min2 = Math.min(c1521p.a(), this.f2563n - this.f2561j);
                        this.f2559h.d(c1521p, min2, 0);
                        int i14 = this.f2561j + min2;
                        this.f2561j = i14;
                        if (i14 == this.f2563n) {
                            AbstractC1506a.i(this.f2564o != -9223372036854775807L);
                            this.f2559h.b(this.f2564o, 1, this.f2563n, 0, null);
                            this.f2564o += this.l;
                            this.f2560i = 0;
                        }
                    }
                }
                break;
            default:
                AbstractC1506a.j(this.f2559h);
                while (c1521p.a() > 0) {
                    int i15 = this.f2560i;
                    C1521p c1521p3 = this.f2554c;
                    if (i15 == 0) {
                        while (c1521p.a() > 0) {
                            if (this.f2562k) {
                                int x9 = c1521p.x();
                                this.f2562k = x9 == 172;
                                if (x9 == 64 || x9 == 65) {
                                    boolean z8 = x9 == 65;
                                    this.f2560i = 1;
                                    byte[] bArr3 = c1521p3.f17717a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (z8 ? 65 : 64);
                                    this.f2561j = 2;
                                }
                            } else {
                                this.f2562k = c1521p.x() == 172;
                            }
                        }
                    } else if (i15 == 1) {
                        byte[] bArr4 = c1521p3.f17717a;
                        int min3 = Math.min(c1521p.a(), 16 - this.f2561j);
                        c1521p.i(bArr4, this.f2561j, min3);
                        int i16 = this.f2561j + min3;
                        this.f2561j = i16;
                        if (i16 == 16) {
                            K k8 = this.f2553b;
                            k8.q(0);
                            Y0.j q4 = AbstractC0350b.q(k8);
                            C1372o c1372o3 = this.m;
                            int i17 = q4.f7687a;
                            if (c1372o3 == null || 2 != c1372o3.f16949F || i17 != c1372o3.f16950G || !"audio/ac4".equals(c1372o3.f16970n)) {
                                C1371n c1371n2 = new C1371n();
                                c1371n2.f16920a = this.f2558g;
                                c1371n2.l = AbstractC1341D.n(this.f2557f);
                                c1371n2.m = AbstractC1341D.n("audio/ac4");
                                c1371n2.f16910E = 2;
                                c1371n2.f16911F = i17;
                                c1371n2.f16923d = this.f2555d;
                                c1371n2.f16925f = this.f2556e;
                                C1372o c1372o4 = new C1372o(c1371n2);
                                this.m = c1372o4;
                                this.f2559h.c(c1372o4);
                            }
                            this.f2563n = q4.f7688b;
                            this.l = (q4.f7689c * 1000000) / this.m.f16950G;
                            c1521p3.J(0);
                            this.f2559h.d(c1521p3, 16, 0);
                            this.f2560i = 2;
                        }
                    } else if (i15 == 2) {
                        int min4 = Math.min(c1521p.a(), this.f2563n - this.f2561j);
                        this.f2559h.d(c1521p, min4, 0);
                        int i18 = this.f2561j + min4;
                        this.f2561j = i18;
                        if (i18 == this.f2563n) {
                            AbstractC1506a.i(this.f2564o != -9223372036854775807L);
                            this.f2559h.b(this.f2564o, 1, this.f2563n, 0, null);
                            this.f2564o += this.l;
                            this.f2560i = 0;
                        }
                    }
                }
                break;
        }
    }

    @Override // H1.InterfaceC0051i
    public final void d(a1.s sVar, H h9) {
        switch (this.f2552a) {
            case 0:
                h9.a();
                h9.b();
                this.f2558g = h9.f2548e;
                h9.b();
                this.f2559h = sVar.w(h9.f2547d, 1);
                break;
            default:
                h9.a();
                h9.b();
                this.f2558g = h9.f2548e;
                h9.b();
                this.f2559h = sVar.w(h9.f2547d, 1);
                break;
        }
    }

    @Override // H1.InterfaceC0051i
    public final void e(boolean z8) {
        int i9 = this.f2552a;
    }

    @Override // H1.InterfaceC0051i
    public final void f(int i9, long j9) {
        switch (this.f2552a) {
            case 0:
                this.f2564o = j9;
                break;
            default:
                this.f2564o = j9;
                break;
        }
    }

    public C0044b(String str, int i9, int i10, String str2) {
        this.f2552a = i10;
        switch (i10) {
            case 1:
                K k2 = new K(new byte[16], 16);
                this.f2553b = k2;
                this.f2554c = new C1521p(k2.f8279b);
                this.f2560i = 0;
                this.f2561j = 0;
                this.f2562k = false;
                this.f2564o = -9223372036854775807L;
                this.f2555d = str;
                this.f2556e = i9;
                this.f2557f = str2;
                break;
            default:
                K k8 = new K(new byte[128], 128);
                this.f2553b = k8;
                this.f2554c = new C1521p(k8.f8279b);
                this.f2560i = 0;
                this.f2564o = -9223372036854775807L;
                this.f2555d = str;
                this.f2556e = i9;
                this.f2557f = str2;
                break;
        }
    }

    private final void b(boolean z8) {
    }

    private final void g(boolean z8) {
    }
}
