package androidx.constraintlayout.core;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.f;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ArrayRow implements LinearSystem.Row {

    /* renamed from: e, reason: collision with root package name */
    public ArrayRowVariables f1894e;

    /* renamed from: a, reason: collision with root package name */
    f f1890a = null;

    /* renamed from: b, reason: collision with root package name */
    float f1891b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    boolean f1892c = false;

    /* renamed from: d, reason: collision with root package name */
    ArrayList f1893d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    boolean f1895f = false;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface ArrayRowVariables {
        int a();

        boolean b(f fVar);

        float c(ArrayRow arrayRow, boolean z6);

        void clear();

        void d(f fVar, float f6);

        f e(int i6);

        void f(f fVar, float f6, boolean z6);

        void g();

        float h(int i6);

        float i(f fVar, boolean z6);

        float j(f fVar);

        void k(float f6);
    }

    public ArrayRow() {
    }

    private boolean u(f fVar, LinearSystem linearSystem) {
        if (fVar.f1963p <= 1) {
            return true;
        }
        return false;
    }

    private f w(boolean[] zArr, f fVar) {
        f.a aVar;
        int a7 = this.f1894e.a();
        f fVar2 = null;
        float f6 = 0.0f;
        for (int i6 = 0; i6 < a7; i6++) {
            float h6 = this.f1894e.h(i6);
            if (h6 < 0.0f) {
                f e6 = this.f1894e.e(i6);
                if ((zArr == null || !zArr[e6.f1953f]) && e6 != fVar && (((aVar = e6.f1960m) == f.a.SLACK || aVar == f.a.ERROR) && h6 < f6)) {
                    f6 = h6;
                    fVar2 = e6;
                }
            }
        }
        return fVar2;
    }

    public void A(LinearSystem linearSystem, f fVar, boolean z6) {
        if (fVar != null && fVar.f1957j) {
            this.f1891b += fVar.f1956i * this.f1894e.j(fVar);
            this.f1894e.i(fVar, z6);
            if (z6) {
                fVar.d(this);
            }
            if (LinearSystem.f1898t && this.f1894e.a() == 0) {
                this.f1895f = true;
                linearSystem.f1904a = true;
            }
        }
    }

    public void B(LinearSystem linearSystem, ArrayRow arrayRow, boolean z6) {
        this.f1891b += arrayRow.f1891b * this.f1894e.c(arrayRow, z6);
        if (z6) {
            arrayRow.f1890a.d(this);
        }
        if (LinearSystem.f1898t && this.f1890a != null && this.f1894e.a() == 0) {
            this.f1895f = true;
            linearSystem.f1904a = true;
        }
    }

    public void C(LinearSystem linearSystem, f fVar, boolean z6) {
        if (fVar != null && fVar.f1964q) {
            float j6 = this.f1894e.j(fVar);
            this.f1891b += fVar.f1966s * j6;
            this.f1894e.i(fVar, z6);
            if (z6) {
                fVar.d(this);
            }
            this.f1894e.f(linearSystem.f1917n.f1937d[fVar.f1965r], j6, z6);
            if (LinearSystem.f1898t && this.f1894e.a() == 0) {
                this.f1895f = true;
                linearSystem.f1904a = true;
            }
        }
    }

    public void D(LinearSystem linearSystem) {
        if (linearSystem.f1910g.length != 0) {
            boolean z6 = false;
            while (!z6) {
                int a7 = this.f1894e.a();
                for (int i6 = 0; i6 < a7; i6++) {
                    f e6 = this.f1894e.e(i6);
                    if (e6.f1954g != -1 || e6.f1957j || e6.f1964q) {
                        this.f1893d.add(e6);
                    }
                }
                int size = this.f1893d.size();
                if (size > 0) {
                    for (int i7 = 0; i7 < size; i7++) {
                        f fVar = (f) this.f1893d.get(i7);
                        if (fVar.f1957j) {
                            A(linearSystem, fVar, true);
                        } else if (fVar.f1964q) {
                            C(linearSystem, fVar, true);
                        } else {
                            B(linearSystem, linearSystem.f1910g[fVar.f1954g], true);
                        }
                    }
                    this.f1893d.clear();
                } else {
                    z6 = true;
                }
            }
            if (LinearSystem.f1898t && this.f1890a != null && this.f1894e.a() == 0) {
                this.f1895f = true;
                linearSystem.f1904a = true;
            }
        }
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void a(LinearSystem.Row row) {
        if (row instanceof ArrayRow) {
            ArrayRow arrayRow = (ArrayRow) row;
            this.f1890a = null;
            this.f1894e.clear();
            for (int i6 = 0; i6 < arrayRow.f1894e.a(); i6++) {
                this.f1894e.f(arrayRow.f1894e.e(i6), arrayRow.f1894e.h(i6), true);
            }
        }
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public f b(LinearSystem linearSystem, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void c(f fVar) {
        int i6 = fVar.f1955h;
        float f6 = 1.0f;
        if (i6 != 1) {
            if (i6 == 2) {
                f6 = 1000.0f;
            } else if (i6 == 3) {
                f6 = 1000000.0f;
            } else if (i6 == 4) {
                f6 = 1.0E9f;
            } else if (i6 == 5) {
                f6 = 1.0E12f;
            }
        }
        this.f1894e.d(fVar, f6);
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void clear() {
        this.f1894e.clear();
        this.f1890a = null;
        this.f1891b = 0.0f;
    }

    public ArrayRow d(LinearSystem linearSystem, int i6) {
        this.f1894e.d(linearSystem.o(i6, "ep"), 1.0f);
        this.f1894e.d(linearSystem.o(i6, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayRow e(f fVar, int i6) {
        this.f1894e.d(fVar, i6);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f(LinearSystem linearSystem) {
        boolean z6;
        f g6 = g(linearSystem);
        if (g6 == null) {
            z6 = true;
        } else {
            x(g6);
            z6 = false;
        }
        if (this.f1894e.a() == 0) {
            this.f1895f = true;
        }
        return z6;
    }

    f g(LinearSystem linearSystem) {
        boolean u6;
        boolean u7;
        int a7 = this.f1894e.a();
        f fVar = null;
        float f6 = 0.0f;
        float f7 = 0.0f;
        boolean z6 = false;
        boolean z7 = false;
        f fVar2 = null;
        for (int i6 = 0; i6 < a7; i6++) {
            float h6 = this.f1894e.h(i6);
            f e6 = this.f1894e.e(i6);
            if (e6.f1960m == f.a.UNRESTRICTED) {
                if (fVar == null) {
                    u7 = u(e6, linearSystem);
                } else if (f6 > h6) {
                    u7 = u(e6, linearSystem);
                } else if (!z6 && u(e6, linearSystem)) {
                    f6 = h6;
                    fVar = e6;
                    z6 = true;
                }
                z6 = u7;
                f6 = h6;
                fVar = e6;
            } else if (fVar == null && h6 < 0.0f) {
                if (fVar2 == null) {
                    u6 = u(e6, linearSystem);
                } else if (f7 > h6) {
                    u6 = u(e6, linearSystem);
                } else if (!z7 && u(e6, linearSystem)) {
                    f7 = h6;
                    fVar2 = e6;
                    z7 = true;
                }
                z7 = u6;
                f7 = h6;
                fVar2 = e6;
            }
        }
        if (fVar != null) {
            return fVar;
        }
        return fVar2;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public f getKey() {
        return this.f1890a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayRow h(f fVar, f fVar2, int i6, float f6, f fVar3, f fVar4, int i7) {
        if (fVar2 == fVar3) {
            this.f1894e.d(fVar, 1.0f);
            this.f1894e.d(fVar4, 1.0f);
            this.f1894e.d(fVar2, -2.0f);
            return this;
        }
        if (f6 == 0.5f) {
            this.f1894e.d(fVar, 1.0f);
            this.f1894e.d(fVar2, -1.0f);
            this.f1894e.d(fVar3, -1.0f);
            this.f1894e.d(fVar4, 1.0f);
            if (i6 > 0 || i7 > 0) {
                this.f1891b = (-i6) + i7;
                return this;
            }
        } else {
            if (f6 <= 0.0f) {
                this.f1894e.d(fVar, -1.0f);
                this.f1894e.d(fVar2, 1.0f);
                this.f1891b = i6;
                return this;
            }
            if (f6 >= 1.0f) {
                this.f1894e.d(fVar4, -1.0f);
                this.f1894e.d(fVar3, 1.0f);
                this.f1891b = -i7;
                return this;
            }
            float f7 = 1.0f - f6;
            this.f1894e.d(fVar, f7 * 1.0f);
            this.f1894e.d(fVar2, f7 * (-1.0f));
            this.f1894e.d(fVar3, (-1.0f) * f6);
            this.f1894e.d(fVar4, 1.0f * f6);
            if (i6 > 0 || i7 > 0) {
                this.f1891b = ((-i6) * f7) + (i7 * f6);
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayRow i(f fVar, int i6) {
        this.f1890a = fVar;
        float f6 = i6;
        fVar.f1956i = f6;
        this.f1891b = f6;
        this.f1895f = true;
        return this;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public boolean isEmpty() {
        if (this.f1890a == null && this.f1891b == 0.0f && this.f1894e.a() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayRow j(f fVar, f fVar2, float f6) {
        this.f1894e.d(fVar, -1.0f);
        this.f1894e.d(fVar2, f6);
        return this;
    }

    public ArrayRow k(f fVar, f fVar2, f fVar3, f fVar4, float f6) {
        this.f1894e.d(fVar, -1.0f);
        this.f1894e.d(fVar2, 1.0f);
        this.f1894e.d(fVar3, f6);
        this.f1894e.d(fVar4, -f6);
        return this;
    }

    public ArrayRow l(float f6, float f7, float f8, f fVar, f fVar2, f fVar3, f fVar4) {
        this.f1891b = 0.0f;
        if (f7 != 0.0f && f6 != f8) {
            if (f6 == 0.0f) {
                this.f1894e.d(fVar, 1.0f);
                this.f1894e.d(fVar2, -1.0f);
                return this;
            }
            if (f8 == 0.0f) {
                this.f1894e.d(fVar3, 1.0f);
                this.f1894e.d(fVar4, -1.0f);
                return this;
            }
            float f9 = (f6 / f7) / (f8 / f7);
            this.f1894e.d(fVar, 1.0f);
            this.f1894e.d(fVar2, -1.0f);
            this.f1894e.d(fVar4, f9);
            this.f1894e.d(fVar3, -f9);
            return this;
        }
        this.f1894e.d(fVar, 1.0f);
        this.f1894e.d(fVar2, -1.0f);
        this.f1894e.d(fVar4, 1.0f);
        this.f1894e.d(fVar3, -1.0f);
        return this;
    }

    public ArrayRow m(f fVar, int i6) {
        if (i6 < 0) {
            this.f1891b = i6 * (-1);
            this.f1894e.d(fVar, 1.0f);
            return this;
        }
        this.f1891b = i6;
        this.f1894e.d(fVar, -1.0f);
        return this;
    }

    public ArrayRow n(f fVar, f fVar2, int i6) {
        boolean z6 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z6 = true;
            }
            this.f1891b = i6;
        }
        if (!z6) {
            this.f1894e.d(fVar, -1.0f);
            this.f1894e.d(fVar2, 1.0f);
            return this;
        }
        this.f1894e.d(fVar, 1.0f);
        this.f1894e.d(fVar2, -1.0f);
        return this;
    }

    public ArrayRow o(f fVar, f fVar2, f fVar3, int i6) {
        boolean z6 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z6 = true;
            }
            this.f1891b = i6;
        }
        if (!z6) {
            this.f1894e.d(fVar, -1.0f);
            this.f1894e.d(fVar2, 1.0f);
            this.f1894e.d(fVar3, 1.0f);
            return this;
        }
        this.f1894e.d(fVar, 1.0f);
        this.f1894e.d(fVar2, -1.0f);
        this.f1894e.d(fVar3, -1.0f);
        return this;
    }

    public ArrayRow p(f fVar, f fVar2, f fVar3, int i6) {
        boolean z6 = false;
        if (i6 != 0) {
            if (i6 < 0) {
                i6 *= -1;
                z6 = true;
            }
            this.f1891b = i6;
        }
        if (!z6) {
            this.f1894e.d(fVar, -1.0f);
            this.f1894e.d(fVar2, 1.0f);
            this.f1894e.d(fVar3, -1.0f);
            return this;
        }
        this.f1894e.d(fVar, 1.0f);
        this.f1894e.d(fVar2, -1.0f);
        this.f1894e.d(fVar3, 1.0f);
        return this;
    }

    public ArrayRow q(f fVar, f fVar2, f fVar3, f fVar4, float f6) {
        this.f1894e.d(fVar3, 0.5f);
        this.f1894e.d(fVar4, 0.5f);
        this.f1894e.d(fVar, -0.5f);
        this.f1894e.d(fVar2, -0.5f);
        this.f1891b = -f6;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        float f6 = this.f1891b;
        if (f6 < 0.0f) {
            this.f1891b = f6 * (-1.0f);
            this.f1894e.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean s() {
        f fVar = this.f1890a;
        if (fVar != null) {
            if (fVar.f1960m == f.a.UNRESTRICTED || this.f1891b >= 0.0f) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean t(f fVar) {
        return this.f1894e.b(fVar);
    }

    public String toString() {
        return z();
    }

    public f v(f fVar) {
        return w(null, fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(f fVar) {
        f fVar2 = this.f1890a;
        if (fVar2 != null) {
            this.f1894e.d(fVar2, -1.0f);
            this.f1890a.f1954g = -1;
            this.f1890a = null;
        }
        float i6 = this.f1894e.i(fVar, true) * (-1.0f);
        this.f1890a = fVar;
        if (i6 == 1.0f) {
            return;
        }
        this.f1891b /= i6;
        this.f1894e.k(i6);
    }

    public void y() {
        this.f1890a = null;
        this.f1894e.clear();
        this.f1891b = 0.0f;
        this.f1895f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    String z() {
        String str;
        boolean z6;
        if (this.f1890a == null) {
            str = "0";
        } else {
            str = "" + this.f1890a;
        }
        String str2 = str + " = ";
        if (this.f1891b != 0.0f) {
            str2 = str2 + this.f1891b;
            z6 = true;
        } else {
            z6 = false;
        }
        int a7 = this.f1894e.a();
        for (int i6 = 0; i6 < a7; i6++) {
            f e6 = this.f1894e.e(i6);
            if (e6 != null) {
                float h6 = this.f1894e.h(i6);
                if (h6 != 0.0f) {
                    String fVar = e6.toString();
                    if (!z6) {
                        if (h6 < 0.0f) {
                            str2 = str2 + "- ";
                            h6 *= -1.0f;
                        }
                        if (h6 == 1.0f) {
                            str2 = str2 + fVar;
                        } else {
                            str2 = str2 + h6 + " " + fVar;
                        }
                        z6 = true;
                    } else if (h6 > 0.0f) {
                        str2 = str2 + " + ";
                        if (h6 == 1.0f) {
                        }
                        z6 = true;
                    } else {
                        str2 = str2 + " - ";
                        h6 *= -1.0f;
                        if (h6 == 1.0f) {
                        }
                        z6 = true;
                    }
                }
            }
        }
        if (!z6) {
            return str2 + "0.0";
        }
        return str2;
    }

    public ArrayRow(b bVar) {
        this.f1894e = new a(this, bVar);
    }
}
