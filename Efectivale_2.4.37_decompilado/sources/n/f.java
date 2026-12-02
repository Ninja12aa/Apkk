package n;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f extends l {
    private int O0;
    int S0;
    int T0;
    int U0;
    int V0;
    BasicMeasure M0 = new BasicMeasure(this);
    public androidx.constraintlayout.core.widgets.analyzer.c N0 = new androidx.constraintlayout.core.widgets.analyzer.c(this);
    protected BasicMeasure.Measurer P0 = null;
    private boolean Q0 = false;
    protected LinearSystem R0 = new LinearSystem();
    public int W0 = 0;
    public int X0 = 0;
    c[] Y0 = new c[4];
    c[] Z0 = new c[4];

    /* renamed from: a1, reason: collision with root package name */
    public boolean f13830a1 = false;

    /* renamed from: b1, reason: collision with root package name */
    public boolean f13831b1 = false;

    /* renamed from: c1, reason: collision with root package name */
    public boolean f13832c1 = false;

    /* renamed from: d1, reason: collision with root package name */
    public int f13833d1 = 0;

    /* renamed from: e1, reason: collision with root package name */
    public int f13834e1 = 0;

    /* renamed from: f1, reason: collision with root package name */
    private int f13835f1 = 257;

    /* renamed from: g1, reason: collision with root package name */
    public boolean f13836g1 = false;

    /* renamed from: h1, reason: collision with root package name */
    private boolean f13837h1 = false;

    /* renamed from: i1, reason: collision with root package name */
    private boolean f13838i1 = false;

    /* renamed from: j1, reason: collision with root package name */
    int f13839j1 = 0;

    /* renamed from: k1, reason: collision with root package name */
    private WeakReference f13840k1 = null;

    /* renamed from: l1, reason: collision with root package name */
    private WeakReference f13841l1 = null;

    /* renamed from: m1, reason: collision with root package name */
    private WeakReference f13842m1 = null;

    /* renamed from: n1, reason: collision with root package name */
    private WeakReference f13843n1 = null;

    /* renamed from: o1, reason: collision with root package name */
    HashSet f13844o1 = new HashSet();

    /* renamed from: p1, reason: collision with root package name */
    public BasicMeasure.a f13845p1 = new BasicMeasure.a();

    private void A1(d dVar, androidx.constraintlayout.core.f fVar) {
        this.R0.h(fVar, this.R0.q(dVar), 0, 5);
    }

    private void B1(d dVar, androidx.constraintlayout.core.f fVar) {
        this.R0.h(this.R0.q(dVar), fVar, 0, 5);
    }

    private void C1(e eVar) {
        int i6 = this.X0 + 1;
        c[] cVarArr = this.Y0;
        if (i6 >= cVarArr.length) {
            this.Y0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.Y0[this.X0] = new c(eVar, 1, P1());
        this.X0++;
    }

    public static boolean S1(int i6, e eVar, BasicMeasure.Measurer measurer, BasicMeasure.a aVar, int i7) {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i8;
        int i9;
        if (measurer == null) {
            return false;
        }
        if (eVar.V() != 8 && !(eVar instanceof h) && !(eVar instanceof a)) {
            aVar.f1994a = eVar.A();
            aVar.f1995b = eVar.T();
            aVar.f1996c = eVar.W();
            aVar.f1997d = eVar.x();
            aVar.f2002i = false;
            aVar.f2003j = i7;
            e.b bVar = aVar.f1994a;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            if (bVar == bVar2) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (aVar.f1995b == bVar2) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z6 && eVar.f13778d0 > 0.0f) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z7 && eVar.f13778d0 > 0.0f) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z6 && eVar.a0(0) && eVar.f13815w == 0 && !z8) {
                aVar.f1994a = e.b.WRAP_CONTENT;
                if (z7 && eVar.f13817x == 0) {
                    aVar.f1994a = e.b.FIXED;
                }
                z6 = false;
            }
            if (z7 && eVar.a0(1) && eVar.f13817x == 0 && !z9) {
                aVar.f1995b = e.b.WRAP_CONTENT;
                if (z6 && eVar.f13815w == 0) {
                    aVar.f1995b = e.b.FIXED;
                }
                z7 = false;
            }
            if (eVar.n0()) {
                aVar.f1994a = e.b.FIXED;
                z6 = false;
            }
            if (eVar.o0()) {
                aVar.f1995b = e.b.FIXED;
                z7 = false;
            }
            if (z8) {
                if (eVar.f13819y[0] == 4) {
                    aVar.f1994a = e.b.FIXED;
                } else if (!z7) {
                    e.b bVar3 = aVar.f1995b;
                    e.b bVar4 = e.b.FIXED;
                    if (bVar3 == bVar4) {
                        i9 = aVar.f1997d;
                    } else {
                        aVar.f1994a = e.b.WRAP_CONTENT;
                        measurer.b(eVar, aVar);
                        i9 = aVar.f1999f;
                    }
                    aVar.f1994a = bVar4;
                    aVar.f1996c = (int) (eVar.v() * i9);
                }
            }
            if (z9) {
                if (eVar.f13819y[1] == 4) {
                    aVar.f1995b = e.b.FIXED;
                } else if (!z6) {
                    e.b bVar5 = aVar.f1994a;
                    e.b bVar6 = e.b.FIXED;
                    if (bVar5 == bVar6) {
                        i8 = aVar.f1996c;
                    } else {
                        aVar.f1995b = e.b.WRAP_CONTENT;
                        measurer.b(eVar, aVar);
                        i8 = aVar.f1998e;
                    }
                    aVar.f1995b = bVar6;
                    if (eVar.w() == -1) {
                        aVar.f1997d = (int) (i8 / eVar.v());
                    } else {
                        aVar.f1997d = (int) (eVar.v() * i8);
                    }
                }
            }
            measurer.b(eVar, aVar);
            eVar.k1(aVar.f1998e);
            eVar.L0(aVar.f1999f);
            eVar.K0(aVar.f2001h);
            eVar.A0(aVar.f2000g);
            aVar.f2003j = BasicMeasure.a.f1991k;
            return aVar.f2002i;
        }
        aVar.f1998e = 0;
        aVar.f1999f = 0;
        return false;
    }

    private void U1() {
        this.W0 = 0;
        this.X0 = 0;
    }

    private void x1(e eVar) {
        int i6 = this.W0 + 1;
        c[] cVarArr = this.Z0;
        if (i6 >= cVarArr.length) {
            this.Z0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.Z0[this.W0] = new c(eVar, 0, P1());
        this.W0++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D1(d dVar) {
        WeakReference weakReference = this.f13842m1;
        if (weakReference != null && weakReference.get() != null && dVar.e() <= ((d) this.f13842m1.get()).e()) {
            return;
        }
        this.f13842m1 = new WeakReference(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E1(d dVar) {
        WeakReference weakReference = this.f13840k1;
        if (weakReference != null && weakReference.get() != null && dVar.e() <= ((d) this.f13840k1.get()).e()) {
            return;
        }
        this.f13840k1 = new WeakReference(dVar);
    }

    public boolean F1(boolean z6) {
        return this.N0.f(z6);
    }

    public boolean G1(boolean z6) {
        return this.N0.g(z6);
    }

    public boolean H1(boolean z6, int i6) {
        return this.N0.h(z6, i6);
    }

    public BasicMeasure.Measurer I1() {
        return this.P0;
    }

    public int J1() {
        return this.f13835f1;
    }

    public LinearSystem K1() {
        return this.R0;
    }

    public boolean L1() {
        return false;
    }

    public void M1() {
        this.N0.j();
    }

    public void N1() {
        this.N0.k();
    }

    @Override // n.e
    public void O(StringBuilder sb) {
        sb.append(this.f13799o + ":{\n");
        sb.append("  actualWidth:" + this.f13774b0);
        sb.append("\n");
        sb.append("  actualHeight:" + this.f13776c0);
        sb.append("\n");
        ArrayList r12 = r1();
        int size = r12.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = r12.get(i6);
            i6++;
            ((e) obj).O(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    public boolean O1() {
        return this.f13838i1;
    }

    public boolean P1() {
        return this.Q0;
    }

    public boolean Q1() {
        return this.f13837h1;
    }

    public long R1(int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.S0 = i13;
        this.T0 = i14;
        return this.M0.d(this, i6, i13, i14, i7, i8, i9, i10, i11, i12);
    }

    public boolean T1(int i6) {
        if ((this.f13835f1 & i6) == i6) {
            return true;
        }
        return false;
    }

    public void V1(BasicMeasure.Measurer measurer) {
        this.P0 = measurer;
        this.N0.n(measurer);
    }

    public void W1(int i6) {
        this.f13835f1 = i6;
        LinearSystem.f1896r = T1(512);
    }

    public void X1(int i6) {
        this.O0 = i6;
    }

    public void Y1(boolean z6) {
        this.Q0 = z6;
    }

    public boolean Z1(LinearSystem linearSystem, boolean[] zArr) {
        zArr[2] = false;
        boolean T1 = T1(64);
        q1(linearSystem, T1);
        int size = this.L0.size();
        boolean z6 = false;
        for (int i6 = 0; i6 < size; i6++) {
            e eVar = (e) this.L0.get(i6);
            eVar.q1(linearSystem, T1);
            if (eVar.c0()) {
                z6 = true;
            }
        }
        return z6;
    }

    public void a2() {
        this.M0.e(this);
    }

    @Override // n.e
    public void p1(boolean z6, boolean z7) {
        super.p1(z6, z7);
        int size = this.L0.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((e) this.L0.get(i6)).p1(z6, z7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x023c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0214  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    @Override // n.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void s1() {
        int i6;
        int i7;
        boolean z6;
        boolean z7;
        boolean z8;
        ?? r16;
        ?? r18;
        char c7;
        boolean z9;
        boolean z10;
        int max;
        int max2;
        int i8;
        ?? r6;
        e.b bVar;
        int i9 = 0;
        this.f13782f0 = 0;
        this.f13784g0 = 0;
        this.f13837h1 = false;
        this.f13838i1 = false;
        int size = this.L0.size();
        int max3 = Math.max(0, W());
        int max4 = Math.max(0, x());
        e.b[] bVarArr = this.Z;
        boolean z11 = true;
        e.b bVar2 = bVarArr[1];
        e.b bVar3 = bVarArr[0];
        if (this.O0 == 0 && j.b(this.f13835f1, 1)) {
            androidx.constraintlayout.core.widgets.analyzer.f.h(this, I1());
            for (int i10 = 0; i10 < size; i10++) {
                e eVar = (e) this.L0.get(i10);
                if (eVar.m0() && !(eVar instanceof h) && !(eVar instanceof a) && !(eVar instanceof k) && !eVar.l0()) {
                    e.b u6 = eVar.u(0);
                    e.b u7 = eVar.u(1);
                    e.b bVar4 = e.b.MATCH_CONSTRAINT;
                    if (u6 != bVar4 || eVar.f13815w == 1 || u7 != bVar4 || eVar.f13817x == 1) {
                        S1(0, eVar, this.P0, new BasicMeasure.a(), BasicMeasure.a.f1991k);
                    }
                }
            }
        }
        char c8 = 2;
        if (size > 2 && ((bVar3 == (bVar = e.b.WRAP_CONTENT) || bVar2 == bVar) && j.b(this.f13835f1, 1024) && androidx.constraintlayout.core.widgets.analyzer.g.c(this, I1()))) {
            if (bVar3 == bVar) {
                if (max3 < W() && max3 > 0) {
                    k1(max3);
                    this.f13837h1 = true;
                } else {
                    max3 = W();
                }
            }
            if (bVar2 == bVar) {
                if (max4 < x() && max4 > 0) {
                    L0(max4);
                    this.f13838i1 = true;
                } else {
                    max4 = x();
                }
            }
            i6 = max4;
            i7 = max3;
            z6 = true;
        } else {
            i6 = max4;
            i7 = max3;
            z6 = false;
        }
        if (!T1(64) && !T1(128)) {
            z7 = false;
        } else {
            z7 = true;
        }
        LinearSystem linearSystem = this.R0;
        linearSystem.f1911h = false;
        linearSystem.f1912i = false;
        if (this.f13835f1 != 0 && z7) {
            linearSystem.f1912i = true;
        }
        ArrayList arrayList = this.L0;
        e.b A = A();
        e.b bVar5 = e.b.WRAP_CONTENT;
        if (A != bVar5 && T() != bVar5) {
            z8 = false;
        } else {
            z8 = true;
        }
        U1();
        for (int i11 = 0; i11 < size; i11++) {
            e eVar2 = (e) this.L0.get(i11);
            if (eVar2 instanceof l) {
                ((l) eVar2).s1();
            }
        }
        boolean T1 = T1(64);
        boolean z12 = z6;
        int i12 = 0;
        boolean z13 = true;
        while (z13) {
            int i13 = i12 + 1;
            try {
                this.R0.D();
                U1();
                m(this.R0);
                int i14 = i9;
                while (i14 < size) {
                    int i15 = i9;
                    try {
                        c7 = c8;
                    } catch (Exception e6) {
                        e = e6;
                        c7 = c8;
                    }
                    try {
                        ((e) this.L0.get(i14)).m(this.R0);
                        i14++;
                        i9 = i15 == true ? 1 : 0;
                        c8 = c7;
                    } catch (Exception e7) {
                        e = e7;
                        r18 = z11;
                        r16 = i15;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                        if (z13) {
                        }
                        if (!z8) {
                        }
                        z10 = z9;
                        max = Math.max(this.f13796m0, W());
                        if (max > W()) {
                        }
                        max2 = Math.max(this.f13798n0, x());
                        if (max2 > x()) {
                        }
                        if (!z12) {
                        }
                        i8 = 8;
                        if (i13 <= i8) {
                        }
                        i12 = i13;
                        i9 = r16;
                        c8 = c7;
                        z11 = true;
                    }
                }
                r16 = i9;
                c7 = c8;
                z13 = w1(this.R0);
                WeakReference weakReference = this.f13840k1;
                if (weakReference != null && weakReference.get() != null) {
                    r18 = z11;
                    try {
                        B1((d) this.f13840k1.get(), this.R0.q(this.P));
                        this.f13840k1 = null;
                        r18 = r18;
                    } catch (Exception e8) {
                        e = e8;
                        r16 = r16;
                        r18 = r18;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                        if (z13) {
                        }
                        if (!z8) {
                        }
                        z10 = z9;
                        max = Math.max(this.f13796m0, W());
                        if (max > W()) {
                        }
                        max2 = Math.max(this.f13798n0, x());
                        if (max2 > x()) {
                        }
                        if (!z12) {
                        }
                        i8 = 8;
                        if (i13 <= i8) {
                        }
                        i12 = i13;
                        i9 = r16;
                        c8 = c7;
                        z11 = true;
                    }
                } else {
                    r18 = z11;
                }
                WeakReference weakReference2 = this.f13842m1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    A1((d) this.f13842m1.get(), this.R0.q(this.R));
                    this.f13842m1 = null;
                }
                WeakReference weakReference3 = this.f13841l1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    B1((d) this.f13841l1.get(), this.R0.q(this.O));
                    this.f13841l1 = null;
                }
                WeakReference weakReference4 = this.f13843n1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    A1((d) this.f13843n1.get(), this.R0.q(this.Q));
                    this.f13843n1 = null;
                }
                if (z13) {
                    this.R0.z();
                }
            } catch (Exception e9) {
                e = e9;
                r16 = i9;
                r18 = z11;
                c7 = c8;
            }
            if (z13) {
                z9 = Z1(this.R0, j.f13890a);
            } else {
                q1(this.R0, T1);
                for (int i16 = r16; i16 < size; i16++) {
                    ((e) this.L0.get(i16)).q1(this.R0, T1);
                }
                z9 = r16;
            }
            if (!z8 && i13 < 8 && j.f13890a[c7]) {
                int i17 = r16;
                int i18 = i17;
                int i19 = i18;
                while (i17 < size) {
                    e eVar3 = (e) this.L0.get(i17);
                    i18 = Math.max(i18, eVar3.f13782f0 + eVar3.W());
                    i19 = Math.max(i19, eVar3.f13784g0 + eVar3.x());
                    i17++;
                    z9 = z9;
                }
                z10 = z9;
                int max5 = Math.max(this.f13796m0, i18);
                int max6 = Math.max(this.f13798n0, i19);
                e.b bVar6 = e.b.WRAP_CONTENT;
                if (bVar3 == bVar6 && W() < max5) {
                    k1(max5);
                    this.Z[r16] = bVar6;
                    z12 = r18;
                    z10 = z12;
                }
                if (bVar2 == bVar6 && x() < max6) {
                    L0(max6);
                    this.Z[r18] = bVar6;
                    z12 = r18;
                    z10 = z12;
                }
            } else {
                z10 = z9;
            }
            max = Math.max(this.f13796m0, W());
            if (max > W()) {
                k1(max);
                this.Z[r16] = e.b.FIXED;
                z12 = r18;
                z10 = z12;
            }
            max2 = Math.max(this.f13798n0, x());
            if (max2 > x()) {
                L0(max2);
                this.Z[r18] = e.b.FIXED;
                z12 = r18;
                z10 = z12;
            }
            if (!z12) {
                e.b bVar7 = this.Z[r16];
                e.b bVar8 = e.b.WRAP_CONTENT;
                if (bVar7 == bVar8 && i7 > 0 && W() > i7) {
                    boolean z14 = r18;
                    this.f13837h1 = z14;
                    this.Z[r16] = e.b.FIXED;
                    k1(i7);
                    z12 = z14 ? 1 : 0;
                    z10 = z12;
                    r6 = z14;
                } else {
                    r6 = r18;
                }
                if (this.Z[r6] == bVar8 && i6 > 0 && x() > i6) {
                    this.f13838i1 = r6;
                    this.Z[r6] = e.b.FIXED;
                    L0(i6);
                    i8 = 8;
                    z12 = true;
                    z10 = true;
                    if (i13 <= i8) {
                        z13 = r16;
                    } else {
                        z13 = z10;
                    }
                    i12 = i13;
                    i9 = r16;
                    c8 = c7;
                    z11 = true;
                }
            }
            i8 = 8;
            if (i13 <= i8) {
            }
            i12 = i13;
            i9 = r16;
            c8 = c7;
            z11 = true;
        }
        int i20 = i9;
        this.L0 = arrayList;
        if (z12) {
            e.b[] bVarArr2 = this.Z;
            bVarArr2[i20] = bVar3;
            bVarArr2[1] = bVar2;
        }
        w0(this.R0.v());
    }

    @Override // n.l, n.e
    public void t0() {
        this.R0.D();
        this.S0 = 0;
        this.U0 = 0;
        this.T0 = 0;
        this.V0 = 0;
        this.f13836g1 = false;
        super.t0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v1(e eVar, int i6) {
        if (i6 == 0) {
            x1(eVar);
        } else if (i6 == 1) {
            C1(eVar);
        }
    }

    public boolean w1(LinearSystem linearSystem) {
        f fVar;
        LinearSystem linearSystem2;
        int i6;
        boolean T1 = T1(64);
        g(linearSystem, T1);
        int size = this.L0.size();
        boolean z6 = false;
        for (int i7 = 0; i7 < size; i7++) {
            e eVar = (e) this.L0.get(i7);
            eVar.S0(0, false);
            eVar.S0(1, false);
            if (eVar instanceof a) {
                z6 = true;
            }
        }
        if (z6) {
            for (int i8 = 0; i8 < size; i8++) {
                e eVar2 = (e) this.L0.get(i8);
                if (eVar2 instanceof a) {
                    ((a) eVar2).y1();
                }
            }
        }
        this.f13844o1.clear();
        for (int i9 = 0; i9 < size; i9++) {
            e eVar3 = (e) this.L0.get(i9);
            if (eVar3.f()) {
                if (eVar3 instanceof k) {
                    this.f13844o1.add(eVar3);
                } else {
                    eVar3.g(linearSystem, T1);
                }
            }
        }
        while (this.f13844o1.size() > 0) {
            int size2 = this.f13844o1.size();
            Iterator it = this.f13844o1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                k kVar = (k) ((e) it.next());
                if (kVar.v1(this.f13844o1)) {
                    kVar.g(linearSystem, T1);
                    this.f13844o1.remove(kVar);
                    break;
                }
            }
            if (size2 == this.f13844o1.size()) {
                Iterator it2 = this.f13844o1.iterator();
                while (it2.hasNext()) {
                    ((e) it2.next()).g(linearSystem, T1);
                }
                this.f13844o1.clear();
            }
        }
        if (LinearSystem.f1896r) {
            HashSet hashSet = new HashSet();
            for (int i10 = 0; i10 < size; i10++) {
                e eVar4 = (e) this.L0.get(i10);
                if (!eVar4.f()) {
                    hashSet.add(eVar4);
                }
            }
            if (A() == e.b.WRAP_CONTENT) {
                i6 = 0;
            } else {
                i6 = 1;
            }
            fVar = this;
            linearSystem2 = linearSystem;
            fVar.e(this, linearSystem2, hashSet, i6, false);
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                e eVar5 = (e) it3.next();
                j.a(this, linearSystem2, eVar5);
                eVar5.g(linearSystem2, T1);
            }
        } else {
            fVar = this;
            linearSystem2 = linearSystem;
            for (int i11 = 0; i11 < size; i11++) {
                e eVar6 = (e) fVar.L0.get(i11);
                if (eVar6 instanceof f) {
                    e.b[] bVarArr = eVar6.Z;
                    e.b bVar = bVarArr[0];
                    e.b bVar2 = bVarArr[1];
                    e.b bVar3 = e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        eVar6.P0(e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        eVar6.g1(e.b.FIXED);
                    }
                    eVar6.g(linearSystem2, T1);
                    if (bVar == bVar3) {
                        eVar6.P0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        eVar6.g1(bVar2);
                    }
                } else {
                    j.a(this, linearSystem2, eVar6);
                    if (!eVar6.f()) {
                        eVar6.g(linearSystem2, T1);
                    }
                }
            }
        }
        if (fVar.W0 > 0) {
            b.b(this, linearSystem2, null, 0);
        }
        if (fVar.X0 > 0) {
            b.b(this, linearSystem2, null, 1);
        }
        return true;
    }

    public void y1(d dVar) {
        WeakReference weakReference = this.f13843n1;
        if (weakReference != null && weakReference.get() != null && dVar.e() <= ((d) this.f13843n1.get()).e()) {
            return;
        }
        this.f13843n1 = new WeakReference(dVar);
    }

    public void z1(d dVar) {
        WeakReference weakReference = this.f13841l1;
        if (weakReference != null && weakReference.get() != null && dVar.e() <= ((d) this.f13841l1.get()).e()) {
            return;
        }
        this.f13841l1 = new WeakReference(dVar);
    }
}
