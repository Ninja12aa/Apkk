package B;

import J5.B;
import java.util.Arrays;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: b, reason: collision with root package name */
    public final c f177b;

    /* renamed from: c, reason: collision with root package name */
    public final B f178c;

    /* renamed from: a, reason: collision with root package name */
    public int f176a = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f179d = 8;

    /* renamed from: e, reason: collision with root package name */
    public int[] f180e = new int[8];

    /* renamed from: f, reason: collision with root package name */
    public int[] f181f = new int[8];

    /* renamed from: g, reason: collision with root package name */
    public float[] f182g = new float[8];

    /* renamed from: h, reason: collision with root package name */
    public int f183h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f184i = -1;

    /* renamed from: j, reason: collision with root package name */
    public boolean f185j = false;

    public a(c cVar, B b9) {
        this.f177b = cVar;
        this.f178c = b9;
    }

    @Override // B.b
    public final float a(int i9) {
        int i10 = this.f183h;
        for (int i11 = 0; i10 != -1 && i11 < this.f176a; i11++) {
            if (i11 == i9) {
                return this.f182g[i10];
            }
            i10 = this.f181f[i10];
        }
        return 0.0f;
    }

    @Override // B.b
    public final float b(k kVar) {
        int i9 = this.f183h;
        for (int i10 = 0; i9 != -1 && i10 < this.f176a; i10++) {
            if (this.f180e[i9] == kVar.f218b) {
                return this.f182g[i9];
            }
            i9 = this.f181f[i9];
        }
        return 0.0f;
    }

    @Override // B.b
    public final boolean c(k kVar) {
        int i9 = this.f183h;
        if (i9 != -1) {
            for (int i10 = 0; i9 != -1 && i10 < this.f176a; i10++) {
                if (this.f180e[i9] == kVar.f218b) {
                    return true;
                }
                i9 = this.f181f[i9];
            }
        }
        return false;
    }

    @Override // B.b
    public final void clear() {
        int i9 = this.f183h;
        for (int i10 = 0; i9 != -1 && i10 < this.f176a; i10++) {
            k kVar = ((k[]) this.f178c.f3833e)[this.f180e[i9]];
            if (kVar != null) {
                kVar.b(this.f177b);
            }
            i9 = this.f181f[i9];
        }
        this.f183h = -1;
        this.f184i = -1;
        this.f185j = false;
        this.f176a = 0;
    }

    @Override // B.b
    public final float d(k kVar, boolean z8) {
        int i9 = this.f183h;
        if (i9 == -1) {
            return 0.0f;
        }
        int i10 = 0;
        int i11 = -1;
        while (i9 != -1 && i10 < this.f176a) {
            if (this.f180e[i9] == kVar.f218b) {
                if (i9 == this.f183h) {
                    this.f183h = this.f181f[i9];
                } else {
                    int[] iArr = this.f181f;
                    iArr[i11] = iArr[i9];
                }
                if (z8) {
                    kVar.b(this.f177b);
                }
                kVar.f227k--;
                this.f176a--;
                this.f180e[i9] = -1;
                if (this.f185j) {
                    this.f184i = i9;
                }
                return this.f182g[i9];
            }
            i10++;
            i11 = i9;
            i9 = this.f181f[i9];
        }
        return 0.0f;
    }

    @Override // B.b
    public final float e(c cVar, boolean z8) {
        float b9 = b(cVar.f186a);
        d(cVar.f186a, z8);
        b bVar = cVar.f189d;
        int f9 = bVar.f();
        for (int i9 = 0; i9 < f9; i9++) {
            k i10 = bVar.i(i9);
            g(i10, bVar.b(i10) * b9, z8);
        }
        return b9;
    }

    @Override // B.b
    public final int f() {
        return this.f176a;
    }

    @Override // B.b
    public final void g(k kVar, float f9, boolean z8) {
        if (f9 <= -0.001f || f9 >= 0.001f) {
            int i9 = this.f183h;
            c cVar = this.f177b;
            if (i9 == -1) {
                this.f183h = 0;
                this.f182g[0] = f9;
                this.f180e[0] = kVar.f218b;
                this.f181f[0] = -1;
                kVar.f227k++;
                kVar.a(cVar);
                this.f176a++;
                if (this.f185j) {
                    return;
                }
                int i10 = this.f184i + 1;
                this.f184i = i10;
                int[] iArr = this.f180e;
                if (i10 >= iArr.length) {
                    this.f185j = true;
                    this.f184i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i11 = -1;
            for (int i12 = 0; i9 != -1 && i12 < this.f176a; i12++) {
                int i13 = this.f180e[i9];
                int i14 = kVar.f218b;
                if (i13 == i14) {
                    float[] fArr = this.f182g;
                    float f10 = fArr[i9] + f9;
                    if (f10 > -0.001f && f10 < 0.001f) {
                        f10 = 0.0f;
                    }
                    fArr[i9] = f10;
                    if (f10 == 0.0f) {
                        if (i9 == this.f183h) {
                            this.f183h = this.f181f[i9];
                        } else {
                            int[] iArr2 = this.f181f;
                            iArr2[i11] = iArr2[i9];
                        }
                        if (z8) {
                            kVar.b(cVar);
                        }
                        if (this.f185j) {
                            this.f184i = i9;
                        }
                        kVar.f227k--;
                        this.f176a--;
                        return;
                    }
                    return;
                }
                if (i13 < i14) {
                    i11 = i9;
                }
                i9 = this.f181f[i9];
            }
            int i15 = this.f184i;
            int i16 = i15 + 1;
            if (this.f185j) {
                int[] iArr3 = this.f180e;
                if (iArr3[i15] != -1) {
                    i15 = iArr3.length;
                }
            } else {
                i15 = i16;
            }
            int[] iArr4 = this.f180e;
            if (i15 >= iArr4.length && this.f176a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f180e;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        i15 = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f180e;
            if (i15 >= iArr6.length) {
                i15 = iArr6.length;
                int i18 = this.f179d * 2;
                this.f179d = i18;
                this.f185j = false;
                this.f184i = i15 - 1;
                this.f182g = Arrays.copyOf(this.f182g, i18);
                this.f180e = Arrays.copyOf(this.f180e, this.f179d);
                this.f181f = Arrays.copyOf(this.f181f, this.f179d);
            }
            this.f180e[i15] = kVar.f218b;
            this.f182g[i15] = f9;
            if (i11 != -1) {
                int[] iArr7 = this.f181f;
                iArr7[i15] = iArr7[i11];
                iArr7[i11] = i15;
            } else {
                this.f181f[i15] = this.f183h;
                this.f183h = i15;
            }
            kVar.f227k++;
            kVar.a(cVar);
            this.f176a++;
            if (!this.f185j) {
                this.f184i++;
            }
            int i19 = this.f184i;
            int[] iArr8 = this.f180e;
            if (i19 >= iArr8.length) {
                this.f185j = true;
                this.f184i = iArr8.length - 1;
            }
        }
    }

    @Override // B.b
    public final void h(k kVar, float f9) {
        if (f9 == 0.0f) {
            d(kVar, true);
            return;
        }
        int i9 = this.f183h;
        c cVar = this.f177b;
        if (i9 == -1) {
            this.f183h = 0;
            this.f182g[0] = f9;
            this.f180e[0] = kVar.f218b;
            this.f181f[0] = -1;
            kVar.f227k++;
            kVar.a(cVar);
            this.f176a++;
            if (this.f185j) {
                return;
            }
            int i10 = this.f184i + 1;
            this.f184i = i10;
            int[] iArr = this.f180e;
            if (i10 >= iArr.length) {
                this.f185j = true;
                this.f184i = iArr.length - 1;
                return;
            }
            return;
        }
        int i11 = -1;
        for (int i12 = 0; i9 != -1 && i12 < this.f176a; i12++) {
            int i13 = this.f180e[i9];
            int i14 = kVar.f218b;
            if (i13 == i14) {
                this.f182g[i9] = f9;
                return;
            }
            if (i13 < i14) {
                i11 = i9;
            }
            i9 = this.f181f[i9];
        }
        int i15 = this.f184i;
        int i16 = i15 + 1;
        if (this.f185j) {
            int[] iArr2 = this.f180e;
            if (iArr2[i15] != -1) {
                i15 = iArr2.length;
            }
        } else {
            i15 = i16;
        }
        int[] iArr3 = this.f180e;
        if (i15 >= iArr3.length && this.f176a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f180e;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    i15 = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f180e;
        if (i15 >= iArr5.length) {
            i15 = iArr5.length;
            int i18 = this.f179d * 2;
            this.f179d = i18;
            this.f185j = false;
            this.f184i = i15 - 1;
            this.f182g = Arrays.copyOf(this.f182g, i18);
            this.f180e = Arrays.copyOf(this.f180e, this.f179d);
            this.f181f = Arrays.copyOf(this.f181f, this.f179d);
        }
        this.f180e[i15] = kVar.f218b;
        this.f182g[i15] = f9;
        if (i11 != -1) {
            int[] iArr6 = this.f181f;
            iArr6[i15] = iArr6[i11];
            iArr6[i11] = i15;
        } else {
            this.f181f[i15] = this.f183h;
            this.f183h = i15;
        }
        kVar.f227k++;
        kVar.a(cVar);
        int i19 = this.f176a + 1;
        this.f176a = i19;
        if (!this.f185j) {
            this.f184i++;
        }
        int[] iArr7 = this.f180e;
        if (i19 >= iArr7.length) {
            this.f185j = true;
        }
        if (this.f184i >= iArr7.length) {
            this.f185j = true;
            this.f184i = iArr7.length - 1;
        }
    }

    @Override // B.b
    public final k i(int i9) {
        int i10 = this.f183h;
        for (int i11 = 0; i10 != -1 && i11 < this.f176a; i11++) {
            if (i11 == i9) {
                return ((k[]) this.f178c.f3833e)[this.f180e[i10]];
            }
            i10 = this.f181f[i10];
        }
        return null;
    }

    @Override // B.b
    public final void j(float f9) {
        int i9 = this.f183h;
        for (int i10 = 0; i9 != -1 && i10 < this.f176a; i10++) {
            float[] fArr = this.f182g;
            fArr[i9] = fArr[i9] / f9;
            i9 = this.f181f[i9];
        }
    }

    @Override // B.b
    public final void k() {
        int i9 = this.f183h;
        for (int i10 = 0; i9 != -1 && i10 < this.f176a; i10++) {
            float[] fArr = this.f182g;
            fArr[i9] = fArr[i9] * (-1.0f);
            i9 = this.f181f[i9];
        }
    }

    public final String toString() {
        int i9 = this.f183h;
        String str = StringUtils.EMPTY;
        for (int i10 = 0; i9 != -1 && i10 < this.f176a; i10++) {
            StringBuilder b9 = j.b(AbstractC1330t.c(str, " -> "));
            b9.append(this.f182g[i9]);
            b9.append(" : ");
            StringBuilder b10 = j.b(b9.toString());
            b10.append(((k[]) this.f178c.f3833e)[this.f180e[i9]]);
            str = b10.toString();
            i9 = this.f181f[i9];
        }
        return str;
    }
}
