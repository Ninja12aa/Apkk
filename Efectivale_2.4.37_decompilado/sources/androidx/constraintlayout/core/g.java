package androidx.constraintlayout.core;

import androidx.constraintlayout.core.ArrayRow;
import io.reactivex.annotations.SchedulerSupport;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g implements ArrayRow.ArrayRowVariables {

    /* renamed from: n, reason: collision with root package name */
    private static float f1974n = 0.001f;

    /* renamed from: a, reason: collision with root package name */
    private final int f1975a = -1;

    /* renamed from: b, reason: collision with root package name */
    private int f1976b = 16;

    /* renamed from: c, reason: collision with root package name */
    private int f1977c = 16;

    /* renamed from: d, reason: collision with root package name */
    int[] f1978d = new int[16];

    /* renamed from: e, reason: collision with root package name */
    int[] f1979e = new int[16];

    /* renamed from: f, reason: collision with root package name */
    int[] f1980f = new int[16];

    /* renamed from: g, reason: collision with root package name */
    float[] f1981g = new float[16];

    /* renamed from: h, reason: collision with root package name */
    int[] f1982h = new int[16];

    /* renamed from: i, reason: collision with root package name */
    int[] f1983i = new int[16];

    /* renamed from: j, reason: collision with root package name */
    int f1984j = 0;

    /* renamed from: k, reason: collision with root package name */
    int f1985k = -1;

    /* renamed from: l, reason: collision with root package name */
    private final ArrayRow f1986l;

    /* renamed from: m, reason: collision with root package name */
    protected final b f1987m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(ArrayRow arrayRow, b bVar) {
        this.f1986l = arrayRow;
        this.f1987m = bVar;
        clear();
    }

    private void l(f fVar, int i6) {
        int[] iArr;
        int i7 = fVar.f1953f % this.f1977c;
        int[] iArr2 = this.f1978d;
        int i8 = iArr2[i7];
        if (i8 == -1) {
            iArr2[i7] = i6;
        } else {
            while (true) {
                iArr = this.f1979e;
                int i9 = iArr[i8];
                if (i9 == -1) {
                    break;
                } else {
                    i8 = i9;
                }
            }
            iArr[i8] = i6;
        }
        this.f1979e[i6] = -1;
    }

    private void m(int i6, f fVar, float f6) {
        this.f1980f[i6] = fVar.f1953f;
        this.f1981g[i6] = f6;
        this.f1982h[i6] = -1;
        this.f1983i[i6] = -1;
        fVar.a(this.f1986l);
        fVar.f1963p++;
        this.f1984j++;
    }

    private int n() {
        for (int i6 = 0; i6 < this.f1976b; i6++) {
            if (this.f1980f[i6] == -1) {
                return i6;
            }
        }
        return -1;
    }

    private void o() {
        int i6 = this.f1976b * 2;
        this.f1980f = Arrays.copyOf(this.f1980f, i6);
        this.f1981g = Arrays.copyOf(this.f1981g, i6);
        this.f1982h = Arrays.copyOf(this.f1982h, i6);
        this.f1983i = Arrays.copyOf(this.f1983i, i6);
        this.f1979e = Arrays.copyOf(this.f1979e, i6);
        for (int i7 = this.f1976b; i7 < i6; i7++) {
            this.f1980f[i7] = -1;
            this.f1979e[i7] = -1;
        }
        this.f1976b = i6;
    }

    private void q(int i6, f fVar, float f6) {
        int n6 = n();
        m(n6, fVar, f6);
        if (i6 != -1) {
            this.f1982h[n6] = i6;
            int[] iArr = this.f1983i;
            iArr[n6] = iArr[i6];
            iArr[i6] = n6;
        } else {
            this.f1982h[n6] = -1;
            if (this.f1984j > 0) {
                this.f1983i[n6] = this.f1985k;
                this.f1985k = n6;
            } else {
                this.f1983i[n6] = -1;
            }
        }
        int i7 = this.f1983i[n6];
        if (i7 != -1) {
            this.f1982h[i7] = n6;
        }
        l(fVar, n6);
    }

    private void r(f fVar) {
        int[] iArr;
        int i6;
        int i7 = fVar.f1953f;
        int i8 = i7 % this.f1977c;
        int[] iArr2 = this.f1978d;
        int i9 = iArr2[i8];
        if (i9 != -1) {
            if (this.f1980f[i9] == i7) {
                int[] iArr3 = this.f1979e;
                iArr2[i8] = iArr3[i9];
                iArr3[i9] = -1;
                return;
            }
            while (true) {
                iArr = this.f1979e;
                i6 = iArr[i9];
                if (i6 == -1 || this.f1980f[i6] == i7) {
                    break;
                } else {
                    i9 = i6;
                }
            }
            if (i6 != -1 && this.f1980f[i6] == i7) {
                iArr[i9] = iArr[i6];
                iArr[i6] = -1;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int a() {
        return this.f1984j;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public boolean b(f fVar) {
        if (p(fVar) != -1) {
            return true;
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float c(ArrayRow arrayRow, boolean z6) {
        float j6 = j(arrayRow.f1890a);
        i(arrayRow.f1890a, z6);
        g gVar = (g) arrayRow.f1894e;
        int a7 = gVar.a();
        int i6 = 0;
        int i7 = 0;
        while (i6 < a7) {
            int i8 = gVar.f1980f[i7];
            if (i8 != -1) {
                f(this.f1987m.f1937d[i8], gVar.f1981g[i7] * j6, z6);
                i6++;
            }
            i7++;
        }
        return j6;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void clear() {
        int i6 = this.f1984j;
        for (int i7 = 0; i7 < i6; i7++) {
            f e6 = e(i7);
            if (e6 != null) {
                e6.d(this.f1986l);
            }
        }
        for (int i8 = 0; i8 < this.f1976b; i8++) {
            this.f1980f[i8] = -1;
            this.f1979e[i8] = -1;
        }
        for (int i9 = 0; i9 < this.f1977c; i9++) {
            this.f1978d[i9] = -1;
        }
        this.f1984j = 0;
        this.f1985k = -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void d(f fVar, float f6) {
        float f7 = f1974n;
        if (f6 > (-f7) && f6 < f7) {
            i(fVar, true);
            return;
        }
        if (this.f1984j == 0) {
            m(0, fVar, f6);
            l(fVar, 0);
            this.f1985k = 0;
            return;
        }
        int p6 = p(fVar);
        if (p6 != -1) {
            this.f1981g[p6] = f6;
            return;
        }
        if (this.f1984j + 1 >= this.f1976b) {
            o();
        }
        int i6 = this.f1984j;
        int i7 = this.f1985k;
        int i8 = -1;
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = this.f1980f[i7];
            int i11 = fVar.f1953f;
            if (i10 == i11) {
                this.f1981g[i7] = f6;
                return;
            }
            if (i10 < i11) {
                i8 = i7;
            }
            i7 = this.f1983i[i7];
            if (i7 == -1) {
                break;
            }
        }
        q(i8, fVar, f6);
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public f e(int i6) {
        int i7 = this.f1984j;
        if (i7 == 0) {
            return null;
        }
        int i8 = this.f1985k;
        for (int i9 = 0; i9 < i7; i9++) {
            if (i9 == i6 && i8 != -1) {
                return this.f1987m.f1937d[this.f1980f[i8]];
            }
            i8 = this.f1983i[i8];
            if (i8 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void f(f fVar, float f6, boolean z6) {
        float f7 = f1974n;
        if (f6 <= (-f7) || f6 >= f7) {
            int p6 = p(fVar);
            if (p6 == -1) {
                d(fVar, f6);
                return;
            }
            float[] fArr = this.f1981g;
            float f8 = fArr[p6] + f6;
            fArr[p6] = f8;
            float f9 = f1974n;
            if (f8 > (-f9) && f8 < f9) {
                fArr[p6] = 0.0f;
                i(fVar, z6);
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void g() {
        int i6 = this.f1984j;
        int i7 = this.f1985k;
        for (int i8 = 0; i8 < i6; i8++) {
            float[] fArr = this.f1981g;
            fArr[i7] = fArr[i7] * (-1.0f);
            i7 = this.f1983i[i7];
            if (i7 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float h(int i6) {
        int i7 = this.f1984j;
        int i8 = this.f1985k;
        for (int i9 = 0; i9 < i7; i9++) {
            if (i9 == i6) {
                return this.f1981g[i8];
            }
            i8 = this.f1983i[i8];
            if (i8 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float i(f fVar, boolean z6) {
        int p6 = p(fVar);
        if (p6 == -1) {
            return 0.0f;
        }
        r(fVar);
        float f6 = this.f1981g[p6];
        if (this.f1985k == p6) {
            this.f1985k = this.f1983i[p6];
        }
        this.f1980f[p6] = -1;
        int[] iArr = this.f1982h;
        int i6 = iArr[p6];
        if (i6 != -1) {
            int[] iArr2 = this.f1983i;
            iArr2[i6] = iArr2[p6];
        }
        int i7 = this.f1983i[p6];
        if (i7 != -1) {
            iArr[i7] = iArr[p6];
        }
        this.f1984j--;
        fVar.f1963p--;
        if (z6) {
            fVar.d(this.f1986l);
        }
        return f6;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float j(f fVar) {
        int p6 = p(fVar);
        if (p6 != -1) {
            return this.f1981g[p6];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void k(float f6) {
        int i6 = this.f1984j;
        int i7 = this.f1985k;
        for (int i8 = 0; i8 < i6; i8++) {
            float[] fArr = this.f1981g;
            fArr[i7] = fArr[i7] / f6;
            i7 = this.f1983i[i7];
            if (i7 == -1) {
                return;
            }
        }
    }

    public int p(f fVar) {
        if (this.f1984j != 0 && fVar != null) {
            int i6 = fVar.f1953f;
            int i7 = this.f1978d[i6 % this.f1977c];
            if (i7 == -1) {
                return -1;
            }
            if (this.f1980f[i7] == i6) {
                return i7;
            }
            do {
                i7 = this.f1979e[i7];
                if (i7 == -1) {
                    break;
                }
            } while (this.f1980f[i7] != i6);
            if (i7 != -1 && this.f1980f[i7] == i6) {
                return i7;
            }
        }
        return -1;
    }

    public String toString() {
        String str;
        String str2;
        String str3 = hashCode() + " { ";
        int i6 = this.f1984j;
        for (int i7 = 0; i7 < i6; i7++) {
            f e6 = e(i7);
            if (e6 != null) {
                String str4 = str3 + e6 + " = " + h(i7) + " ";
                int p6 = p(e6);
                String str5 = str4 + "[p: ";
                if (this.f1982h[p6] != -1) {
                    str = str5 + this.f1987m.f1937d[this.f1980f[this.f1982h[p6]]];
                } else {
                    str = str5 + SchedulerSupport.NONE;
                }
                String str6 = str + ", n: ";
                if (this.f1983i[p6] != -1) {
                    str2 = str6 + this.f1987m.f1937d[this.f1980f[this.f1983i[p6]]];
                } else {
                    str2 = str6 + SchedulerSupport.NONE;
                }
                str3 = str2 + "]";
            }
        }
        return str3 + " }";
    }
}
