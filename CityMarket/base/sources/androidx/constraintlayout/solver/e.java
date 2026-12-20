package androidx.constraintlayout.solver;

import androidx.camera.camera2.pipe.internal.j;
import java.util.Arrays;

/* JADX INFO: compiled from: SolverVariableValues.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14067a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f14068b = new int[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f14069c = new int[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f14070d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f14071e = new float[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f14072f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f14073g = new int[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14074h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14075i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f14076j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p143j0.a f14077k;

    public e(b bVar, p143j0.a aVar) {
        this.f14076j = bVar;
        this.f14077k = aVar;
        clear();
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final int a() {
        return this.f14074h;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final SolverVariable b(int i10) {
        int i11 = this.f14074h;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f14075i;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f14077k.f30516d[this.f14070d[i12]];
            }
            i12 = this.f14073g[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void c() {
        int i10 = this.f14074h;
        int i11 = this.f14075i;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f14071e;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f14073g[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void clear() {
        int i10 = this.f14074h;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable solverVariableB = b(i11);
            if (solverVariableB != null) {
                solverVariableB.b(this.f14076j);
            }
        }
        for (int i12 = 0; i12 < this.f14067a; i12++) {
            this.f14070d[i12] = -1;
            this.f14069c[i12] = -1;
        }
        for (int i13 = 0; i13 < 16; i13++) {
            this.f14068b[i13] = -1;
        }
        this.f14074h = 0;
        this.f14075i = -1;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float d(int i10) {
        int i11 = this.f14074h;
        int i12 = this.f14075i;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f14071e[i12];
            }
            i12 = this.f14073g[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void e(SolverVariable solverVariable, float f10, boolean z10) {
        if (f10 <= -0.001f || f10 >= 0.001f) {
            int iN = n(solverVariable);
            if (iN == -1) {
                i(solverVariable, f10);
                return;
            }
            float[] fArr = this.f14071e;
            float f11 = fArr[iN] + f10;
            fArr[iN] = f11;
            if (f11 <= -0.001f || f11 >= 0.001f) {
                return;
            }
            fArr[iN] = 0.0f;
            j(solverVariable, z10);
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float f(SolverVariable solverVariable) {
        int iN = n(solverVariable);
        if (iN != -1) {
            return this.f14071e[iN];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final boolean g(SolverVariable solverVariable) {
        return n(solverVariable) != -1;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float h(b bVar, boolean z10) {
        float f10 = f(bVar.f14040a);
        j(bVar.f14040a, z10);
        e eVar = (e) bVar.f14043d;
        int i10 = eVar.f14074h;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int i13 = eVar.f14070d[i12];
            if (i13 != -1) {
                e(this.f14077k.f30516d[i13], eVar.f14071e[i12] * f10, z10);
                i11++;
            }
            i12++;
        }
        return f10;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void i(SolverVariable solverVariable, float f10) {
        if (f10 > -0.001f && f10 < 0.001f) {
            j(solverVariable, true);
            return;
        }
        int i10 = 0;
        if (this.f14074h == 0) {
            m(0, solverVariable, f10);
            l(solverVariable, 0);
            this.f14075i = 0;
            return;
        }
        int iN = n(solverVariable);
        if (iN != -1) {
            this.f14071e[iN] = f10;
            return;
        }
        int i11 = this.f14074h + 1;
        int i12 = this.f14067a;
        if (i11 >= i12) {
            int i13 = i12 * 2;
            this.f14070d = Arrays.copyOf(this.f14070d, i13);
            this.f14071e = Arrays.copyOf(this.f14071e, i13);
            this.f14072f = Arrays.copyOf(this.f14072f, i13);
            this.f14073g = Arrays.copyOf(this.f14073g, i13);
            this.f14069c = Arrays.copyOf(this.f14069c, i13);
            for (int i14 = this.f14067a; i14 < i13; i14++) {
                this.f14070d[i14] = -1;
                this.f14069c[i14] = -1;
            }
            this.f14067a = i13;
        }
        int i15 = this.f14074h;
        int i16 = this.f14075i;
        int i17 = -1;
        for (int i18 = 0; i18 < i15; i18++) {
            int i19 = this.f14070d[i16];
            int i20 = solverVariable.f14019c;
            if (i19 == i20) {
                this.f14071e[i16] = f10;
                return;
            }
            if (i19 < i20) {
                i17 = i16;
            }
            i16 = this.f14073g[i16];
            if (i16 == -1) {
                break;
            }
        }
        while (true) {
            if (i10 >= this.f14067a) {
                i10 = -1;
                break;
            } else if (this.f14070d[i10] == -1) {
                break;
            } else {
                i10++;
            }
        }
        m(i10, solverVariable, f10);
        if (i17 != -1) {
            this.f14072f[i10] = i17;
            int[] iArr = this.f14073g;
            iArr[i10] = iArr[i17];
            iArr[i17] = i10;
        } else {
            this.f14072f[i10] = -1;
            if (this.f14074h > 0) {
                this.f14073g[i10] = this.f14075i;
                this.f14075i = i10;
            } else {
                this.f14073g[i10] = -1;
            }
        }
        int i21 = this.f14073g[i10];
        if (i21 != -1) {
            this.f14072f[i21] = i10;
        }
        l(solverVariable, i10);
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float j(SolverVariable solverVariable, boolean z10) {
        int[] iArr;
        int i10;
        int iN = n(solverVariable);
        if (iN == -1) {
            return 0.0f;
        }
        int i11 = solverVariable.f14019c;
        int i12 = i11 % 16;
        int[] iArr2 = this.f14068b;
        int i13 = iArr2[i12];
        if (i13 != -1) {
            if (this.f14070d[i13] == i11) {
                int[] iArr3 = this.f14069c;
                iArr2[i12] = iArr3[i13];
                iArr3[i13] = -1;
            } else {
                while (true) {
                    iArr = this.f14069c;
                    i10 = iArr[i13];
                    if (i10 == -1 || this.f14070d[i10] == i11) {
                        break;
                    }
                    i13 = i10;
                }
                if (i10 != -1 && this.f14070d[i10] == i11) {
                    iArr[i13] = iArr[i10];
                    iArr[i10] = -1;
                }
            }
        }
        float f10 = this.f14071e[iN];
        if (this.f14075i == iN) {
            this.f14075i = this.f14073g[iN];
        }
        this.f14070d[iN] = -1;
        int[] iArr4 = this.f14072f;
        int i14 = iArr4[iN];
        if (i14 != -1) {
            int[] iArr5 = this.f14073g;
            iArr5[i14] = iArr5[iN];
        }
        int i15 = this.f14073g[iN];
        if (i15 != -1) {
            iArr4[i15] = iArr4[iN];
        }
        this.f14074h--;
        solverVariable.f14029m--;
        if (z10) {
            solverVariable.b(this.f14076j);
        }
        return f10;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void k(float f10) {
        int i10 = this.f14074h;
        int i11 = this.f14075i;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f14071e;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f14073g[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public final void l(SolverVariable solverVariable, int i10) {
        int[] iArr;
        int i11 = solverVariable.f14019c % 16;
        int[] iArr2 = this.f14068b;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f14069c;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f14069c[i10] = -1;
    }

    public final void m(int i10, SolverVariable solverVariable, float f10) {
        this.f14070d[i10] = solverVariable.f14019c;
        this.f14071e[i10] = f10;
        this.f14072f[i10] = -1;
        this.f14073g[i10] = -1;
        solverVariable.a(this.f14076j);
        solverVariable.f14029m++;
        this.f14074h++;
    }

    public final int n(SolverVariable solverVariable) {
        if (this.f14074h == 0) {
            return -1;
        }
        int i10 = solverVariable.f14019c;
        int i11 = this.f14068b[i10 % 16];
        if (i11 == -1) {
            return -1;
        }
        if (this.f14070d[i11] == i10) {
            return i11;
        }
        do {
            i11 = this.f14069c[i11];
            if (i11 == -1) {
                break;
            }
        } while (this.f14070d[i11] != i10);
        if (i11 != -1 && this.f14070d[i11] == i10) {
            return i11;
        }
        return -1;
    }

    public final String toString() {
        String strL;
        String strL2;
        String strL3 = hashCode() + " { ";
        int i10 = this.f14074h;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable solverVariableB = b(i11);
            if (solverVariableB != null) {
                String str = strL3 + solverVariableB + " = " + d(i11) + " ";
                int iN = n(solverVariableB);
                String strL4 = j.l(str, "[p: ");
                int i12 = this.f14072f[iN];
                p143j0.a aVar = this.f14077k;
                if (i12 != -1) {
                    StringBuilder sbN = android.support.v4.media.session.c.n(strL4);
                    sbN.append(aVar.f30516d[this.f14070d[this.f14072f[iN]]]);
                    strL = sbN.toString();
                } else {
                    strL = j.l(strL4, "none");
                }
                String strL5 = j.l(strL, ", n: ");
                if (this.f14073g[iN] != -1) {
                    StringBuilder sbN2 = android.support.v4.media.session.c.n(strL5);
                    sbN2.append(aVar.f30516d[this.f14070d[this.f14073g[iN]]]);
                    strL2 = sbN2.toString();
                } else {
                    strL2 = j.l(strL5, "none");
                }
                strL3 = j.l(strL2, "]");
            }
        }
        return j.l(strL3, " }");
    }
}
