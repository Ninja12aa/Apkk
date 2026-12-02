package androidx.constraintlayout.core;

import androidx.constraintlayout.core.ArrayRow;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements ArrayRow.ArrayRowVariables {

    /* renamed from: l, reason: collision with root package name */
    private static float f1922l = 0.001f;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayRow f1924b;

    /* renamed from: c, reason: collision with root package name */
    protected final b f1925c;

    /* renamed from: a, reason: collision with root package name */
    int f1923a = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f1926d = 8;

    /* renamed from: e, reason: collision with root package name */
    private f f1927e = null;

    /* renamed from: f, reason: collision with root package name */
    private int[] f1928f = new int[8];

    /* renamed from: g, reason: collision with root package name */
    private int[] f1929g = new int[8];

    /* renamed from: h, reason: collision with root package name */
    private float[] f1930h = new float[8];

    /* renamed from: i, reason: collision with root package name */
    private int f1931i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f1932j = -1;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1933k = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(ArrayRow arrayRow, b bVar) {
        this.f1924b = arrayRow;
        this.f1925c = bVar;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int a() {
        return this.f1923a;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public boolean b(f fVar) {
        int i6 = this.f1931i;
        if (i6 == -1) {
            return false;
        }
        for (int i7 = 0; i6 != -1 && i7 < this.f1923a; i7++) {
            if (this.f1928f[i6] == fVar.f1953f) {
                return true;
            }
            i6 = this.f1929g[i6];
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float c(ArrayRow arrayRow, boolean z6) {
        float j6 = j(arrayRow.f1890a);
        i(arrayRow.f1890a, z6);
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.f1894e;
        int a7 = arrayRowVariables.a();
        for (int i6 = 0; i6 < a7; i6++) {
            f e6 = arrayRowVariables.e(i6);
            f(e6, arrayRowVariables.j(e6) * j6, z6);
        }
        return j6;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final void clear() {
        int i6 = this.f1931i;
        for (int i7 = 0; i6 != -1 && i7 < this.f1923a; i7++) {
            f fVar = this.f1925c.f1937d[this.f1928f[i6]];
            if (fVar != null) {
                fVar.d(this.f1924b);
            }
            i6 = this.f1929g[i6];
        }
        this.f1931i = -1;
        this.f1932j = -1;
        this.f1933k = false;
        this.f1923a = 0;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final void d(f fVar, float f6) {
        if (f6 == 0.0f) {
            i(fVar, true);
            return;
        }
        int i6 = this.f1931i;
        if (i6 == -1) {
            this.f1931i = 0;
            this.f1930h[0] = f6;
            this.f1928f[0] = fVar.f1953f;
            this.f1929g[0] = -1;
            fVar.f1963p++;
            fVar.a(this.f1924b);
            this.f1923a++;
            if (!this.f1933k) {
                int i7 = this.f1932j + 1;
                this.f1932j = i7;
                int[] iArr = this.f1928f;
                if (i7 >= iArr.length) {
                    this.f1933k = true;
                    this.f1932j = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i8 = -1;
        for (int i9 = 0; i6 != -1 && i9 < this.f1923a; i9++) {
            int i10 = this.f1928f[i6];
            int i11 = fVar.f1953f;
            if (i10 == i11) {
                this.f1930h[i6] = f6;
                return;
            }
            if (i10 < i11) {
                i8 = i6;
            }
            i6 = this.f1929g[i6];
        }
        int i12 = this.f1932j;
        int i13 = i12 + 1;
        if (this.f1933k) {
            int[] iArr2 = this.f1928f;
            if (iArr2[i12] != -1) {
                i12 = iArr2.length;
            }
        } else {
            i12 = i13;
        }
        int[] iArr3 = this.f1928f;
        if (i12 >= iArr3.length && this.f1923a < iArr3.length) {
            int i14 = 0;
            while (true) {
                int[] iArr4 = this.f1928f;
                if (i14 >= iArr4.length) {
                    break;
                }
                if (iArr4[i14] == -1) {
                    i12 = i14;
                    break;
                }
                i14++;
            }
        }
        int[] iArr5 = this.f1928f;
        if (i12 >= iArr5.length) {
            i12 = iArr5.length;
            int i15 = this.f1926d * 2;
            this.f1926d = i15;
            this.f1933k = false;
            this.f1932j = i12 - 1;
            this.f1930h = Arrays.copyOf(this.f1930h, i15);
            this.f1928f = Arrays.copyOf(this.f1928f, this.f1926d);
            this.f1929g = Arrays.copyOf(this.f1929g, this.f1926d);
        }
        this.f1928f[i12] = fVar.f1953f;
        this.f1930h[i12] = f6;
        if (i8 != -1) {
            int[] iArr6 = this.f1929g;
            iArr6[i12] = iArr6[i8];
            iArr6[i8] = i12;
        } else {
            this.f1929g[i12] = this.f1931i;
            this.f1931i = i12;
        }
        fVar.f1963p++;
        fVar.a(this.f1924b);
        int i16 = this.f1923a + 1;
        this.f1923a = i16;
        if (!this.f1933k) {
            this.f1932j++;
        }
        int[] iArr7 = this.f1928f;
        if (i16 >= iArr7.length) {
            this.f1933k = true;
        }
        if (this.f1932j >= iArr7.length) {
            this.f1933k = true;
            this.f1932j = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public f e(int i6) {
        int i7 = this.f1931i;
        for (int i8 = 0; i7 != -1 && i8 < this.f1923a; i8++) {
            if (i8 == i6) {
                return this.f1925c.f1937d[this.f1928f[i7]];
            }
            i7 = this.f1929g[i7];
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void f(f fVar, float f6, boolean z6) {
        float f7 = f1922l;
        if (f6 <= (-f7) || f6 >= f7) {
            int i6 = this.f1931i;
            if (i6 == -1) {
                this.f1931i = 0;
                this.f1930h[0] = f6;
                this.f1928f[0] = fVar.f1953f;
                this.f1929g[0] = -1;
                fVar.f1963p++;
                fVar.a(this.f1924b);
                this.f1923a++;
                if (!this.f1933k) {
                    int i7 = this.f1932j + 1;
                    this.f1932j = i7;
                    int[] iArr = this.f1928f;
                    if (i7 >= iArr.length) {
                        this.f1933k = true;
                        this.f1932j = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i8 = -1;
            for (int i9 = 0; i6 != -1 && i9 < this.f1923a; i9++) {
                int i10 = this.f1928f[i6];
                int i11 = fVar.f1953f;
                if (i10 == i11) {
                    float[] fArr = this.f1930h;
                    float f8 = fArr[i6] + f6;
                    float f9 = f1922l;
                    if (f8 > (-f9) && f8 < f9) {
                        f8 = 0.0f;
                    }
                    fArr[i6] = f8;
                    if (f8 == 0.0f) {
                        if (i6 == this.f1931i) {
                            this.f1931i = this.f1929g[i6];
                        } else {
                            int[] iArr2 = this.f1929g;
                            iArr2[i8] = iArr2[i6];
                        }
                        if (z6) {
                            fVar.d(this.f1924b);
                        }
                        if (this.f1933k) {
                            this.f1932j = i6;
                        }
                        fVar.f1963p--;
                        this.f1923a--;
                        return;
                    }
                    return;
                }
                if (i10 < i11) {
                    i8 = i6;
                }
                i6 = this.f1929g[i6];
            }
            int i12 = this.f1932j;
            int i13 = i12 + 1;
            if (this.f1933k) {
                int[] iArr3 = this.f1928f;
                if (iArr3[i12] != -1) {
                    i12 = iArr3.length;
                }
            } else {
                i12 = i13;
            }
            int[] iArr4 = this.f1928f;
            if (i12 >= iArr4.length && this.f1923a < iArr4.length) {
                int i14 = 0;
                while (true) {
                    int[] iArr5 = this.f1928f;
                    if (i14 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i14] == -1) {
                        i12 = i14;
                        break;
                    }
                    i14++;
                }
            }
            int[] iArr6 = this.f1928f;
            if (i12 >= iArr6.length) {
                i12 = iArr6.length;
                int i15 = this.f1926d * 2;
                this.f1926d = i15;
                this.f1933k = false;
                this.f1932j = i12 - 1;
                this.f1930h = Arrays.copyOf(this.f1930h, i15);
                this.f1928f = Arrays.copyOf(this.f1928f, this.f1926d);
                this.f1929g = Arrays.copyOf(this.f1929g, this.f1926d);
            }
            this.f1928f[i12] = fVar.f1953f;
            this.f1930h[i12] = f6;
            if (i8 != -1) {
                int[] iArr7 = this.f1929g;
                iArr7[i12] = iArr7[i8];
                iArr7[i8] = i12;
            } else {
                this.f1929g[i12] = this.f1931i;
                this.f1931i = i12;
            }
            fVar.f1963p++;
            fVar.a(this.f1924b);
            this.f1923a++;
            if (!this.f1933k) {
                this.f1932j++;
            }
            int i16 = this.f1932j;
            int[] iArr8 = this.f1928f;
            if (i16 >= iArr8.length) {
                this.f1933k = true;
                this.f1932j = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void g() {
        int i6 = this.f1931i;
        for (int i7 = 0; i6 != -1 && i7 < this.f1923a; i7++) {
            float[] fArr = this.f1930h;
            fArr[i6] = fArr[i6] * (-1.0f);
            i6 = this.f1929g[i6];
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float h(int i6) {
        int i7 = this.f1931i;
        for (int i8 = 0; i7 != -1 && i8 < this.f1923a; i8++) {
            if (i8 == i6) {
                return this.f1930h[i7];
            }
            i7 = this.f1929g[i7];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final float i(f fVar, boolean z6) {
        if (this.f1927e == fVar) {
            this.f1927e = null;
        }
        int i6 = this.f1931i;
        if (i6 == -1) {
            return 0.0f;
        }
        int i7 = 0;
        int i8 = -1;
        while (i6 != -1 && i7 < this.f1923a) {
            if (this.f1928f[i6] == fVar.f1953f) {
                if (i6 == this.f1931i) {
                    this.f1931i = this.f1929g[i6];
                } else {
                    int[] iArr = this.f1929g;
                    iArr[i8] = iArr[i6];
                }
                if (z6) {
                    fVar.d(this.f1924b);
                }
                fVar.f1963p--;
                this.f1923a--;
                this.f1928f[i6] = -1;
                if (this.f1933k) {
                    this.f1932j = i6;
                }
                return this.f1930h[i6];
            }
            i7++;
            i8 = i6;
            i6 = this.f1929g[i6];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final float j(f fVar) {
        int i6 = this.f1931i;
        for (int i7 = 0; i6 != -1 && i7 < this.f1923a; i7++) {
            if (this.f1928f[i6] == fVar.f1953f) {
                return this.f1930h[i6];
            }
            i6 = this.f1929g[i6];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void k(float f6) {
        int i6 = this.f1931i;
        for (int i7 = 0; i6 != -1 && i7 < this.f1923a; i7++) {
            float[] fArr = this.f1930h;
            fArr[i6] = fArr[i6] / f6;
            i6 = this.f1929g[i6];
        }
    }

    public String toString() {
        int i6 = this.f1931i;
        String str = "";
        for (int i7 = 0; i6 != -1 && i7 < this.f1923a; i7++) {
            str = ((str + " -> ") + this.f1930h[i6] + " : ") + this.f1925c.f1937d[this.f1928f[i6]];
            i6 = this.f1929g[i6];
        }
        return str;
    }
}
