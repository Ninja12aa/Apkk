package f1;

import B2.v;
import H1.y;
import Y6.f;
import a1.AbstractC0350b;
import a1.C;
import a1.I;
import a1.K;
import a1.n;
import a1.q;
import a1.r;
import a1.s;
import a1.u;
import a1.w;
import e3.g;
import java.util.Arrays;
import m1.C0986a;
import o1.i;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1342E;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class b implements q {

    /* renamed from: e, reason: collision with root package name */
    public s f11934e;

    /* renamed from: f, reason: collision with root package name */
    public I f11935f;

    /* renamed from: h, reason: collision with root package name */
    public C1340C f11937h;

    /* renamed from: i, reason: collision with root package name */
    public w f11938i;

    /* renamed from: j, reason: collision with root package name */
    public int f11939j;

    /* renamed from: k, reason: collision with root package name */
    public int f11940k;
    public y l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public long f11941n;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f11930a = new byte[42];

    /* renamed from: b, reason: collision with root package name */
    public final C1521p f11931b = new C1521p(new byte[32768], 0);

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11932c = false;

    /* renamed from: d, reason: collision with root package name */
    public final u f11933d = new u();

    /* renamed from: g, reason: collision with root package name */
    public int f11936g = 0;

    @Override // a1.q
    public final void a(long j9, long j10) {
        if (j9 == 0) {
            this.f11936g = 0;
        } else {
            y yVar = this.l;
            if (yVar != null) {
                yVar.d(j10);
            }
        }
        this.f11941n = j10 != 0 ? -1L : 0L;
        this.m = 0;
        this.f11931b.G(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    @Override // a1.q
    public final int d(r rVar, u uVar) {
        w wVar;
        int i9;
        C vVar;
        long j9;
        long j10;
        boolean z8;
        long j11;
        boolean z9;
        long j12;
        int i10 = 3;
        boolean z10 = true;
        int i11 = this.f11936g;
        C1340C c1340c = null;
        if (i11 == 0) {
            ((n) rVar).f8370f = 0;
            n nVar = (n) rVar;
            long u6 = nVar.u();
            C1340C w9 = new f(4).w(nVar, !this.f11932c ? null : i.f14523f);
            if (w9 != null && w9.f16755a.length != 0) {
                c1340c = w9;
            }
            nVar.k((int) (nVar.u() - u6), false);
            this.f11937h = c1340c;
            this.f11936g = 1;
            return 0;
        }
        byte[] bArr = this.f11930a;
        if (i11 == 1) {
            ((n) rVar).t(bArr, 0, bArr.length, false);
            ((n) rVar).f8370f = 0;
            this.f11936g = 2;
            return 0;
        }
        if (i11 == 2) {
            C1521p c1521p = new C1521p(4);
            ((n) rVar).d(c1521p.f17717a, 0, 4, false);
            if (c1521p.z() != 1716281667) {
                throw C1342E.a(null, "Failed to read FLAC stream marker.");
            }
            this.f11936g = 3;
            return 0;
        }
        if (i11 == 3) {
            ?? r32 = 0;
            w wVar2 = this.f11938i;
            boolean z11 = false;
            while (!z11) {
                ((n) rVar).f8370f = r32;
                byte[] bArr2 = new byte[4];
                K k2 = new K(bArr2, 4);
                n nVar2 = (n) rVar;
                nVar2.t(bArr2, r32, 4, r32);
                boolean h9 = k2.h();
                int i12 = k2.i(r9);
                int i13 = k2.i(24) + 4;
                if (i12 == 0) {
                    byte[] bArr3 = new byte[38];
                    nVar2.d(bArr3, r32, 38, r32);
                    wVar2 = new w(bArr3, 4);
                } else {
                    if (wVar2 == null) {
                        throw new IllegalArgumentException();
                    }
                    if (i12 == i10) {
                        C1521p c1521p2 = new C1521p(i13);
                        nVar2.d(c1521p2.f17717a, 0, i13, false);
                        wVar2 = new w(wVar2.f8388a, wVar2.f8389b, wVar2.f8390c, wVar2.f8391d, wVar2.f8392e, wVar2.f8394g, wVar2.f8395h, wVar2.f8397j, AbstractC0350b.x(c1521p2), wVar2.l);
                    } else {
                        C1340C c1340c2 = wVar2.l;
                        if (i12 == 4) {
                            C1521p c1521p3 = new C1521p(i13);
                            nVar2.d(c1521p3.f17717a, 0, i13, false);
                            c1521p3.K(4);
                            C1340C v9 = AbstractC0350b.v(Arrays.asList((String[]) AbstractC0350b.y(c1521p3, false, false).f17500a));
                            if (c1340c2 != null) {
                                v9 = c1340c2.b(v9);
                            }
                            wVar = new w(wVar2.f8388a, wVar2.f8389b, wVar2.f8390c, wVar2.f8391d, wVar2.f8392e, wVar2.f8394g, wVar2.f8395h, wVar2.f8397j, wVar2.f8398k, v9);
                        } else if (i12 == 6) {
                            C1521p c1521p4 = new C1521p(i13);
                            nVar2.d(c1521p4.f17717a, 0, i13, false);
                            c1521p4.K(4);
                            C1340C c1340c3 = new C1340C(AbstractC1451L.H(C0986a.d(c1521p4)));
                            if (c1340c2 != null) {
                                c1340c3 = c1340c2.b(c1340c3);
                            }
                            wVar = new w(wVar2.f8388a, wVar2.f8389b, wVar2.f8390c, wVar2.f8391d, wVar2.f8392e, wVar2.f8394g, wVar2.f8395h, wVar2.f8397j, wVar2.f8398k, c1340c3);
                        } else {
                            nVar2.k(i13, false);
                        }
                        wVar2 = wVar;
                    }
                }
                String str = AbstractC1527v.f17731a;
                this.f11938i = wVar2;
                z11 = h9;
                i10 = 3;
                r32 = 0;
                r9 = 7;
            }
            this.f11938i.getClass();
            this.f11939j = Math.max(this.f11938i.f8390c, 6);
            C1372o c3 = this.f11938i.c(bArr, this.f11937h);
            I i14 = this.f11935f;
            C1371n a2 = c3.a();
            a2.l = AbstractC1341D.n("audio/flac");
            v.p(a2, i14);
            I i15 = this.f11935f;
            this.f11938i.b();
            i15.getClass();
            this.f11936g = 4;
            return 0;
        }
        if (i11 == 4) {
            ((n) rVar).f8370f = 0;
            C1521p c1521p5 = new C1521p(2);
            n nVar3 = (n) rVar;
            nVar3.t(c1521p5.f17717a, 0, 2, false);
            int D8 = c1521p5.D();
            if ((D8 >> 2) != 16382) {
                nVar3.f8370f = 0;
                throw C1342E.a(null, "First frame does not start with sync code.");
            }
            nVar3.f8370f = 0;
            this.f11940k = D8;
            s sVar = this.f11934e;
            String str2 = AbstractC1527v.f17731a;
            long j13 = nVar3.f8368d;
            this.f11938i.getClass();
            w wVar3 = this.f11938i;
            R2.C c9 = wVar3.f8398k;
            if (c9 == null || ((long[]) c9.f5717b).length <= 0) {
                long j14 = nVar3.f8367c;
                if (j14 == -1 || wVar3.f8397j <= 0) {
                    i9 = 0;
                    vVar = new a1.v(wVar3.b());
                } else {
                    int i16 = this.f11940k;
                    g gVar = new g(wVar3, i10);
                    C0719a c0719a = new C0719a(wVar3, i16);
                    long b9 = wVar3.b();
                    int i17 = wVar3.f8390c;
                    int i18 = wVar3.f8391d;
                    if (i18 > 0) {
                        i9 = 0;
                        j9 = j14;
                        j10 = ((i18 + i17) / 2) + 1;
                    } else {
                        i9 = 0;
                        j9 = j14;
                        int i19 = wVar3.f8389b;
                        int i20 = wVar3.f8388a;
                        j10 = 64 + (((((i20 != i19 || i20 <= 0) ? 4096L : i20) * wVar3.f8394g) * wVar3.f8395h) / 8);
                    }
                    y yVar = new y(gVar, c0719a, b9, wVar3.f8397j, j13, j9, j10, Math.max(6, i17));
                    this.l = yVar;
                    vVar = yVar.f2803a;
                }
            } else {
                vVar = new a1.v(wVar3, j13, 0);
                i9 = 0;
            }
            sVar.h(vVar);
            this.f11936g = 5;
            return i9;
        }
        if (i11 != 5) {
            throw new IllegalStateException();
        }
        this.f11935f.getClass();
        this.f11938i.getClass();
        y yVar2 = this.l;
        if (yVar2 != null && yVar2.f2805c != null) {
            return yVar2.b((n) rVar, uVar);
        }
        if (this.f11941n == -1) {
            w wVar4 = this.f11938i;
            ((n) rVar).f8370f = 0;
            n nVar4 = (n) rVar;
            nVar4.b(1, false);
            byte[] bArr4 = new byte[1];
            nVar4.t(bArr4, 0, 1, false);
            boolean z12 = (bArr4[0] & 1) == 1;
            nVar4.b(2, false);
            r9 = z12 ? 7 : 6;
            C1521p c1521p6 = new C1521p(r9);
            byte[] bArr5 = c1521p6.f17717a;
            int i21 = 0;
            while (i21 < r9) {
                int e9 = nVar4.e(bArr5, i21, r9 - i21);
                if (e9 == -1) {
                    break;
                }
                i21 += e9;
            }
            c1521p6.I(i21);
            nVar4.f8370f = 0;
            try {
                long E8 = c1521p6.E();
                if (!z12) {
                    E8 *= wVar4.f8389b;
                }
                j12 = E8;
            } catch (NumberFormatException unused) {
                z10 = false;
                j12 = 0;
            }
            if (!z10) {
                throw C1342E.a(null, null);
            }
            this.f11941n = j12;
        } else {
            C1521p c1521p7 = this.f11931b;
            int i22 = c1521p7.f17719c;
            if (i22 < 32768) {
                int read = ((n) rVar).read(c1521p7.f17717a, i22, 32768 - i22);
                z8 = read == -1;
                if (!z8) {
                    c1521p7.I(i22 + read);
                } else if (c1521p7.a() == 0) {
                    long j15 = this.f11941n * 1000000;
                    w wVar5 = this.f11938i;
                    String str3 = AbstractC1527v.f17731a;
                    this.f11935f.b(j15 / wVar5.f8392e, 1, this.m, 0, null);
                    return -1;
                }
            } else {
                z8 = false;
            }
            int i23 = c1521p7.f17718b;
            int i24 = this.m;
            int i25 = this.f11939j;
            if (i24 < i25) {
                c1521p7.K(Math.min(i25 - i24, c1521p7.a()));
            }
            this.f11938i.getClass();
            int i26 = c1521p7.f17718b;
            while (true) {
                int i27 = c1521p7.f17719c - 16;
                u uVar2 = this.f11933d;
                if (i26 <= i27) {
                    c1521p7.J(i26);
                    if (AbstractC0350b.d(c1521p7, this.f11938i, this.f11940k, uVar2)) {
                        c1521p7.J(i26);
                        j11 = uVar2.f8384a;
                        break;
                    }
                    i26++;
                } else {
                    if (z8) {
                        while (true) {
                            int i28 = c1521p7.f17719c;
                            if (i26 > i28 - this.f11939j) {
                                c1521p7.J(i28);
                                break;
                            }
                            c1521p7.J(i26);
                            try {
                                z9 = AbstractC0350b.d(c1521p7, this.f11938i, this.f11940k, uVar2);
                            } catch (IndexOutOfBoundsException unused2) {
                                z9 = false;
                            }
                            if (c1521p7.f17718b > c1521p7.f17719c) {
                                z9 = false;
                            }
                            if (z9) {
                                c1521p7.J(i26);
                                j11 = uVar2.f8384a;
                                break;
                            }
                            i26++;
                        }
                    } else {
                        c1521p7.J(i26);
                    }
                    j11 = -1;
                }
            }
            int i29 = c1521p7.f17718b - i23;
            c1521p7.J(i23);
            this.f11935f.d(c1521p7, i29, 0);
            int i30 = this.m + i29;
            this.m = i30;
            if (j11 != -1) {
                long j16 = this.f11941n * 1000000;
                w wVar6 = this.f11938i;
                String str4 = AbstractC1527v.f17731a;
                this.f11935f.b(j16 / wVar6.f8392e, 1, i30, 0, null);
                this.m = 0;
                this.f11941n = j11;
            }
            int length = c1521p7.f17717a.length - c1521p7.f17719c;
            if (c1521p7.a() < 16 && length < 16) {
                int a4 = c1521p7.a();
                byte[] bArr6 = c1521p7.f17717a;
                System.arraycopy(bArr6, c1521p7.f17718b, bArr6, 0, a4);
                c1521p7.J(0);
                c1521p7.I(a4);
            }
        }
        return 0;
    }

    @Override // a1.q
    public final boolean i(r rVar) {
        n nVar = (n) rVar;
        C1340C w9 = new f(4).w(nVar, i.f14523f);
        if (w9 != null) {
            int length = w9.f16755a.length;
        }
        C1521p c1521p = new C1521p(4);
        nVar.t(c1521p.f17717a, 0, 4, false);
        return c1521p.z() == 1716281667;
    }

    @Override // a1.q
    public final void l(s sVar) {
        this.f11934e = sVar;
        this.f11935f = sVar.w(0, 1);
        sVar.j();
    }

    @Override // a1.q
    public final void release() {
    }
}
