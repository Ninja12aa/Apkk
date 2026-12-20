package androidx.constraintlayout.solver;

import androidx.camera.camera2.pipe.internal.j;
import java.util.Arrays;

/* JADX INFO: compiled from: ArrayLinkedVariables.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f14031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p143j0.a f14032c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14030a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14033d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f14034e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f14035f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f14036g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14037h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14038i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14039j = false;

    public a(b bVar, p143j0.a aVar) {
        this.f14031b = bVar;
        this.f14032c = aVar;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final int a() {
        return this.f14030a;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final SolverVariable b(int i10) {
        int i11 = this.f14037h;
        for (int i12 = 0; i11 != -1 && i12 < this.f14030a; i12++) {
            if (i12 == i10) {
                return this.f14032c.f30516d[this.f14034e[i11]];
            }
            i11 = this.f14035f[i11];
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void c() {
        int i10 = this.f14037h;
        for (int i11 = 0; i10 != -1 && i11 < this.f14030a; i11++) {
            float[] fArr = this.f14036g;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f14035f[i10];
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void clear() {
        int i10 = this.f14037h;
        for (int i11 = 0; i10 != -1 && i11 < this.f14030a; i11++) {
            SolverVariable solverVariable = this.f14032c.f30516d[this.f14034e[i10]];
            if (solverVariable != null) {
                solverVariable.b(this.f14031b);
            }
            i10 = this.f14035f[i10];
        }
        this.f14037h = -1;
        this.f14038i = -1;
        this.f14039j = false;
        this.f14030a = 0;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float d(int i10) {
        int i11 = this.f14037h;
        for (int i12 = 0; i11 != -1 && i12 < this.f14030a; i12++) {
            if (i12 == i10) {
                return this.f14036g[i11];
            }
            i11 = this.f14035f[i11];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void e(SolverVariable solverVariable, float f10, boolean z10) {
        if (f10 <= -0.001f || f10 >= 0.001f) {
            int i10 = this.f14037h;
            b bVar = this.f14031b;
            if (i10 == -1) {
                this.f14037h = 0;
                this.f14036g[0] = f10;
                this.f14034e[0] = solverVariable.f14019c;
                this.f14035f[0] = -1;
                solverVariable.f14029m++;
                solverVariable.a(bVar);
                this.f14030a++;
                if (this.f14039j) {
                    return;
                }
                int i11 = this.f14038i + 1;
                this.f14038i = i11;
                int[] iArr = this.f14034e;
                if (i11 >= iArr.length) {
                    this.f14039j = true;
                    this.f14038i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f14030a; i13++) {
                int i14 = this.f14034e[i10];
                int i15 = solverVariable.f14019c;
                if (i14 == i15) {
                    float[] fArr = this.f14036g;
                    float f11 = fArr[i10] + f10;
                    if (f11 > -0.001f && f11 < 0.001f) {
                        f11 = 0.0f;
                    }
                    fArr[i10] = f11;
                    if (f11 == 0.0f) {
                        if (i10 == this.f14037h) {
                            this.f14037h = this.f14035f[i10];
                        } else {
                            int[] iArr2 = this.f14035f;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            solverVariable.b(bVar);
                        }
                        if (this.f14039j) {
                            this.f14038i = i10;
                        }
                        solverVariable.f14029m--;
                        this.f14030a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f14035f[i10];
            }
            int length = this.f14038i;
            int i16 = length + 1;
            if (this.f14039j) {
                int[] iArr3 = this.f14034e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f14034e;
            if (length >= iArr4.length && this.f14030a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f14034e;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f14034e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f14033d * 2;
                this.f14033d = i18;
                this.f14039j = false;
                this.f14038i = length - 1;
                this.f14036g = Arrays.copyOf(this.f14036g, i18);
                this.f14034e = Arrays.copyOf(this.f14034e, this.f14033d);
                this.f14035f = Arrays.copyOf(this.f14035f, this.f14033d);
            }
            this.f14034e[length] = solverVariable.f14019c;
            this.f14036g[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f14035f;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f14035f[length] = this.f14037h;
                this.f14037h = length;
            }
            solverVariable.f14029m++;
            solverVariable.a(bVar);
            this.f14030a++;
            if (!this.f14039j) {
                this.f14038i++;
            }
            int i19 = this.f14038i;
            int[] iArr8 = this.f14034e;
            if (i19 >= iArr8.length) {
                this.f14039j = true;
                this.f14038i = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float f(SolverVariable solverVariable) {
        int i10 = this.f14037h;
        for (int i11 = 0; i10 != -1 && i11 < this.f14030a; i11++) {
            if (this.f14034e[i10] == solverVariable.f14019c) {
                return this.f14036g[i10];
            }
            i10 = this.f14035f[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final boolean g(SolverVariable solverVariable) {
        int i10 = this.f14037h;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f14030a; i11++) {
            if (this.f14034e[i10] == solverVariable.f14019c) {
                return true;
            }
            i10 = this.f14035f[i10];
        }
        return false;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float h(b bVar, boolean z10) {
        float f10 = f(bVar.f14040a);
        j(bVar.f14040a, z10);
        b.a aVar = bVar.f14043d;
        int iA = aVar.a();
        for (int i10 = 0; i10 < iA; i10++) {
            SolverVariable solverVariableB = aVar.b(i10);
            e(solverVariableB, aVar.f(solverVariableB) * f10, z10);
        }
        return f10;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void i(SolverVariable solverVariable, float f10) {
        if (f10 == 0.0f) {
            j(solverVariable, true);
            return;
        }
        int i10 = this.f14037h;
        b bVar = this.f14031b;
        if (i10 == -1) {
            this.f14037h = 0;
            this.f14036g[0] = f10;
            this.f14034e[0] = solverVariable.f14019c;
            this.f14035f[0] = -1;
            solverVariable.f14029m++;
            solverVariable.a(bVar);
            this.f14030a++;
            if (this.f14039j) {
                return;
            }
            int i11 = this.f14038i + 1;
            this.f14038i = i11;
            int[] iArr = this.f14034e;
            if (i11 >= iArr.length) {
                this.f14039j = true;
                this.f14038i = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f14030a; i13++) {
            int i14 = this.f14034e[i10];
            int i15 = solverVariable.f14019c;
            if (i14 == i15) {
                this.f14036g[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f14035f[i10];
        }
        int length = this.f14038i;
        int i16 = length + 1;
        if (this.f14039j) {
            int[] iArr2 = this.f14034e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f14034e;
        if (length >= iArr3.length && this.f14030a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f14034e;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f14034e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f14033d * 2;
            this.f14033d = i18;
            this.f14039j = false;
            this.f14038i = length - 1;
            this.f14036g = Arrays.copyOf(this.f14036g, i18);
            this.f14034e = Arrays.copyOf(this.f14034e, this.f14033d);
            this.f14035f = Arrays.copyOf(this.f14035f, this.f14033d);
        }
        this.f14034e[length] = solverVariable.f14019c;
        this.f14036g[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f14035f;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f14035f[length] = this.f14037h;
            this.f14037h = length;
        }
        solverVariable.f14029m++;
        solverVariable.a(bVar);
        int i19 = this.f14030a + 1;
        this.f14030a = i19;
        if (!this.f14039j) {
            this.f14038i++;
        }
        int[] iArr7 = this.f14034e;
        if (i19 >= iArr7.length) {
            this.f14039j = true;
        }
        if (this.f14038i >= iArr7.length) {
            this.f14039j = true;
            this.f14038i = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final float j(SolverVariable solverVariable, boolean z10) {
        int i10 = this.f14037h;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f14030a) {
            if (this.f14034e[i10] == solverVariable.f14019c) {
                if (i10 == this.f14037h) {
                    this.f14037h = this.f14035f[i10];
                } else {
                    int[] iArr = this.f14035f;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    solverVariable.b(this.f14031b);
                }
                solverVariable.f14029m--;
                this.f14030a--;
                this.f14034e[i10] = -1;
                if (this.f14039j) {
                    this.f14038i = i10;
                }
                return this.f14036g[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f14035f[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b.a
    public final void k(float f10) {
        int i10 = this.f14037h;
        for (int i11 = 0; i10 != -1 && i11 < this.f14030a; i11++) {
            float[] fArr = this.f14036g;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f14035f[i10];
        }
    }

    public final String toString() {
        int i10 = this.f14037h;
        String string = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f14030a; i11++) {
            StringBuilder sbN = android.support.v4.media.session.c.n(j.l(string, " -> "));
            sbN.append(this.f14036g[i10]);
            sbN.append(" : ");
            StringBuilder sbN2 = android.support.v4.media.session.c.n(sbN.toString());
            sbN2.append(this.f14032c.f30516d[this.f14034e[i10]]);
            string = sbN2.toString();
            i10 = this.f14035f[i10];
        }
        return string;
    }
}
