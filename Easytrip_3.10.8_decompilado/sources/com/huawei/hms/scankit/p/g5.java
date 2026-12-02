package com.huawei.hms.scankit.p;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: OneDReader.java */
/* loaded from: classes5.dex */
public abstract class g5 implements o6 {
    private s6 b(p pVar, Map<l1, ?> map) throws a {
        int e = pVar.e();
        int c = pVar.c();
        r rVar = new r(e);
        int max = Math.max(1, c >> 5);
        int i = c / 2;
        if (map != null) {
            l1 l1Var = l1.PHOTO_MODE_NUM;
            if (map.containsKey(l1Var)) {
                i += (((Integer) map.get(l1Var)).intValue() * max) / 3;
            }
        }
        int i2 = i;
        int i3 = 0;
        while (i3 < 15) {
            int i4 = i3 + 1;
            int i5 = i4 / 2;
            if ((i3 & 1) != 0) {
                i5 = -i5;
            }
            int i6 = i2 + (i5 * max);
            if (i6 < 0 || i6 >= c) {
                break;
            }
            s6 a = a(pVar, rVar, map, i6, e);
            if (a != null && a.k() != null) {
                return a;
            }
            i3 = i4;
        }
        throw a.a();
    }

    public abstract s6 a(int i, r rVar, Map<l1, ?> map) throws a;

    @Override // com.huawei.hms.scankit.p.o6
    public s6 a(p pVar, Map<l1, ?> map) throws a {
        return b(pVar, map);
    }

    private s6 a(p pVar, r rVar, Map<l1, ?> map, int i, int i2) throws a {
        int i3 = 0;
        while (true) {
            int i4 = 3;
            if (i3 >= 3) {
                return null;
            }
            if (i3 == 0) {
                try {
                    rVar = pVar.a(i, rVar);
                } catch (a unused) {
                    continue;
                }
            } else if (i3 == 1) {
                rVar = pVar.b().a(i, rVar);
                i4 = 1;
            } else if (i3 == 2) {
                if (r3.t) {
                    rVar = pVar.a(i, 1);
                } else {
                    continue;
                    i3++;
                }
            }
            if (a(rVar.d())) {
                s6 a = a(rVar, !r3.c ? 1 : i4, map, i, i2);
                if (a != null && a.k() != null) {
                    return a;
                }
            } else {
                continue;
            }
            i3++;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:14|(2:16|(6:18|19|20|(1:24)|25|(2:30|31)(2:27|28))))|37|19|20|(2:22|24)|25|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
    
        if (r7 == 1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
    
        r19.h();
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private s6 a(r rVar, int i, Map<l1, ?> map, int i2, int i3) {
        g5 g5Var;
        r rVar2;
        int i4;
        s6 a;
        u6[] j;
        Map<l1, ?> map2 = map;
        for (int i5 = 0; i5 < i; i5++) {
            if (i5 == 0) {
                rVar.c();
            }
            if (i5 == 1) {
                rVar.i();
            }
            if (i5 == 2) {
                rVar.g();
                rVar.j();
            }
            int i6 = 0;
            for (int i7 = 2; i6 < i7; i7 = 2) {
                if (i6 == 1) {
                    rVar.h();
                    if (map2 != null) {
                        l1 l1Var = l1.NEED_RESULT_POINT_CALLBACK;
                        if (map2.containsKey(l1Var)) {
                            EnumMap enumMap = new EnumMap(l1.class);
                            enumMap.putAll(map2);
                            enumMap.remove(l1Var);
                            g5Var = this;
                            i4 = i2;
                            map2 = enumMap;
                            rVar2 = rVar;
                            a = g5Var.a(i4, rVar2, map2);
                            if (i6 == 1 && (j = a.j()) != null) {
                                float f = i3;
                                j[0] = new u6((f - j[0].b()) - 1.0f, j[0].c());
                                j[1] = new u6((f - j[1].b()) - 1.0f, j[1].c());
                            }
                            if (!a(a, i3)) {
                                return a;
                            }
                            i6++;
                        }
                    }
                }
                g5Var = this;
                rVar2 = rVar;
                i4 = i2;
                a = g5Var.a(i4, rVar2, map2);
                if (i6 == 1) {
                    float f2 = i3;
                    j[0] = new u6((f2 - j[0].b()) - 1.0f, j[0].c());
                    j[1] = new u6((f2 - j[1].b()) - 1.0f, j[1].c());
                }
                if (!a(a, i3)) {
                }
            }
        }
        return null;
    }

    private static boolean a(int[] iArr) {
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < iArr.length && i < 20; i3++) {
            int i4 = iArr[i3];
            i += Integer.bitCount((i2 | (i4 << 1)) ^ i4);
            i2 = (iArr[i3] >> 31) & 1;
        }
        return i >= 20;
    }

    private static boolean a(s6 s6Var, int i) {
        u6[] j = s6Var.j();
        return Math.abs(((double) j[1].b()) - ((double) j[0].b())) / ((double) i) > 0.4d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void a(r rVar, int i, int[] iArr) throws a {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int e = rVar.e();
        if (i < e) {
            boolean z = !rVar.b(i);
            while (i < e) {
                if (rVar.b(i) == z) {
                    i2++;
                    if (i2 == length) {
                        break;
                    }
                    if (i2 >= 0 && i2 < iArr.length) {
                        iArr[i2] = 1;
                        z = !z;
                    } else {
                        throw a.a();
                    }
                } else if (i2 >= 0 && i2 < iArr.length) {
                    iArr[i2] = iArr[i2] + 1;
                } else {
                    throw a.a();
                }
                i++;
            }
            if (i2 != length) {
                if (i2 != length - 1 || i != e) {
                    throw a.a();
                }
                return;
            }
            return;
        }
        throw a.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static float a(int[] iArr, int[] iArr2, float f) {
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
}
