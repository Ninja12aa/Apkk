package H1;

import java.util.Collections;
import java.util.List;
import v0.AbstractC1341D;
import v0.C1371n;
import y0.AbstractC1506a;
import y0.C1521p;

/* renamed from: H1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0050h implements InterfaceC0051i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2618a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2619b;

    /* renamed from: c, reason: collision with root package name */
    public long f2620c;

    /* renamed from: d, reason: collision with root package name */
    public int f2621d;

    /* renamed from: e, reason: collision with root package name */
    public int f2622e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f2623f;

    /* renamed from: g, reason: collision with root package name */
    public Object f2624g;

    public C0050h(List list) {
        this.f2618a = 0;
        this.f2623f = list;
        this.f2624g = new a1.I[list.size()];
        this.f2620c = -9223372036854775807L;
    }

    @Override // H1.InterfaceC0051i
    public final void a() {
        switch (this.f2618a) {
            case 0:
                this.f2619b = false;
                this.f2620c = -9223372036854775807L;
                break;
            default:
                this.f2619b = false;
                this.f2620c = -9223372036854775807L;
                break;
        }
    }

    @Override // H1.InterfaceC0051i
    public final void c(C1521p c1521p) {
        boolean z8;
        boolean z9;
        switch (this.f2618a) {
            case 0:
                if (this.f2619b) {
                    if (this.f2621d == 2) {
                        if (c1521p.a() == 0) {
                            z9 = false;
                        } else {
                            if (c1521p.x() != 32) {
                                this.f2619b = false;
                            }
                            this.f2621d--;
                            z9 = this.f2619b;
                        }
                        if (!z9) {
                        }
                    }
                    if (this.f2621d == 1) {
                        if (c1521p.a() == 0) {
                            z8 = false;
                        } else {
                            if (c1521p.x() != 0) {
                                this.f2619b = false;
                            }
                            this.f2621d--;
                            z8 = this.f2619b;
                        }
                        if (!z8) {
                        }
                    }
                    int i9 = c1521p.f17718b;
                    int a2 = c1521p.a();
                    for (a1.I i10 : (a1.I[]) this.f2624g) {
                        c1521p.J(i9);
                        i10.d(c1521p, a2, 0);
                    }
                    this.f2622e += a2;
                    break;
                }
                break;
            default:
                AbstractC1506a.j((a1.I) this.f2624g);
                if (this.f2619b) {
                    int a4 = c1521p.a();
                    int i11 = this.f2622e;
                    if (i11 < 10) {
                        int min = Math.min(a4, 10 - i11);
                        byte[] bArr = c1521p.f17717a;
                        int i12 = c1521p.f17718b;
                        C1521p c1521p2 = (C1521p) this.f2623f;
                        System.arraycopy(bArr, i12, c1521p2.f17717a, this.f2622e, min);
                        if (this.f2622e + min == 10) {
                            c1521p2.J(0);
                            if (73 != c1521p2.x() || 68 != c1521p2.x() || 51 != c1521p2.x()) {
                                AbstractC1506a.A("Id3Reader", "Discarding invalid ID3 tag");
                                this.f2619b = false;
                                break;
                            } else {
                                c1521p2.K(3);
                                this.f2621d = c1521p2.w() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(a4, this.f2621d - this.f2622e);
                    ((a1.I) this.f2624g).d(c1521p, min2, 0);
                    this.f2622e += min2;
                    break;
                }
                break;
        }
    }

    @Override // H1.InterfaceC0051i
    public final void d(a1.s sVar, H h9) {
        switch (this.f2618a) {
            case 0:
                int i9 = 0;
                while (true) {
                    a1.I[] iArr = (a1.I[]) this.f2624g;
                    if (i9 >= iArr.length) {
                        break;
                    } else {
                        G g2 = (G) ((List) this.f2623f).get(i9);
                        h9.a();
                        h9.b();
                        a1.I w9 = sVar.w(h9.f2547d, 3);
                        C1371n c1371n = new C1371n();
                        h9.b();
                        c1371n.f16920a = h9.f2548e;
                        c1371n.l = AbstractC1341D.n("video/mp2t");
                        c1371n.m = AbstractC1341D.n("application/dvbsubs");
                        c1371n.f16933p = Collections.singletonList(g2.f2543b);
                        c1371n.f16923d = g2.f2542a;
                        B2.v.p(c1371n, w9);
                        iArr[i9] = w9;
                        i9++;
                    }
                }
            default:
                h9.a();
                h9.b();
                a1.I w10 = sVar.w(h9.f2547d, 5);
                this.f2624g = w10;
                C1371n c1371n2 = new C1371n();
                h9.b();
                c1371n2.f16920a = h9.f2548e;
                c1371n2.l = AbstractC1341D.n("video/mp2t");
                c1371n2.m = AbstractC1341D.n("application/id3");
                B2.v.p(c1371n2, w10);
                break;
        }
    }

    @Override // H1.InterfaceC0051i
    public final void e(boolean z8) {
        int i9;
        switch (this.f2618a) {
            case 0:
                if (this.f2619b) {
                    AbstractC1506a.i(this.f2620c != -9223372036854775807L);
                    for (a1.I i10 : (a1.I[]) this.f2624g) {
                        i10.b(this.f2620c, 1, this.f2622e, 0, null);
                    }
                    this.f2619b = false;
                    break;
                }
                break;
            default:
                AbstractC1506a.j((a1.I) this.f2624g);
                if (this.f2619b && (i9 = this.f2621d) != 0 && this.f2622e == i9) {
                    AbstractC1506a.i(this.f2620c != -9223372036854775807L);
                    ((a1.I) this.f2624g).b(this.f2620c, 1, this.f2621d, 0, null);
                    this.f2619b = false;
                    break;
                }
                break;
        }
    }

    @Override // H1.InterfaceC0051i
    public final void f(int i9, long j9) {
        switch (this.f2618a) {
            case 0:
                if ((i9 & 4) != 0) {
                    this.f2619b = true;
                    this.f2620c = j9;
                    this.f2622e = 0;
                    this.f2621d = 2;
                    break;
                }
                break;
            default:
                if ((i9 & 4) != 0) {
                    this.f2619b = true;
                    this.f2620c = j9;
                    this.f2621d = 0;
                    this.f2622e = 0;
                    break;
                }
                break;
        }
    }

    public C0050h() {
        this.f2618a = 1;
        this.f2623f = new C1521p(10);
        this.f2620c = -9223372036854775807L;
    }
}
