package androidx.constraintlayout.solver;

import B.l;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: PriorityGoalRow.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends androidx.constraintlayout.solver.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SolverVariable[] f14061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SolverVariable[] f14062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f14064i;

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    public class a implements Comparator<SolverVariable> {
        public a(d dVar) {
        }

        @Override // java.util.Comparator
        public final int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
            return solverVariable.f14019c - solverVariable2.f14019c;
        }
    }

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    public class b implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SolverVariable f14065a;

        public b(d dVar) {
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f14065a.f14019c - ((SolverVariable) obj).f14019c;
        }

        public final String toString() {
            String string = "[ ";
            if (this.f14065a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    StringBuilder sbN = android.support.v4.media.session.c.n(string);
                    sbN.append(this.f14065a.f14025i[i10]);
                    sbN.append(" ");
                    string = sbN.toString();
                }
            }
            StringBuilder sbL = l.l(string, "] ");
            sbL.append(this.f14065a);
            return sbL.toString();
        }
    }

    public d(p143j0.a aVar) {
        super(aVar);
        this.f14061f = new SolverVariable[128];
        this.f14062g = new SolverVariable[128];
        this.f14063h = 0;
        this.f14064i = new b(this);
    }

    @Override // androidx.constraintlayout.solver.b, androidx.constraintlayout.solver.c.a
    public final SolverVariable a(boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f14063h; i11++) {
            SolverVariable[] solverVariableArr = this.f14061f;
            SolverVariable solverVariable = solverVariableArr[i11];
            if (!zArr[solverVariable.f14019c]) {
                b bVar = this.f14064i;
                bVar.f14065a = solverVariable;
                int i12 = 8;
                if (i10 != -1) {
                    SolverVariable solverVariable2 = solverVariableArr[i10];
                    while (i12 >= 0) {
                        float f10 = solverVariable2.f14025i[i12];
                        float f11 = bVar.f14065a.f14025i[i12];
                        if (f11 != f10) {
                            if (f11 >= f10) {
                                break;
                            }
                            i10 = i11;
                            break;
                            break;
                        }
                        i12--;
                    }
                } else {
                    while (i12 >= 0) {
                        float f12 = bVar.f14065a.f14025i[i12];
                        if (f12 > 0.0f) {
                            break;
                        }
                        if (f12 < 0.0f) {
                            i10 = i11;
                            break;
                        }
                        i12--;
                    }
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f14061f[i10];
    }

    @Override // androidx.constraintlayout.solver.b
    public final void h(androidx.constraintlayout.solver.b bVar, boolean z10) {
        SolverVariable solverVariable = bVar.f14040a;
        if (solverVariable == null) {
            return;
        }
        androidx.constraintlayout.solver.b.a aVar = bVar.f14043d;
        int iA = aVar.a();
        for (int i10 = 0; i10 < iA; i10++) {
            SolverVariable solverVariableB = aVar.b(i10);
            float fD = aVar.d(i10);
            b bVar2 = this.f14064i;
            bVar2.f14065a = solverVariableB;
            boolean z11 = solverVariableB.f14017a;
            float[] fArr = solverVariable.f14025i;
            if (z11) {
                boolean z12 = true;
                for (int i11 = 0; i11 < 9; i11++) {
                    float[] fArr2 = bVar2.f14065a.f14025i;
                    float f10 = (fArr[i11] * fD) + fArr2[i11];
                    fArr2[i11] = f10;
                    if (Math.abs(f10) < 1.0E-4f) {
                        bVar2.f14065a.f14025i[i11] = 0.0f;
                    } else {
                        z12 = false;
                    }
                }
                if (z12) {
                    d.this.j(bVar2.f14065a);
                }
            } else {
                for (int i12 = 0; i12 < 9; i12++) {
                    float f11 = fArr[i12];
                    if (f11 != 0.0f) {
                        float f12 = f11 * fD;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        bVar2.f14065a.f14025i[i12] = f12;
                    } else {
                        bVar2.f14065a.f14025i[i12] = 0.0f;
                    }
                }
                i(solverVariableB);
            }
            this.f14041b = (bVar.f14041b * fD) + this.f14041b;
        }
        j(solverVariable);
    }

    public final void i(SolverVariable solverVariable) {
        int i10;
        int i11 = this.f14063h + 1;
        SolverVariable[] solverVariableArr = this.f14061f;
        if (i11 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.f14061f = solverVariableArr2;
            this.f14062g = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f14061f;
        int i12 = this.f14063h;
        solverVariableArr3[i12] = solverVariable;
        int i13 = i12 + 1;
        this.f14063h = i13;
        if (i13 > 1 && solverVariableArr3[i12].f14019c > solverVariable.f14019c) {
            int i14 = 0;
            while (true) {
                i10 = this.f14063h;
                if (i14 >= i10) {
                    break;
                }
                this.f14062g[i14] = this.f14061f[i14];
                i14++;
            }
            Arrays.sort(this.f14062g, 0, i10, new a(this));
            for (int i15 = 0; i15 < this.f14063h; i15++) {
                this.f14061f[i15] = this.f14062g[i15];
            }
        }
        solverVariable.f14017a = true;
        solverVariable.a(this);
    }

    public final void j(SolverVariable solverVariable) {
        int i10 = 0;
        while (i10 < this.f14063h) {
            if (this.f14061f[i10] == solverVariable) {
                while (true) {
                    int i11 = this.f14063h;
                    if (i10 >= i11 - 1) {
                        this.f14063h = i11 - 1;
                        solverVariable.f14017a = false;
                        return;
                    } else {
                        SolverVariable[] solverVariableArr = this.f14061f;
                        int i12 = i10 + 1;
                        solverVariableArr[i10] = solverVariableArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.b
    public final String toString() {
        String str = " goal -> (" + this.f14041b + ") : ";
        for (int i10 = 0; i10 < this.f14063h; i10++) {
            SolverVariable solverVariable = this.f14061f[i10];
            b bVar = this.f14064i;
            bVar.f14065a = solverVariable;
            str = str + bVar + " ";
        }
        return str;
    }
}
