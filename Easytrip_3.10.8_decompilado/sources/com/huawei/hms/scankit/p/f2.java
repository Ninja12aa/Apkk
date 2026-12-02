package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* compiled from: Detector.java */
/* loaded from: classes5.dex */
public final class f2 {
    private static final int[] a = {0, 4, 1, 5};
    private static final int[] b = {6, 2, 7, 3};
    private static final int[] c = {8, 1, 1, 1, 1, 1, 1, 3};
    private static final int[] d = {7, 1, 1, 3, 1, 1, 1, 2, 1};
    private static boolean e = false;

    public static o5 a(p pVar, Map<l1, ?> map, boolean z) throws a {
        s b2 = pVar.b();
        a(false);
        List<u6[]> a2 = a(z, b2);
        if (a2.isEmpty()) {
            b2 = b2.clone();
            b2.f();
            a2 = a(z, b2);
            a(true);
        }
        return new o5(b2, a2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r4 != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        r3 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r3.hasNext() == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        r4 = (com.huawei.hms.scankit.p.u6[]) r3.next();
        r7 = r4[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        if (r7 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r2 = (int) java.lang.Math.max(r2, r7.c());
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        r4 = r4[3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (r4 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r2 = java.lang.Math.max(r2, (int) r4.c());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<u6[]> a(boolean z, s sVar) {
        int b2;
        float c2;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            int i3 = i2;
            while (true) {
                if (i >= sVar.c()) {
                    break loop0;
                }
                u6[] a2 = a(sVar, i, i2);
                if (a2[0] == null && a2[3] == null) {
                    break;
                }
                arrayList.add(a2);
                if (!z) {
                    break loop0;
                }
                u6 u6Var = a2[2];
                if (u6Var != null) {
                    b2 = (int) u6Var.b();
                    c2 = a2[2].c();
                } else {
                    b2 = (int) a2[4].b();
                    c2 = a2[4].c();
                }
                i = (int) c2;
                i2 = b2;
                i3 = 1;
            }
            i += 5;
            i2 = 0;
        }
        return arrayList;
    }

    private static u6[] a(s sVar, int i, int i2) {
        int c2 = sVar.c();
        int e2 = sVar.e();
        u6[] u6VarArr = new u6[8];
        a(u6VarArr, a(sVar, c2, e2, i, i2, c), a);
        u6 u6Var = u6VarArr[4];
        if (u6Var != null) {
            i2 = (int) u6Var.b();
            i = (int) u6VarArr[4].c();
        }
        a(u6VarArr, a(sVar, c2, e2, i, i2, d), b);
        return u6VarArr;
    }

    private static void a(u6[] u6VarArr, u6[] u6VarArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            u6VarArr[iArr[i]] = u6VarArr2[i];
        }
    }

    private static u6[] a(s sVar, int i, int i2, int i3, int i4, int[] iArr) {
        boolean z;
        int i5;
        int i6;
        u6[] u6VarArr = new u6[4];
        int[] iArr2 = new int[iArr.length];
        int i7 = i3;
        while (true) {
            if (i7 >= i) {
                z = false;
                break;
            }
            int[] a2 = a(sVar, i4, i7, i2, false, iArr, iArr2);
            if (a2 != null) {
                int i8 = i7;
                int[] iArr3 = a2;
                while (i8 > 0) {
                    int i9 = i8 - 1;
                    int[] a3 = a(sVar, i4, i9, i2, false, iArr, iArr2);
                    if (a3 == null) {
                        break;
                    }
                    iArr3 = a3;
                    i8 = i9;
                }
                float f = i8;
                u6VarArr[0] = new u6(iArr3[0], f);
                u6VarArr[1] = new u6(iArr3[1], f);
                z = true;
                i7 = i8;
            } else {
                i7 += 5;
            }
        }
        int i10 = i7 + 1;
        if (z) {
            int[] iArr4 = {(int) u6VarArr[0].b(), (int) u6VarArr[1].b()};
            int i11 = i10;
            int i12 = 0;
            while (true) {
                if (i11 >= i) {
                    i5 = i12;
                    i6 = i11;
                    break;
                }
                i5 = i12;
                i6 = i11;
                int[] a4 = a(sVar, iArr4[0], i11, i2, false, iArr, iArr2);
                if (a4 != null && Math.abs(iArr4[0] - a4[0]) < 5 && Math.abs(iArr4[1] - a4[1]) < 5) {
                    iArr4 = a4;
                    i12 = 0;
                } else {
                    if (i5 > 25) {
                        break;
                    }
                    i12 = i5 + 1;
                }
                i11 = i6 + 1;
            }
            i10 = i6 - (i5 + 1);
            float f2 = i10;
            u6VarArr[2] = new u6(iArr4[0], f2);
            u6VarArr[3] = new u6(iArr4[1], f2);
        }
        if (i10 - i7 < 10) {
            Arrays.fill(u6VarArr, (Object) null);
        }
        return u6VarArr;
    }

    private static int[] a(s sVar, int i, int i2, int i3, boolean z, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (sVar.b(i, i2) && i > 0) {
            int i5 = i4 + 1;
            if (i4 >= 3) {
                break;
            }
            i--;
            i4 = i5;
        }
        int length = iArr.length;
        boolean z2 = z;
        int i6 = 0;
        int i7 = i;
        while (i < i3) {
            if (sVar.b(i, i2) != z2) {
                iArr2[i6] = iArr2[i6] + 1;
            } else {
                if (i6 != length - 1) {
                    i6++;
                } else {
                    if (a(iArr2, iArr, 0.8f) < 0.42f) {
                        return new int[]{i7, i};
                    }
                    i7 += iArr2[0] + iArr2[1];
                    int i8 = i6 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i8);
                    iArr2[i8] = 0;
                    iArr2[i6] = 0;
                    i6--;
                }
                iArr2[i6] = 1;
                z2 = !z2;
            }
            i++;
        }
        if (i6 != length - 1 || a(iArr2, iArr, 0.8f) >= 0.42f) {
            return null;
        }
        return new int[]{i7, i - 1};
    }

    private static float a(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }

    public static void a(boolean z) {
        e = z;
    }

    public static boolean a() {
        return e;
    }
}
