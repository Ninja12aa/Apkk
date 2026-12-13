package h6;

import V5.m;
import V5.o;
import java.util.Arrays;
import java.util.EnumMap;

/* renamed from: h6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0784a extends h {

    /* renamed from: d, reason: collision with root package name */
    public static final char[] f12351d = "0123456789-$:/.+ABCD".toCharArray();

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f12352e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: f, reason: collision with root package name */
    public static final char[] f12353f = {'A', 'B', 'C', 'D'};

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f12354a = new StringBuilder(20);

    /* renamed from: b, reason: collision with root package name */
    public int[] f12355b = new int[80];

    /* renamed from: c, reason: collision with root package name */
    public int f12356c = 0;

    public static boolean h(char[] cArr, char c3) {
        if (cArr != null) {
            for (char c9 : cArr) {
                if (c9 == c3) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // h6.h
    public final m c(int i9, Z5.a aVar, EnumMap enumMap) {
        int i10;
        int[] iArr;
        int i11;
        Arrays.fill(this.f12355b, 0);
        this.f12356c = 0;
        int f9 = aVar.f(0);
        int i12 = aVar.f8176b;
        if (f9 >= i12) {
            throw V5.i.f7080c;
        }
        int i13 = 1;
        int i14 = 0;
        boolean z8 = true;
        while (f9 < i12) {
            if (aVar.d(f9) != z8) {
                i14++;
            } else {
                int[] iArr2 = this.f12355b;
                int i15 = this.f12356c;
                iArr2[i15] = i14;
                int i16 = i15 + 1;
                this.f12356c = i16;
                if (i16 >= iArr2.length) {
                    int[] iArr3 = new int[i16 << 1];
                    System.arraycopy(iArr2, 0, iArr3, 0, i16);
                    this.f12355b = iArr3;
                }
                z8 = !z8;
                i14 = 1;
            }
            f9++;
        }
        int[] iArr4 = this.f12355b;
        int i17 = this.f12356c;
        iArr4[i17] = i14;
        int i18 = i17 + 1;
        this.f12356c = i18;
        if (i18 >= iArr4.length) {
            int[] iArr5 = new int[i18 << 1];
            System.arraycopy(iArr4, 0, iArr5, 0, i18);
            this.f12355b = iArr5;
        }
        int i19 = 1;
        while (i19 < this.f12356c) {
            int i20 = i(i19);
            if (i20 != -1) {
                char[] cArr = f12351d;
                char c3 = cArr[i20];
                char[] cArr2 = f12353f;
                if (h(cArr2, c3)) {
                    int i21 = 0;
                    for (int i22 = i19; i22 < i19 + 7; i22++) {
                        i21 += this.f12355b[i22];
                    }
                    if (i19 == i13 || this.f12355b[i19 - 1] >= i21 / 2) {
                        StringBuilder sb = this.f12354a;
                        sb.setLength(0);
                        int i23 = i19;
                        while (true) {
                            int i24 = i(i23);
                            if (i24 == -1) {
                                throw V5.i.f7080c;
                            }
                            sb.append((char) i24);
                            i10 = i23 + 8;
                            if ((sb.length() <= i13 || !h(cArr2, cArr[i24])) && i10 < this.f12356c) {
                                i23 = i10;
                                i13 = i13;
                            }
                        }
                        int i25 = i23 + 7;
                        int i26 = this.f12355b[i25];
                        int i27 = 0;
                        for (int i28 = -8; i28 < -1; i28++) {
                            i27 += this.f12355b[i10 + i28];
                        }
                        if (i10 < this.f12356c && i26 < i27 / 2) {
                            throw V5.i.f7080c;
                        }
                        int[] iArr6 = new int[4];
                        iArr6[0] = 0;
                        iArr6[i13] = 0;
                        iArr6[2] = 0;
                        iArr6[3] = 0;
                        int[] iArr7 = new int[4];
                        iArr7[0] = 0;
                        iArr7[i13] = 0;
                        iArr7[2] = 0;
                        iArr7[3] = 0;
                        int length = sb.length() - i13;
                        int i29 = i19;
                        int i30 = 0;
                        while (true) {
                            char charAt = sb.charAt(i30);
                            iArr = f12352e;
                            int i31 = iArr[charAt];
                            int i32 = 6;
                            while (i32 >= 0) {
                                int i33 = (i32 & 1) + ((i31 & 1) << 1);
                                iArr6[i33] = iArr6[i33] + this.f12355b[i29 + i32];
                                iArr7[i33] = iArr7[i33] + 1;
                                i31 >>= 1;
                                i32--;
                                i13 = i13;
                            }
                            int i34 = i13;
                            if (i30 >= length) {
                                break;
                            }
                            i29 += 8;
                            i30++;
                            i13 = i34;
                        }
                        float[] fArr = new float[4];
                        float[] fArr2 = new float[4];
                        int i35 = 0;
                        for (int i36 = 2; i35 < i36; i36 = 2) {
                            fArr2[i35] = 0.0f;
                            int i37 = i35 + 2;
                            float f10 = iArr6[i37];
                            float f11 = iArr7[i37];
                            float f12 = ((f10 / f11) + (iArr6[i35] / iArr7[i35])) / 2.0f;
                            fArr2[i37] = f12;
                            fArr[i35] = f12;
                            fArr[i37] = ((f10 * 2.0f) + 1.5f) / f11;
                            i35++;
                        }
                        int i38 = i19;
                        int i39 = 0;
                        loop8: while (true) {
                            int i40 = iArr[sb.charAt(i39)];
                            for (int i41 = 6; i41 >= 0; i41--) {
                                int i42 = (i41 & 1) + ((i40 & 1) << 1);
                                float f13 = this.f12355b[i38 + i41];
                                if (f13 < fArr2[i42] || f13 > fArr[i42]) {
                                    break loop8;
                                }
                                i40 >>= 1;
                            }
                            if (i39 >= length) {
                                for (int i43 = 0; i43 < sb.length(); i43++) {
                                    sb.setCharAt(i43, cArr[sb.charAt(i43)]);
                                }
                                if (!h(cArr2, sb.charAt(0))) {
                                    throw V5.i.f7080c;
                                }
                                if (!h(cArr2, sb.charAt(sb.length() - 1))) {
                                    throw V5.i.f7080c;
                                }
                                if (sb.length() <= 3) {
                                    throw V5.i.f7080c;
                                }
                                if (enumMap == null || !enumMap.containsKey(V5.c.f7064u)) {
                                    sb.deleteCharAt(sb.length() - 1);
                                    i11 = 0;
                                    sb.deleteCharAt(0);
                                } else {
                                    i11 = 0;
                                }
                                int i44 = i11;
                                while (i11 < i19) {
                                    i44 += this.f12355b[i11];
                                    i11++;
                                }
                                float f14 = i44;
                                while (i19 < i25) {
                                    i44 += this.f12355b[i19];
                                    i19++;
                                }
                                float f15 = i9;
                                return new m(sb.toString(), null, new o[]{new o(f14, f15), new o(i44, f15)}, V5.a.f7044b);
                            }
                            i38 += 8;
                            i39++;
                        }
                        throw V5.i.f7080c;
                    }
                }
            }
            i19 += 2;
            i13 = i13;
        }
        throw V5.i.f7080c;
    }

    public final int i(int i9) {
        int i10 = i9 + 7;
        if (i10 >= this.f12356c) {
            return -1;
        }
        int[] iArr = this.f12355b;
        int i11 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        int i12 = 0;
        int i13 = Integer.MAX_VALUE;
        int i14 = 0;
        for (int i15 = i9; i15 < i10; i15 += 2) {
            int i16 = iArr[i15];
            if (i16 < i13) {
                i13 = i16;
            }
            if (i16 > i14) {
                i14 = i16;
            }
        }
        int i17 = (i13 + i14) / 2;
        int i18 = 0;
        for (int i19 = i9 + 1; i19 < i10; i19 += 2) {
            int i20 = iArr[i19];
            if (i20 < i11) {
                i11 = i20;
            }
            if (i20 > i18) {
                i18 = i20;
            }
        }
        int i21 = (i11 + i18) / 2;
        int i22 = 128;
        int i23 = 0;
        for (int i24 = 0; i24 < 7; i24++) {
            i22 >>= 1;
            if (iArr[i9 + i24] > ((i24 & 1) == 0 ? i17 : i21)) {
                i23 |= i22;
            }
        }
        while (true) {
            int[] iArr2 = f12352e;
            if (i12 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i12] == i23) {
                return i12;
            }
            i12++;
        }
    }
}
