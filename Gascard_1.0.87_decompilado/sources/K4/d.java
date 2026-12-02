package K4;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Arrays;
import u0.j;
import y4.g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f1689a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* renamed from: b, reason: collision with root package name */
    public static final int[][] f1690b = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: c, reason: collision with root package name */
    public static final int[][] f1691c = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: d, reason: collision with root package name */
    public static final int[][] f1692d = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, RecognitionOptions.ITF, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* renamed from: e, reason: collision with root package name */
    public static final int[][] f1693e = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    public static int a(b bVar, boolean z3) {
        int i6;
        byte b6;
        int i7 = bVar.f1685L;
        int i8 = bVar.f1686M;
        if (z3) {
            i6 = i8;
        } else {
            i6 = i7;
        }
        if (!z3) {
            i7 = i8;
        }
        byte[][] bArr = (byte[][]) bVar.f1687Q;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            byte b7 = -1;
            int i11 = 0;
            for (int i12 = 0; i12 < i7; i12++) {
                if (z3) {
                    b6 = bArr[i10][i12];
                } else {
                    b6 = bArr[i12][i10];
                }
                if (b6 == b7) {
                    i11++;
                } else {
                    if (i11 >= 5) {
                        i9 += i11 - 2;
                    }
                    i11 = 1;
                    b7 = b6;
                }
            }
            if (i11 >= 5) {
                i9 = (i11 - 2) + i9;
            }
        }
        return i9;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:80:0x01dc. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0224  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(B4.a aVar, J4.a aVar2, J4.d dVar, int i6, b bVar) {
        int i7;
        int i8;
        int i9;
        boolean z3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        byte[][] bArr = (byte[][]) bVar.f1687Q;
        int i15 = bVar.f1685L;
        int i16 = bVar.f1686M;
        for (byte[] bArr2 : bArr) {
            Arrays.fill(bArr2, (byte) -1);
        }
        int length = f1690b[0].length;
        e(0, 0, bVar);
        int i17 = i15 - length;
        e(i17, 0, bVar);
        e(0, i17, bVar);
        d(0, 7, bVar);
        int i18 = i15 - 8;
        d(i18, 7, bVar);
        d(0, i18, bVar);
        f(7, 0, bVar);
        int i19 = i16 - 8;
        f(i19, 0, bVar);
        int i20 = i16 - 7;
        f(7, i20, bVar);
        if (bVar.c(8, i19) != 0) {
            bVar.k(8, i19, 1);
            int i21 = dVar.f1587a;
            int i22 = 5;
            if (i21 < 2) {
                i7 = 0;
                i8 = 1;
            } else {
                int[] iArr = f1692d[i21 - 1];
                i7 = 0;
                int length2 = iArr.length;
                i8 = 1;
                int i23 = 0;
                while (i23 < length2) {
                    int i24 = iArr[i23];
                    if (i24 >= 0) {
                        int length3 = iArr.length;
                        int i25 = 0;
                        while (i25 < length3) {
                            int i26 = iArr[i25];
                            if (i26 >= 0 && g(bVar.c(i26, i24))) {
                                int i27 = i26 - 2;
                                int i28 = i24 - 2;
                                i9 = i25;
                                int i29 = 0;
                                while (i29 < i22) {
                                    int[] iArr2 = f1691c[i29];
                                    int i30 = i29;
                                    int i31 = 0;
                                    while (i31 < i22) {
                                        int i32 = i31;
                                        bVar.k(i27 + i31, i28 + i30, iArr2[i32]);
                                        i31 = i32 + 1;
                                        i15 = i15;
                                        i22 = 5;
                                    }
                                    i29 = i30 + 1;
                                    i22 = 5;
                                }
                            } else {
                                i9 = i25;
                            }
                            i25 = i9 + 1;
                            i15 = i15;
                            i22 = 5;
                        }
                    }
                    i23++;
                    i15 = i15;
                    i22 = 5;
                }
            }
            int i33 = i15;
            int i34 = 8;
            while (i34 < i18) {
                int i35 = i34 + 1;
                int i36 = i35 % 2;
                if (g(bVar.c(i34, 6))) {
                    bVar.k(i34, 6, i36);
                }
                if (g(bVar.c(6, i34))) {
                    bVar.k(6, i34, i36);
                }
                i34 = i35;
            }
            B4.a aVar3 = new B4.a();
            if (i6 >= 0 && i6 < 8) {
                int a6 = (aVar2.a() << 3) | i6;
                aVar3.b(a6, 5);
                aVar3.b(c(a6, 1335), 10);
                B4.a aVar4 = new B4.a();
                aVar4.b(21522, 15);
                if (aVar3.f664L == aVar4.f664L) {
                    int i37 = i7;
                    while (true) {
                        int[] iArr3 = aVar3.f663H;
                        if (i37 >= iArr3.length) {
                            break;
                        }
                        iArr3[i37] = iArr3[i37] ^ aVar4.f663H[i37];
                        i37++;
                    }
                    if (aVar3.f664L == 15) {
                        int i38 = i7;
                        while (true) {
                            int i39 = aVar3.f664L;
                            if (i38 >= i39) {
                                break;
                            }
                            boolean d6 = aVar3.d((i39 - 1) - i38);
                            int[] iArr4 = f1693e[i38];
                            bVar.l(iArr4[i7], iArr4[i8], d6);
                            if (i38 < 8) {
                                bVar.l((i33 - i38) - 1, 8, d6);
                            } else {
                                bVar.l(8, (i38 - 8) + i20, d6);
                            }
                            i38++;
                        }
                        if (i21 >= 7) {
                            B4.a aVar5 = new B4.a();
                            aVar5.b(i21, 6);
                            aVar5.b(c(i21, 7973), 12);
                            if (aVar5.f664L == 18) {
                                int i40 = 17;
                                for (int i41 = i7; i41 < 6; i41++) {
                                    for (int i42 = i7; i42 < 3; i42++) {
                                        boolean d7 = aVar5.d(i40);
                                        i40--;
                                        int i43 = (i16 - 11) + i42;
                                        bVar.l(i41, i43, d7);
                                        bVar.l(i43, i41, d7);
                                    }
                                }
                            } else {
                                throw new Exception("should not happen but we got: " + aVar5.f664L);
                            }
                        }
                        int i44 = i33 - 1;
                        int i45 = i16 - 1;
                        int i46 = i7;
                        int i47 = -1;
                        while (i44 > 0) {
                            if (i44 == 6) {
                                i44--;
                            }
                            while (i45 >= 0 && i45 < i16) {
                                for (int i48 = i7; i48 < 2; i48++) {
                                    int i49 = i44 - i48;
                                    if (g(bVar.c(i49, i45))) {
                                        if (i46 < aVar.f664L) {
                                            z3 = aVar.d(i46);
                                            i46++;
                                        } else {
                                            z3 = i7;
                                        }
                                        if (i6 != -1) {
                                            switch (i6) {
                                                case 0:
                                                    i10 = i45 + i49;
                                                    i11 = i10 & 1;
                                                    if (i11 != 0) {
                                                        i14 = i8;
                                                    } else {
                                                        i14 = i7;
                                                    }
                                                    if (i14 != 0) {
                                                        z3 = !z3;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    i11 = i45 & 1;
                                                    if (i11 != 0) {
                                                    }
                                                    if (i14 != 0) {
                                                    }
                                                    break;
                                                case 2:
                                                    i11 = i49 % 3;
                                                    if (i11 != 0) {
                                                    }
                                                    if (i14 != 0) {
                                                    }
                                                    break;
                                                case 3:
                                                    i11 = (i45 + i49) % 3;
                                                    if (i11 != 0) {
                                                    }
                                                    if (i14 != 0) {
                                                    }
                                                    break;
                                                case 4:
                                                    i11 = ((i49 / 3) + (i45 / 2)) & 1;
                                                    if (i11 != 0) {
                                                    }
                                                    if (i14 != 0) {
                                                    }
                                                    break;
                                                case 5:
                                                    int i50 = i45 * i49;
                                                    i11 = (i50 % 3) + (i50 & 1);
                                                    if (i11 != 0) {
                                                    }
                                                    if (i14 != 0) {
                                                    }
                                                    break;
                                                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                    int i51 = i45 * i49;
                                                    i12 = i51 & 1;
                                                    i13 = i51 % 3;
                                                    i10 = i13 + i12;
                                                    i11 = i10 & 1;
                                                    if (i11 != 0) {
                                                    }
                                                    if (i14 != 0) {
                                                    }
                                                    break;
                                                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                    i13 = (i45 * i49) % 3;
                                                    i12 = (i45 + i49) & 1;
                                                    i10 = i13 + i12;
                                                    i11 = i10 & 1;
                                                    if (i11 != 0) {
                                                    }
                                                    if (i14 != 0) {
                                                    }
                                                    break;
                                                default:
                                                    throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(i6)));
                                            }
                                        }
                                        bVar.l(i49, i45, z3);
                                    }
                                }
                                i45 += i47;
                            }
                            i47 = -i47;
                            i45 += i47;
                            i44 -= 2;
                        }
                        if (i46 == aVar.f664L) {
                            return;
                        }
                        throw new Exception("Not all bits consumed: " + i46 + '/' + aVar.f664L);
                    }
                    throw new Exception("should not happen but we got: " + aVar3.f664L);
                }
                throw new IllegalArgumentException("Sizes don't match");
            }
            throw new Exception("Invalid mask pattern");
        }
        throw new g();
    }

    public static int c(int i6, int i7) {
        if (i7 != 0) {
            int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i7);
            int i8 = 32 - numberOfLeadingZeros;
            int i9 = i6 << (31 - numberOfLeadingZeros);
            while (32 - Integer.numberOfLeadingZeros(i9) >= i8) {
                i9 ^= i7 << ((32 - Integer.numberOfLeadingZeros(i9)) - i8);
            }
            return i9;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    public static void d(int i6, int i7, b bVar) {
        for (int i8 = 0; i8 < 8; i8++) {
            int i9 = i6 + i8;
            if (g(bVar.c(i9, i7))) {
                bVar.k(i9, i7, 0);
            } else {
                throw new g();
            }
        }
    }

    public static void e(int i6, int i7, b bVar) {
        for (int i8 = 0; i8 < 7; i8++) {
            int[] iArr = f1690b[i8];
            for (int i9 = 0; i9 < 7; i9++) {
                bVar.k(i6 + i9, i7 + i8, iArr[i9]);
            }
        }
    }

    public static void f(int i6, int i7, b bVar) {
        for (int i8 = 0; i8 < 7; i8++) {
            int i9 = i7 + i8;
            if (g(bVar.c(i6, i9))) {
                bVar.k(i6, i9, 0);
            } else {
                throw new g();
            }
        }
    }

    public static boolean g(int i6) {
        if (i6 == -1) {
            return true;
        }
        return false;
    }
}
