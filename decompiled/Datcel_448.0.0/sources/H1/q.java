package H1;

import C0.S;
import a1.K;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import v0.AbstractC1341D;
import v0.C1364g;
import v0.C1371n;
import y0.AbstractC1506a;
import y0.AbstractC1508c;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class q implements InterfaceC0051i {

    /* renamed from: a, reason: collision with root package name */
    public final p2.b f2702a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2703b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2704c;

    /* renamed from: g, reason: collision with root package name */
    public long f2708g;

    /* renamed from: i, reason: collision with root package name */
    public String f2710i;

    /* renamed from: j, reason: collision with root package name */
    public a1.I f2711j;

    /* renamed from: k, reason: collision with root package name */
    public p f2712k;
    public boolean l;

    /* renamed from: n, reason: collision with root package name */
    public boolean f2713n;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f2709h = new boolean[3];

    /* renamed from: d, reason: collision with root package name */
    public final S f2705d = new S(7);

    /* renamed from: e, reason: collision with root package name */
    public final S f2706e = new S(8);

    /* renamed from: f, reason: collision with root package name */
    public final S f2707f = new S(6);
    public long m = -9223372036854775807L;

    /* renamed from: o, reason: collision with root package name */
    public final C1521p f2714o = new C1521p();

    public q(p2.b bVar, boolean z8, boolean z9) {
        this.f2702a = bVar;
        this.f2703b = z8;
        this.f2704c = z9;
    }

    @Override // H1.InterfaceC0051i
    public final void a() {
        this.f2708g = 0L;
        this.f2713n = false;
        this.m = -9223372036854775807L;
        z0.o.a(this.f2709h);
        this.f2705d.g();
        this.f2706e.g();
        this.f2707f.g();
        ((D2.n) this.f2702a.f14914d).c(0);
        p pVar = this.f2712k;
        if (pVar != null) {
            pVar.f2695k = false;
            pVar.f2697o = false;
            o oVar = pVar.f2696n;
            oVar.f2672b = false;
            oVar.f2671a = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x01be, code lost:
    
        if (r3.f2682n != r4.f2682n) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01ce, code lost:
    
        if (r3.f2684p != r4.f2684p) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01dc, code lost:
    
        if (r3.l != r4.l) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x022a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i9, int i10, long j9, long j10) {
        boolean z8;
        int i11;
        boolean z9;
        int i12;
        int i13;
        int i14;
        boolean z10 = this.l;
        boolean z11 = true;
        D2.n nVar = (D2.n) this.f2702a.f14914d;
        if (!z10 || this.f2712k.f2687c) {
            S s5 = this.f2705d;
            s5.e(i10);
            S s9 = this.f2706e;
            s9.e(i10);
            if (this.l) {
                if (s5.f712d) {
                    z0.n j11 = z0.o.j((byte[]) s5.f714f, 3, s5.f713e);
                    nVar.k(j11.f17961s);
                    this.f2712k.f2688d.append(j11.f17948d, j11);
                    s5.g();
                } else if (s9.f712d) {
                    K k2 = new K((byte[]) s9.f714f, 4, s9.f713e);
                    int m = k2.m();
                    int m2 = k2.m();
                    k2.s();
                    this.f2712k.f2689e.append(m, new z0.m(m, m2, k2.h()));
                    s9.g();
                }
            } else if (s5.f712d && s9.f712d) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf((byte[]) s5.f714f, s5.f713e));
                arrayList.add(Arrays.copyOf((byte[]) s9.f714f, s9.f713e));
                z0.n j12 = z0.o.j((byte[]) s5.f714f, 3, s5.f713e);
                K k8 = new K((byte[]) s9.f714f, 4, s9.f713e);
                int m8 = k8.m();
                int m9 = k8.m();
                k8.s();
                z0.m mVar = new z0.m(m8, m9, k8.h());
                String a2 = AbstractC1508c.a(j12.f17945a, j12.f17946b, j12.f17947c);
                a1.I i15 = this.f2711j;
                C1371n c1371n = new C1371n();
                c1371n.f16920a = this.f2710i;
                c1371n.l = AbstractC1341D.n("video/mp2t");
                c1371n.m = AbstractC1341D.n("video/avc");
                c1371n.f16929j = a2;
                c1371n.f16937t = j12.f17949e;
                c1371n.f16938u = j12.f17950f;
                c1371n.f16908C = new C1364g(j12.f17958p, j12.f17959q, j12.f17960r, null, j12.f17952h + 8, j12.f17953i + 8);
                c1371n.f16943z = j12.f17951g;
                c1371n.f16933p = arrayList;
                int i16 = j12.f17961s;
                c1371n.f16932o = i16;
                B2.v.p(c1371n, i15);
                this.l = true;
                nVar.k(i16);
                this.f2712k.f2688d.append(j12.f17948d, j12);
                this.f2712k.f2689e.append(m8, mVar);
                s5.g();
                s9.g();
            }
        }
        S s10 = this.f2707f;
        if (s10.e(i10)) {
            int m10 = z0.o.m((byte[]) s10.f714f, s10.f713e);
            byte[] bArr = (byte[]) s10.f714f;
            C1521p c1521p = this.f2714o;
            c1521p.H(bArr, m10);
            c1521p.J(4);
            nVar.a(j10, c1521p);
        }
        p pVar = this.f2712k;
        boolean z12 = this.l;
        if (pVar.f2693i != 9) {
            if (pVar.f2687c) {
                o oVar = pVar.f2696n;
                o oVar2 = pVar.m;
                if (oVar.f2671a) {
                    if (oVar2.f2671a) {
                        z0.n nVar2 = oVar.f2673c;
                        AbstractC1506a.j(nVar2);
                        z0.n nVar3 = oVar2.f2673c;
                        AbstractC1506a.j(nVar3);
                        if (oVar.f2676f == oVar2.f2676f && oVar.f2677g == oVar2.f2677g && oVar.f2678h == oVar2.f2678h && ((!oVar.f2679i || !oVar2.f2679i || oVar.f2680j == oVar2.f2680j) && ((i13 = oVar.f2674d) == (i14 = oVar2.f2674d) || (i13 != 0 && i14 != 0)))) {
                            int i17 = nVar3.m;
                            int i18 = nVar2.m;
                            if (i18 == 0) {
                                if (i17 == 0) {
                                    if (oVar.m == oVar2.m) {
                                    }
                                }
                            }
                            if (i18 == 1) {
                                if (i17 == 1) {
                                    if (oVar.f2683o == oVar2.f2683o) {
                                    }
                                }
                            }
                            boolean z13 = oVar.f2681k;
                            if (z13 == oVar2.f2681k) {
                                if (z13) {
                                }
                            }
                        }
                    }
                }
            }
            if (pVar.f2686b) {
                z8 = pVar.f2701s;
            } else {
                o oVar3 = pVar.f2696n;
                z8 = oVar3.f2672b && ((i12 = oVar3.f2675e) == 7 || i12 == 2);
            }
            boolean z14 = pVar.f2700r;
            i11 = pVar.f2693i;
            if (i11 != 5 && (!z8 || i11 != 1)) {
                z11 = false;
            }
            z9 = z14 | z11;
            pVar.f2700r = z9;
            pVar.f2693i = 24;
            if (z9) {
                return;
            }
            this.f2713n = false;
            return;
        }
        if (z12 && pVar.f2697o) {
            long j13 = pVar.f2694j;
            int i19 = i9 + ((int) (j9 - j13));
            long j14 = pVar.f2699q;
            if (j14 != -9223372036854775807L) {
                long j15 = pVar.f2698p;
                if (j13 != j15) {
                    pVar.f2685a.b(j14, pVar.f2700r ? 1 : 0, (int) (j13 - j15), i19, null);
                }
            }
        }
        pVar.f2698p = pVar.f2694j;
        pVar.f2699q = pVar.l;
        pVar.f2700r = false;
        pVar.f2697o = true;
        if (pVar.f2686b) {
        }
        boolean z142 = pVar.f2700r;
        i11 = pVar.f2693i;
        if (i11 != 5) {
            z11 = false;
        }
        z9 = z142 | z11;
        pVar.f2700r = z9;
        pVar.f2693i = 24;
        if (z9) {
        }
    }

    @Override // H1.InterfaceC0051i
    public final void c(C1521p c1521p) {
        int i9;
        AbstractC1506a.j(this.f2711j);
        String str = AbstractC1527v.f17731a;
        int i10 = c1521p.f17718b;
        int i11 = c1521p.f17719c;
        byte[] bArr = c1521p.f17717a;
        this.f2708g += c1521p.a();
        this.f2711j.d(c1521p, c1521p.a(), 0);
        while (true) {
            int b9 = z0.o.b(bArr, i10, i11, this.f2709h);
            if (b9 == i11) {
                g(bArr, i10, i11);
                return;
            }
            int i12 = bArr[b9 + 3] & 31;
            if (b9 <= 0 || bArr[b9 - 1] != 0) {
                i9 = 3;
            } else {
                b9--;
                i9 = 4;
            }
            int i13 = b9;
            int i14 = i13 - i10;
            if (i14 > 0) {
                g(bArr, i10, i13);
            }
            int i15 = i11 - i13;
            long j9 = this.f2708g - i15;
            b(i15, i14 < 0 ? -i14 : 0, j9, this.m);
            h(i12, j9, this.m);
            i10 = i13 + i9;
        }
    }

    @Override // H1.InterfaceC0051i
    public final void d(a1.s sVar, H h9) {
        h9.a();
        h9.b();
        this.f2710i = h9.f2548e;
        h9.b();
        a1.I w9 = sVar.w(h9.f2547d, 2);
        this.f2711j = w9;
        this.f2712k = new p(w9, this.f2703b, this.f2704c);
        this.f2702a.k(sVar, h9);
    }

    @Override // H1.InterfaceC0051i
    public final void e(boolean z8) {
        AbstractC1506a.j(this.f2711j);
        String str = AbstractC1527v.f17731a;
        if (z8) {
            ((D2.n) this.f2702a.f14914d).c(0);
            b(0, 0, this.f2708g, this.m);
            h(9, this.f2708g, this.m);
            b(0, 0, this.f2708g, this.m);
        }
    }

    @Override // H1.InterfaceC0051i
    public final void f(int i9, long j9) {
        this.m = j9;
        this.f2713n = ((i9 & 2) != 0) | this.f2713n;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(byte[] bArr, int i9, int i10) {
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        int i11;
        int i12;
        int i13;
        int i14;
        int n2;
        int i15;
        if (!this.l || this.f2712k.f2687c) {
            this.f2705d.a(bArr, i9, i10);
            this.f2706e.a(bArr, i9, i10);
        }
        this.f2707f.a(bArr, i9, i10);
        p pVar = this.f2712k;
        if (pVar.f2695k) {
            int i16 = i10 - i9;
            byte[] bArr2 = pVar.f2691g;
            int length = bArr2.length;
            int i17 = pVar.f2692h + i16;
            if (length < i17) {
                pVar.f2691g = Arrays.copyOf(bArr2, i17 * 2);
            }
            System.arraycopy(bArr, i9, pVar.f2691g, pVar.f2692h, i16);
            int i18 = pVar.f2692h + i16;
            pVar.f2692h = i18;
            byte[] bArr3 = pVar.f2691g;
            K k2 = pVar.f2690f;
            k2.f8279b = bArr3;
            k2.f8281d = 0;
            k2.f8280c = i18;
            k2.f8282e = 0;
            k2.a();
            if (k2.d(8)) {
                k2.s();
                int i19 = k2.i(2);
                k2.t(5);
                if (k2.e()) {
                    k2.m();
                    if (k2.e()) {
                        int m = k2.m();
                        if (!pVar.f2687c) {
                            pVar.f2695k = false;
                            o oVar = pVar.f2696n;
                            oVar.f2675e = m;
                            oVar.f2672b = true;
                            return;
                        }
                        if (k2.e()) {
                            int m2 = k2.m();
                            SparseArray sparseArray = pVar.f2689e;
                            if (sparseArray.indexOfKey(m2) < 0) {
                                pVar.f2695k = false;
                                return;
                            }
                            z0.m mVar = (z0.m) sparseArray.get(m2);
                            z0.n nVar = (z0.n) pVar.f2688d.get(mVar.f17943a);
                            if (nVar.f17954j) {
                                if (!k2.d(2)) {
                                    return;
                                } else {
                                    k2.t(2);
                                }
                            }
                            int i20 = nVar.l;
                            if (k2.d(i20)) {
                                int i21 = k2.i(i20);
                                if (nVar.f17955k) {
                                    z8 = false;
                                    z9 = false;
                                } else {
                                    if (!k2.d(1)) {
                                        return;
                                    }
                                    z8 = k2.h();
                                    if (z8) {
                                        if (k2.d(1)) {
                                            z9 = k2.h();
                                            z10 = true;
                                            z11 = pVar.f2693i != 5;
                                            if (z11) {
                                                i11 = 0;
                                            } else if (!k2.e()) {
                                                return;
                                            } else {
                                                i11 = k2.m();
                                            }
                                            boolean z12 = mVar.f17944b;
                                            i12 = nVar.m;
                                            if (i12 != 0) {
                                                int i22 = nVar.f17956n;
                                                if (!k2.d(i22)) {
                                                    return;
                                                }
                                                i13 = k2.i(i22);
                                                if (z12 && !z8) {
                                                    if (k2.e()) {
                                                        i15 = k2.n();
                                                        i14 = 0;
                                                        n2 = 0;
                                                        o oVar2 = pVar.f2696n;
                                                        oVar2.f2673c = nVar;
                                                        oVar2.f2674d = i19;
                                                        oVar2.f2675e = m;
                                                        oVar2.f2676f = i21;
                                                        oVar2.f2677g = m2;
                                                        oVar2.f2678h = z8;
                                                        oVar2.f2679i = z10;
                                                        oVar2.f2680j = z9;
                                                        oVar2.f2681k = z11;
                                                        oVar2.l = i11;
                                                        oVar2.m = i13;
                                                        oVar2.f2682n = i15;
                                                        oVar2.f2683o = i14;
                                                        oVar2.f2684p = n2;
                                                        oVar2.f2671a = true;
                                                        oVar2.f2672b = true;
                                                        pVar.f2695k = false;
                                                    }
                                                    return;
                                                }
                                                i14 = 0;
                                            } else if (i12 != 1 || nVar.f17957o) {
                                                i13 = 0;
                                                i14 = 0;
                                            } else {
                                                if (!k2.e()) {
                                                    return;
                                                }
                                                int n5 = k2.n();
                                                if (z12 && !z8) {
                                                    if (k2.e()) {
                                                        n2 = k2.n();
                                                        i15 = 0;
                                                        i14 = n5;
                                                        i13 = 0;
                                                        o oVar22 = pVar.f2696n;
                                                        oVar22.f2673c = nVar;
                                                        oVar22.f2674d = i19;
                                                        oVar22.f2675e = m;
                                                        oVar22.f2676f = i21;
                                                        oVar22.f2677g = m2;
                                                        oVar22.f2678h = z8;
                                                        oVar22.f2679i = z10;
                                                        oVar22.f2680j = z9;
                                                        oVar22.f2681k = z11;
                                                        oVar22.l = i11;
                                                        oVar22.m = i13;
                                                        oVar22.f2682n = i15;
                                                        oVar22.f2683o = i14;
                                                        oVar22.f2684p = n2;
                                                        oVar22.f2671a = true;
                                                        oVar22.f2672b = true;
                                                        pVar.f2695k = false;
                                                    }
                                                    return;
                                                }
                                                i14 = n5;
                                                i13 = 0;
                                            }
                                            n2 = 0;
                                            i15 = 0;
                                            o oVar222 = pVar.f2696n;
                                            oVar222.f2673c = nVar;
                                            oVar222.f2674d = i19;
                                            oVar222.f2675e = m;
                                            oVar222.f2676f = i21;
                                            oVar222.f2677g = m2;
                                            oVar222.f2678h = z8;
                                            oVar222.f2679i = z10;
                                            oVar222.f2680j = z9;
                                            oVar222.f2681k = z11;
                                            oVar222.l = i11;
                                            oVar222.m = i13;
                                            oVar222.f2682n = i15;
                                            oVar222.f2683o = i14;
                                            oVar222.f2684p = n2;
                                            oVar222.f2671a = true;
                                            oVar222.f2672b = true;
                                            pVar.f2695k = false;
                                        }
                                        return;
                                    }
                                    z9 = false;
                                }
                                z10 = z9;
                                if (pVar.f2693i != 5) {
                                }
                                if (z11) {
                                }
                                boolean z122 = mVar.f17944b;
                                i12 = nVar.m;
                                if (i12 != 0) {
                                }
                                n2 = 0;
                                i15 = 0;
                                o oVar2222 = pVar.f2696n;
                                oVar2222.f2673c = nVar;
                                oVar2222.f2674d = i19;
                                oVar2222.f2675e = m;
                                oVar2222.f2676f = i21;
                                oVar2222.f2677g = m2;
                                oVar2222.f2678h = z8;
                                oVar2222.f2679i = z10;
                                oVar2222.f2680j = z9;
                                oVar2222.f2681k = z11;
                                oVar2222.l = i11;
                                oVar2222.m = i13;
                                oVar2222.f2682n = i15;
                                oVar2222.f2683o = i14;
                                oVar2222.f2684p = n2;
                                oVar2222.f2671a = true;
                                oVar2222.f2672b = true;
                                pVar.f2695k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void h(int i9, long j9, long j10) {
        if (!this.l || this.f2712k.f2687c) {
            this.f2705d.h(i9);
            this.f2706e.h(i9);
        }
        this.f2707f.h(i9);
        p pVar = this.f2712k;
        boolean z8 = this.f2713n;
        pVar.f2693i = i9;
        pVar.l = j10;
        pVar.f2694j = j9;
        pVar.f2701s = z8;
        if (!pVar.f2686b || i9 != 1) {
            if (!pVar.f2687c) {
                return;
            }
            if (i9 != 5 && i9 != 1 && i9 != 2) {
                return;
            }
        }
        o oVar = pVar.m;
        pVar.m = pVar.f2696n;
        pVar.f2696n = oVar;
        oVar.f2672b = false;
        oVar.f2671a = false;
        pVar.f2692h = 0;
        pVar.f2695k = true;
    }
}
