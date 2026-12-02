package androidx.constraintlayout.core;

import androidx.constraintlayout.core.ArrayRow;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e extends ArrayRow {

    /* renamed from: g, reason: collision with root package name */
    private int f1940g;

    /* renamed from: h, reason: collision with root package name */
    private f[] f1941h;

    /* renamed from: i, reason: collision with root package name */
    private f[] f1942i;

    /* renamed from: j, reason: collision with root package name */
    private int f1943j;

    /* renamed from: k, reason: collision with root package name */
    b f1944k;

    /* renamed from: l, reason: collision with root package name */
    androidx.constraintlayout.core.b f1945l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(f fVar, f fVar2) {
            return fVar.f1953f - fVar2.f1953f;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b {

        /* renamed from: a, reason: collision with root package name */
        f f1947a;

        /* renamed from: b, reason: collision with root package name */
        e f1948b;

        public b(e eVar) {
            this.f1948b = eVar;
        }

        public boolean a(f fVar, float f6) {
            boolean z6 = true;
            if (this.f1947a.f1951b) {
                for (int i6 = 0; i6 < 9; i6++) {
                    float[] fArr = this.f1947a.f1959l;
                    float f7 = fArr[i6] + (fVar.f1959l[i6] * f6);
                    fArr[i6] = f7;
                    if (Math.abs(f7) < 1.0E-4f) {
                        this.f1947a.f1959l[i6] = 0.0f;
                    } else {
                        z6 = false;
                    }
                }
                if (z6) {
                    e.this.G(this.f1947a);
                }
                return false;
            }
            for (int i7 = 0; i7 < 9; i7++) {
                float f8 = fVar.f1959l[i7];
                if (f8 != 0.0f) {
                    float f9 = f8 * f6;
                    if (Math.abs(f9) < 1.0E-4f) {
                        f9 = 0.0f;
                    }
                    this.f1947a.f1959l[i7] = f9;
                } else {
                    this.f1947a.f1959l[i7] = 0.0f;
                }
            }
            return true;
        }

        public void b(f fVar) {
            this.f1947a = fVar;
        }

        public final boolean c() {
            for (int i6 = 8; i6 >= 0; i6--) {
                float f6 = this.f1947a.f1959l[i6];
                if (f6 > 0.0f) {
                    return false;
                }
                if (f6 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(f fVar) {
            int i6 = 8;
            while (true) {
                if (i6 < 0) {
                    break;
                }
                float f6 = fVar.f1959l[i6];
                float f7 = this.f1947a.f1959l[i6];
                if (f7 == f6) {
                    i6--;
                } else if (f7 < f6) {
                    return true;
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f1947a.f1959l, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f1947a != null) {
                for (int i6 = 0; i6 < 9; i6++) {
                    str = str + this.f1947a.f1959l[i6] + " ";
                }
            }
            return str + "] " + this.f1947a;
        }
    }

    public e(androidx.constraintlayout.core.b bVar) {
        super(bVar);
        this.f1940g = 128;
        this.f1941h = new f[128];
        this.f1942i = new f[128];
        this.f1943j = 0;
        this.f1944k = new b(this);
        this.f1945l = bVar;
    }

    private final void F(f fVar) {
        int i6;
        int i7 = this.f1943j + 1;
        f[] fVarArr = this.f1941h;
        if (i7 > fVarArr.length) {
            f[] fVarArr2 = (f[]) Arrays.copyOf(fVarArr, fVarArr.length * 2);
            this.f1941h = fVarArr2;
            this.f1942i = (f[]) Arrays.copyOf(fVarArr2, fVarArr2.length * 2);
        }
        f[] fVarArr3 = this.f1941h;
        int i8 = this.f1943j;
        fVarArr3[i8] = fVar;
        int i9 = i8 + 1;
        this.f1943j = i9;
        if (i9 > 1 && fVarArr3[i8].f1953f > fVar.f1953f) {
            int i10 = 0;
            while (true) {
                i6 = this.f1943j;
                if (i10 >= i6) {
                    break;
                }
                this.f1942i[i10] = this.f1941h[i10];
                i10++;
            }
            Arrays.sort(this.f1942i, 0, i6, new a());
            for (int i11 = 0; i11 < this.f1943j; i11++) {
                this.f1941h[i11] = this.f1942i[i11];
            }
        }
        fVar.f1951b = true;
        fVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(f fVar) {
        int i6 = 0;
        while (i6 < this.f1943j) {
            if (this.f1941h[i6] == fVar) {
                while (true) {
                    int i7 = this.f1943j;
                    if (i6 < i7 - 1) {
                        f[] fVarArr = this.f1941h;
                        int i8 = i6 + 1;
                        fVarArr[i6] = fVarArr[i8];
                        i6 = i8;
                    } else {
                        this.f1943j = i7 - 1;
                        fVar.f1951b = false;
                        return;
                    }
                }
            } else {
                i6++;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow
    public void B(LinearSystem linearSystem, ArrayRow arrayRow, boolean z6) {
        f fVar = arrayRow.f1890a;
        if (fVar == null) {
            return;
        }
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.f1894e;
        int a7 = arrayRowVariables.a();
        for (int i6 = 0; i6 < a7; i6++) {
            f e6 = arrayRowVariables.e(i6);
            float h6 = arrayRowVariables.h(i6);
            this.f1944k.b(e6);
            if (this.f1944k.a(fVar, h6)) {
                F(e6);
            }
            this.f1891b += arrayRow.f1891b * h6;
        }
        G(fVar);
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public f b(LinearSystem linearSystem, boolean[] zArr) {
        int i6 = -1;
        for (int i7 = 0; i7 < this.f1943j; i7++) {
            f fVar = this.f1941h[i7];
            if (!zArr[fVar.f1953f]) {
                this.f1944k.b(fVar);
                if (i6 == -1) {
                    if (!this.f1944k.c()) {
                    }
                    i6 = i7;
                } else {
                    if (!this.f1944k.d(this.f1941h[i6])) {
                    }
                    i6 = i7;
                }
            }
        }
        if (i6 == -1) {
            return null;
        }
        return this.f1941h[i6];
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void c(f fVar) {
        this.f1944k.b(fVar);
        this.f1944k.e();
        fVar.f1959l[fVar.f1955h] = 1.0f;
        F(fVar);
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void clear() {
        this.f1943j = 0;
        this.f1891b = 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public boolean isEmpty() {
        if (this.f1943j == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.ArrayRow
    public String toString() {
        String str = " goal -> (" + this.f1891b + ") : ";
        for (int i6 = 0; i6 < this.f1943j; i6++) {
            this.f1944k.b(this.f1941h[i6]);
            str = str + this.f1944k + " ";
        }
        return str;
    }
}
