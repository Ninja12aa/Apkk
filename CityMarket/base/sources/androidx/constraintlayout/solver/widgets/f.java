package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;

/* JADX INFO: compiled from: Guideline.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends ConstraintWidget {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f14275e0 = -1.0f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f14276f0 = -1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f14277g0 = -1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ConstraintAnchor f14278h0 = this.f14141z;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f14279i0 = 0;

    /* JADX INFO: compiled from: Guideline.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14280a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f14280a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14280a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14280a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14280a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14280a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14280a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14280a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14280a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14280a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public f() {
        this.f14093H.clear();
        this.f14093H.add(this.f14278h0);
        int length = this.f14092G.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f14092G[i10] = this.f14278h0;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void B(androidx.constraintlayout.solver.c cVar) {
        if (this.f14096K == null) {
            return;
        }
        ConstraintAnchor constraintAnchor = this.f14278h0;
        cVar.getClass();
        int iM = androidx.constraintlayout.solver.c.m(constraintAnchor);
        if (this.f14279i0 == 1) {
            this.f14101P = iM;
            this.f14102Q = 0;
            w(this.f14096K.j());
            z(0);
            return;
        }
        this.f14101P = 0;
        this.f14102Q = iM;
        z(this.f14096K.m());
        w(0);
    }

    public final void C(int i10) {
        if (this.f14279i0 == i10) {
            return;
        }
        this.f14279i0 = i10;
        ArrayList<ConstraintAnchor> arrayList = this.f14093H;
        arrayList.clear();
        if (this.f14279i0 == 1) {
            this.f14278h0 = this.f14140y;
        } else {
            this.f14278h0 = this.f14141z;
        }
        arrayList.add(this.f14278h0);
        ConstraintAnchor[] constraintAnchorArr = this.f14092G;
        int length = constraintAnchorArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            constraintAnchorArr[i11] = this.f14278h0;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void b(androidx.constraintlayout.solver.c cVar) {
        d dVar = (d) this.f14096K;
        if (dVar == null) {
            return;
        }
        ConstraintAnchor constraintAnchorH = dVar.h(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorH2 = dVar.h(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget constraintWidget = this.f14096K;
        boolean z10 = constraintWidget != null && constraintWidget.f14095J[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (this.f14279i0 == 0) {
            constraintAnchorH = dVar.h(ConstraintAnchor.Type.TOP);
            constraintAnchorH2 = dVar.h(ConstraintAnchor.Type.BOTTOM);
            ConstraintWidget constraintWidget2 = this.f14096K;
            z10 = constraintWidget2 != null && constraintWidget2.f14095J[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.f14276f0 != -1) {
            SolverVariable solverVariableJ = cVar.j(this.f14278h0);
            cVar.e(solverVariableJ, cVar.j(constraintAnchorH), this.f14276f0, 8);
            if (z10) {
                cVar.f(cVar.j(constraintAnchorH2), solverVariableJ, 0, 5);
                return;
            }
            return;
        }
        if (this.f14277g0 != -1) {
            SolverVariable solverVariableJ2 = cVar.j(this.f14278h0);
            SolverVariable solverVariableJ3 = cVar.j(constraintAnchorH2);
            cVar.e(solverVariableJ2, solverVariableJ3, -this.f14277g0, 8);
            if (z10) {
                cVar.f(solverVariableJ2, cVar.j(constraintAnchorH), 0, 5);
                cVar.f(solverVariableJ3, solverVariableJ2, 0, 5);
                return;
            }
            return;
        }
        if (this.f14275e0 != -1.0f) {
            SolverVariable solverVariableJ4 = cVar.j(this.f14278h0);
            SolverVariable solverVariableJ5 = cVar.j(constraintAnchorH2);
            float f10 = this.f14275e0;
            androidx.constraintlayout.solver.b bVarK = cVar.k();
            bVarK.f14043d.i(solverVariableJ4, -1.0f);
            bVarK.f14043d.i(solverVariableJ5, f10);
            cVar.c(bVarK);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean c() {
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final ConstraintAnchor h(ConstraintAnchor.Type type) {
        switch (a.f14280a[type.ordinal()]) {
            case 1:
            case 2:
                if (this.f14279i0 == 1) {
                    return this.f14278h0;
                }
                break;
            case 3:
            case 4:
                if (this.f14279i0 == 0) {
                    return this.f14278h0;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(type.name());
    }
}
