package androidx.constraintlayout.solver;

import androidx.camera.camera2.pipe.internal.j;
import java.util.ArrayList;

/* JADX INFO: compiled from: ArrayRow.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements c.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f14043d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SolverVariable f14040a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f14041b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<SolverVariable> f14042c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14044e = false;

    /* JADX INFO: compiled from: ArrayRow.java */
    public interface a {
        int a();

        SolverVariable b(int i10);

        void c();

        void clear();

        float d(int i10);

        void e(SolverVariable solverVariable, float f10, boolean z10);

        float f(SolverVariable solverVariable);

        boolean g(SolverVariable solverVariable);

        float h(b bVar, boolean z10);

        void i(SolverVariable solverVariable, float f10);

        float j(SolverVariable solverVariable, boolean z10);

        void k(float f10);
    }

    public b() {
    }

    public b(p143j0.a aVar) {
        this.f14043d = new androidx.constraintlayout.solver.a(this, aVar);
    }

    @Override // androidx.constraintlayout.solver.c.a
    public SolverVariable a(boolean[] zArr) {
        return e(zArr, null);
    }

    public final void b(c cVar, int i10) {
        this.f14043d.i(cVar.i(i10, "ep"), 1.0f);
        this.f14043d.i(cVar.i(i10, "em"), -1.0f);
    }

    public final void c(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f14041b = i10;
        }
        if (z10) {
            this.f14043d.i(solverVariable, 1.0f);
            this.f14043d.i(solverVariable2, -1.0f);
            this.f14043d.i(solverVariable3, -1.0f);
        } else {
            this.f14043d.i(solverVariable, -1.0f);
            this.f14043d.i(solverVariable2, 1.0f);
            this.f14043d.i(solverVariable3, 1.0f);
        }
    }

    public final void d(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f14041b = i10;
        }
        if (z10) {
            this.f14043d.i(solverVariable, 1.0f);
            this.f14043d.i(solverVariable2, -1.0f);
            this.f14043d.i(solverVariable3, 1.0f);
        } else {
            this.f14043d.i(solverVariable, -1.0f);
            this.f14043d.i(solverVariable2, 1.0f);
            this.f14043d.i(solverVariable3, -1.0f);
        }
    }

    public final SolverVariable e(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int iA = this.f14043d.a();
        SolverVariable solverVariable2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iA; i10++) {
            float fD = this.f14043d.d(i10);
            if (fD < 0.0f) {
                SolverVariable solverVariableB = this.f14043d.b(i10);
                if ((zArr == null || !zArr[solverVariableB.f14019c]) && solverVariableB != solverVariable && (((type = solverVariableB.f14026j) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && fD < f10)) {
                    f10 = fD;
                    solverVariable2 = solverVariableB;
                }
            }
        }
        return solverVariable2;
    }

    public final void f(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f14040a;
        if (solverVariable2 != null) {
            this.f14043d.i(solverVariable2, -1.0f);
            this.f14040a = null;
        }
        float fJ = this.f14043d.j(solverVariable, true) * (-1.0f);
        this.f14040a = solverVariable;
        if (fJ == 1.0f) {
            return;
        }
        this.f14041b /= fJ;
        this.f14043d.k(fJ);
    }

    public final void g(SolverVariable solverVariable, boolean z10) {
        if (solverVariable.f14023g) {
            float f10 = this.f14043d.f(solverVariable);
            this.f14041b = (solverVariable.f14022f * f10) + this.f14041b;
            this.f14043d.j(solverVariable, z10);
            if (z10) {
                solverVariable.b(this);
            }
        }
    }

    public void h(b bVar, boolean z10) {
        float fH = this.f14043d.h(bVar, z10);
        this.f14041b = (bVar.f14041b * fH) + this.f14041b;
        if (z10) {
            bVar.f14040a.b(this);
        }
    }

    public String toString() {
        boolean z10;
        String strL = j.l(this.f14040a == null ? "0" : "" + this.f14040a, " = ");
        if (this.f14041b != 0.0f) {
            StringBuilder sbN = android.support.v4.media.session.c.n(strL);
            sbN.append(this.f14041b);
            strL = sbN.toString();
            z10 = true;
        } else {
            z10 = false;
        }
        int iA = this.f14043d.a();
        for (int i10 = 0; i10 < iA; i10++) {
            SolverVariable solverVariableB = this.f14043d.b(i10);
            if (solverVariableB != null) {
                float fD = this.f14043d.d(i10);
                if (fD != 0.0f) {
                    String string = solverVariableB.toString();
                    if (z10) {
                        if (fD > 0.0f) {
                            strL = j.l(strL, " + ");
                        } else {
                            strL = j.l(strL, " - ");
                            fD *= -1.0f;
                        }
                    } else if (fD < 0.0f) {
                        strL = j.l(strL, "- ");
                        fD *= -1.0f;
                    }
                    strL = fD == 1.0f ? j.l(strL, string) : strL + fD + " " + string;
                    z10 = true;
                }
            }
        }
        return !z10 ? j.l(strL, "0.0") : strL;
    }
}
