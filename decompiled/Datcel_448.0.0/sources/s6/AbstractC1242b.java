package s6;

import E.g;
import V5.p;
import java.util.Arrays;
import q6.C1172f;

/* renamed from: s6.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1242b {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f16040a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* renamed from: b, reason: collision with root package name */
    public static final int[][] f16041b = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: c, reason: collision with root package name */
    public static final int[][] f16042c = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: d, reason: collision with root package name */
    public static final int[][] f16043d = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* renamed from: e, reason: collision with root package name */
    public static final int[][] f16044e = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    public static int a(g gVar, boolean z8) {
        int i9 = gVar.f1682b;
        int i10 = gVar.f1683c;
        int i11 = z8 ? i10 : i9;
        if (!z8) {
            i9 = i10;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            byte b9 = -1;
            int i14 = 0;
            for (int i15 = 0; i15 < i9; i15++) {
                byte[][] bArr = (byte[][]) gVar.f1684d;
                byte b10 = z8 ? bArr[i13][i15] : bArr[i15][i13];
                if (b10 == b9) {
                    i14++;
                } else {
                    if (i14 >= 5) {
                        i12 += i14 - 2;
                    }
                    i14 = 1;
                    b9 = b10;
                }
            }
            if (i14 >= 5) {
                i12 = (i14 - 2) + i12;
            }
        }
        return i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(Z5.a aVar, int i9, C1172f c1172f, int i10, g gVar) {
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z8;
        int i15;
        int i16;
        int i17;
        int i18;
        for (byte[] bArr : (byte[][]) gVar.f1684d) {
            Arrays.fill(bArr, (byte) -1);
        }
        int length = f16041b[0].length;
        e(0, 0, gVar);
        int i19 = gVar.f1682b;
        int i20 = i19 - length;
        e(i20, 0, gVar);
        e(0, i20, gVar);
        d(0, 7, gVar);
        int i21 = i19 - 8;
        d(i21, 7, gVar);
        d(0, i21, gVar);
        f(7, 0, gVar);
        int i22 = gVar.f1683c;
        int i23 = i22 - 8;
        f(i23, 0, gVar);
        int i24 = i22 - 7;
        f(7, i24, gVar);
        if (gVar.e(8, i23) == 0) {
            throw new p();
        }
        gVar.g(8, i23, 1);
        int i25 = c1172f.f15630a;
        if (i25 < 2) {
            i11 = 0;
            i12 = 1;
        } else {
            i11 = 0;
            int[] iArr = f16043d[i25 - 1];
            i12 = 1;
            int length2 = iArr.length;
            int i26 = 0;
            while (i26 < length2) {
                int i27 = iArr[i26];
                if (i27 >= 0) {
                    int length3 = iArr.length;
                    int i28 = 0;
                    while (i28 < length3) {
                        int i29 = iArr[i28];
                        if (i29 >= 0 && g(gVar.e(i29, i27))) {
                            int i30 = i29 - 2;
                            int i31 = i27 - 2;
                            i13 = length3;
                            i14 = i19;
                            int i32 = 0;
                            while (true) {
                                if (i32 >= 5) {
                                    break;
                                }
                                int[] iArr2 = f16042c[i32];
                                int i33 = i32;
                                int i34 = 0;
                                for (int i35 = 5; i34 < i35; i35 = 5) {
                                    int i36 = i34;
                                    gVar.g(i30 + i34, i31 + i33, iArr2[i36]);
                                    i34 = i36 + 1;
                                    iArr = iArr;
                                }
                                i32 = i33 + 1;
                            }
                        } else {
                            i13 = length3;
                            i14 = i19;
                        }
                        i28++;
                        length3 = i13;
                        i19 = i14;
                        iArr = iArr;
                    }
                }
                i26++;
                i19 = i19;
                iArr = iArr;
            }
        }
        int i37 = i19;
        int i38 = 8;
        while (i38 < i21) {
            int i39 = i38 + 1;
            int i40 = i39 % 2;
            if (g(gVar.e(i38, 6))) {
                gVar.g(i38, 6, i40);
            }
            if (g(gVar.e(6, i38))) {
                gVar.g(6, i38, i40);
            }
            i38 = i39;
        }
        Z5.a aVar2 = new Z5.a();
        if (i10 < 0 || i10 >= 8) {
            throw new p("Invalid mask pattern");
        }
        int i41 = 1;
        if (i9 != 1) {
            i41 = 2;
            if (i9 == 2) {
                i41 = 0;
            } else if (i9 == 3) {
                i41 = 3;
            } else if (i9 != 4) {
                throw null;
            }
        }
        int i42 = (i41 << 3) | i10;
        aVar2.b(i42, 5);
        aVar2.b(c(i42, 1335), 10);
        Z5.a aVar3 = new Z5.a();
        aVar3.b(21522, 15);
        if (aVar2.f8176b != aVar3.f8176b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i43 = i11;
        while (true) {
            int[] iArr3 = aVar2.f8175a;
            if (i43 >= iArr3.length) {
                break;
            }
            iArr3[i43] = iArr3[i43] ^ aVar3.f8175a[i43];
            i43++;
        }
        if (aVar2.f8176b != 15) {
            throw new p("should not happen but we got: " + aVar2.f8176b);
        }
        int i44 = i11;
        while (true) {
            int i45 = aVar2.f8176b;
            if (i44 >= i45) {
                break;
            }
            boolean d4 = aVar2.d((i45 - 1) - i44);
            int[] iArr4 = f16044e[i44];
            gVar.h(iArr4[i11], iArr4[i12], d4);
            if (i44 < 8) {
                gVar.h((i37 - i44) - 1, 8, d4);
            } else {
                gVar.h(8, (i44 - 8) + i24, d4);
            }
            i44++;
        }
        if (i25 >= 7) {
            Z5.a aVar4 = new Z5.a();
            aVar4.b(i25, 6);
            aVar4.b(c(i25, 7973), 12);
            if (aVar4.f8176b != 18) {
                throw new p("should not happen but we got: " + aVar4.f8176b);
            }
            int i46 = 17;
            for (int i47 = i11; i47 < 6; i47++) {
                for (int i48 = i11; i48 < 3; i48++) {
                    boolean d7 = aVar4.d(i46);
                    i46--;
                    int i49 = (i22 - 11) + i48;
                    gVar.h(i47, i49, d7);
                    gVar.h(i49, i47, d7);
                }
            }
        }
        int i50 = i37 - 1;
        int i51 = i22 - 1;
        int i52 = i11;
        int i53 = -1;
        while (i50 > 0) {
            if (i50 == 6) {
                i50--;
            }
            while (i51 >= 0 && i51 < i22) {
                for (int i54 = i11; i54 < 2; i54++) {
                    int i55 = i50 - i54;
                    if (g(gVar.e(i55, i51))) {
                        if (i52 < aVar.f8176b) {
                            z8 = aVar.d(i52);
                            i52++;
                        } else {
                            z8 = i11;
                        }
                        if (i10 != -1) {
                            switch (i10) {
                                case 0:
                                    i15 = i51 + i55;
                                    i16 = i15 & 1;
                                    if ((i16 != 0 ? i12 : i11) != 0) {
                                        z8 = !z8;
                                        break;
                                    }
                                    break;
                                case 1:
                                    i16 = i51 & 1;
                                    if ((i16 != 0 ? i12 : i11) != 0) {
                                    }
                                    break;
                                case 2:
                                    i16 = i55 % 3;
                                    if ((i16 != 0 ? i12 : i11) != 0) {
                                    }
                                    break;
                                case 3:
                                    i16 = (i51 + i55) % 3;
                                    if ((i16 != 0 ? i12 : i11) != 0) {
                                    }
                                    break;
                                case 4:
                                    i16 = ((i55 / 3) + (i51 / 2)) & 1;
                                    if ((i16 != 0 ? i12 : i11) != 0) {
                                    }
                                    break;
                                case 5:
                                    int i56 = i51 * i55;
                                    i16 = (i56 % 3) + (i56 & 1);
                                    if ((i16 != 0 ? i12 : i11) != 0) {
                                    }
                                    break;
                                case 6:
                                    int i57 = i51 * i55;
                                    i17 = i57 & 1;
                                    i18 = i57 % 3;
                                    i15 = i18 + i17;
                                    i16 = i15 & 1;
                                    if ((i16 != 0 ? i12 : i11) != 0) {
                                    }
                                    break;
                                case 7:
                                    i18 = (i51 * i55) % 3;
                                    i17 = (i51 + i55) & 1;
                                    i15 = i18 + i17;
                                    i16 = i15 & 1;
                                    if ((i16 != 0 ? i12 : i11) != 0) {
                                    }
                                    break;
                                default:
                                    throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(i10)));
                            }
                        }
                        gVar.h(i55, i51, z8);
                    }
                }
                i51 += i53;
            }
            i53 = -i53;
            i51 += i53;
            i50 -= 2;
        }
        if (i52 == aVar.f8176b) {
            return;
        }
        throw new p("Not all bits consumed: " + i52 + '/' + aVar.f8176b);
    }

    public static int c(int i9, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i10);
        int i11 = 32 - numberOfLeadingZeros;
        int i12 = i9 << (31 - numberOfLeadingZeros);
        while (32 - Integer.numberOfLeadingZeros(i12) >= i11) {
            i12 ^= i10 << ((32 - Integer.numberOfLeadingZeros(i12)) - i11);
        }
        return i12;
    }

    public static void d(int i9, int i10, g gVar) {
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = i9 + i11;
            if (!g(gVar.e(i12, i10))) {
                throw new p();
            }
            gVar.g(i12, i10, 0);
        }
    }

    public static void e(int i9, int i10, g gVar) {
        for (int i11 = 0; i11 < 7; i11++) {
            int[] iArr = f16041b[i11];
            for (int i12 = 0; i12 < 7; i12++) {
                gVar.g(i9 + i12, i10 + i11, iArr[i12]);
            }
        }
    }

    public static void f(int i9, int i10, g gVar) {
        for (int i11 = 0; i11 < 7; i11++) {
            int i12 = i10 + i11;
            if (!g(gVar.e(i9, i12))) {
                throw new p();
            }
            gVar.g(i9, i12, 0);
        }
    }

    public static boolean g(int i9) {
        return i9 == -1;
    }
}
