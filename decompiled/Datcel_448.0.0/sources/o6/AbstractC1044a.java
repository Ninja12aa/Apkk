package o6;

import V5.o;
import Z5.b;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: o6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1044a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f14704a = {0, 4, 1, 5};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f14705b = {6, 2, 7, 3};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f14706c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f14707d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    public static ArrayList a(b bVar) {
        ArrayList arrayList = new ArrayList();
        int i9 = bVar.f8178b;
        if (i9 > 0) {
            o[] oVarArr = new o[8];
            int[] iArr = f14706c;
            int i10 = bVar.f8177a;
            int i11 = 0;
            int i12 = 0;
            o[] c3 = c(bVar, i9, i10, 0, 0, iArr);
            int[] iArr2 = f14704a;
            for (int i13 = 0; i13 < 4; i13++) {
                oVarArr[iArr2[i13]] = c3[i13];
            }
            o oVar = oVarArr[4];
            if (oVar != null) {
                i12 = (int) oVar.f7104a;
                i11 = (int) oVar.f7105b;
            }
            o[] c9 = c(bVar, i9, i10, i11, i12, f14707d);
            int[] iArr3 = f14705b;
            for (int i14 = 0; i14 < 4; i14++) {
                oVarArr[iArr3[i14]] = c9[i14];
            }
            if (oVarArr[0] != null || oVarArr[3] != null) {
                arrayList.add(oVarArr);
            }
        }
        return arrayList;
    }

    public static int[] b(b bVar, int i9, int i10, int i11, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i12 = 0;
        while (bVar.b(i9, i10) && i9 > 0) {
            int i13 = i12 + 1;
            if (i12 >= 3) {
                break;
            }
            i9--;
            i12 = i13;
        }
        int length = iArr.length;
        int i14 = i9;
        int i15 = 0;
        boolean z8 = false;
        while (i9 < i11) {
            if (bVar.b(i9, i10) != z8) {
                iArr2[i15] = iArr2[i15] + 1;
            } else {
                if (i15 != length - 1) {
                    i15++;
                } else {
                    if (d(iArr2, iArr) < 0.42f) {
                        return new int[]{i14, i9};
                    }
                    i14 += iArr2[0] + iArr2[1];
                    int i16 = i15 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i16);
                    iArr2[i16] = 0;
                    iArr2[i15] = 0;
                    i15--;
                }
                iArr2[i15] = 1;
                z8 = !z8;
            }
            i9++;
        }
        if (i15 != length - 1 || d(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i14, i9 - 1};
    }

    public static o[] c(b bVar, int i9, int i10, int i11, int i12, int[] iArr) {
        b bVar2;
        int i13;
        int[] iArr2;
        boolean z8;
        int i14;
        int[] b9;
        o[] oVarArr = new o[4];
        int[] iArr3 = new int[iArr.length];
        int i15 = i11;
        while (true) {
            bVar2 = bVar;
            i13 = i10;
            if (i15 >= i9) {
                iArr2 = iArr;
                z8 = false;
                i14 = i15;
                break;
            }
            int i16 = i12;
            iArr2 = iArr;
            int[] b10 = b(bVar2, i16, i15, i13, iArr2, iArr3);
            if (b10 != null) {
                while (true) {
                    i14 = i15;
                    if (i14 <= 0 || (b9 = b(bVar2, i16, i14 - 1, i13, iArr2, iArr3)) == null) {
                        break;
                    }
                    b10 = b9;
                }
                float f9 = i14;
                oVarArr[0] = new o(b10[0], f9);
                oVarArr[1] = new o(b10[1], f9);
                z8 = true;
            } else {
                i15 += 5;
                bVar = bVar2;
                i12 = i16;
                i10 = i13;
                iArr = iArr2;
            }
        }
        int i17 = i14 + 1;
        if (z8) {
            int[] iArr4 = {(int) oVarArr[0].f7104a, (int) oVarArr[1].f7104a};
            int i18 = i17;
            int i19 = 0;
            while (i18 < i9) {
                int[] b11 = b(bVar2, iArr4[0], i18, i13, iArr2, iArr3);
                if (b11 != null && Math.abs(iArr4[0] - b11[0]) < 5 && Math.abs(iArr4[1] - b11[1]) < 5) {
                    iArr4 = b11;
                    i19 = 0;
                } else {
                    if (i19 > 25) {
                        break;
                    }
                    i19++;
                }
                i18++;
            }
            i17 = i18 - (i19 + 1);
            float f10 = i17;
            oVarArr[2] = new o(iArr4[0], f10);
            oVarArr[3] = new o(iArr4[1], f10);
        }
        if (i17 - i14 < 10) {
            Arrays.fill(oVarArr, (Object) null);
        }
        return oVarArr;
    }

    public static float d(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i9 += iArr[i11];
            i10 += iArr2[i11];
        }
        if (i9 < i10) {
            return Float.POSITIVE_INFINITY;
        }
        float f9 = i9;
        float f10 = f9 / i10;
        float f11 = 0.8f * f10;
        float f12 = 0.0f;
        for (int i12 = 0; i12 < length; i12++) {
            float f13 = iArr2[i12] * f10;
            float f14 = iArr[i12];
            float f15 = f14 > f13 ? f14 - f13 : f13 - f14;
            if (f15 > f11) {
                return Float.POSITIVE_INFINITY;
            }
            f12 += f15;
        }
        return f12 / f9;
    }
}
