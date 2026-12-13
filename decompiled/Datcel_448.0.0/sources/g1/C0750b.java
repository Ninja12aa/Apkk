package g1;

import R0.e;
import a1.AbstractC0350b;
import a1.C0348A;
import a1.C0349a;
import a1.C0353e;
import a1.I;
import a1.K;
import a1.n;
import a1.p;
import a1.q;
import a1.r;
import a1.s;
import a1.u;
import a1.v;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.tika.fork.ForkServer;
import v0.AbstractC1341D;
import v0.C1371n;
import y0.AbstractC1506a;
import y0.C1521p;

/* renamed from: g1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0750b implements q {

    /* renamed from: a, reason: collision with root package name */
    public final C1521p f12102a = new C1521p(4);

    /* renamed from: b, reason: collision with root package name */
    public final C1521p f12103b = new C1521p(9);

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f12104c = new C1521p(11);

    /* renamed from: d, reason: collision with root package name */
    public final C1521p f12105d = new C1521p();

    /* renamed from: e, reason: collision with root package name */
    public final C0751c f12106e;

    /* renamed from: f, reason: collision with root package name */
    public s f12107f;

    /* renamed from: g, reason: collision with root package name */
    public int f12108g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f12109h;

    /* renamed from: i, reason: collision with root package name */
    public long f12110i;

    /* renamed from: j, reason: collision with root package name */
    public int f12111j;

    /* renamed from: k, reason: collision with root package name */
    public int f12112k;
    public int l;
    public long m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f12113n;

    /* renamed from: o, reason: collision with root package name */
    public C0749a f12114o;

    /* renamed from: p, reason: collision with root package name */
    public C0752d f12115p;

    public C0750b() {
        C0751c c0751c = new C0751c(new p());
        c0751c.f12116b = -9223372036854775807L;
        c0751c.f12117c = new long[0];
        c0751c.f12118d = new long[0];
        this.f12106e = c0751c;
        this.f12108g = 1;
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        if (j9 == 0) {
            this.f12108g = 1;
            this.f12109h = false;
        } else {
            this.f12108g = 3;
        }
        this.f12111j = 0;
    }

    public final C1521p b(n nVar) {
        int i9 = this.l;
        C1521p c1521p = this.f12105d;
        byte[] bArr = c1521p.f17717a;
        if (i9 > bArr.length) {
            c1521p.H(new byte[Math.max(bArr.length * 2, i9)], 0);
        } else {
            c1521p.J(0);
        }
        c1521p.I(this.l);
        nVar.d(c1521p.f17717a, 0, this.l, false);
        return c1521p;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0007 A[SYNTHETIC] */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(r rVar, u uVar) {
        long j9;
        long j10;
        int i9;
        long j11;
        boolean z8;
        boolean z9;
        AbstractC1506a.j(this.f12107f);
        while (true) {
            int i10 = this.f12108g;
            if (i10 == 1) {
                C1521p c1521p = this.f12103b;
                if (!((n) rVar).d(c1521p.f17717a, 0, 9, true)) {
                    return -1;
                }
                c1521p.J(0);
                c1521p.K(4);
                int x8 = c1521p.x();
                boolean z10 = (x8 & 4) != 0;
                boolean z11 = (x8 & 1) != 0;
                if (z10 && this.f12114o == null) {
                    this.f12114o = new C0749a(this.f12107f.w(8, 1));
                }
                if (z11 && this.f12115p == null) {
                    this.f12115p = new C0752d(this.f12107f.w(9, 2));
                }
                this.f12107f.j();
                this.f12111j = c1521p.k() - 5;
                this.f12108g = 2;
            } else if (i10 == 2) {
                ((n) rVar).k(this.f12111j, false);
                this.f12111j = 0;
                this.f12108g = 3;
            } else if (i10 == 3) {
                C1521p c1521p2 = this.f12104c;
                if (!((n) rVar).d(c1521p2.f17717a, 0, 11, true)) {
                    return -1;
                }
                c1521p2.J(0);
                this.f12112k = c1521p2.x();
                this.l = c1521p2.A();
                this.m = c1521p2.A();
                this.m = ((c1521p2.x() << 24) | this.m) * 1000;
                c1521p2.K(3);
                this.f12108g = 4;
            } else {
                if (i10 != 4) {
                    throw new IllegalStateException();
                }
                boolean z12 = this.f12109h;
                long j12 = -9223372036854775807L;
                C0751c c0751c = this.f12106e;
                if (z12) {
                    j9 = this.f12110i + this.m;
                } else if (c0751c.f12116b == -9223372036854775807L) {
                    j10 = 0;
                    i9 = this.f12112k;
                    if (i9 == 8 || this.f12114o == null) {
                        if (i9 == 9 || this.f12115p == null) {
                            j11 = -9223372036854775807L;
                            if (i9 == 18 || this.f12113n) {
                                ((n) rVar).k(this.l, false);
                                z8 = false;
                                z9 = false;
                            } else {
                                C1521p b9 = b((n) rVar);
                                c0751c.getClass();
                                c0751c.getClass();
                                if (b9.x() == 2 && "onMetaData".equals(C0751c.n(b9)) && b9.a() != 0 && b9.x() == 8) {
                                    HashMap m = C0751c.m(b9);
                                    Object obj = m.get("duration");
                                    double d4 = 1000000.0d;
                                    if (obj instanceof Double) {
                                        double doubleValue = ((Double) obj).doubleValue();
                                        if (doubleValue > 0.0d) {
                                            c0751c.f12116b = (long) (doubleValue * 1000000.0d);
                                        }
                                    }
                                    Object obj2 = m.get("keyframes");
                                    if (obj2 instanceof Map) {
                                        Map map = (Map) obj2;
                                        Object obj3 = map.get("filepositions");
                                        Object obj4 = map.get("times");
                                        if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                            List list = (List) obj3;
                                            List list2 = (List) obj4;
                                            int size = list2.size();
                                            c0751c.f12117c = new long[size];
                                            c0751c.f12118d = new long[size];
                                            int i11 = 0;
                                            while (i11 < size) {
                                                Object obj5 = list.get(i11);
                                                Object obj6 = list2.get(i11);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    c0751c.f12117c = new long[0];
                                                    c0751c.f12118d = new long[0];
                                                    break;
                                                }
                                                double d7 = d4;
                                                c0751c.f12117c[i11] = (long) (((Double) obj6).doubleValue() * d7);
                                                c0751c.f12118d[i11] = ((Double) obj5).longValue();
                                                i11++;
                                                d4 = d7;
                                            }
                                        }
                                    }
                                }
                                long j13 = c0751c.f12116b;
                                if (j13 != -9223372036854775807L) {
                                    this.f12107f.h(new C0348A(c0751c.f12118d, c0751c.f12117c, j13));
                                    this.f12113n = true;
                                }
                            }
                        } else {
                            if (!this.f12113n) {
                                this.f12107f.h(new v(-9223372036854775807L));
                                this.f12113n = true;
                            }
                            C0752d c0752d = this.f12115p;
                            C1521p b10 = b((n) rVar);
                            c0752d.getClass();
                            int x9 = b10.x();
                            int i12 = (x9 >> 4) & 15;
                            int i13 = x9 & 15;
                            if (i13 != 7) {
                                throw new e(h.e.i(i13, "Video format not supported: "), 2);
                            }
                            c0752d.f12124g = i12;
                            if (i12 != 5) {
                                int x10 = b10.x();
                                byte[] bArr = b10.f17717a;
                                int i14 = b10.f17718b;
                                int i15 = i14 + 1;
                                b10.f17718b = i15;
                                int i16 = ((bArr[i14] & ForkServer.ERROR) << 24) >> 8;
                                b10.f17718b = i14 + 2;
                                int i17 = ((bArr[i15] & ForkServer.ERROR) << 8) | i16;
                                b10.f17718b = i14 + 3;
                                long j14 = (((bArr[r15] & ForkServer.ERROR) | i17) * 1000) + j10;
                                boolean z13 = true;
                                I i18 = (I) c0752d.f10757a;
                                if (x10 == 0 && !c0752d.f12122e) {
                                    byte[] bArr2 = new byte[b10.a()];
                                    C1521p c1521p3 = new C1521p(bArr2);
                                    b10.i(bArr2, 0, b10.a());
                                    C0353e a2 = C0353e.a(c1521p3);
                                    c0752d.f12121d = a2.f8323b;
                                    C1371n c1371n = new C1371n();
                                    c1371n.l = AbstractC1341D.n("video/x-flv");
                                    c1371n.m = AbstractC1341D.n("video/avc");
                                    c1371n.f16929j = a2.l;
                                    c1371n.f16937t = a2.f8324c;
                                    c1371n.f16938u = a2.f8325d;
                                    c1371n.f16943z = a2.f8332k;
                                    c1371n.f16933p = a2.f8322a;
                                    B2.v.p(c1371n, i18);
                                    c0752d.f12122e = true;
                                } else if (x10 == 1 && c0752d.f12122e) {
                                    int i19 = c0752d.f12124g == 1 ? 1 : 0;
                                    if (c0752d.f12123f || i19 != 0) {
                                        C1521p c1521p4 = c0752d.f12120c;
                                        byte[] bArr3 = c1521p4.f17717a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i20 = 4 - c0752d.f12121d;
                                        int i21 = 0;
                                        while (b10.a() > 0) {
                                            long j15 = j12;
                                            b10.i(c1521p4.f17717a, i20, c0752d.f12121d);
                                            c1521p4.J(0);
                                            int B8 = c1521p4.B();
                                            C1521p c1521p5 = c0752d.f12119b;
                                            c1521p5.J(0);
                                            i18.d(c1521p5, 4, 0);
                                            i18.d(b10, B8, 0);
                                            i21 = i21 + 4 + B8;
                                            j12 = j15;
                                        }
                                        j11 = j12;
                                        ((I) c0752d.f10757a).b(j14, i19, i21, 0, null);
                                        c0752d.f12123f = true;
                                        if (z13) {
                                            z9 = true;
                                            z8 = true;
                                        }
                                    }
                                }
                                j11 = -9223372036854775807L;
                                z13 = false;
                                if (z13) {
                                }
                            } else {
                                j11 = -9223372036854775807L;
                            }
                        }
                        z9 = false;
                        z8 = true;
                    } else {
                        if (!this.f12113n) {
                            this.f12107f.h(new v(-9223372036854775807L));
                            this.f12113n = true;
                        }
                        C0749a c0749a = this.f12114o;
                        C1521p b11 = b((n) rVar);
                        if (c0749a.f12099b) {
                            b11.K(1);
                        } else {
                            int x11 = b11.x();
                            int i22 = (x11 >> 4) & 15;
                            c0749a.f12101d = i22;
                            I i23 = (I) c0749a.f10757a;
                            if (i22 == 2) {
                                int i24 = C0749a.f12098e[(x11 >> 2) & 3];
                                C1371n c1371n2 = new C1371n();
                                c1371n2.l = AbstractC1341D.n("video/x-flv");
                                c1371n2.m = AbstractC1341D.n("audio/mpeg");
                                c1371n2.f16910E = 1;
                                c1371n2.f16911F = i24;
                                B2.v.p(c1371n2, i23);
                                c0749a.f12100c = true;
                            } else if (i22 == 7 || i22 == 8) {
                                String str = i22 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                                C1371n c1371n3 = new C1371n();
                                c1371n3.l = AbstractC1341D.n("video/x-flv");
                                c1371n3.m = AbstractC1341D.n(str);
                                c1371n3.f16910E = 1;
                                c1371n3.f16911F = 8000;
                                B2.v.p(c1371n3, i23);
                                c0749a.f12100c = true;
                            } else if (i22 != 10) {
                                throw new e("Audio format not supported: " + c0749a.f12101d, 2);
                            }
                            c0749a.f12099b = true;
                        }
                        int i25 = c0749a.f12101d;
                        I i26 = (I) c0749a.f10757a;
                        z9 = true;
                        if (i25 == 2) {
                            int a4 = b11.a();
                            i26.d(b11, a4, 0);
                            ((I) c0749a.f10757a).b(j10, 1, a4, 0, null);
                        } else {
                            int x12 = b11.x();
                            if (x12 == 0 && !c0749a.f12100c) {
                                int a6 = b11.a();
                                byte[] bArr4 = new byte[a6];
                                b11.i(bArr4, 0, a6);
                                C0349a r9 = AbstractC0350b.r(new K(bArr4, a6), false);
                                C1371n c1371n4 = new C1371n();
                                c1371n4.l = AbstractC1341D.n("video/x-flv");
                                c1371n4.m = AbstractC1341D.n("audio/mp4a-latm");
                                c1371n4.f16929j = r9.f8283a;
                                c1371n4.f16910E = r9.f8285c;
                                c1371n4.f16911F = r9.f8284b;
                                c1371n4.f16933p = Collections.singletonList(bArr4);
                                B2.v.p(c1371n4, i26);
                                c0749a.f12100c = true;
                            } else if (c0749a.f12101d != 10 || x12 == 1) {
                                int a9 = b11.a();
                                i26.d(b11, a9, 0);
                                ((I) c0749a.f10757a).b(j10, 1, a9, 0, null);
                            }
                            z9 = false;
                        }
                        z8 = true;
                        j11 = -9223372036854775807L;
                    }
                    if (!this.f12109h && z9) {
                        this.f12109h = true;
                        this.f12110i = c0751c.f12116b != j11 ? -this.m : 0L;
                    }
                    this.f12111j = 4;
                    this.f12108g = 2;
                    if (!z8) {
                        return 0;
                    }
                } else {
                    j9 = this.m;
                }
                j10 = j9;
                i9 = this.f12112k;
                if (i9 == 8) {
                }
                if (i9 == 9) {
                }
                j11 = -9223372036854775807L;
                if (i9 == 18) {
                }
                ((n) rVar).k(this.l, false);
                z8 = false;
                z9 = false;
                if (!this.f12109h) {
                    this.f12109h = true;
                    this.f12110i = c0751c.f12116b != j11 ? -this.m : 0L;
                }
                this.f12111j = 4;
                this.f12108g = 2;
                if (!z8) {
                }
            }
        }
    }

    @Override // a1.q
    public final boolean i(r rVar) {
        C1521p c1521p = this.f12102a;
        n nVar = (n) rVar;
        nVar.t(c1521p.f17717a, 0, 3, false);
        c1521p.J(0);
        if (c1521p.A() == 4607062) {
            nVar.t(c1521p.f17717a, 0, 2, false);
            c1521p.J(0);
            if ((c1521p.D() & 250) == 0) {
                nVar.t(c1521p.f17717a, 0, 4, false);
                c1521p.J(0);
                int k2 = c1521p.k();
                nVar.f8370f = 0;
                nVar.b(k2, false);
                nVar.t(c1521p.f17717a, 0, 4, false);
                c1521p.J(0);
                if (c1521p.k() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // a1.q
    public final void l(s sVar) {
        this.f12107f = sVar;
    }

    @Override // a1.q
    public final void release() {
    }
}
