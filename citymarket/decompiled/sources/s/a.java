package s;

import java.util.Arrays;
import s.b;

/* loaded from: classes.dex */
public class a implements b.a {

    /* renamed from: l, reason: collision with root package name */
    private static float f33512l = 0.001f;

    /* renamed from: b, reason: collision with root package name */
    private final b f33514b;

    /* renamed from: c, reason: collision with root package name */
    protected final c f33515c;

    /* renamed from: a, reason: collision with root package name */
    int f33513a = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f33516d = 8;

    /* renamed from: e, reason: collision with root package name */
    private i f33517e = null;

    /* renamed from: f, reason: collision with root package name */
    private int[] f33518f = new int[8];

    /* renamed from: g, reason: collision with root package name */
    private int[] f33519g = new int[8];

    /* renamed from: h, reason: collision with root package name */
    private float[] f33520h = new float[8];

    /* renamed from: i, reason: collision with root package name */
    private int f33521i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f33522j = -1;

    /* renamed from: k, reason: collision with root package name */
    private boolean f33523k = false;

    a(b bVar, c cVar) {
        this.f33514b = bVar;
        this.f33515c = cVar;
    }

    @Override // s.b.a
    public final void a(i iVar, float f10) {
        if (f10 == 0.0f) {
            d(iVar, true);
            return;
        }
        int i10 = this.f33521i;
        if (i10 == -1) {
            this.f33521i = 0;
            this.f33520h[0] = f10;
            this.f33518f[0] = iVar.f33570c;
            this.f33519g[0] = -1;
            iVar.f33580m++;
            iVar.a(this.f33514b);
            this.f33513a++;
            if (this.f33523k) {
                return;
            }
            int i11 = this.f33522j + 1;
            this.f33522j = i11;
            int[] iArr = this.f33518f;
            if (i11 >= iArr.length) {
                this.f33523k = true;
                this.f33522j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f33513a; i13++) {
            int i14 = this.f33518f[i10];
            int i15 = iVar.f33570c;
            if (i14 == i15) {
                this.f33520h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f33519g[i10];
        }
        int i16 = this.f33522j;
        int i17 = i16 + 1;
        if (this.f33523k) {
            int[] iArr2 = this.f33518f;
            if (iArr2[i16] != -1) {
                i16 = iArr2.length;
            }
        } else {
            i16 = i17;
        }
        int[] iArr3 = this.f33518f;
        if (i16 >= iArr3.length && this.f33513a < iArr3.length) {
            int i18 = 0;
            while (true) {
                int[] iArr4 = this.f33518f;
                if (i18 >= iArr4.length) {
                    break;
                }
                if (iArr4[i18] == -1) {
                    i16 = i18;
                    break;
                }
                i18++;
            }
        }
        int[] iArr5 = this.f33518f;
        if (i16 >= iArr5.length) {
            i16 = iArr5.length;
            int i19 = this.f33516d * 2;
            this.f33516d = i19;
            this.f33523k = false;
            this.f33522j = i16 - 1;
            this.f33520h = Arrays.copyOf(this.f33520h, i19);
            this.f33518f = Arrays.copyOf(this.f33518f, this.f33516d);
            this.f33519g = Arrays.copyOf(this.f33519g, this.f33516d);
        }
        this.f33518f[i16] = iVar.f33570c;
        this.f33520h[i16] = f10;
        int[] iArr6 = this.f33519g;
        if (i12 != -1) {
            iArr6[i16] = iArr6[i12];
            iArr6[i12] = i16;
        } else {
            iArr6[i16] = this.f33521i;
            this.f33521i = i16;
        }
        iVar.f33580m++;
        iVar.a(this.f33514b);
        int i20 = this.f33513a + 1;
        this.f33513a = i20;
        if (!this.f33523k) {
            this.f33522j++;
        }
        int[] iArr7 = this.f33518f;
        if (i20 >= iArr7.length) {
            this.f33523k = true;
        }
        if (this.f33522j >= iArr7.length) {
            this.f33523k = true;
            this.f33522j = iArr7.length - 1;
        }
    }

    @Override // s.b.a
    public int b() {
        return this.f33513a;
    }

    @Override // s.b.a
    public float c(b bVar, boolean z10) {
        float f10 = f(bVar.f33524a);
        d(bVar.f33524a, z10);
        b.a aVar = bVar.f33528e;
        int b10 = aVar.b();
        for (int i10 = 0; i10 < b10; i10++) {
            i e10 = aVar.e(i10);
            k(e10, aVar.f(e10) * f10, z10);
        }
        return f10;
    }

    @Override // s.b.a
    public final void clear() {
        int i10 = this.f33521i;
        for (int i11 = 0; i10 != -1 && i11 < this.f33513a; i11++) {
            i iVar = this.f33515c.f33533d[this.f33518f[i10]];
            if (iVar != null) {
                iVar.c(this.f33514b);
            }
            i10 = this.f33519g[i10];
        }
        this.f33521i = -1;
        this.f33522j = -1;
        this.f33523k = false;
        this.f33513a = 0;
    }

    @Override // s.b.a
    public final float d(i iVar, boolean z10) {
        if (this.f33517e == iVar) {
            this.f33517e = null;
        }
        int i10 = this.f33521i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f33513a) {
            if (this.f33518f[i10] == iVar.f33570c) {
                if (i10 == this.f33521i) {
                    this.f33521i = this.f33519g[i10];
                } else {
                    int[] iArr = this.f33519g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    iVar.c(this.f33514b);
                }
                iVar.f33580m--;
                this.f33513a--;
                this.f33518f[i10] = -1;
                if (this.f33523k) {
                    this.f33522j = i10;
                }
                return this.f33520h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f33519g[i10];
        }
        return 0.0f;
    }

    @Override // s.b.a
    public i e(int i10) {
        int i11 = this.f33521i;
        for (int i12 = 0; i11 != -1 && i12 < this.f33513a; i12++) {
            if (i12 == i10) {
                return this.f33515c.f33533d[this.f33518f[i11]];
            }
            i11 = this.f33519g[i11];
        }
        return null;
    }

    @Override // s.b.a
    public final float f(i iVar) {
        int i10 = this.f33521i;
        for (int i11 = 0; i10 != -1 && i11 < this.f33513a; i11++) {
            if (this.f33518f[i10] == iVar.f33570c) {
                return this.f33520h[i10];
            }
            i10 = this.f33519g[i10];
        }
        return 0.0f;
    }

    @Override // s.b.a
    public void g() {
        int i10 = this.f33521i;
        for (int i11 = 0; i10 != -1 && i11 < this.f33513a; i11++) {
            float[] fArr = this.f33520h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f33519g[i10];
        }
    }

    @Override // s.b.a
    public float h(int i10) {
        int i11 = this.f33521i;
        for (int i12 = 0; i11 != -1 && i12 < this.f33513a; i12++) {
            if (i12 == i10) {
                return this.f33520h[i11];
            }
            i11 = this.f33519g[i11];
        }
        return 0.0f;
    }

    @Override // s.b.a
    public boolean i(i iVar) {
        int i10 = this.f33521i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f33513a; i11++) {
            if (this.f33518f[i10] == iVar.f33570c) {
                return true;
            }
            i10 = this.f33519g[i10];
        }
        return false;
    }

    @Override // s.b.a
    public void j(float f10) {
        int i10 = this.f33521i;
        for (int i11 = 0; i10 != -1 && i11 < this.f33513a; i11++) {
            float[] fArr = this.f33520h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f33519g[i10];
        }
    }

    @Override // s.b.a
    public void k(i iVar, float f10, boolean z10) {
        float f11 = f33512l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f33521i;
            if (i10 == -1) {
                this.f33521i = 0;
                this.f33520h[0] = f10;
                this.f33518f[0] = iVar.f33570c;
                this.f33519g[0] = -1;
                iVar.f33580m++;
                iVar.a(this.f33514b);
                this.f33513a++;
                if (this.f33523k) {
                    return;
                }
                int i11 = this.f33522j + 1;
                this.f33522j = i11;
                int[] iArr = this.f33518f;
                if (i11 >= iArr.length) {
                    this.f33523k = true;
                    this.f33522j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f33513a; i13++) {
                int i14 = this.f33518f[i10];
                int i15 = iVar.f33570c;
                if (i14 == i15) {
                    float[] fArr = this.f33520h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f33512l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f33521i) {
                            this.f33521i = this.f33519g[i10];
                        } else {
                            int[] iArr2 = this.f33519g;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            iVar.c(this.f33514b);
                        }
                        if (this.f33523k) {
                            this.f33522j = i10;
                        }
                        iVar.f33580m--;
                        this.f33513a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f33519g[i10];
            }
            int i16 = this.f33522j;
            int i17 = i16 + 1;
            if (this.f33523k) {
                int[] iArr3 = this.f33518f;
                if (iArr3[i16] != -1) {
                    i16 = iArr3.length;
                }
            } else {
                i16 = i17;
            }
            int[] iArr4 = this.f33518f;
            if (i16 >= iArr4.length && this.f33513a < iArr4.length) {
                int i18 = 0;
                while (true) {
                    int[] iArr5 = this.f33518f;
                    if (i18 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i18] == -1) {
                        i16 = i18;
                        break;
                    }
                    i18++;
                }
            }
            int[] iArr6 = this.f33518f;
            if (i16 >= iArr6.length) {
                i16 = iArr6.length;
                int i19 = this.f33516d * 2;
                this.f33516d = i19;
                this.f33523k = false;
                this.f33522j = i16 - 1;
                this.f33520h = Arrays.copyOf(this.f33520h, i19);
                this.f33518f = Arrays.copyOf(this.f33518f, this.f33516d);
                this.f33519g = Arrays.copyOf(this.f33519g, this.f33516d);
            }
            this.f33518f[i16] = iVar.f33570c;
            this.f33520h[i16] = f10;
            int[] iArr7 = this.f33519g;
            if (i12 != -1) {
                iArr7[i16] = iArr7[i12];
                iArr7[i12] = i16;
            } else {
                iArr7[i16] = this.f33521i;
                this.f33521i = i16;
            }
            iVar.f33580m++;
            iVar.a(this.f33514b);
            this.f33513a++;
            if (!this.f33523k) {
                this.f33522j++;
            }
            int i20 = this.f33522j;
            int[] iArr8 = this.f33518f;
            if (i20 >= iArr8.length) {
                this.f33523k = true;
                this.f33522j = iArr8.length - 1;
            }
        }
    }

    public String toString() {
        int i10 = this.f33521i;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f33513a; i11++) {
            str = ((str + " -> ") + this.f33520h[i10] + " : ") + this.f33515c.f33533d[this.f33518f[i10]];
            i10 = this.f33519g[i10];
        }
        return str;
    }
}
