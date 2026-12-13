package h6;

import R2.C;
import V5.l;
import V5.m;
import V5.n;
import V5.o;
import java.util.Arrays;
import java.util.EnumMap;

/* loaded from: classes.dex */
public abstract class h implements V5.k {
    public static float e(int[] iArr, int[] iArr2, float f9) {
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
        float f10 = i9;
        float f11 = f10 / i10;
        float f12 = f9 * f11;
        float f13 = 0.0f;
        for (int i12 = 0; i12 < length; i12++) {
            float f14 = iArr2[i12] * f11;
            float f15 = iArr[i12];
            float f16 = f15 > f14 ? f15 - f14 : f14 - f15;
            if (f16 > f12) {
                return Float.POSITIVE_INFINITY;
            }
            f13 += f16;
        }
        return f13 / f10;
    }

    public static void f(int i9, Z5.a aVar, int[] iArr) {
        int length = iArr.length;
        int i10 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int i11 = aVar.f8176b;
        if (i9 >= i11) {
            throw V5.i.f7080c;
        }
        boolean z8 = !aVar.d(i9);
        while (i9 < i11) {
            if (aVar.d(i9) == z8) {
                i10++;
                if (i10 == length) {
                    break;
                }
                iArr[i10] = 1;
                z8 = !z8;
            } else {
                iArr[i10] = iArr[i10] + 1;
            }
            i9++;
        }
        if (i10 != length) {
            if (i10 != length - 1 || i9 != i11) {
                throw V5.i.f7080c;
            }
        }
    }

    public static void g(int i9, Z5.a aVar, int[] iArr) {
        int length = iArr.length;
        boolean d4 = aVar.d(i9);
        while (i9 > 0 && length >= 0) {
            i9--;
            if (aVar.d(i9) != d4) {
                length--;
                d4 = !d4;
            }
        }
        if (length >= 0) {
            throw V5.i.f7080c;
        }
        f(i9 + 1, aVar, iArr);
    }

    @Override // V5.k
    public m b(C c3, EnumMap enumMap) {
        try {
            return d(c3, enumMap);
        } catch (V5.i e9) {
            if (enumMap != null && enumMap.containsKey(V5.c.f7059c)) {
                Z5.d dVar = (Z5.d) c3.f5717b;
                if (dVar.f8187a.c()) {
                    V5.g d4 = dVar.f8187a.d();
                    m d7 = d(new C(new Z5.d(d4)), enumMap);
                    EnumMap enumMap2 = d7.f7092e;
                    n nVar = n.f7093a;
                    int i9 = 270;
                    if (enumMap2 != null && enumMap2.containsKey(nVar)) {
                        i9 = (((Integer) enumMap2.get(nVar)).intValue() + 270) % 360;
                    }
                    d7.b(nVar, Integer.valueOf(i9));
                    o[] oVarArr = d7.f7090c;
                    if (oVarArr != null) {
                        int i10 = d4.f7077b;
                        for (int i11 = 0; i11 < oVarArr.length; i11++) {
                            o oVar = oVarArr[i11];
                            oVarArr[i11] = new o((i10 - oVar.f7105b) - 1.0f, oVar.f7104a);
                        }
                    }
                    return d7;
                }
            }
            throw e9;
        }
    }

    public abstract m c(int i9, Z5.a aVar, EnumMap enumMap);

    public final m d(C c3, EnumMap enumMap) {
        EnumMap enumMap2;
        int i9;
        o oVar;
        C c9 = c3;
        EnumMap enumMap3 = enumMap;
        V5.g gVar = ((Z5.d) c9.f5717b).f8187a;
        int i10 = gVar.f7076a;
        int i11 = gVar.f7077b;
        Z5.a aVar = new Z5.a(i10);
        int i12 = 1;
        boolean z8 = enumMap3 != null && enumMap3.containsKey(V5.c.f7059c);
        int max = Math.max(1, i11 >> (z8 ? 8 : 5));
        int i13 = z8 ? i11 : 15;
        int i14 = i11 / 2;
        int i15 = 0;
        while (i15 < i13) {
            int i16 = i15 + 1;
            int i17 = i16 / 2;
            if ((i15 & 1) != 0) {
                i17 = -i17;
            }
            int i18 = (i17 * max) + i14;
            if (i18 < 0 || i18 >= i11) {
                break;
            }
            try {
                aVar = c9.l(aVar, i18);
                int i19 = 0;
                while (i19 < 2) {
                    if (i19 == i12) {
                        aVar.i();
                        if (enumMap3 != null) {
                            V5.c cVar = V5.c.f7065v;
                            if (enumMap3.containsKey(cVar)) {
                                EnumMap enumMap4 = new EnumMap(V5.c.class);
                                enumMap4.putAll(enumMap3);
                                enumMap4.remove(cVar);
                                enumMap3 = enumMap4;
                            }
                        }
                    }
                    try {
                        m c10 = c(i18, aVar, enumMap3);
                        if (i19 == i12) {
                            i9 = i12;
                            try {
                                c10.b(n.f7093a, 180);
                                o[] oVarArr = c10.f7090c;
                                if (oVarArr != null) {
                                    float f9 = i10;
                                    try {
                                        oVar = oVarArr[0];
                                        enumMap2 = enumMap3;
                                    } catch (l unused) {
                                        enumMap2 = enumMap3;
                                    }
                                    try {
                                        oVarArr[0] = new o((f9 - oVar.f7104a) - 1.0f, oVar.f7105b);
                                        o oVar2 = oVarArr[i9];
                                        oVarArr[i9] = new o((f9 - oVar2.f7104a) - 1.0f, oVar2.f7105b);
                                    } catch (l unused2) {
                                        continue;
                                        i19++;
                                        enumMap3 = enumMap2;
                                        i12 = i9;
                                    }
                                }
                            } catch (l unused3) {
                                enumMap2 = enumMap3;
                                i19++;
                                enumMap3 = enumMap2;
                                i12 = i9;
                            }
                        }
                        return c10;
                    } catch (l unused4) {
                        enumMap2 = enumMap3;
                        i9 = i12;
                    }
                }
            } catch (V5.i unused5) {
            }
            c9 = c3;
            i15 = i16;
            i12 = i12;
        }
        throw V5.i.f7080c;
    }

    @Override // V5.k
    public void a() {
    }
}
