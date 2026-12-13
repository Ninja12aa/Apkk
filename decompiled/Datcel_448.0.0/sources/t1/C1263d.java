package t1;

import B2.v;
import L0.w;
import a1.AbstractC0350b;
import a1.C;
import a1.C0348A;
import a1.I;
import a1.m;
import a1.n;
import a1.p;
import a1.q;
import a1.s;
import a1.u;
import a1.y;
import java.io.EOFException;
import java.math.RoundingMode;
import o1.o;
import org.apache.tika.pipes.PipesConfigBase;
import q2.r;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1371n;
import v0.InterfaceC1339B;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* renamed from: t1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1263d implements q {

    /* renamed from: v, reason: collision with root package name */
    public static final r f16143v = new r(24);

    /* renamed from: a, reason: collision with root package name */
    public final int f16144a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16145b;

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f16146c;

    /* renamed from: d, reason: collision with root package name */
    public final S6.d f16147d;

    /* renamed from: e, reason: collision with root package name */
    public final y f16148e;

    /* renamed from: f, reason: collision with root package name */
    public final Y6.f f16149f;

    /* renamed from: g, reason: collision with root package name */
    public final p f16150g;

    /* renamed from: h, reason: collision with root package name */
    public s f16151h;

    /* renamed from: i, reason: collision with root package name */
    public I f16152i;

    /* renamed from: j, reason: collision with root package name */
    public I f16153j;

    /* renamed from: k, reason: collision with root package name */
    public int f16154k;
    public C1340C l;
    public long m;

    /* renamed from: n, reason: collision with root package name */
    public long f16155n;

    /* renamed from: o, reason: collision with root package name */
    public long f16156o;

    /* renamed from: p, reason: collision with root package name */
    public long f16157p;

    /* renamed from: q, reason: collision with root package name */
    public int f16158q;

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC1265f f16159r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f16160s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f16161t;

    /* renamed from: u, reason: collision with root package name */
    public long f16162u;

    public C1263d(int i9) {
        this(i9, -9223372036854775807L);
    }

    public static long b(C1340C c1340c) {
        if (c1340c == null) {
            return -9223372036854775807L;
        }
        for (InterfaceC1339B interfaceC1339B : c1340c.f16755a) {
            if (interfaceC1339B instanceof o) {
                o oVar = (o) interfaceC1339B;
                if (oVar.f14525a.equals("TLEN")) {
                    return AbstractC1527v.M(Long.parseLong((String) oVar.f14538c.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        this.f16154k = 0;
        this.m = -9223372036854775807L;
        this.f16155n = 0L;
        this.f16158q = 0;
        this.f16162u = j10;
        InterfaceC1265f interfaceC1265f = this.f16159r;
        if (interfaceC1265f instanceof C1261b) {
            w wVar = ((C1261b) interfaceC1265f).f16139d.f8253b;
            int i9 = wVar.f4273a;
            if (i9 != 0 && j10 - wVar.i(i9 - 1) < PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH) {
                return;
            }
            this.f16161t = true;
            this.f16153j = this.f16150g;
        }
    }

    public final void c() {
        C c3 = this.f16159r;
        if ((c3 instanceof C1260a) && ((m) c3).g()) {
            long j9 = this.f16157p;
            if (j9 == -1 || j9 == this.f16159r.c()) {
                return;
            }
            C1260a c1260a = (C1260a) this.f16159r;
            long j10 = this.f16157p;
            int i9 = c1260a.f16134j;
            this.f16159r = new C1260a(j10, c1260a.f16132h, c1260a.f16133i, i9, c1260a.f16135k);
            s sVar = this.f16151h;
            sVar.getClass();
            sVar.h(this.f16159r);
            this.f16152i.getClass();
            this.f16159r.k();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0073, code lost:
    
        if (r7 != 1231971951) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x035b  */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(a1.r rVar, u uVar) {
        int i9;
        int i10;
        long j9;
        C1521p c1521p;
        long j10;
        int i11;
        int a2;
        ?? r15;
        int i12;
        int i13;
        int i14;
        y yVar;
        C1521p c1521p2;
        int k2;
        long[] jArr;
        int i15;
        int i16;
        int i17;
        long j11;
        int i18;
        int i19;
        int i20;
        long j12;
        InterfaceC1265f c1260a;
        C1340C c1340c;
        C1262c c1262c;
        boolean z8;
        InterfaceC1265f interfaceC1265f;
        long b9;
        long j13;
        long j14;
        int x8;
        AbstractC1506a.j(this.f16152i);
        String str = AbstractC1527v.f17731a;
        int i21 = this.f16154k;
        S6.d dVar = this.f16147d;
        if (i21 == 0) {
            try {
                g((n) rVar, false);
            } catch (EOFException unused) {
                i9 = -1;
                i10 = -1;
                j9 = 1000000;
            }
        }
        InterfaceC1265f interfaceC1265f2 = this.f16159r;
        C1521p c1521p3 = this.f16146c;
        if (interfaceC1265f2 == null) {
            j9 = 1000000;
            C1521p c1521p4 = new C1521p(dVar.f6297c);
            j10 = 0;
            ((n) rVar).t(c1521p4.f17717a, 0, dVar.f6297c, false);
            if ((dVar.f6295a & 1) != 0) {
                if (dVar.f6299e != 1) {
                    i13 = 36;
                    if (c1521p4.f17719c >= i13 + 4) {
                        c1521p4.J(i13);
                        i14 = c1521p4.k();
                        if (i14 != 1483304551) {
                        }
                        yVar = this.f16148e;
                        if (i14 != 1231971951) {
                            if (i14 == 1447187017) {
                                n nVar = (n) rVar;
                                long j15 = nVar.f8368d;
                                c1521p4.K(6);
                                long j16 = j15 + dVar.f6297c;
                                long k8 = j16 + c1521p4.k();
                                int k9 = c1521p4.k();
                                if (k9 <= 0) {
                                    c1521p2 = c1521p3;
                                } else {
                                    c1521p2 = c1521p3;
                                    long S8 = AbstractC1527v.S(dVar.f6298d, (k9 * dVar.f6301g) - 1);
                                    int D8 = c1521p4.D();
                                    int D9 = c1521p4.D();
                                    int D10 = c1521p4.D();
                                    c1521p4.K(2);
                                    long j17 = j15 + dVar.f6297c;
                                    long[] jArr2 = new long[D8];
                                    long[] jArr3 = new long[D8];
                                    int i22 = 0;
                                    while (i22 < D8) {
                                        long[] jArr4 = jArr2;
                                        long[] jArr5 = jArr3;
                                        jArr4[i22] = (i22 * S8) / D8;
                                        jArr5[i22] = j17;
                                        if (D10 == 1) {
                                            x8 = c1521p4.x();
                                        } else if (D10 == 2) {
                                            x8 = c1521p4.D();
                                        } else if (D10 == 3) {
                                            x8 = c1521p4.A();
                                        } else if (D10 == 4) {
                                            x8 = c1521p4.B();
                                        }
                                        j17 += x8 * D9;
                                        i22++;
                                        D8 = D8;
                                        jArr2 = jArr4;
                                        jArr3 = jArr5;
                                    }
                                    long[] jArr6 = jArr2;
                                    long[] jArr7 = jArr3;
                                    long j18 = nVar.f8367c;
                                    if (j18 != -1 && j18 != k8) {
                                        AbstractC1506a.A("VbriSeeker", "VBRI data size mismatch: " + j18 + ", " + k8);
                                    }
                                    if (k8 != j17) {
                                        AbstractC1506a.A("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + k8 + ", " + j17 + "\nSeeking will be inaccurate.");
                                        k8 = Math.max(k8, j17);
                                    }
                                    c1260a = new C1266g(jArr6, jArr7, S8, j16, k8, dVar.f6300f);
                                    nVar.k(dVar.f6297c, false);
                                    c1340c = this.l;
                                    n nVar2 = (n) rVar;
                                    long j19 = nVar2.f8368d;
                                    if (c1340c != null) {
                                    }
                                    c1262c = null;
                                    z8 = this.f16160s;
                                    int i23 = this.f16144a;
                                    if (z8) {
                                    }
                                    this.f16159r = interfaceC1265f;
                                    this.f16151h.h(interfaceC1265f);
                                    C1371n c1371n = new C1371n();
                                    c1371n.l = AbstractC1341D.n("audio/mpeg");
                                    c1371n.m = AbstractC1341D.n(dVar.f6296b);
                                    c1371n.f16931n = 4096;
                                    c1371n.f16910E = dVar.f6299e;
                                    c1371n.f16911F = dVar.f6298d;
                                    c1371n.f16913H = yVar.f8401a;
                                    c1371n.f16914I = yVar.f8402b;
                                    c1371n.f16930k = (i23 & 8) == 0 ? null : this.l;
                                    if (this.f16159r.j() != -2147483647) {
                                    }
                                    v.p(c1371n, this.f16153j);
                                    this.f16156o = nVar2.f8368d;
                                }
                                c1260a = null;
                                nVar.k(dVar.f6297c, false);
                                c1340c = this.l;
                                n nVar22 = (n) rVar;
                                long j192 = nVar22.f8368d;
                                if (c1340c != null) {
                                }
                                c1262c = null;
                                z8 = this.f16160s;
                                int i232 = this.f16144a;
                                if (z8) {
                                }
                                this.f16159r = interfaceC1265f;
                                this.f16151h.h(interfaceC1265f);
                                C1371n c1371n2 = new C1371n();
                                c1371n2.l = AbstractC1341D.n("audio/mpeg");
                                c1371n2.m = AbstractC1341D.n(dVar.f6296b);
                                c1371n2.f16931n = 4096;
                                c1371n2.f16910E = dVar.f6299e;
                                c1371n2.f16911F = dVar.f6298d;
                                c1371n2.f16913H = yVar.f8401a;
                                c1371n2.f16914I = yVar.f8402b;
                                c1371n2.f16930k = (i232 & 8) == 0 ? null : this.l;
                                if (this.f16159r.j() != -2147483647) {
                                }
                                v.p(c1371n2, this.f16153j);
                                this.f16156o = nVar22.f8368d;
                            } else if (i14 != 1483304551) {
                                ((n) rVar).f8370f = 0;
                                c1521p2 = c1521p3;
                                c1260a = null;
                                c1340c = this.l;
                                n nVar222 = (n) rVar;
                                long j1922 = nVar222.f8368d;
                                if (c1340c != null) {
                                    for (InterfaceC1339B interfaceC1339B : c1340c.f16755a) {
                                        if (interfaceC1339B instanceof o1.m) {
                                            long b10 = b(c1340c);
                                            int length = ((o1.m) interfaceC1339B).f14533e.length;
                                            int i24 = length + 1;
                                            long[] jArr8 = new long[i24];
                                            long[] jArr9 = new long[i24];
                                            jArr8[0] = j1922;
                                            jArr9[0] = 0;
                                            long j20 = 0;
                                            int i25 = 1;
                                            while (i25 <= length) {
                                                int i26 = i25 - 1;
                                                j1922 += r11.f14531c + r11.f14533e[i26];
                                                j20 += r11.f14532d + r11.f14534f[i26];
                                                jArr8[i25] = j1922;
                                                jArr9[i25] = j20;
                                                i25++;
                                                length = length;
                                            }
                                            c1262c = new C1262c(jArr8, jArr9, b10);
                                            z8 = this.f16160s;
                                            int i2322 = this.f16144a;
                                            if (z8) {
                                                if ((i2322 & 4) != 0) {
                                                    if (c1262c != null) {
                                                        b9 = c1262c.f16142c;
                                                    } else if (c1260a != null) {
                                                        long k10 = c1260a.k();
                                                        long c3 = c1260a.c();
                                                        j13 = k10;
                                                        j14 = c3;
                                                        c1260a = new C1261b(j13, nVar222.f8368d, j14);
                                                    } else {
                                                        b9 = b(this.l);
                                                    }
                                                    j13 = b9;
                                                    j14 = -1;
                                                    c1260a = new C1261b(j13, nVar222.f8368d, j14);
                                                } else if (c1262c != null) {
                                                    c1260a = c1262c;
                                                } else if (c1260a == null) {
                                                    c1260a = null;
                                                }
                                                if (c1260a != null && !c1260a.g() && (i2322 & 1) != 0 && c1260a.k() != -9223372036854775807L) {
                                                    long c9 = c1260a.c();
                                                    long j21 = nVar222.f8367c;
                                                    if (c9 != -1 || j21 != -1) {
                                                        long f9 = c1260a.f() != -1 ? c1260a.f() : 0L;
                                                        if (c1260a.c() != -1) {
                                                            j21 = c1260a.c();
                                                        }
                                                        long j22 = j21;
                                                        c1260a = new C1260a(j22, f9, D3.c.U(AbstractC1527v.U(j22 - f9, 8000000L, c1260a.k(), RoundingMode.HALF_UP)), -1, false);
                                                        c1521p = c1521p2;
                                                        I i27 = this.f16152i;
                                                        c1260a.k();
                                                        i27.getClass();
                                                        interfaceC1265f = c1260a;
                                                    }
                                                }
                                                if (c1260a == null || (!c1260a.g() && (i2322 & 1) != 0)) {
                                                    boolean z9 = (i2322 & 2) != 0;
                                                    c1521p = c1521p2;
                                                    nVar222.t(c1521p.f17717a, 0, 4, false);
                                                    c1521p.J(0);
                                                    dVar.a(c1521p.k());
                                                    c1260a = new C1260a(nVar222.f8367c, nVar222.f8368d, dVar.f6300f, dVar.f6297c, z9);
                                                    I i272 = this.f16152i;
                                                    c1260a.k();
                                                    i272.getClass();
                                                    interfaceC1265f = c1260a;
                                                }
                                                c1521p = c1521p2;
                                                I i2722 = this.f16152i;
                                                c1260a.k();
                                                i2722.getClass();
                                                interfaceC1265f = c1260a;
                                            } else {
                                                interfaceC1265f = new C1264e(-9223372036854775807L);
                                                c1521p = c1521p2;
                                            }
                                            this.f16159r = interfaceC1265f;
                                            this.f16151h.h(interfaceC1265f);
                                            C1371n c1371n22 = new C1371n();
                                            c1371n22.l = AbstractC1341D.n("audio/mpeg");
                                            c1371n22.m = AbstractC1341D.n(dVar.f6296b);
                                            c1371n22.f16931n = 4096;
                                            c1371n22.f16910E = dVar.f6299e;
                                            c1371n22.f16911F = dVar.f6298d;
                                            c1371n22.f16913H = yVar.f8401a;
                                            c1371n22.f16914I = yVar.f8402b;
                                            c1371n22.f16930k = (i2322 & 8) == 0 ? null : this.l;
                                            if (this.f16159r.j() != -2147483647) {
                                                c1371n22.f16927h = this.f16159r.j();
                                            }
                                            v.p(c1371n22, this.f16153j);
                                            this.f16156o = nVar222.f8368d;
                                        }
                                    }
                                }
                                c1262c = null;
                                z8 = this.f16160s;
                                int i23222 = this.f16144a;
                                if (z8) {
                                }
                                this.f16159r = interfaceC1265f;
                                this.f16151h.h(interfaceC1265f);
                                C1371n c1371n222 = new C1371n();
                                c1371n222.l = AbstractC1341D.n("audio/mpeg");
                                c1371n222.m = AbstractC1341D.n(dVar.f6296b);
                                c1371n222.f16931n = 4096;
                                c1371n222.f16910E = dVar.f6299e;
                                c1371n222.f16911F = dVar.f6298d;
                                c1371n222.f16913H = yVar.f8401a;
                                c1371n222.f16914I = yVar.f8402b;
                                c1371n222.f16930k = (i23222 & 8) == 0 ? null : this.l;
                                if (this.f16159r.j() != -2147483647) {
                                }
                                v.p(c1371n222, this.f16153j);
                                this.f16156o = nVar222.f8368d;
                            }
                        }
                        c1521p2 = c1521p3;
                        k2 = c1521p4.k();
                        int B8 = (k2 & 1) == 0 ? c1521p4.B() : -1;
                        long z10 = (k2 & 2) == 0 ? c1521p4.z() : -1L;
                        if ((k2 & 4) != 4) {
                            long[] jArr10 = new long[100];
                            for (int i28 = 0; i28 < 100; i28++) {
                                jArr10[i28] = c1521p4.x();
                            }
                            jArr = jArr10;
                        } else {
                            jArr = null;
                        }
                        if ((k2 & 8) != 0) {
                            c1521p4.K(4);
                        }
                        if (c1521p4.a() < 24) {
                            c1521p4.K(21);
                            int A8 = c1521p4.A();
                            i16 = (16773120 & A8) >> 12;
                            i15 = A8 & 4095;
                        } else {
                            i15 = -1;
                            i16 = -1;
                        }
                        long j23 = B8;
                        i17 = dVar.f6297c;
                        int i29 = dVar.f6298d;
                        int i30 = dVar.f6300f;
                        int i31 = dVar.f6301g;
                        if ((yVar.f8401a != -1 || yVar.f8402b == -1) && i16 != -1 && i15 != -1) {
                            yVar.f8401a = i16;
                            yVar.f8402b = i15;
                        }
                        n nVar3 = (n) rVar;
                        long j24 = nVar3.f8368d;
                        j11 = nVar3.f8367c;
                        if (j11 != -1 || z10 == -1) {
                            i18 = i17;
                            i19 = i14;
                        } else {
                            i19 = i14;
                            long j25 = j24 + z10;
                            if (j11 != j25) {
                                i18 = i17;
                                i20 = i30;
                                AbstractC1506a.r("Mp3Extractor", "Data size mismatch between stream (" + j11 + ") and Xing frame (" + j25 + "), using Xing value.");
                                nVar3.k(dVar.f6297c, false);
                                if (i19 == 1483304551) {
                                    long S9 = (j23 == -1 || j23 == 0) ? -9223372036854775807L : AbstractC1527v.S(i29, (j23 * i31) - 1);
                                    if (S9 != -9223372036854775807L) {
                                        c1260a = new C1267h(j24, i18, S9, i20, z10, jArr);
                                        c1340c = this.l;
                                        n nVar2222 = (n) rVar;
                                        long j19222 = nVar2222.f8368d;
                                        if (c1340c != null) {
                                        }
                                        c1262c = null;
                                        z8 = this.f16160s;
                                        int i232222 = this.f16144a;
                                        if (z8) {
                                        }
                                        this.f16159r = interfaceC1265f;
                                        this.f16151h.h(interfaceC1265f);
                                        C1371n c1371n2222 = new C1371n();
                                        c1371n2222.l = AbstractC1341D.n("audio/mpeg");
                                        c1371n2222.m = AbstractC1341D.n(dVar.f6296b);
                                        c1371n2222.f16931n = 4096;
                                        c1371n2222.f16910E = dVar.f6299e;
                                        c1371n2222.f16911F = dVar.f6298d;
                                        c1371n2222.f16913H = yVar.f8401a;
                                        c1371n2222.f16914I = yVar.f8402b;
                                        c1371n2222.f16930k = (i232222 & 8) == 0 ? null : this.l;
                                        if (this.f16159r.j() != -2147483647) {
                                        }
                                        v.p(c1371n2222, this.f16153j);
                                        this.f16156o = nVar2222.f8368d;
                                    }
                                    c1260a = null;
                                    c1340c = this.l;
                                    n nVar22222 = (n) rVar;
                                    long j192222 = nVar22222.f8368d;
                                    if (c1340c != null) {
                                    }
                                    c1262c = null;
                                    z8 = this.f16160s;
                                    int i2322222 = this.f16144a;
                                    if (z8) {
                                    }
                                    this.f16159r = interfaceC1265f;
                                    this.f16151h.h(interfaceC1265f);
                                    C1371n c1371n22222 = new C1371n();
                                    c1371n22222.l = AbstractC1341D.n("audio/mpeg");
                                    c1371n22222.m = AbstractC1341D.n(dVar.f6296b);
                                    c1371n22222.f16931n = 4096;
                                    c1371n22222.f16910E = dVar.f6299e;
                                    c1371n22222.f16911F = dVar.f6298d;
                                    c1371n22222.f16913H = yVar.f8401a;
                                    c1371n22222.f16914I = yVar.f8402b;
                                    c1371n22222.f16930k = (i2322222 & 8) == 0 ? null : this.l;
                                    if (this.f16159r.j() != -2147483647) {
                                    }
                                    v.p(c1371n22222, this.f16153j);
                                    this.f16156o = nVar22222.f8368d;
                                } else {
                                    int i32 = i18;
                                    long S10 = (j23 == -1 || j23 == 0) ? -9223372036854775807L : AbstractC1527v.S(i29, (i31 * j23) - 1);
                                    if (S10 != -9223372036854775807L) {
                                        if (z10 != -1) {
                                            j11 = j24 + z10;
                                            j12 = z10 - i32;
                                        } else if (j11 != -1) {
                                            j12 = (j11 - j24) - i32;
                                        }
                                        long j26 = j11;
                                        long j27 = j12;
                                        RoundingMode roundingMode = RoundingMode.HALF_UP;
                                        c1260a = new C1260a(j26, j24 + i32, D3.c.l(AbstractC1527v.U(j27, 8000000L, S10, roundingMode)), D3.c.l(D2.e.i(j27, j23, roundingMode)), false);
                                        c1340c = this.l;
                                        n nVar222222 = (n) rVar;
                                        long j1922222 = nVar222222.f8368d;
                                        if (c1340c != null) {
                                        }
                                        c1262c = null;
                                        z8 = this.f16160s;
                                        int i23222222 = this.f16144a;
                                        if (z8) {
                                        }
                                        this.f16159r = interfaceC1265f;
                                        this.f16151h.h(interfaceC1265f);
                                        C1371n c1371n222222 = new C1371n();
                                        c1371n222222.l = AbstractC1341D.n("audio/mpeg");
                                        c1371n222222.m = AbstractC1341D.n(dVar.f6296b);
                                        c1371n222222.f16931n = 4096;
                                        c1371n222222.f16910E = dVar.f6299e;
                                        c1371n222222.f16911F = dVar.f6298d;
                                        c1371n222222.f16913H = yVar.f8401a;
                                        c1371n222222.f16914I = yVar.f8402b;
                                        c1371n222222.f16930k = (i23222222 & 8) == 0 ? null : this.l;
                                        if (this.f16159r.j() != -2147483647) {
                                        }
                                        v.p(c1371n222222, this.f16153j);
                                        this.f16156o = nVar222222.f8368d;
                                    }
                                    c1260a = null;
                                    c1340c = this.l;
                                    n nVar2222222 = (n) rVar;
                                    long j19222222 = nVar2222222.f8368d;
                                    if (c1340c != null) {
                                    }
                                    c1262c = null;
                                    z8 = this.f16160s;
                                    int i232222222 = this.f16144a;
                                    if (z8) {
                                    }
                                    this.f16159r = interfaceC1265f;
                                    this.f16151h.h(interfaceC1265f);
                                    C1371n c1371n2222222 = new C1371n();
                                    c1371n2222222.l = AbstractC1341D.n("audio/mpeg");
                                    c1371n2222222.m = AbstractC1341D.n(dVar.f6296b);
                                    c1371n2222222.f16931n = 4096;
                                    c1371n2222222.f16910E = dVar.f6299e;
                                    c1371n2222222.f16911F = dVar.f6298d;
                                    c1371n2222222.f16913H = yVar.f8401a;
                                    c1371n2222222.f16914I = yVar.f8402b;
                                    c1371n2222222.f16930k = (i232222222 & 8) == 0 ? null : this.l;
                                    if (this.f16159r.j() != -2147483647) {
                                    }
                                    v.p(c1371n2222222, this.f16153j);
                                    this.f16156o = nVar2222222.f8368d;
                                }
                            } else {
                                i18 = i17;
                            }
                        }
                        i20 = i30;
                        nVar3.k(dVar.f6297c, false);
                        if (i19 == 1483304551) {
                        }
                    }
                    if (c1521p4.f17719c >= 40) {
                        c1521p4.J(36);
                        if (c1521p4.k() == 1447187017) {
                            i14 = 1447187017;
                            yVar = this.f16148e;
                            if (i14 != 1231971951) {
                            }
                            c1521p2 = c1521p3;
                            k2 = c1521p4.k();
                            if ((k2 & 1) == 0) {
                            }
                            if ((k2 & 2) == 0) {
                            }
                            if ((k2 & 4) != 4) {
                            }
                            if ((k2 & 8) != 0) {
                            }
                            if (c1521p4.a() < 24) {
                            }
                            long j232 = B8;
                            i17 = dVar.f6297c;
                            int i292 = dVar.f6298d;
                            int i302 = dVar.f6300f;
                            int i312 = dVar.f6301g;
                            if (yVar.f8401a != -1) {
                            }
                            yVar.f8401a = i16;
                            yVar.f8402b = i15;
                            n nVar32 = (n) rVar;
                            long j242 = nVar32.f8368d;
                            j11 = nVar32.f8367c;
                            if (j11 != -1) {
                            }
                            i18 = i17;
                            i19 = i14;
                            i20 = i302;
                            nVar32.k(dVar.f6297c, false);
                            if (i19 == 1483304551) {
                            }
                        }
                    }
                    i14 = 0;
                    yVar = this.f16148e;
                    if (i14 != 1231971951) {
                    }
                    c1521p2 = c1521p3;
                    k2 = c1521p4.k();
                    if ((k2 & 1) == 0) {
                    }
                    if ((k2 & 2) == 0) {
                    }
                    if ((k2 & 4) != 4) {
                    }
                    if ((k2 & 8) != 0) {
                    }
                    if (c1521p4.a() < 24) {
                    }
                    long j2322 = B8;
                    i17 = dVar.f6297c;
                    int i2922 = dVar.f6298d;
                    int i3022 = dVar.f6300f;
                    int i3122 = dVar.f6301g;
                    if (yVar.f8401a != -1) {
                    }
                    yVar.f8401a = i16;
                    yVar.f8402b = i15;
                    n nVar322 = (n) rVar;
                    long j2422 = nVar322.f8368d;
                    j11 = nVar322.f8367c;
                    if (j11 != -1) {
                    }
                    i18 = i17;
                    i19 = i14;
                    i20 = i3022;
                    nVar322.k(dVar.f6297c, false);
                    if (i19 == 1483304551) {
                    }
                }
                i13 = 21;
                if (c1521p4.f17719c >= i13 + 4) {
                }
                if (c1521p4.f17719c >= 40) {
                }
                i14 = 0;
                yVar = this.f16148e;
                if (i14 != 1231971951) {
                }
                c1521p2 = c1521p3;
                k2 = c1521p4.k();
                if ((k2 & 1) == 0) {
                }
                if ((k2 & 2) == 0) {
                }
                if ((k2 & 4) != 4) {
                }
                if ((k2 & 8) != 0) {
                }
                if (c1521p4.a() < 24) {
                }
                long j23222 = B8;
                i17 = dVar.f6297c;
                int i29222 = dVar.f6298d;
                int i30222 = dVar.f6300f;
                int i31222 = dVar.f6301g;
                if (yVar.f8401a != -1) {
                }
                yVar.f8401a = i16;
                yVar.f8402b = i15;
                n nVar3222 = (n) rVar;
                long j24222 = nVar3222.f8368d;
                j11 = nVar3222.f8367c;
                if (j11 != -1) {
                }
                i18 = i17;
                i19 = i14;
                i20 = i30222;
                nVar3222.k(dVar.f6297c, false);
                if (i19 == 1483304551) {
                }
            } else {
                if (dVar.f6299e == 1) {
                    i13 = 13;
                    if (c1521p4.f17719c >= i13 + 4) {
                    }
                    if (c1521p4.f17719c >= 40) {
                    }
                    i14 = 0;
                    yVar = this.f16148e;
                    if (i14 != 1231971951) {
                    }
                    c1521p2 = c1521p3;
                    k2 = c1521p4.k();
                    if ((k2 & 1) == 0) {
                    }
                    if ((k2 & 2) == 0) {
                    }
                    if ((k2 & 4) != 4) {
                    }
                    if ((k2 & 8) != 0) {
                    }
                    if (c1521p4.a() < 24) {
                    }
                    long j232222 = B8;
                    i17 = dVar.f6297c;
                    int i292222 = dVar.f6298d;
                    int i302222 = dVar.f6300f;
                    int i312222 = dVar.f6301g;
                    if (yVar.f8401a != -1) {
                    }
                    yVar.f8401a = i16;
                    yVar.f8402b = i15;
                    n nVar32222 = (n) rVar;
                    long j242222 = nVar32222.f8368d;
                    j11 = nVar32222.f8367c;
                    if (j11 != -1) {
                    }
                    i18 = i17;
                    i19 = i14;
                    i20 = i302222;
                    nVar32222.k(dVar.f6297c, false);
                    if (i19 == 1483304551) {
                    }
                }
                i13 = 21;
                if (c1521p4.f17719c >= i13 + 4) {
                }
                if (c1521p4.f17719c >= 40) {
                }
                i14 = 0;
                yVar = this.f16148e;
                if (i14 != 1231971951) {
                }
                c1521p2 = c1521p3;
                k2 = c1521p4.k();
                if ((k2 & 1) == 0) {
                }
                if ((k2 & 2) == 0) {
                }
                if ((k2 & 4) != 4) {
                }
                if ((k2 & 8) != 0) {
                }
                if (c1521p4.a() < 24) {
                }
                long j2322222 = B8;
                i17 = dVar.f6297c;
                int i2922222 = dVar.f6298d;
                int i3022222 = dVar.f6300f;
                int i3122222 = dVar.f6301g;
                if (yVar.f8401a != -1) {
                }
                yVar.f8401a = i16;
                yVar.f8402b = i15;
                n nVar322222 = (n) rVar;
                long j2422222 = nVar322222.f8368d;
                j11 = nVar322222.f8367c;
                if (j11 != -1) {
                }
                i18 = i17;
                i19 = i14;
                i20 = i3022222;
                nVar322222.k(dVar.f6297c, false);
                if (i19 == 1483304551) {
                }
            }
            if (this.f16158q == 0) {
                ((n) rVar).f8370f = i11;
                n nVar4 = (n) rVar;
                if (!f(nVar4)) {
                    c1521p.J(i11);
                    int k11 = c1521p.k();
                    if (((-128000) & k11) != (this.f16154k & (-128000))) {
                        r15 = 0;
                        i12 = 1;
                    } else if (AbstractC0350b.j(k11) == -1) {
                        i12 = 1;
                        r15 = 0;
                    } else {
                        dVar.a(k11);
                        if (this.m == -9223372036854775807L) {
                            this.m = this.f16159r.b(nVar4.f8368d);
                            long j28 = this.f16145b;
                            if (j28 != -9223372036854775807L) {
                                this.m = (j28 - this.f16159r.b(j10)) + this.m;
                            }
                        }
                        int i33 = dVar.f6297c;
                        this.f16158q = i33;
                        long j29 = nVar4.f8368d + i33;
                        this.f16157p = j29;
                        InterfaceC1265f interfaceC1265f3 = this.f16159r;
                        if (interfaceC1265f3 instanceof C1261b) {
                            C1261b c1261b = (C1261b) interfaceC1265f3;
                            long j30 = (((this.f16155n + dVar.f6301g) * j9) / dVar.f6298d) + this.m;
                            w wVar = c1261b.f16139d.f8253b;
                            int i34 = wVar.f4273a;
                            C0348A c0348a = c1261b.f16139d;
                            if (i34 == 0 || j30 - wVar.i(i34 - 1) >= PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH) {
                                c0348a.a(j30, j29);
                            }
                            if (this.f16161t) {
                                long j31 = this.f16162u;
                                w wVar2 = c0348a.f8253b;
                                int i35 = wVar2.f4273a;
                                if (i35 != 0 && j31 - wVar2.i(i35 - 1) < PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH) {
                                    this.f16161t = false;
                                    this.f16153j = this.f16152i;
                                }
                            }
                        }
                    }
                    nVar4.k(i12, r15);
                    this.f16154k = r15;
                    i9 = -1;
                    i10 = 0;
                    if (i10 == i9) {
                        InterfaceC1265f interfaceC1265f4 = this.f16159r;
                        if (interfaceC1265f4 instanceof C1261b) {
                            long j32 = ((this.f16155n * j9) / dVar.f6298d) + this.m;
                            if (interfaceC1265f4.k() != j32) {
                                InterfaceC1265f interfaceC1265f5 = this.f16159r;
                                ((C1261b) interfaceC1265f5).f16139d.f8254c = j32;
                                this.f16151h.h(interfaceC1265f5);
                                I i36 = this.f16152i;
                                this.f16159r.k();
                                i36.getClass();
                            }
                        }
                    }
                    return i10;
                }
                i9 = -1;
                i10 = -1;
                if (i10 == i9) {
                }
                return i10;
            }
            a2 = this.f16153j.a(rVar, this.f16158q, true);
            if (a2 != -1) {
                int i37 = this.f16158q - a2;
                this.f16158q = i37;
                if (i37 <= 0) {
                    this.f16153j.b(((this.f16155n * j9) / dVar.f6298d) + this.m, 1, dVar.f6297c, 0, null);
                    this.f16155n += dVar.f6301g;
                    this.f16158q = 0;
                    i10 = 0;
                    i9 = -1;
                    if (i10 == i9) {
                    }
                    return i10;
                }
                i9 = -1;
                i10 = 0;
                if (i10 == i9) {
                }
                return i10;
            }
            i9 = -1;
            i10 = -1;
            if (i10 == i9) {
            }
            return i10;
        }
        c1521p = c1521p3;
        j9 = 1000000;
        j10 = 0;
        long j33 = this.f16156o;
        if (j33 != 0) {
            long j34 = ((n) rVar).f8368d;
            if (j34 < j33) {
                i11 = 0;
                ((n) rVar).k((int) (j33 - j34), false);
                if (this.f16158q == 0) {
                }
                a2 = this.f16153j.a(rVar, this.f16158q, true);
                if (a2 != -1) {
                }
                i9 = -1;
                i10 = -1;
                if (i10 == i9) {
                }
                return i10;
            }
        }
        i11 = 0;
        if (this.f16158q == 0) {
        }
        a2 = this.f16153j.a(rVar, this.f16158q, true);
        if (a2 != -1) {
        }
        i9 = -1;
        i10 = -1;
        if (i10 == i9) {
        }
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.u() > (r2 - 4)) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(n nVar) {
        InterfaceC1265f interfaceC1265f = this.f16159r;
        if (interfaceC1265f != null) {
            long c3 = interfaceC1265f.c();
            if (c3 != -1) {
            }
        }
        try {
            return !nVar.t(this.f16146c.f17717a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a3, code lost:
    
        if (r18 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a5, code lost:
    
        r17.k(r4 + r7, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ac, code lost:
    
        r16.f16154k = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ae, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00aa, code lost:
    
        r17.f8370f = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(n nVar, boolean z8) {
        int i9;
        int i10;
        int j9;
        int i11 = z8 ? 32768 : 131072;
        nVar.f8370f = 0;
        if (nVar.f8368d == 0) {
            C1340C w9 = this.f16149f.w(nVar, (this.f16144a & 8) == 0 ? null : f16143v);
            this.l = w9;
            if (w9 != null) {
                this.f16148e.b(w9);
            }
            i9 = (int) nVar.u();
            if (!z8) {
                nVar.k(i9, false);
            }
            i10 = 0;
        } else {
            i9 = 0;
            i10 = 0;
        }
        int i12 = i10;
        int i13 = i12;
        while (true) {
            if (!f(nVar)) {
                C1521p c1521p = this.f16146c;
                c1521p.J(0);
                int k2 = c1521p.k();
                if ((i10 == 0 || ((-128000) & k2) == (i10 & (-128000))) && (j9 = AbstractC0350b.j(k2)) != -1) {
                    i12++;
                    if (i12 != 1) {
                        if (i12 == 4) {
                            break;
                        }
                    } else {
                        this.f16147d.a(k2);
                        i10 = k2;
                    }
                    nVar.b(j9 - 4, false);
                } else {
                    int i14 = i13 + 1;
                    if (i13 == i11) {
                        if (z8) {
                            return false;
                        }
                        c();
                        throw new EOFException();
                    }
                    if (z8) {
                        nVar.f8370f = 0;
                        nVar.b(i9 + i14, false);
                    } else {
                        nVar.k(1, false);
                    }
                    i12 = 0;
                    i13 = i14;
                    i10 = 0;
                }
            } else if (i12 <= 0) {
                c();
                throw new EOFException();
            }
        }
    }

    @Override // a1.q
    public final boolean i(a1.r rVar) {
        return g((n) rVar, true);
    }

    @Override // a1.q
    public final void l(s sVar) {
        this.f16151h = sVar;
        I w9 = sVar.w(0, 1);
        this.f16152i = w9;
        this.f16153j = w9;
        this.f16151h.j();
    }

    public C1263d(int i9, long j9) {
        this.f16144a = (i9 & 2) != 0 ? i9 | 1 : i9;
        this.f16145b = j9;
        this.f16146c = new C1521p(10);
        this.f16147d = new S6.d();
        this.f16148e = new y();
        this.m = -9223372036854775807L;
        this.f16149f = new Y6.f(4);
        p pVar = new p();
        this.f16150g = pVar;
        this.f16153j = pVar;
        this.f16157p = -1L;
    }

    @Override // a1.q
    public final void release() {
    }
}
