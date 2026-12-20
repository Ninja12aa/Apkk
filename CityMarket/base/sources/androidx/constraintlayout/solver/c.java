package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: LinearSystem.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f14045o = 1000;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f14046p = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f14048b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.constraintlayout.solver.b[] f14051e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p143j0.a f14057k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.constraintlayout.solver.b f14060n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14047a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14049c = 32;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14050d = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14052f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean[] f14053g = new boolean[32];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14054h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14055i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14056j = 32;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SolverVariable[] f14058l = new SolverVariable[f14045o];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f14059m = 0;

    /* JADX INFO: compiled from: LinearSystem.java */
    public interface a {
        SolverVariable a(boolean[] zArr);
    }

    /* JADX INFO: compiled from: LinearSystem.java */
    public class b extends androidx.constraintlayout.solver.b {
        public b(c cVar, p143j0.a aVar) {
            this.f14043d = new e(this, aVar);
        }
    }

    public c() {
        this.f14051e = null;
        this.f14051e = new androidx.constraintlayout.solver.b[32];
        q();
        p143j0.a aVar = new p143j0.a();
        this.f14057k = aVar;
        this.f14048b = new d(aVar);
        if (f14046p) {
            this.f14060n = new b(this, aVar);
        } else {
            this.f14060n = new androidx.constraintlayout.solver.b(aVar);
        }
    }

    public static int m(Object obj) {
        SolverVariable solverVariable = ((ConstraintAnchor) obj).f14084g;
        if (solverVariable != null) {
            return (int) (solverVariable.f14022f + 0.5f);
        }
        return 0;
    }

    public final SolverVariable a(SolverVariable.Type type, String str) {
        SolverVariable solverVariable = (SolverVariable) this.f14057k.f30515c.a();
        if (solverVariable == null) {
            solverVariable = new SolverVariable(type, str);
            solverVariable.f14026j = type;
        } else {
            solverVariable.c();
            solverVariable.f14026j = type;
        }
        int i10 = this.f14059m;
        int i11 = f14045o;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f14045o = i12;
            this.f14058l = (SolverVariable[]) Arrays.copyOf(this.f14058l, i12);
        }
        SolverVariable[] solverVariableArr = this.f14058l;
        int i13 = this.f14059m;
        this.f14059m = i13 + 1;
        solverVariableArr[i13] = solverVariable;
        return solverVariable;
    }

    public final void b(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, float f10, SolverVariable solverVariable3, SolverVariable solverVariable4, int i11, int i12) {
        androidx.constraintlayout.solver.b bVarK = k();
        if (solverVariable2 == solverVariable3) {
            bVarK.f14043d.i(solverVariable, 1.0f);
            bVarK.f14043d.i(solverVariable4, 1.0f);
            bVarK.f14043d.i(solverVariable2, -2.0f);
        } else if (f10 == 0.5f) {
            bVarK.f14043d.i(solverVariable, 1.0f);
            bVarK.f14043d.i(solverVariable2, -1.0f);
            bVarK.f14043d.i(solverVariable3, -1.0f);
            bVarK.f14043d.i(solverVariable4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                bVarK.f14041b = (-i10) + i11;
            }
        } else if (f10 <= 0.0f) {
            bVarK.f14043d.i(solverVariable, -1.0f);
            bVarK.f14043d.i(solverVariable2, 1.0f);
            bVarK.f14041b = i10;
        } else if (f10 >= 1.0f) {
            bVarK.f14043d.i(solverVariable4, -1.0f);
            bVarK.f14043d.i(solverVariable3, 1.0f);
            bVarK.f14041b = -i11;
        } else {
            float f11 = 1.0f - f10;
            bVarK.f14043d.i(solverVariable, f11 * 1.0f);
            bVarK.f14043d.i(solverVariable2, f11 * (-1.0f));
            bVarK.f14043d.i(solverVariable3, (-1.0f) * f10);
            bVarK.f14043d.i(solverVariable4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                bVarK.f14041b = (i11 * f10) + ((-i10) * f11);
            }
        }
        if (i12 != 8) {
            bVarK.b(this, i12);
        }
        c(bVarK);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00df  */
    public final void c(androidx.constraintlayout.solver.b bVar) {
        boolean z10;
        boolean z11;
        SolverVariable solverVariableE;
        ArrayList<SolverVariable> arrayList;
        boolean z12 = true;
        if (this.f14055i + 1 >= this.f14056j || this.f14054h + 1 >= this.f14050d) {
            n();
        }
        if (bVar.f14044e) {
            z10 = false;
        } else {
            if (this.f14051e.length != 0) {
                boolean z13 = false;
                while (!z13) {
                    int iA = bVar.f14043d.a();
                    int i10 = 0;
                    while (true) {
                        arrayList = bVar.f14042c;
                        if (i10 >= iA) {
                            break;
                        }
                        SolverVariable solverVariableB = bVar.f14043d.b(i10);
                        if (solverVariableB.f14020d != -1 || solverVariableB.f14023g) {
                            arrayList.add(solverVariableB);
                        }
                        i10++;
                    }
                    if (arrayList.size() > 0) {
                        for (SolverVariable solverVariable : arrayList) {
                            if (solverVariable.f14023g) {
                                bVar.g(solverVariable, true);
                            } else {
                                bVar.h(this.f14051e[solverVariable.f14020d], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z13 = true;
                    }
                }
            }
            if (bVar.f14040a == null && bVar.f14041b == 0.0f && bVar.f14043d.a() == 0) {
                return;
            }
            float f10 = bVar.f14041b;
            if (f10 < 0.0f) {
                bVar.f14041b = f10 * (-1.0f);
                bVar.f14043d.c();
            }
            int iA2 = bVar.f14043d.a();
            float f11 = 0.0f;
            float f12 = 0.0f;
            SolverVariable solverVariable2 = null;
            SolverVariable solverVariable3 = null;
            boolean z14 = false;
            boolean z15 = false;
            for (int i11 = 0; i11 < iA2; i11++) {
                float fD = bVar.f14043d.d(i11);
                SolverVariable solverVariableB2 = bVar.f14043d.b(i11);
                if (solverVariableB2.f14026j == SolverVariable.Type.UNRESTRICTED) {
                    if (solverVariable2 == null) {
                        if (solverVariableB2.f14029m <= 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        solverVariable2 = solverVariableB2;
                        f11 = fD;
                    } else {
                        if (f11 > fD) {
                            if (solverVariableB2.f14029m > 1) {
                                z14 = false;
                            }
                            solverVariable2 = solverVariableB2;
                            f11 = fD;
                        } else if (z14 || solverVariableB2.f14029m > 1) {
                        }
                        z14 = true;
                        solverVariable2 = solverVariableB2;
                        f11 = fD;
                    }
                } else if (solverVariable2 == null && fD < 0.0f) {
                    if (solverVariable3 == null) {
                        if (solverVariableB2.f14029m <= 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        solverVariable3 = solverVariableB2;
                        f12 = fD;
                    } else {
                        if (f12 > fD) {
                            if (solverVariableB2.f14029m > 1) {
                                z15 = false;
                            }
                            solverVariable3 = solverVariableB2;
                            f12 = fD;
                        } else if (z15 || solverVariableB2.f14029m > 1) {
                        }
                        z15 = true;
                        solverVariable3 = solverVariableB2;
                        f12 = fD;
                    }
                }
            }
            if (solverVariable2 == null) {
                solverVariable2 = solverVariable3;
            }
            if (solverVariable2 == null) {
                z11 = true;
            } else {
                bVar.f(solverVariable2);
                z11 = false;
            }
            if (bVar.f14043d.a() == 0) {
                bVar.f14044e = true;
            }
            if (z11) {
                if (this.f14054h + 1 >= this.f14050d) {
                    n();
                }
                SolverVariable solverVariableA = a(SolverVariable.Type.SLACK, null);
                int i12 = this.f14047a + 1;
                this.f14047a = i12;
                this.f14054h++;
                solverVariableA.f14019c = i12;
                this.f14057k.f30516d[i12] = solverVariableA;
                bVar.f14040a = solverVariableA;
                h(bVar);
                androidx.constraintlayout.solver.b bVar2 = this.f14060n;
                bVar2.getClass();
                bVar2.f14040a = null;
                bVar2.f14043d.clear();
                for (int i13 = 0; i13 < bVar.f14043d.a(); i13++) {
                    bVar2.f14043d.e(bVar.f14043d.b(i13), bVar.f14043d.d(i13), true);
                }
                p(this.f14060n);
                if (solverVariableA.f14020d == -1) {
                    if (bVar.f14040a == solverVariableA && (solverVariableE = bVar.e(null, solverVariableA)) != null) {
                        bVar.f(solverVariableE);
                    }
                    if (!bVar.f14044e) {
                        bVar.f14040a.d(bVar);
                    }
                    this.f14055i--;
                }
            } else {
                z12 = false;
            }
            SolverVariable solverVariable4 = bVar.f14040a;
            if (solverVariable4 == null) {
                return;
            }
            if (solverVariable4.f14026j != SolverVariable.Type.UNRESTRICTED && bVar.f14041b < 0.0f) {
                return;
            } else {
                z10 = z12;
            }
        }
        if (z10) {
            return;
        }
        h(bVar);
    }

    public final void d(SolverVariable solverVariable, int i10) {
        int i11 = solverVariable.f14020d;
        if (i11 == -1) {
            solverVariable.f14022f = i10;
            solverVariable.f14023g = true;
            int i12 = solverVariable.f14028l;
            for (int i13 = 0; i13 < i12; i13++) {
                solverVariable.f14027k[i13].g(solverVariable, false);
            }
            solverVariable.f14028l = 0;
            return;
        }
        if (i11 == -1) {
            androidx.constraintlayout.solver.b bVarK = k();
            bVarK.f14040a = solverVariable;
            float f10 = i10;
            solverVariable.f14022f = f10;
            bVarK.f14041b = f10;
            bVarK.f14044e = true;
            c(bVarK);
            return;
        }
        androidx.constraintlayout.solver.b bVar = this.f14051e[i11];
        if (bVar.f14044e) {
            bVar.f14041b = i10;
            return;
        }
        if (bVar.f14043d.a() == 0) {
            bVar.f14044e = true;
            bVar.f14041b = i10;
            return;
        }
        androidx.constraintlayout.solver.b bVarK2 = k();
        if (i10 < 0) {
            bVarK2.f14041b = i10 * (-1);
            bVarK2.f14043d.i(solverVariable, 1.0f);
        } else {
            bVarK2.f14041b = i10;
            bVarK2.f14043d.i(solverVariable, -1.0f);
        }
        c(bVarK2);
    }

    public final void e(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        boolean z10 = false;
        if (i11 == 8 && solverVariable2.f14023g && solverVariable.f14020d == -1) {
            solverVariable.f14022f = solverVariable2.f14022f + i10;
            solverVariable.f14023g = true;
            int i12 = solverVariable.f14028l;
            for (int i13 = 0; i13 < i12; i13++) {
                solverVariable.f14027k[i13].g(solverVariable, false);
            }
            solverVariable.f14028l = 0;
            return;
        }
        androidx.constraintlayout.solver.b bVarK = k();
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            bVarK.f14041b = i10;
        }
        if (z10) {
            bVarK.f14043d.i(solverVariable, 1.0f);
            bVarK.f14043d.i(solverVariable2, -1.0f);
        } else {
            bVarK.f14043d.i(solverVariable, -1.0f);
            bVarK.f14043d.i(solverVariable2, 1.0f);
        }
        if (i11 != 8) {
            bVarK.b(this, i11);
        }
        c(bVarK);
    }

    public final void f(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        androidx.constraintlayout.solver.b bVarK = k();
        SolverVariable solverVariableL = l();
        solverVariableL.f14021e = 0;
        bVarK.c(solverVariable, solverVariable2, solverVariableL, i10);
        if (i11 != 8) {
            bVarK.f14043d.i(i(i11, null), (int) (bVarK.f14043d.f(solverVariableL) * (-1.0f)));
        }
        c(bVarK);
    }

    public final void g(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, int i11) {
        androidx.constraintlayout.solver.b bVarK = k();
        SolverVariable solverVariableL = l();
        solverVariableL.f14021e = 0;
        bVarK.d(solverVariable, solverVariable2, solverVariableL, i10);
        if (i11 != 8) {
            bVarK.f14043d.i(i(i11, null), (int) (bVarK.f14043d.f(solverVariableL) * (-1.0f)));
        }
        c(bVarK);
    }

    public final void h(androidx.constraintlayout.solver.b bVar) {
        boolean z10 = f14046p;
        p143j0.a aVar = this.f14057k;
        if (z10) {
            androidx.constraintlayout.solver.b bVar2 = this.f14051e[this.f14055i];
            if (bVar2 != null) {
                aVar.f30513a.b(bVar2);
            }
        } else {
            androidx.constraintlayout.solver.b bVar3 = this.f14051e[this.f14055i];
            if (bVar3 != null) {
                aVar.f30514b.b(bVar3);
            }
        }
        androidx.constraintlayout.solver.b[] bVarArr = this.f14051e;
        int i10 = this.f14055i;
        bVarArr[i10] = bVar;
        SolverVariable solverVariable = bVar.f14040a;
        solverVariable.f14020d = i10;
        this.f14055i = i10 + 1;
        solverVariable.d(bVar);
    }

    public final SolverVariable i(int i10, String str) {
        if (this.f14054h + 1 >= this.f14050d) {
            n();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.ERROR, str);
        int i11 = this.f14047a + 1;
        this.f14047a = i11;
        this.f14054h++;
        solverVariableA.f14019c = i11;
        solverVariableA.f14021e = i10;
        this.f14057k.f30516d[i11] = solverVariableA;
        d dVar = this.f14048b;
        dVar.f14064i.f14065a = solverVariableA;
        float[] fArr = solverVariableA.f14025i;
        Arrays.fill(fArr, 0.0f);
        fArr[solverVariableA.f14021e] = 1.0f;
        dVar.i(solverVariableA);
        return solverVariableA;
    }

    public final SolverVariable j(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.f14054h + 1 >= this.f14050d) {
            n();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.f14084g;
            if (solverVariable == null) {
                constraintAnchor.i();
                solverVariable = constraintAnchor.f14084g;
            }
            int i10 = solverVariable.f14019c;
            p143j0.a aVar = this.f14057k;
            if (i10 == -1 || i10 > this.f14047a || aVar.f30516d[i10] == null) {
                if (i10 != -1) {
                    solverVariable.c();
                }
                int i11 = this.f14047a + 1;
                this.f14047a = i11;
                this.f14054h++;
                solverVariable.f14019c = i11;
                solverVariable.f14026j = SolverVariable.Type.UNRESTRICTED;
                aVar.f30516d[i11] = solverVariable;
            }
        }
        return solverVariable;
    }

    public final androidx.constraintlayout.solver.b k() {
        boolean z10 = f14046p;
        p143j0.a aVar = this.f14057k;
        if (z10) {
            androidx.constraintlayout.solver.b bVar = (androidx.constraintlayout.solver.b) aVar.f30513a.a();
            if (bVar == null) {
                return new b(this, aVar);
            }
            bVar.f14040a = null;
            bVar.f14043d.clear();
            bVar.f14041b = 0.0f;
            bVar.f14044e = false;
            return bVar;
        }
        androidx.constraintlayout.solver.b bVar2 = (androidx.constraintlayout.solver.b) aVar.f30514b.a();
        if (bVar2 == null) {
            return new androidx.constraintlayout.solver.b(aVar);
        }
        bVar2.f14040a = null;
        bVar2.f14043d.clear();
        bVar2.f14041b = 0.0f;
        bVar2.f14044e = false;
        return bVar2;
    }

    public final SolverVariable l() {
        if (this.f14054h + 1 >= this.f14050d) {
            n();
        }
        SolverVariable solverVariableA = a(SolverVariable.Type.SLACK, null);
        int i10 = this.f14047a + 1;
        this.f14047a = i10;
        this.f14054h++;
        solverVariableA.f14019c = i10;
        this.f14057k.f30516d[i10] = solverVariableA;
        return solverVariableA;
    }

    public final void n() {
        int i10 = this.f14049c * 2;
        this.f14049c = i10;
        this.f14051e = (androidx.constraintlayout.solver.b[]) Arrays.copyOf(this.f14051e, i10);
        p143j0.a aVar = this.f14057k;
        aVar.f30516d = (SolverVariable[]) Arrays.copyOf(aVar.f30516d, this.f14049c);
        int i11 = this.f14049c;
        this.f14053g = new boolean[i11];
        this.f14050d = i11;
        this.f14056j = i11;
    }

    public final void o(d dVar) {
        p143j0.a aVar;
        for (int i10 = 0; i10 < this.f14055i; i10++) {
            androidx.constraintlayout.solver.b bVar = this.f14051e[i10];
            if (bVar.f14040a.f14026j != SolverVariable.Type.UNRESTRICTED) {
                float f10 = 0.0f;
                if (bVar.f14041b < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        int i12 = 1;
                        i11++;
                        float f11 = Float.MAX_VALUE;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        int i16 = 0;
                        while (true) {
                            int i17 = this.f14055i;
                            aVar = this.f14057k;
                            if (i15 >= i17) {
                                break;
                            }
                            androidx.constraintlayout.solver.b bVar2 = this.f14051e[i15];
                            if (bVar2.f14040a.f14026j != SolverVariable.Type.UNRESTRICTED && !bVar2.f14044e && bVar2.f14041b < f10) {
                                int i18 = i12;
                                while (i18 < this.f14054h) {
                                    SolverVariable solverVariable = aVar.f30516d[i18];
                                    float f12 = bVar2.f14043d.f(solverVariable);
                                    if (f12 > f10) {
                                        for (int i19 = 0; i19 < 9; i19++) {
                                            float f13 = solverVariable.f14024h[i19] / f12;
                                            if ((f13 < f11 && i19 == i16) || i19 > i16) {
                                                i16 = i19;
                                                f11 = f13;
                                                i13 = i15;
                                                i14 = i18;
                                            }
                                        }
                                    }
                                    i18++;
                                    f10 = 0.0f;
                                }
                            }
                            i15++;
                            f10 = 0.0f;
                            i12 = 1;
                        }
                        if (i13 != -1) {
                            androidx.constraintlayout.solver.b bVar3 = this.f14051e[i13];
                            bVar3.f14040a.f14020d = -1;
                            bVar3.f(aVar.f30516d[i14]);
                            SolverVariable solverVariable2 = bVar3.f14040a;
                            solverVariable2.f14020d = i13;
                            solverVariable2.d(bVar3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f14054h / 2) {
                            z10 = true;
                        }
                        f10 = 0.0f;
                    }
                    break;
                }
            }
        }
        p(dVar);
        for (int i20 = 0; i20 < this.f14055i; i20++) {
            androidx.constraintlayout.solver.b bVar4 = this.f14051e[i20];
            bVar4.f14040a.f14022f = bVar4.f14041b;
        }
    }

    public final void p(androidx.constraintlayout.solver.b bVar) {
        for (int i10 = 0; i10 < this.f14054h; i10++) {
            this.f14053g[i10] = false;
        }
        boolean z10 = false;
        int i11 = 0;
        while (!z10) {
            i11++;
            if (i11 >= this.f14054h * 2) {
                return;
            }
            SolverVariable solverVariable = bVar.f14040a;
            if (solverVariable != null) {
                this.f14053g[solverVariable.f14019c] = true;
            }
            SolverVariable solverVariableA = bVar.a(this.f14053g);
            if (solverVariableA != null) {
                boolean[] zArr = this.f14053g;
                int i12 = solverVariableA.f14019c;
                if (zArr[i12]) {
                    return;
                } else {
                    zArr[i12] = true;
                }
            }
            if (solverVariableA != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f14055i; i14++) {
                    androidx.constraintlayout.solver.b bVar2 = this.f14051e[i14];
                    if (bVar2.f14040a.f14026j != SolverVariable.Type.UNRESTRICTED && !bVar2.f14044e && bVar2.f14043d.g(solverVariableA)) {
                        float f11 = bVar2.f14043d.f(solverVariableA);
                        if (f11 < 0.0f) {
                            float f12 = (-bVar2.f14041b) / f11;
                            if (f12 < f10) {
                                i13 = i14;
                                f10 = f12;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    androidx.constraintlayout.solver.b bVar3 = this.f14051e[i13];
                    bVar3.f14040a.f14020d = -1;
                    bVar3.f(solverVariableA);
                    SolverVariable solverVariable2 = bVar3.f14040a;
                    solverVariable2.f14020d = i13;
                    solverVariable2.d(bVar3);
                }
            } else {
                z10 = true;
            }
        }
    }

    public final void q() {
        boolean z10 = f14046p;
        p143j0.a aVar = this.f14057k;
        int i10 = 0;
        if (z10) {
            while (true) {
                androidx.constraintlayout.solver.b[] bVarArr = this.f14051e;
                if (i10 >= bVarArr.length) {
                    return;
                }
                androidx.constraintlayout.solver.b bVar = bVarArr[i10];
                if (bVar != null) {
                    aVar.f30513a.b(bVar);
                }
                this.f14051e[i10] = null;
                i10++;
            }
        } else {
            while (true) {
                androidx.constraintlayout.solver.b[] bVarArr2 = this.f14051e;
                if (i10 >= bVarArr2.length) {
                    return;
                }
                androidx.constraintlayout.solver.b bVar2 = bVarArr2[i10];
                if (bVar2 != null) {
                    aVar.f30514b.b(bVar2);
                }
                this.f14051e[i10] = null;
                i10++;
            }
        }
    }

    public final void r() {
        p143j0.a aVar;
        int i10 = 0;
        while (true) {
            aVar = this.f14057k;
            SolverVariable[] solverVariableArr = aVar.f30516d;
            if (i10 >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i10];
            if (solverVariable != null) {
                solverVariable.c();
            }
            i10++;
        }
        p143j0.b bVar = aVar.f30515c;
        SolverVariable[] solverVariableArr2 = this.f14058l;
        int length = this.f14059m;
        bVar.getClass();
        if (length > solverVariableArr2.length) {
            length = solverVariableArr2.length;
        }
        for (int i11 = 0; i11 < length; i11++) {
            SolverVariable solverVariable2 = solverVariableArr2[i11];
            int i12 = bVar.f30518b;
            Object[] objArr = bVar.f30517a;
            if (i12 < objArr.length) {
                objArr[i12] = solverVariable2;
                bVar.f30518b = i12 + 1;
            }
        }
        this.f14059m = 0;
        Arrays.fill(aVar.f30516d, (Object) null);
        this.f14047a = 0;
        d dVar = this.f14048b;
        dVar.f14063h = 0;
        dVar.f14041b = 0.0f;
        this.f14054h = 1;
        for (int i13 = 0; i13 < this.f14055i; i13++) {
            this.f14051e[i13].getClass();
        }
        q();
        this.f14055i = 0;
        if (f14046p) {
            this.f14060n = new b(this, aVar);
        } else {
            this.f14060n = new androidx.constraintlayout.solver.b(aVar);
        }
    }
}
