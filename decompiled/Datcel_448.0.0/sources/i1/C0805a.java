package i1;

import F0.l;
import a1.I;
import a1.n;
import a1.q;
import a1.r;
import a1.s;
import a1.u;
import a1.v;
import org.xmlpull.v1.XmlPullParserException;
import p1.C1055a;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1342E;
import v0.C1371n;
import x1.j;
import x4.i0;
import y0.AbstractC1506a;
import y0.C1521p;

/* renamed from: i1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0805a implements q {

    /* renamed from: b, reason: collision with root package name */
    public s f12440b;

    /* renamed from: c, reason: collision with root package name */
    public int f12441c;

    /* renamed from: d, reason: collision with root package name */
    public int f12442d;

    /* renamed from: e, reason: collision with root package name */
    public int f12443e;

    /* renamed from: g, reason: collision with root package name */
    public C1055a f12445g;

    /* renamed from: h, reason: collision with root package name */
    public n f12446h;

    /* renamed from: i, reason: collision with root package name */
    public l f12447i;

    /* renamed from: j, reason: collision with root package name */
    public u1.l f12448j;

    /* renamed from: a, reason: collision with root package name */
    public final C1521p f12439a = new C1521p(2);

    /* renamed from: f, reason: collision with root package name */
    public long f12444f = -1;

    @Override // a1.q
    public final void a(long j9, long j10) {
        if (j9 == 0) {
            this.f12441c = 0;
            this.f12448j = null;
        } else if (this.f12441c == 5) {
            u1.l lVar = this.f12448j;
            lVar.getClass();
            lVar.a(j9, j10);
        }
    }

    public final void b() {
        s sVar = this.f12440b;
        sVar.getClass();
        sVar.j();
        this.f12440b.h(new v(-9223372036854775807L));
        this.f12441c = 6;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0184  */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(r rVar, u uVar) {
        String s5;
        l lVar;
        i0 i0Var;
        int i9;
        C1055a c1055a;
        long j9;
        char c3 = 65535;
        int i10 = this.f12441c;
        C1521p c1521p = this.f12439a;
        if (i10 == 0) {
            c1521p.G(2);
            ((n) rVar).d(c1521p.f17717a, 0, 2, false);
            int D8 = c1521p.D();
            this.f12442d = D8;
            if (D8 == 65498) {
                if (this.f12444f != -1) {
                    this.f12441c = 4;
                    return 0;
                }
                b();
                return 0;
            }
            if ((D8 < 65488 || D8 > 65497) && D8 != 65281) {
                this.f12441c = 1;
            }
        } else {
            if (i10 == 1) {
                c1521p.G(2);
                ((n) rVar).d(c1521p.f17717a, 0, 2, false);
                this.f12443e = c1521p.D() - 2;
                this.f12441c = 2;
                return 0;
            }
            if (i10 != 2) {
                if (i10 != 4) {
                    if (i10 != 5) {
                        if (i10 == 6) {
                            return -1;
                        }
                        throw new IllegalStateException();
                    }
                    if (this.f12447i == null || rVar != this.f12446h) {
                        n nVar = (n) rVar;
                        this.f12446h = nVar;
                        this.f12447i = new l(nVar, this.f12444f);
                    }
                    u1.l lVar2 = this.f12448j;
                    lVar2.getClass();
                    int d4 = lVar2.d(this.f12447i, uVar);
                    if (d4 == 1) {
                        uVar.f8384a += this.f12444f;
                    }
                    return d4;
                }
                long j10 = ((n) rVar).f8368d;
                long j11 = this.f12444f;
                if (j10 != j11) {
                    uVar.f8384a = j11;
                    return 1;
                }
                n nVar2 = (n) rVar;
                if (!nVar2.t(c1521p.f17717a, 0, 1, true)) {
                    b();
                    return 0;
                }
                nVar2.f8370f = 0;
                if (this.f12448j == null) {
                    this.f12448j = new u1.l(j.f17462s, 8);
                }
                l lVar3 = new l(nVar2, this.f12444f);
                this.f12447i = lVar3;
                if (!this.f12448j.i(lVar3)) {
                    b();
                    return 0;
                }
                u1.l lVar4 = this.f12448j;
                long j12 = this.f12444f;
                s sVar = this.f12440b;
                sVar.getClass();
                lVar4.l(new l(j12, sVar, 6));
                C1055a c1055a2 = this.f12445g;
                c1055a2.getClass();
                s sVar2 = this.f12440b;
                sVar2.getClass();
                I w9 = sVar2.w(1024, 4);
                C1371n c1371n = new C1371n();
                c1371n.l = AbstractC1341D.n("image/jpeg");
                c1371n.f16930k = new C1340C(c1055a2);
                B2.v.p(c1371n, w9);
                this.f12441c = 5;
                return 0;
            }
            if (this.f12442d == 65505) {
                C1521p c1521p2 = new C1521p(this.f12443e);
                ((n) rVar).d(c1521p2.f17717a, 0, this.f12443e, false);
                if (this.f12445g == null && "http://ns.adobe.com/xap/1.0/".equals(c1521p2.s()) && (s5 = c1521p2.s()) != null) {
                    long j13 = ((n) rVar).f8367c;
                    if (j13 != -1) {
                        try {
                            lVar = AbstractC0808d.a(s5);
                        } catch (NumberFormatException | XmlPullParserException | C1342E unused) {
                            AbstractC1506a.A("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                            lVar = null;
                        }
                        if (lVar != null && (i9 = (i0Var = (i0) lVar.f2180c).f17554d) >= 2) {
                            int i11 = i9 - 1;
                            boolean z8 = false;
                            long j14 = -1;
                            long j15 = -1;
                            long j16 = -1;
                            long j17 = -1;
                            while (i11 >= 0) {
                                C0806b c0806b = (C0806b) i0Var.get(i11);
                                char c9 = c3;
                                boolean equals = "video/mp4".equals(c0806b.f12449a) | z8;
                                if (i11 == 0) {
                                    j13 -= c0806b.f12451c;
                                    j9 = 0;
                                } else {
                                    j9 = j13 - c0806b.f12450b;
                                }
                                long j18 = j13;
                                j13 = j9;
                                if (equals && j13 != j18) {
                                    j17 = j18 - j13;
                                    equals = false;
                                    j16 = j13;
                                }
                                if (i11 == 0) {
                                    j15 = j18;
                                    j14 = j13;
                                }
                                i11--;
                                z8 = equals;
                                c3 = c9;
                            }
                            if (j16 != -1 && j17 != -1 && j14 != -1 && j15 != -1) {
                                c1055a = new C1055a(j14, j15, lVar.f2179b, j16, j17);
                                this.f12445g = c1055a;
                                if (c1055a != null) {
                                    this.f12444f = c1055a.f14900d;
                                }
                            }
                        }
                    }
                    c1055a = null;
                    this.f12445g = c1055a;
                    if (c1055a != null) {
                    }
                }
            } else {
                ((n) rVar).k(this.f12443e, false);
            }
            this.f12441c = 0;
        }
        return 0;
    }

    @Override // a1.q
    public final boolean i(r rVar) {
        n nVar = (n) rVar;
        C1521p c1521p = this.f12439a;
        c1521p.G(2);
        nVar.t(c1521p.f17717a, 0, 2, false);
        if (c1521p.D() == 65496) {
            c1521p.G(2);
            nVar.t(c1521p.f17717a, 0, 2, false);
            int D8 = c1521p.D();
            this.f12442d = D8;
            if (D8 == 65504) {
                c1521p.G(2);
                nVar.t(c1521p.f17717a, 0, 2, false);
                nVar.b(c1521p.D() - 2, false);
                c1521p.G(2);
                nVar.t(c1521p.f17717a, 0, 2, false);
                this.f12442d = c1521p.D();
            }
            if (this.f12442d == 65505) {
                return true;
            }
        }
        return false;
    }

    @Override // a1.q
    public final void l(s sVar) {
        this.f12440b = sVar;
    }

    @Override // a1.q
    public final void release() {
        u1.l lVar = this.f12448j;
        if (lVar != null) {
            lVar.getClass();
        }
    }
}
