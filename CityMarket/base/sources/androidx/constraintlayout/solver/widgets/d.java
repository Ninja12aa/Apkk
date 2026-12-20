package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: ConstraintWidgetContainer.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends p159k0.b {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final BasicMeasure f14218f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.analyzer.d f14219g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public BasicMeasure.b f14220h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f14221i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final androidx.constraintlayout.solver.c f14222j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f14223k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f14224l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f14225m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f14226n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public c[] f14227o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public c[] f14228p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f14229q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f14230r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f14231s0;

    public d() {
        this.f14218f0 = new BasicMeasure(this);
        this.f14219g0 = new androidx.constraintlayout.solver.widgets.analyzer.d(this);
        this.f14220h0 = null;
        this.f14221i0 = false;
        this.f14222j0 = new androidx.constraintlayout.solver.c();
        this.f14225m0 = 0;
        this.f14226n0 = 0;
        this.f14227o0 = new c[4];
        this.f14228p0 = new c[4];
        this.f14229q0 = 263;
        this.f14230r0 = false;
        this.f14231s0 = false;
    }

    public d(int i10, int i11) {
        super(i10, i11);
        this.f14218f0 = new BasicMeasure(this);
        this.f14219g0 = new androidx.constraintlayout.solver.widgets.analyzer.d(this);
        this.f14220h0 = null;
        this.f14221i0 = false;
        this.f14222j0 = new androidx.constraintlayout.solver.c();
        this.f14225m0 = 0;
        this.f14226n0 = 0;
        this.f14227o0 = new c[4];
        this.f14228p0 = new c[4];
        this.f14229q0 = 263;
        this.f14230r0 = false;
        this.f14231s0 = false;
    }

    public d(int i10, int i11, int i12, int i13) {
        super(i10, i11, i12, i13);
        this.f14218f0 = new BasicMeasure(this);
        this.f14219g0 = new androidx.constraintlayout.solver.widgets.analyzer.d(this);
        this.f14220h0 = null;
        this.f14221i0 = false;
        this.f14222j0 = new androidx.constraintlayout.solver.c();
        this.f14225m0 = 0;
        this.f14226n0 = 0;
        this.f14227o0 = new c[4];
        this.f14228p0 = new c[4];
        this.f14229q0 = 263;
        this.f14230r0 = false;
        this.f14231s0 = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void A(boolean z10, boolean z11) {
        super.A(z10, z11);
        int size = this.f31002e0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f31002e0.get(i10).A(z10, z11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f3 A[PHI: r0 r14
      0x01f3: PHI (r0v19 ??) = (r0v18 ??), (r0v21 ??), (r0v21 ??), (r0v21 ??) binds: [B:89:0x01bf, B:97:0x01dd, B:98:0x01df, B:100:0x01e5] A[DONT_GENERATE, DONT_INLINE]
      0x01f3: PHI (r14v5 boolean) = (r14v4 boolean), (r14v7 boolean), (r14v7 boolean), (r14v7 boolean) binds: [B:89:0x01bf, B:97:0x01dd, B:98:0x01df, B:100:0x01e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v16 */
    @Override // p159k0.b
    public final void C() {
        ?? r13;
        ?? r16;
        boolean z10;
        boolean z11;
        ?? r10;
        boolean z12;
        ?? r11;
        ?? r14;
        boolean z13;
        int i10 = 0;
        this.f14101P = 0;
        this.f14102Q = 0;
        int iMax = Math.max(0, m());
        int iMax2 = Math.max(0, j());
        this.f14230r0 = false;
        this.f14231s0 = false;
        int i11 = this.f14229q0;
        boolean z14 = ((i11 & 64) == 64) || (i11 & 128) == 128;
        androidx.constraintlayout.solver.c cVar = this.f14222j0;
        cVar.getClass();
        cVar.f14052f = false;
        if (this.f14229q0 != 0 && z14) {
            cVar.f14052f = true;
        }
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.f14095J;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[1];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[0];
        ArrayList<ConstraintWidget> arrayList = this.f31002e0;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z15 = dimensionBehaviour2 == dimensionBehaviour3 || dimensionBehaviour == dimensionBehaviour3;
        this.f14225m0 = 0;
        this.f14226n0 = 0;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            ConstraintWidget constraintWidget = this.f31002e0.get(i12);
            if (constraintWidget instanceof p159k0.b) {
                ((p159k0.b) constraintWidget).C();
            }
        }
        int i13 = 0;
        boolean z16 = false;
        ?? r15 = 1;
        boolean z17 = z15;
        while (r15 != 0) {
            int i14 = i13 + 1;
            try {
                cVar.r();
                this.f14225m0 = i10;
                this.f14226n0 = i10;
                g(cVar);
                for (int i15 = i10; i15 < size; i15++) {
                    this.f31002e0.get(i15).g(cVar);
                }
                E(cVar);
                try {
                    androidx.constraintlayout.solver.d dVar = cVar.f14048b;
                    if (cVar.f14052f) {
                        int i16 = i10;
                        while (true) {
                            if (i16 >= cVar.f14055i) {
                                for (int i17 = i10; i17 < cVar.f14055i; i17++) {
                                    androidx.constraintlayout.solver.b bVar = cVar.f14051e[i17];
                                    bVar.f14040a.f14022f = bVar.f14041b;
                                }
                                break;
                            }
                            if (!cVar.f14051e[i16].f14044e) {
                                cVar.o(dVar);
                                break;
                            }
                            i16++;
                        }
                    } else {
                        cVar.o(dVar);
                    }
                    r16 = 1;
                } catch (Exception e10) {
                    e = e10;
                    r13 = 1;
                    e.printStackTrace();
                    r16 = r13;
                    System.out.println("EXCEPTION : " + e);
                }
            } catch (Exception e11) {
                e = e11;
                r13 = r15;
            }
            boolean[] zArr = g.f14281a;
            if (r16 != 0) {
                zArr[2] = false;
                B(cVar);
                int size2 = this.f31002e0.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    this.f31002e0.get(i18).B(cVar);
                }
            } else {
                B(cVar);
                for (int i19 = 0; i19 < size; i19++) {
                    this.f31002e0.get(i19).B(cVar);
                }
            }
            if (z17 && i14 < 8 && zArr[2]) {
                int i20 = 0;
                int iMax3 = 0;
                int iMax4 = 0;
                while (i20 < size) {
                    z13 = z17;
                    ConstraintWidget constraintWidget2 = this.f31002e0.get(i20);
                    iMax3 = Math.max(iMax3, constraintWidget2.m() + constraintWidget2.f14101P);
                    iMax4 = Math.max(iMax4, constraintWidget2.j() + constraintWidget2.f14102Q);
                    i20++;
                    z13 = z13;
                }
                z13 = z17;
                z10 = z13;
                int iMax5 = Math.max(this.f14104S, iMax3);
                int iMax6 = Math.max(this.f14105T, iMax4);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour2 != dimensionBehaviour4 || m() >= iMax5) {
                    z11 = false;
                    z16 = z16;
                } else {
                    z(iMax5);
                    dimensionBehaviourArr[0] = dimensionBehaviour4;
                    z11 = true;
                    z16 = true;
                }
                if (dimensionBehaviour == dimensionBehaviour4 && j() < iMax6) {
                    w(iMax6);
                    dimensionBehaviourArr[1] = dimensionBehaviour4;
                    z11 = true;
                    z16 = true;
                }
            } else {
                z10 = z17;
                z11 = false;
            }
            int iMax7 = Math.max(this.f14104S, m());
            boolean z18 = z11;
            boolean z19 = z16;
            if (iMax7 > m()) {
                z(iMax7);
                dimensionBehaviourArr[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                z18 = true;
                z19 = true;
            }
            int iMax8 = Math.max(this.f14105T, j());
            if (iMax8 > j()) {
                w(iMax8);
                r10 = 1;
                dimensionBehaviourArr[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                r11 = 1;
                z12 = true;
            } else {
                r10 = 1;
            }
            if (z12) {
                r11 = z18;
                z12 = z19;
                r14 = r11;
            } else {
                r11 = z18;
                z12 = z19;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour5 == dimensionBehaviour6 && iMax > 0) {
                    r11 = r11;
                    z12 = z12;
                    if (m() > iMax) {
                        this.f14230r0 = r10;
                        dimensionBehaviourArr[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                        z(iMax);
                        ?? r12 = r10;
                        z12 = r12 == true ? 1 : 0;
                        r11 = r12;
                    }
                }
                r11 = r11;
                r11 = r11;
                z12 = z12;
                z12 = z12;
                if (dimensionBehaviourArr[r10] != dimensionBehaviour6 || iMax2 <= 0 || j() <= iMax2) {
                    r11 = z18;
                    z12 = z19;
                    r14 = r11;
                } else {
                    this.f14231s0 = r10;
                    dimensionBehaviourArr[r10] = ConstraintWidget.DimensionBehaviour.FIXED;
                    w(iMax2);
                    r14 = 1;
                    z12 = true;
                }
            }
            i13 = i14;
            z17 = z10;
            i10 = 0;
            r15 = r14;
            z16 = z12;
        }
        this.f31002e0 = arrayList;
        if (z16) {
            dimensionBehaviourArr[0] = dimensionBehaviour2;
            dimensionBehaviourArr[1] = dimensionBehaviour;
        }
        v(cVar.f14057k);
    }

    public final void D(ConstraintWidget constraintWidget, int i10) {
        if (i10 == 0) {
            int i11 = this.f14225m0 + 1;
            c[] cVarArr = this.f14228p0;
            if (i11 >= cVarArr.length) {
                this.f14228p0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
            }
            this.f14228p0[this.f14225m0] = new c(constraintWidget, 0, this.f14221i0);
            this.f14225m0++;
            return;
        }
        if (i10 == 1) {
            int i12 = this.f14226n0 + 1;
            c[] cVarArr2 = this.f14227o0;
            if (i12 >= cVarArr2.length) {
                this.f14227o0 = (c[]) Arrays.copyOf(cVarArr2, cVarArr2.length * 2);
            }
            this.f14227o0[this.f14226n0] = new c(constraintWidget, 1, this.f14221i0);
            this.f14226n0++;
        }
    }

    public final void E(androidx.constraintlayout.solver.c cVar) {
        b(cVar);
        int size = this.f31002e0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget = this.f31002e0.get(i10);
            boolean[] zArr = constraintWidget.f14094I;
            zArr[0] = false;
            zArr[1] = false;
            if (constraintWidget instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                ConstraintWidget constraintWidget2 = this.f31002e0.get(i11);
                if (constraintWidget2 instanceof a) {
                    a aVar = (a) constraintWidget2;
                    for (int i12 = 0; i12 < aVar.f31001f0; i12++) {
                        ConstraintWidget constraintWidget3 = aVar.f31000e0[i12];
                        int i13 = aVar.f14144g0;
                        if (i13 == 0 || i13 == 1) {
                            constraintWidget3.f14094I[0] = true;
                        } else if (i13 == 2 || i13 == 3) {
                            constraintWidget3.f14094I[1] = true;
                        }
                    }
                }
            }
        }
        for (int i14 = 0; i14 < size; i14++) {
            ConstraintWidget constraintWidget4 = this.f31002e0.get(i14);
            constraintWidget4.getClass();
            if ((constraintWidget4 instanceof h) || (constraintWidget4 instanceof f)) {
                constraintWidget4.b(cVar);
            }
        }
        for (int i15 = 0; i15 < size; i15++) {
            ConstraintWidget constraintWidget5 = this.f31002e0.get(i15);
            if (constraintWidget5 instanceof d) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget5.f14095J;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour3) {
                    constraintWidget5.x(ConstraintWidget.DimensionBehaviour.FIXED);
                }
                if (dimensionBehaviour2 == dimensionBehaviour3) {
                    constraintWidget5.y(ConstraintWidget.DimensionBehaviour.FIXED);
                }
                constraintWidget5.b(cVar);
                if (dimensionBehaviour == dimensionBehaviour3) {
                    constraintWidget5.x(dimensionBehaviour);
                }
                if (dimensionBehaviour2 == dimensionBehaviour3) {
                    constraintWidget5.y(dimensionBehaviour2);
                }
            } else {
                constraintWidget5.f14123h = -1;
                constraintWidget5.f14124i = -1;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = this.f14095J;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = dimensionBehaviourArr2[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr3 = constraintWidget5.f14095J;
                if (dimensionBehaviour4 != dimensionBehaviour5 && dimensionBehaviourArr3[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                    ConstraintAnchor constraintAnchor = constraintWidget5.f14140y;
                    int i16 = constraintAnchor.f14082e;
                    int iM = m();
                    ConstraintAnchor constraintAnchor2 = constraintWidget5.f14086A;
                    int i17 = iM - constraintAnchor2.f14082e;
                    constraintAnchor.f14084g = cVar.j(constraintAnchor);
                    constraintAnchor2.f14084g = cVar.j(constraintAnchor2);
                    cVar.d(constraintAnchor.f14084g, i16);
                    cVar.d(constraintAnchor2.f14084g, i17);
                    constraintWidget5.f14123h = 2;
                    constraintWidget5.f14101P = i16;
                    int i18 = i17 - i16;
                    constraintWidget5.f14097L = i18;
                    int i19 = constraintWidget5.f14104S;
                    if (i18 < i19) {
                        constraintWidget5.f14097L = i19;
                    }
                }
                if (dimensionBehaviourArr2[1] != dimensionBehaviour5 && dimensionBehaviourArr3[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                    ConstraintAnchor constraintAnchor3 = constraintWidget5.f14141z;
                    int i20 = constraintAnchor3.f14082e;
                    int iJ = j();
                    ConstraintAnchor constraintAnchor4 = constraintWidget5.f14087B;
                    int i21 = iJ - constraintAnchor4.f14082e;
                    constraintAnchor3.f14084g = cVar.j(constraintAnchor3);
                    constraintAnchor4.f14084g = cVar.j(constraintAnchor4);
                    cVar.d(constraintAnchor3.f14084g, i20);
                    cVar.d(constraintAnchor4.f14084g, i21);
                    if (constraintWidget5.f14103R > 0 || constraintWidget5.f14109X == 8) {
                        ConstraintAnchor constraintAnchor5 = constraintWidget5.f14088C;
                        SolverVariable solverVariableJ = cVar.j(constraintAnchor5);
                        constraintAnchor5.f14084g = solverVariableJ;
                        cVar.d(solverVariableJ, constraintWidget5.f14103R + i20);
                    }
                    constraintWidget5.f14124i = 2;
                    constraintWidget5.f14102Q = i20;
                    int i22 = i21 - i20;
                    constraintWidget5.f14098M = i22;
                    int i23 = constraintWidget5.f14105T;
                    if (i22 < i23) {
                        constraintWidget5.f14098M = i23;
                    }
                }
                if (!(constraintWidget5 instanceof h) && !(constraintWidget5 instanceof f)) {
                    constraintWidget5.b(cVar);
                }
            }
        }
        if (this.f14225m0 > 0) {
            b.a(this, cVar, 0);
        }
        if (this.f14226n0 > 0) {
            b.a(this, cVar, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    public final boolean F(int i10, boolean z10) {
        boolean z11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z12;
        androidx.constraintlayout.solver.widgets.analyzer.d dVar = this.f14219g0;
        d dVar2 = dVar.f14185a;
        boolean z13 = false;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourI = dVar2.i(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourI2 = dVar2.i(1);
        int iN = dVar2.n();
        int iO = dVar2.o();
        ArrayList<WidgetRun> arrayList = dVar.f14189e;
        j jVar = dVar2.f14120e;
        androidx.constraintlayout.solver.widgets.analyzer.h hVar = dVar2.f14118d;
        if (z10 && (dimensionBehaviourI == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviourI2 == dimensionBehaviour)) {
            Iterator<WidgetRun> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z12 = z10;
                    break;
                }
                WidgetRun next = it.next();
                if (next.f14177f == i10 && !next.k()) {
                    z12 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z12 && dimensionBehaviourI == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    dVar2.x(ConstraintWidget.DimensionBehaviour.FIXED);
                    dVar2.z(dVar.d(dVar2, 0));
                    hVar.f14176e.d(dVar2.m());
                }
            } else if (z12 && dimensionBehaviourI2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                dVar2.y(ConstraintWidget.DimensionBehaviour.FIXED);
                dVar2.w(dVar.d(dVar2, 1));
                jVar.f14176e.d(dVar2.j());
            }
        }
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = dVar2.f14095J;
        if (i10 == 0) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[0];
            if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iM = dVar2.m() + iN;
                hVar.f14180i.d(iM);
                hVar.f14176e.d(iM - iN);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr[1];
            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iJ = dVar2.j() + iO;
                jVar.f14180i.d(iJ);
                jVar.f14176e.d(iJ - iO);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        dVar.g();
        for (WidgetRun widgetRun : arrayList) {
            if (widgetRun.f14177f == i10 && (widgetRun.f14173b != dVar2 || widgetRun.f14178g)) {
                widgetRun.e();
            }
        }
        for (WidgetRun widgetRun2 : arrayList) {
            if (widgetRun2.f14177f == i10 && (z11 || widgetRun2.f14173b != dVar2)) {
                if (!widgetRun2.f14179h.f14169j || !widgetRun2.f14180i.f14169j || (!(widgetRun2 instanceof androidx.constraintlayout.solver.widgets.analyzer.b) && !widgetRun2.f14176e.f14169j)) {
                    dVar2.x(dimensionBehaviourI);
                    dVar2.y(dimensionBehaviourI2);
                    return z13;
                }
            }
        }
        z13 = true;
        dVar2.x(dimensionBehaviourI);
        dVar2.y(dimensionBehaviourI2);
        return z13;
    }

    @Override // p159k0.b, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void t() {
        this.f14222j0.r();
        this.f14223k0 = 0;
        this.f14224l0 = 0;
        super.t();
    }
}
