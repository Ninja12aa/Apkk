package s;

import java.util.Arrays;
import s.b;

/* loaded from: classes.dex */
public class j implements b.a {

    /* renamed from: n, reason: collision with root package name */
    private static float f33588n = 0.001f;

    /* renamed from: a, reason: collision with root package name */
    private final int f33589a = -1;

    /* renamed from: b, reason: collision with root package name */
    private int f33590b = 16;

    /* renamed from: c, reason: collision with root package name */
    private int f33591c = 16;

    /* renamed from: d, reason: collision with root package name */
    int[] f33592d = new int[16];

    /* renamed from: e, reason: collision with root package name */
    int[] f33593e = new int[16];

    /* renamed from: f, reason: collision with root package name */
    int[] f33594f = new int[16];

    /* renamed from: g, reason: collision with root package name */
    float[] f33595g = new float[16];

    /* renamed from: h, reason: collision with root package name */
    int[] f33596h = new int[16];

    /* renamed from: i, reason: collision with root package name */
    int[] f33597i = new int[16];

    /* renamed from: j, reason: collision with root package name */
    int f33598j = 0;

    /* renamed from: k, reason: collision with root package name */
    int f33599k = -1;

    /* renamed from: l, reason: collision with root package name */
    private final b f33600l;

    /* renamed from: m, reason: collision with root package name */
    protected final c f33601m;

    j(b bVar, c cVar) {
        this.f33600l = bVar;
        this.f33601m = cVar;
        clear();
    }

    private void l(i iVar, int i10) {
        int[] iArr;
        int i11 = iVar.f33570c % this.f33591c;
        int[] iArr2 = this.f33592d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f33593e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f33593e[i10] = -1;
    }

    private void m(int i10, i iVar, float f10) {
        this.f33594f[i10] = iVar.f33570c;
        this.f33595g[i10] = f10;
        this.f33596h[i10] = -1;
        this.f33597i[i10] = -1;
        iVar.a(this.f33600l);
        iVar.f33580m++;
        this.f33598j++;
    }

    private int n() {
        for (int i10 = 0; i10 < this.f33590b; i10++) {
            if (this.f33594f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void o() {
        int i10 = this.f33590b * 2;
        this.f33594f = Arrays.copyOf(this.f33594f, i10);
        this.f33595g = Arrays.copyOf(this.f33595g, i10);
        this.f33596h = Arrays.copyOf(this.f33596h, i10);
        this.f33597i = Arrays.copyOf(this.f33597i, i10);
        this.f33593e = Arrays.copyOf(this.f33593e, i10);
        for (int i11 = this.f33590b; i11 < i10; i11++) {
            this.f33594f[i11] = -1;
            this.f33593e[i11] = -1;
        }
        this.f33590b = i10;
    }

    private void q(int i10, i iVar, float f10) {
        int n10 = n();
        m(n10, iVar, f10);
        if (i10 != -1) {
            this.f33596h[n10] = i10;
            int[] iArr = this.f33597i;
            iArr[n10] = iArr[i10];
            iArr[i10] = n10;
        } else {
            this.f33596h[n10] = -1;
            if (this.f33598j > 0) {
                this.f33597i[n10] = this.f33599k;
                this.f33599k = n10;
            } else {
                this.f33597i[n10] = -1;
            }
        }
        int i11 = this.f33597i[n10];
        if (i11 != -1) {
            this.f33596h[i11] = n10;
        }
        l(iVar, n10);
    }

    private void r(i iVar) {
        int[] iArr;
        int i10;
        int i11 = iVar.f33570c;
        int i12 = i11 % this.f33591c;
        int[] iArr2 = this.f33592d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f33594f[i13] == i11) {
            int[] iArr3 = this.f33593e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f33593e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f33594f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f33594f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    @Override // s.b.a
    public void a(i iVar, float f10) {
        float f11 = f33588n;
        if (f10 > (-f11) && f10 < f11) {
            d(iVar, true);
            return;
        }
        if (this.f33598j == 0) {
            m(0, iVar, f10);
            l(iVar, 0);
            this.f33599k = 0;
            return;
        }
        int p10 = p(iVar);
        if (p10 != -1) {
            this.f33595g[p10] = f10;
            return;
        }
        if (this.f33598j + 1 >= this.f33590b) {
            o();
        }
        int i10 = this.f33598j;
        int i11 = this.f33599k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f33594f[i11];
            int i15 = iVar.f33570c;
            if (i14 == i15) {
                this.f33595g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f33597i[i11];
            if (i11 == -1) {
                break;
            }
        }
        q(i12, iVar, f10);
    }

    @Override // s.b.a
    public int b() {
        return this.f33598j;
    }

    @Override // s.b.a
    public float c(b bVar, boolean z10) {
        float f10 = f(bVar.f33524a);
        d(bVar.f33524a, z10);
        j jVar = (j) bVar.f33528e;
        int b10 = jVar.b();
        int i10 = 0;
        int i11 = 0;
        while (i10 < b10) {
            int i12 = jVar.f33594f[i11];
            if (i12 != -1) {
                k(this.f33601m.f33533d[i12], jVar.f33595g[i11] * f10, z10);
                i10++;
            }
            i11++;
        }
        return f10;
    }

    @Override // s.b.a
    public void clear() {
        int i10 = this.f33598j;
        for (int i11 = 0; i11 < i10; i11++) {
            i e10 = e(i11);
            if (e10 != null) {
                e10.c(this.f33600l);
            }
        }
        for (int i12 = 0; i12 < this.f33590b; i12++) {
            this.f33594f[i12] = -1;
            this.f33593e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f33591c; i13++) {
            this.f33592d[i13] = -1;
        }
        this.f33598j = 0;
        this.f33599k = -1;
    }

    @Override // s.b.a
    public float d(i iVar, boolean z10) {
        int p10 = p(iVar);
        if (p10 == -1) {
            return 0.0f;
        }
        r(iVar);
        float f10 = this.f33595g[p10];
        if (this.f33599k == p10) {
            this.f33599k = this.f33597i[p10];
        }
        this.f33594f[p10] = -1;
        int[] iArr = this.f33596h;
        int i10 = iArr[p10];
        if (i10 != -1) {
            int[] iArr2 = this.f33597i;
            iArr2[i10] = iArr2[p10];
        }
        int i11 = this.f33597i[p10];
        if (i11 != -1) {
            iArr[i11] = iArr[p10];
        }
        this.f33598j--;
        iVar.f33580m--;
        if (z10) {
            iVar.c(this.f33600l);
        }
        return f10;
    }

    @Override // s.b.a
    public i e(int i10) {
        int i11 = this.f33598j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f33599k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f33601m.f33533d[this.f33594f[i12]];
            }
            i12 = this.f33597i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // s.b.a
    public float f(i iVar) {
        int p10 = p(iVar);
        if (p10 != -1) {
            return this.f33595g[p10];
        }
        return 0.0f;
    }

    @Override // s.b.a
    public void g() {
        int i10 = this.f33598j;
        int i11 = this.f33599k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f33595g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f33597i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // s.b.a
    public float h(int i10) {
        int i11 = this.f33598j;
        int i12 = this.f33599k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f33595g[i12];
            }
            i12 = this.f33597i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // s.b.a
    public boolean i(i iVar) {
        return p(iVar) != -1;
    }

    @Override // s.b.a
    public void j(float f10) {
        int i10 = this.f33598j;
        int i11 = this.f33599k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f33595g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f33597i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // s.b.a
    public void k(i iVar, float f10, boolean z10) {
        float f11 = f33588n;
        if (f10 <= (-f11) || f10 >= f11) {
            int p10 = p(iVar);
            if (p10 == -1) {
                a(iVar, f10);
                return;
            }
            float[] fArr = this.f33595g;
            float f12 = fArr[p10] + f10;
            fArr[p10] = f12;
            float f13 = f33588n;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[p10] = 0.0f;
            d(iVar, z10);
        }
    }

    public int p(i iVar) {
        if (this.f33598j == 0) {
            return -1;
        }
        int i10 = iVar.f33570c;
        int i11 = this.f33592d[i10 % this.f33591c];
        if (i11 == -1) {
            return -1;
        }
        if (this.f33594f[i11] == i10) {
            return i11;
        }
        do {
            i11 = this.f33593e[i11];
            if (i11 == -1) {
                break;
            }
        } while (this.f33594f[i11] != i10);
        if (i11 != -1 && this.f33594f[i11] == i10) {
            return i11;
        }
        return -1;
    }

    public String toString() {
        StringBuilder sb2;
        String str = hashCode() + " { ";
        int i10 = this.f33598j;
        for (int i11 = 0; i11 < i10; i11++) {
            i e10 = e(i11);
            if (e10 != null) {
                String str2 = str + e10 + " = " + h(i11) + " ";
                int p10 = p(e10);
                String str3 = str2 + "[p: ";
                if (this.f33596h[p10] != -1) {
                    sb2 = new StringBuilder();
                    sb2.append(str3);
                    sb2.append(this.f33601m.f33533d[this.f33594f[this.f33596h[p10]]]);
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str3);
                    sb2.append("none");
                }
                String str4 = sb2.toString() + ", n: ";
                str = (this.f33597i[p10] != -1 ? str4 + this.f33601m.f33533d[this.f33594f[this.f33597i[p10]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
