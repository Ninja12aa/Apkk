package androidx.constraintlayout.solver.widgets;

import androidx.camera.camera2.pipe.internal.j;
import androidx.constraintlayout.solver.SolverVariable;

/* JADX INFO: compiled from: Barrier.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends p159k0.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f14144g0 = 0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f14145h0 = true;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f14146i0 = 0;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void b(androidx.constraintlayout.solver.c cVar) {
        boolean z10;
        int i10;
        int i11;
        ConstraintAnchor[] constraintAnchorArr = this.f14092G;
        ConstraintAnchor constraintAnchor = this.f14140y;
        constraintAnchorArr[0] = constraintAnchor;
        ConstraintAnchor constraintAnchor2 = this.f14141z;
        int i12 = 2;
        constraintAnchorArr[2] = constraintAnchor2;
        ConstraintAnchor constraintAnchor3 = this.f14086A;
        constraintAnchorArr[1] = constraintAnchor3;
        ConstraintAnchor constraintAnchor4 = this.f14087B;
        constraintAnchorArr[3] = constraintAnchor4;
        for (ConstraintAnchor constraintAnchor5 : constraintAnchorArr) {
            constraintAnchor5.f14084g = cVar.j(constraintAnchor5);
        }
        int i13 = this.f14144g0;
        if (i13 < 0 || i13 >= 4) {
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr[i13];
        int i14 = 0;
        while (true) {
            if (i14 >= this.f31001f0) {
                z10 = false;
                break;
            }
            ConstraintWidget constraintWidget = this.f31000e0[i14];
            if ((this.f14145h0 || constraintWidget.c()) && ((((i11 = this.f14144g0) == 0 || i11 == 1) && constraintWidget.f14095J[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f14140y.f14081d != null && constraintWidget.f14086A.f14081d != null) || ((i11 == 2 || i11 == 3) && constraintWidget.f14095J[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f14141z.f14081d != null && constraintWidget.f14087B.f14081d != null))) {
                z10 = true;
                break;
            }
            i14++;
        }
        boolean z11 = constraintAnchor.e() || constraintAnchor3.e();
        boolean z12 = constraintAnchor2.e() || constraintAnchor4.e();
        int i15 = (z10 || !(((i10 = this.f14144g0) == 0 && z11) || ((i10 == 2 && z12) || ((i10 == 1 && z11) || (i10 == 3 && z12))))) ? 4 : 5;
        int i16 = 0;
        while (i16 < this.f31001f0) {
            ConstraintWidget constraintWidget2 = this.f31000e0[i16];
            if (this.f14145h0 || constraintWidget2.c()) {
                SolverVariable solverVariableJ = cVar.j(constraintWidget2.f14092G[this.f14144g0]);
                int i17 = this.f14144g0;
                ConstraintAnchor constraintAnchor7 = constraintWidget2.f14092G[i17];
                constraintAnchor7.f14084g = solverVariableJ;
                ConstraintAnchor constraintAnchor8 = constraintAnchor7.f14081d;
                int i18 = (constraintAnchor8 == null || constraintAnchor8.f14079b != this) ? 0 : constraintAnchor7.f14082e;
                if (i17 == 0 || i17 == i12) {
                    SolverVariable solverVariable = constraintAnchor6.f14084g;
                    int i19 = this.f14146i0 - i18;
                    androidx.constraintlayout.solver.b bVarK = cVar.k();
                    SolverVariable solverVariableL = cVar.l();
                    solverVariableL.f14021e = 0;
                    bVarK.d(solverVariable, solverVariableJ, solverVariableL, i19);
                    cVar.c(bVarK);
                } else {
                    SolverVariable solverVariable2 = constraintAnchor6.f14084g;
                    int i20 = this.f14146i0 + i18;
                    androidx.constraintlayout.solver.b bVarK2 = cVar.k();
                    SolverVariable solverVariableL2 = cVar.l();
                    solverVariableL2.f14021e = 0;
                    bVarK2.c(solverVariable2, solverVariableJ, solverVariableL2, i20);
                    cVar.c(bVarK2);
                }
                cVar.e(constraintAnchor6.f14084g, solverVariableJ, this.f14146i0 + i18, i15);
            }
            i16++;
            i12 = 2;
        }
        int i21 = this.f14144g0;
        if (i21 == 0) {
            cVar.e(constraintAnchor3.f14084g, constraintAnchor.f14084g, 0, 8);
            cVar.e(constraintAnchor.f14084g, this.f14096K.f14086A.f14084g, 0, 4);
            cVar.e(constraintAnchor.f14084g, this.f14096K.f14140y.f14084g, 0, 0);
            return;
        }
        if (i21 == 1) {
            cVar.e(constraintAnchor.f14084g, constraintAnchor3.f14084g, 0, 8);
            cVar.e(constraintAnchor.f14084g, this.f14096K.f14140y.f14084g, 0, 4);
            cVar.e(constraintAnchor.f14084g, this.f14096K.f14086A.f14084g, 0, 0);
        } else if (i21 == 2) {
            cVar.e(constraintAnchor4.f14084g, constraintAnchor2.f14084g, 0, 8);
            cVar.e(constraintAnchor2.f14084g, this.f14096K.f14087B.f14084g, 0, 4);
            cVar.e(constraintAnchor2.f14084g, this.f14096K.f14141z.f14084g, 0, 0);
        } else if (i21 == 3) {
            cVar.e(constraintAnchor2.f14084g, constraintAnchor4.f14084g, 0, 8);
            cVar.e(constraintAnchor2.f14084g, this.f14096K.f14141z.f14084g, 0, 4);
            cVar.e(constraintAnchor2.f14084g, this.f14096K.f14087B.f14084g, 0, 0);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean c() {
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final String toString() {
        String strH = p246p8.a.h(this.f14110Y, " {", new StringBuilder("[Barrier] "));
        for (int i10 = 0; i10 < this.f31001f0; i10++) {
            ConstraintWidget constraintWidget = this.f31000e0[i10];
            if (i10 > 0) {
                strH = j.l(strH, ", ");
            }
            StringBuilder sbN = android.support.v4.media.session.c.n(strH);
            sbN.append(constraintWidget.f14110Y);
            strH = sbN.toString();
        }
        return j.l(strH, "}");
    }
}
