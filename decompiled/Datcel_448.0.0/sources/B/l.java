package B;

import J5.B;
import java.util.Arrays;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class l implements b {

    /* renamed from: a, reason: collision with root package name */
    public int f228a = 16;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f229b = new int[16];

    /* renamed from: c, reason: collision with root package name */
    public int[] f230c = new int[16];

    /* renamed from: d, reason: collision with root package name */
    public int[] f231d = new int[16];

    /* renamed from: e, reason: collision with root package name */
    public float[] f232e = new float[16];

    /* renamed from: f, reason: collision with root package name */
    public int[] f233f = new int[16];

    /* renamed from: g, reason: collision with root package name */
    public int[] f234g = new int[16];

    /* renamed from: h, reason: collision with root package name */
    public int f235h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f236i = -1;

    /* renamed from: j, reason: collision with root package name */
    public final d f237j;

    /* renamed from: k, reason: collision with root package name */
    public final B f238k;

    public l(d dVar, B b9) {
        this.f237j = dVar;
        this.f238k = b9;
        clear();
    }

    @Override // B.b
    public final float a(int i9) {
        int i10 = this.f235h;
        int i11 = this.f236i;
        for (int i12 = 0; i12 < i10; i12++) {
            if (i12 == i9) {
                return this.f232e[i11];
            }
            i11 = this.f234g[i11];
            if (i11 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // B.b
    public final float b(k kVar) {
        int n2 = n(kVar);
        if (n2 != -1) {
            return this.f232e[n2];
        }
        return 0.0f;
    }

    @Override // B.b
    public final boolean c(k kVar) {
        return n(kVar) != -1;
    }

    @Override // B.b
    public final void clear() {
        int i9 = this.f235h;
        for (int i10 = 0; i10 < i9; i10++) {
            k i11 = i(i10);
            if (i11 != null) {
                i11.b(this.f237j);
            }
        }
        for (int i12 = 0; i12 < this.f228a; i12++) {
            this.f231d[i12] = -1;
            this.f230c[i12] = -1;
        }
        for (int i13 = 0; i13 < 16; i13++) {
            this.f229b[i13] = -1;
        }
        this.f235h = 0;
        this.f236i = -1;
    }

    @Override // B.b
    public final float d(k kVar, boolean z8) {
        int[] iArr;
        int i9;
        int n2 = n(kVar);
        if (n2 == -1) {
            return 0.0f;
        }
        int i10 = kVar.f218b;
        int i11 = i10 % 16;
        int[] iArr2 = this.f229b;
        int i12 = iArr2[i11];
        if (i12 != -1) {
            if (this.f231d[i12] == i10) {
                int[] iArr3 = this.f230c;
                iArr2[i11] = iArr3[i12];
                iArr3[i12] = -1;
            } else {
                while (true) {
                    iArr = this.f230c;
                    i9 = iArr[i12];
                    if (i9 == -1 || this.f231d[i9] == i10) {
                        break;
                    }
                    i12 = i9;
                }
                if (i9 != -1 && this.f231d[i9] == i10) {
                    iArr[i12] = iArr[i9];
                    iArr[i9] = -1;
                }
            }
        }
        float f9 = this.f232e[n2];
        if (this.f236i == n2) {
            this.f236i = this.f234g[n2];
        }
        this.f231d[n2] = -1;
        int[] iArr4 = this.f233f;
        int i13 = iArr4[n2];
        if (i13 != -1) {
            int[] iArr5 = this.f234g;
            iArr5[i13] = iArr5[n2];
        }
        int i14 = this.f234g[n2];
        if (i14 != -1) {
            iArr4[i14] = iArr4[n2];
        }
        this.f235h--;
        kVar.f227k--;
        if (z8) {
            kVar.b(this.f237j);
        }
        return f9;
    }

    @Override // B.b
    public final float e(c cVar, boolean z8) {
        float b9 = b(cVar.f186a);
        d(cVar.f186a, z8);
        l lVar = (l) cVar.f189d;
        int i9 = lVar.f235h;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int i12 = lVar.f231d[i11];
            if (i12 != -1) {
                g(((k[]) this.f238k.f3833e)[i12], lVar.f232e[i11] * b9, z8);
                i10++;
            }
            i11++;
        }
        return b9;
    }

    @Override // B.b
    public final int f() {
        return this.f235h;
    }

    @Override // B.b
    public final void g(k kVar, float f9, boolean z8) {
        if (f9 <= -0.001f || f9 >= 0.001f) {
            int n2 = n(kVar);
            if (n2 == -1) {
                h(kVar, f9);
                return;
            }
            float[] fArr = this.f232e;
            float f10 = fArr[n2] + f9;
            fArr[n2] = f10;
            if (f10 <= -0.001f || f10 >= 0.001f) {
                return;
            }
            fArr[n2] = 0.0f;
            d(kVar, z8);
        }
    }

    @Override // B.b
    public final void h(k kVar, float f9) {
        if (f9 > -0.001f && f9 < 0.001f) {
            d(kVar, true);
            return;
        }
        int i9 = 0;
        if (this.f235h == 0) {
            m(0, kVar, f9);
            l(kVar, 0);
            this.f236i = 0;
            return;
        }
        int n2 = n(kVar);
        if (n2 != -1) {
            this.f232e[n2] = f9;
            return;
        }
        int i10 = this.f235h + 1;
        int i11 = this.f228a;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            this.f231d = Arrays.copyOf(this.f231d, i12);
            this.f232e = Arrays.copyOf(this.f232e, i12);
            this.f233f = Arrays.copyOf(this.f233f, i12);
            this.f234g = Arrays.copyOf(this.f234g, i12);
            this.f230c = Arrays.copyOf(this.f230c, i12);
            for (int i13 = this.f228a; i13 < i12; i13++) {
                this.f231d[i13] = -1;
                this.f230c[i13] = -1;
            }
            this.f228a = i12;
        }
        int i14 = this.f235h;
        int i15 = this.f236i;
        int i16 = -1;
        for (int i17 = 0; i17 < i14; i17++) {
            int i18 = this.f231d[i15];
            int i19 = kVar.f218b;
            if (i18 == i19) {
                this.f232e[i15] = f9;
                return;
            }
            if (i18 < i19) {
                i16 = i15;
            }
            i15 = this.f234g[i15];
            if (i15 == -1) {
                break;
            }
        }
        while (true) {
            if (i9 >= this.f228a) {
                i9 = -1;
                break;
            } else if (this.f231d[i9] == -1) {
                break;
            } else {
                i9++;
            }
        }
        m(i9, kVar, f9);
        if (i16 != -1) {
            this.f233f[i9] = i16;
            int[] iArr = this.f234g;
            iArr[i9] = iArr[i16];
            iArr[i16] = i9;
        } else {
            this.f233f[i9] = -1;
            if (this.f235h > 0) {
                this.f234g[i9] = this.f236i;
                this.f236i = i9;
            } else {
                this.f234g[i9] = -1;
            }
        }
        int i20 = this.f234g[i9];
        if (i20 != -1) {
            this.f233f[i20] = i9;
        }
        l(kVar, i9);
    }

    @Override // B.b
    public final k i(int i9) {
        int i10 = this.f235h;
        if (i10 == 0) {
            return null;
        }
        int i11 = this.f236i;
        for (int i12 = 0; i12 < i10; i12++) {
            if (i12 == i9 && i11 != -1) {
                return ((k[]) this.f238k.f3833e)[this.f231d[i11]];
            }
            i11 = this.f234g[i11];
            if (i11 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // B.b
    public final void j(float f9) {
        int i9 = this.f235h;
        int i10 = this.f236i;
        for (int i11 = 0; i11 < i9; i11++) {
            float[] fArr = this.f232e;
            fArr[i10] = fArr[i10] / f9;
            i10 = this.f234g[i10];
            if (i10 == -1) {
                return;
            }
        }
    }

    @Override // B.b
    public final void k() {
        int i9 = this.f235h;
        int i10 = this.f236i;
        for (int i11 = 0; i11 < i9; i11++) {
            float[] fArr = this.f232e;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f234g[i10];
            if (i10 == -1) {
                return;
            }
        }
    }

    public final void l(k kVar, int i9) {
        int[] iArr;
        int i10 = kVar.f218b % 16;
        int[] iArr2 = this.f229b;
        int i11 = iArr2[i10];
        if (i11 == -1) {
            iArr2[i10] = i9;
        } else {
            while (true) {
                iArr = this.f230c;
                int i12 = iArr[i11];
                if (i12 == -1) {
                    break;
                } else {
                    i11 = i12;
                }
            }
            iArr[i11] = i9;
        }
        this.f230c[i9] = -1;
    }

    public final void m(int i9, k kVar, float f9) {
        this.f231d[i9] = kVar.f218b;
        this.f232e[i9] = f9;
        this.f233f[i9] = -1;
        this.f234g[i9] = -1;
        kVar.a(this.f237j);
        kVar.f227k++;
        this.f235h++;
    }

    public final int n(k kVar) {
        if (this.f235h == 0) {
            return -1;
        }
        int i9 = kVar.f218b;
        int i10 = this.f229b[i9 % 16];
        if (i10 == -1) {
            return -1;
        }
        if (this.f231d[i10] == i9) {
            return i10;
        }
        do {
            i10 = this.f230c[i10];
            if (i10 == -1) {
                break;
            }
        } while (this.f231d[i10] != i9);
        if (i10 != -1 && this.f231d[i10] == i9) {
            return i10;
        }
        return -1;
    }

    public final String toString() {
        String c3;
        String c9;
        String str = hashCode() + " { ";
        int i9 = this.f235h;
        for (int i10 = 0; i10 < i9; i10++) {
            k i11 = i(i10);
            if (i11 != null) {
                String str2 = str + i11 + " = " + a(i10) + StringUtils.SPACE;
                int n2 = n(i11);
                String c10 = AbstractC1330t.c(str2, "[p: ");
                int i12 = this.f233f[n2];
                B b9 = this.f238k;
                if (i12 != -1) {
                    StringBuilder b10 = j.b(c10);
                    b10.append(((k[]) b9.f3833e)[this.f231d[this.f233f[n2]]]);
                    c3 = b10.toString();
                } else {
                    c3 = AbstractC1330t.c(c10, "none");
                }
                String c11 = AbstractC1330t.c(c3, ", n: ");
                if (this.f234g[n2] != -1) {
                    StringBuilder b11 = j.b(c11);
                    b11.append(((k[]) b9.f3833e)[this.f231d[this.f234g[n2]]]);
                    c9 = b11.toString();
                } else {
                    c9 = AbstractC1330t.c(c11, "none");
                }
                str = AbstractC1330t.c(c9, "]");
            }
        }
        return AbstractC1330t.c(str, " }");
    }
}
