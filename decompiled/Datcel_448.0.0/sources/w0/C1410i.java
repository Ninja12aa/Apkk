package w0;

import java.util.Arrays;
import y0.AbstractC1506a;

/* renamed from: w0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1410i {

    /* renamed from: a, reason: collision with root package name */
    public final int f17250a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17251b;

    /* renamed from: c, reason: collision with root package name */
    public final float f17252c;

    /* renamed from: d, reason: collision with root package name */
    public final float f17253d;

    /* renamed from: e, reason: collision with root package name */
    public final float f17254e;

    /* renamed from: f, reason: collision with root package name */
    public final int f17255f;

    /* renamed from: g, reason: collision with root package name */
    public final int f17256g;

    /* renamed from: h, reason: collision with root package name */
    public final int f17257h;

    /* renamed from: i, reason: collision with root package name */
    public final short[] f17258i;

    /* renamed from: j, reason: collision with root package name */
    public short[] f17259j;

    /* renamed from: k, reason: collision with root package name */
    public int f17260k;
    public short[] l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public short[] f17261n;

    /* renamed from: o, reason: collision with root package name */
    public int f17262o;

    /* renamed from: p, reason: collision with root package name */
    public int f17263p;

    /* renamed from: q, reason: collision with root package name */
    public int f17264q;

    /* renamed from: r, reason: collision with root package name */
    public int f17265r;

    /* renamed from: s, reason: collision with root package name */
    public int f17266s;

    /* renamed from: t, reason: collision with root package name */
    public int f17267t;

    /* renamed from: u, reason: collision with root package name */
    public int f17268u;

    /* renamed from: v, reason: collision with root package name */
    public int f17269v;

    /* renamed from: w, reason: collision with root package name */
    public double f17270w;

    public C1410i(int i9, int i10, float f9, float f10, int i11) {
        this.f17250a = i9;
        this.f17251b = i10;
        this.f17252c = f9;
        this.f17253d = f10;
        this.f17254e = i9 / i11;
        this.f17255f = i9 / 400;
        int i12 = i9 / 65;
        this.f17256g = i12;
        int i13 = i12 * 2;
        this.f17257h = i13;
        this.f17258i = new short[i13];
        this.f17259j = new short[i13 * i10];
        this.l = new short[i13 * i10];
        this.f17261n = new short[i13 * i10];
    }

    public static void e(int i9, int i10, short[] sArr, int i11, short[] sArr2, int i12, short[] sArr3, int i13) {
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = (i11 * i10) + i14;
            int i16 = (i13 * i10) + i14;
            int i17 = (i12 * i10) + i14;
            for (int i18 = 0; i18 < i9; i18++) {
                sArr[i15] = (short) (((sArr3[i16] * i18) + ((i9 - i18) * sArr2[i17])) / i9);
                i15 += i10;
                i17 += i10;
                i16 += i10;
            }
        }
    }

    public final void a(short[] sArr, int i9, int i10) {
        short[] c3 = c(this.l, this.m, i10);
        this.l = c3;
        int i11 = this.f17251b;
        System.arraycopy(sArr, i9 * i11, c3, this.m * i11, i11 * i10);
        this.m += i10;
    }

    public final void b(short[] sArr, int i9, int i10) {
        int i11 = this.f17257h / i10;
        int i12 = this.f17251b;
        int i13 = i10 * i12;
        int i14 = i9 * i12;
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = 0;
            for (int i17 = 0; i17 < i13; i17++) {
                i16 += sArr[(i15 * i13) + i14 + i17];
            }
            this.f17258i[i15] = (short) (i16 / i13);
        }
    }

    public final short[] c(short[] sArr, int i9, int i10) {
        int length = sArr.length;
        int i11 = this.f17251b;
        int i12 = length / i11;
        return i9 + i10 <= i12 ? sArr : Arrays.copyOf(sArr, (((i12 * 3) / 2) + i10) * i11);
    }

    public final int d(short[] sArr, int i9, int i10, int i11) {
        int i12 = i9 * this.f17251b;
        int i13 = 255;
        int i14 = 1;
        int i15 = 0;
        int i16 = 0;
        while (i10 <= i11) {
            int i17 = 0;
            for (int i18 = 0; i18 < i10; i18++) {
                i17 += Math.abs(sArr[i12 + i18] - sArr[(i12 + i10) + i18]);
            }
            if (i17 * i15 < i14 * i10) {
                i15 = i10;
                i14 = i17;
            }
            if (i17 * i13 > i16 * i10) {
                i13 = i10;
                i16 = i17;
            }
            i10++;
        }
        this.f17268u = i14 / i15;
        this.f17269v = i16 / i13;
        return i15;
    }

    public final void f() {
        float f9;
        double d4;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j9;
        long j10;
        int i16 = this.m;
        float f10 = this.f17252c;
        float f11 = this.f17253d;
        double d7 = f10 / f11;
        float f12 = this.f17254e * f11;
        int i17 = this.f17250a;
        int i18 = this.f17251b;
        int i19 = 0;
        int i20 = 1;
        if (d7 > 1.0000100135803223d || d7 < 0.9999899864196777d) {
            int i21 = this.f17260k;
            int i22 = this.f17257h;
            if (i21 >= i22) {
                int i23 = 0;
                while (true) {
                    int i24 = this.f17265r;
                    if (i24 > 0) {
                        int min = Math.min(i22, i24);
                        a(this.f17259j, i23, min);
                        this.f17265r -= min;
                        i23 += min;
                        f9 = f12;
                        d4 = d7;
                    } else {
                        short[] sArr = this.f17259j;
                        int i25 = i17 > 4000 ? i17 / 4000 : i20;
                        int i26 = this.f17256g;
                        int i27 = this.f17255f;
                        if (i18 == i20 && i25 == i20) {
                            i9 = d(sArr, i23, i27, i26);
                            f9 = f12;
                            d4 = d7;
                        } else {
                            b(sArr, i23, i25);
                            f9 = f12;
                            d4 = d7;
                            short[] sArr2 = this.f17258i;
                            int d9 = d(sArr2, i19, i27 / i25, i26 / i25);
                            if (i25 != 1) {
                                int i28 = d9 * i25;
                                int i29 = i25 * 4;
                                int i30 = i28 - i29;
                                int i31 = i28 + i29;
                                if (i30 >= i27) {
                                    i27 = i30;
                                }
                                if (i31 <= i26) {
                                    i26 = i31;
                                }
                                if (i18 == 1) {
                                    i9 = d(sArr, i23, i27, i26);
                                } else {
                                    b(sArr, i23, 1);
                                    i9 = d(sArr2, i19, i27, i26);
                                }
                            } else {
                                i9 = d9;
                            }
                        }
                        int i32 = this.f17268u;
                        int i33 = this.f17269v;
                        if (i32 == 0 || (i10 = this.f17266s) == 0 || i33 > i32 * 3 || i32 * 2 <= this.f17267t * 3) {
                            i10 = i9;
                        }
                        this.f17267t = i32;
                        this.f17266s = i9;
                        if (d4 > 1.0d) {
                            short[] sArr3 = this.f17259j;
                            if (d4 >= 2.0d) {
                                double d10 = (i10 / (d4 - 1.0d)) + this.f17270w;
                                i12 = (int) Math.round(d10);
                                this.f17270w = d10 - i12;
                            } else {
                                double d11 = (((2.0d - d4) * i10) / (d4 - 1.0d)) + this.f17270w;
                                int round = (int) Math.round(d11);
                                this.f17265r = round;
                                this.f17270w = d11 - round;
                                i12 = i10;
                            }
                            short[] c3 = c(this.l, this.m, i12);
                            this.l = c3;
                            int i34 = i23 + i10;
                            int i35 = i23;
                            int i36 = i12;
                            e(i36, this.f17251b, c3, this.m, sArr3, i35, sArr3, i34);
                            this.m += i36;
                            i23 = i10 + i36 + i35;
                        } else {
                            int i37 = i23;
                            short[] sArr4 = this.f17259j;
                            if (d4 < 0.5d) {
                                double d12 = ((i10 * d4) / (1.0d - d4)) + this.f17270w;
                                int round2 = (int) Math.round(d12);
                                this.f17270w = d12 - round2;
                                i11 = round2;
                            } else {
                                double d13 = ((((d4 * 2.0d) - 1.0d) * i10) / (1.0d - d4)) + this.f17270w;
                                int round3 = (int) Math.round(d13);
                                this.f17265r = round3;
                                this.f17270w = d13 - round3;
                                i11 = i10;
                            }
                            int i38 = i10 + i11;
                            short[] c9 = c(this.l, this.m, i38);
                            this.l = c9;
                            System.arraycopy(sArr4, i37 * i18, c9, this.m * i18, i10 * i18);
                            e(i11, this.f17251b, this.l, this.m + i10, sArr4, i37 + i10, sArr4, i37);
                            this.m += i38;
                            i23 = i37 + i11;
                        }
                    }
                    if (i23 + i22 > i21) {
                        break;
                    }
                    i19 = 0;
                    i20 = 1;
                    f12 = f9;
                    d7 = d4;
                }
                int i39 = this.f17260k - i23;
                short[] sArr5 = this.f17259j;
                System.arraycopy(sArr5, i23 * i18, sArr5, 0, i39 * i18);
                this.f17260k = i39;
                if (f9 != 1.0f || this.m == i16) {
                }
                long j11 = (long) (i17 / f9);
                long j12 = i17;
                while (j11 != 0 && j12 != 0 && j11 % 2 == 0 && j12 % 2 == 0) {
                    j11 /= 2;
                    j12 /= 2;
                }
                int i40 = this.m - i16;
                short[] c10 = c(this.f17261n, this.f17262o, i40);
                this.f17261n = c10;
                System.arraycopy(this.l, i16 * i18, c10, this.f17262o * i18, i40 * i18);
                this.m = i16;
                this.f17262o += i40;
                int i41 = 0;
                while (true) {
                    i13 = this.f17262o;
                    i14 = i13 - 1;
                    if (i41 >= i14) {
                        break;
                    }
                    while (true) {
                        i15 = this.f17263p + 1;
                        j9 = i15;
                        long j13 = j9 * j11;
                        j10 = this.f17264q;
                        if (j13 <= j10 * j12) {
                            break;
                        }
                        this.l = c(this.l, this.m, 1);
                        int i42 = 0;
                        while (i42 < i18) {
                            short[] sArr6 = this.l;
                            int i43 = (this.m * i18) + i42;
                            short[] sArr7 = this.f17261n;
                            int i44 = (i41 * i18) + i42;
                            short s5 = sArr7[i44];
                            short s9 = sArr7[i44 + i18];
                            long j14 = j11;
                            int i45 = i41;
                            long j15 = (r12 + 1) * j14;
                            long j16 = j15 - (this.f17264q * j12);
                            long j17 = j15 - (this.f17263p * j14);
                            sArr6[i43] = (short) ((((j17 - j16) * s9) + (s5 * j16)) / j17);
                            i42++;
                            i41 = i45;
                            j11 = j14;
                        }
                        this.f17264q++;
                        this.m++;
                        i41 = i41;
                        j11 = j11;
                    }
                    long j18 = j11;
                    int i46 = i41;
                    this.f17263p = i15;
                    if (j9 == j12) {
                        this.f17263p = 0;
                        AbstractC1506a.i(j10 == j18);
                        this.f17264q = 0;
                    }
                    i41 = i46 + 1;
                    j11 = j18;
                }
                if (i14 == 0) {
                    return;
                }
                short[] sArr8 = this.f17261n;
                System.arraycopy(sArr8, i14 * i18, sArr8, 0, (i13 - i14) * i18);
                this.f17262o -= i14;
                return;
            }
        } else {
            a(this.f17259j, 0, this.f17260k);
            this.f17260k = 0;
        }
        f9 = f12;
        if (f9 != 1.0f) {
        }
    }
}
