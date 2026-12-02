package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: MultiFormatReader.java */
/* loaded from: classes5.dex */
public final class a5 implements o6 {
    public static boolean a(s6 s6Var, float f, float f2) {
        double abs = Math.abs(s6Var.j()[0].b() - s6Var.j()[1].b()) / f;
        return (abs < 0.55d && ((double) f2) > 1.5d) || abs < 0.3d;
    }

    public s6 b(p pVar, p pVar2, p pVar3, Map<l1, ?> map, m4 m4Var, i2 i2Var) throws a {
        if (pVar3 != null) {
            return b(pVar3, m4Var, map, i2Var);
        }
        return a(pVar, pVar2, m4Var, map);
    }

    public s6 c(p pVar, m4 m4Var, Map<l1, ?> map, i2 i2Var) throws a {
        s6 s6Var;
        int e = pVar.e();
        int c = pVar.c();
        if (e >= c) {
            e = c;
        }
        float f = (e * 1.0f) / 500.0f;
        p g = m4Var.g(pVar, f);
        try {
            s6Var = a(g, a(map), map);
            if (s6Var != null) {
                try {
                    if (s6Var.k() != null) {
                        k2.a(s6Var.j(), f, i2Var);
                        return s6Var;
                    }
                } catch (a unused) {
                    try {
                        g.a(n1.a(g.d(), g.e(), g.c(), true));
                        s6 a = a(g, a(map), map);
                        if (a != null && a.k() != null) {
                            k2.a(a.j(), f, i2Var);
                            return a;
                        }
                        throw a.a();
                    } catch (a unused2) {
                        if (s6Var != null) {
                            return s6Var;
                        }
                        throw a.a();
                    }
                }
            }
            throw a.a();
        } catch (a unused3) {
            s6Var = null;
        }
    }

    @Override // com.huawei.hms.scankit.p.o6
    public s6 a(p pVar, Map<l1, ?> map) throws a {
        return a(pVar, a(map), map);
    }

    public o6[] a(Map<l1, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(l1.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.UPC_E) || collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.CODABAR) || collection.contains(BarcodeFormat.CODE_39) || collection.contains(BarcodeFormat.CODE_93) || collection.contains(BarcodeFormat.CODE_128) || collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new z4(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new j6());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new h1());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new h());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new r5());
            }
            if (collection.contains(BarcodeFormat.HARMONY_CODE)) {
                arrayList.add(new z3());
            }
            if (collection.contains(BarcodeFormat.WXCODE)) {
                arrayList.add(new m8());
            }
        }
        return (o6[]) arrayList.toArray(new o6[arrayList.size()]);
    }

    public s6 b(p pVar, m4 m4Var, Map<l1, ?> map, i2 i2Var) throws a {
        int e = pVar.e();
        int c = pVar.c();
        int i = e < c ? e : c;
        float f = i * 1.0f;
        float f2 = f / 128.0f;
        if (f2 < 1.0f && r3.c) {
            pVar = m4Var.e(pVar, f2);
        }
        p pVar2 = pVar;
        float f3 = f / 500.0f;
        float f4 = f3 >= 1.0f ? f3 : 1.0f;
        try {
            s6 a = a(m4Var.g(pVar2, f4), a(map), map);
            if (a != null && a.k() != null) {
                k2.a(a.j(), f4, i2Var);
                return a;
            }
            if (!r3.c && a != null && a.k() == null && a.j().length >= 3) {
            }
            throw a.a();
        } catch (a unused) {
            s6 a2 = a(i, pVar2, m4Var, map, i2Var);
            if (a2 == null) {
                throw a.a();
            }
            if (0 != 0) {
                a2.a();
                a2.b((u6[]) null);
                k2.a(a2.j(), f4, i2Var);
            }
            return a2;
        }
    }

    private s6 a(p pVar, o6[] o6VarArr, Map<l1, ?> map) throws a {
        if (o6VarArr != null) {
            for (o6 o6Var : o6VarArr) {
                try {
                    s6 a = o6Var.a(pVar, map);
                    if (a != null && a.j() != null) {
                        int i = 0;
                        for (u6 u6Var : a.j()) {
                            if (u6Var != null) {
                                i++;
                            }
                        }
                        if (i == 0 && a.c() == BarcodeFormat.PDF_417) {
                            throw a.a();
                            break;
                        }
                    }
                    return a;
                } catch (a unused) {
                }
            }
        }
        throw a.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s6 a(p pVar, p pVar2, Map<l1, Object> map, m4 m4Var, i2 i2Var) throws a {
        s6 a;
        boolean z;
        u6[] j;
        boolean containsKey = map.containsKey(l1.PHOTO_MODE);
        float[] fArr = {1.0f, 0.0f};
        if (pVar2 != null) {
            a = a(pVar2, m4Var, map, fArr, i2Var);
        } else if (containsKey || !r3.a) {
            a = a(pVar, m4Var, map, fArr);
            if (fArr[1] > 1.0f) {
                z = true;
                if (a != null) {
                    throw a.a();
                }
                if (z && (j = a.j()) != null) {
                    for (int i = 0; i < j.length; i++) {
                        if (j[i] != null) {
                            j[i] = new u6(j[i].c(), (pVar.c() - 1) - j[i].b());
                        }
                    }
                }
                return a;
            }
        } else {
            a = null;
        }
        z = false;
        if (a != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private s6 a(p pVar, m4 m4Var, Map<l1, Object> map, float[] fArr, i2 i2Var) throws a {
        s6 s6Var;
        float n = i2Var.n();
        float e = pVar.e() < pVar.c() ? pVar.e() : pVar.c();
        float f = e / 500.0f;
        if (f < 1.0f) {
            f = 1.0f;
        }
        p g = m4Var.g(pVar, f);
        o6[] a = a(map);
        float b = i2Var.a() > 0.0f ? i2Var.b() / i2Var.a() : 1.0f;
        s6 s6Var2 = null;
        try {
            s6Var = a(g, a, (Map<l1, ?>) map);
            try {
                if (a(s6Var, n / f, b)) {
                    throw a.a();
                }
            } catch (a unused) {
                s6Var2 = s6Var;
                if (r3.p) {
                    float f2 = e / 250.0f;
                    float f3 = f2 >= 1.0f ? f2 : 1.0f;
                    g = m4Var.f(pVar, f3);
                    try {
                        map.put(l1.PHOTO_MODE_NUM, 2);
                        s6Var = a(m4Var.e(g), a, (Map<l1, ?>) map);
                    } catch (a unused2) {
                        map.put(l1.PHOTO_MODE_NUM, 1);
                        s6Var = a(m4Var.f(g), a, (Map<l1, ?>) map);
                        if (a(s6Var, n / f3, b)) {
                            throw a.a();
                        }
                    }
                    if (a(s6Var, n / f3, b)) {
                        throw a.a();
                    }
                    f = f3;
                } else {
                    s6Var = s6Var2;
                }
                fArr[0] = f;
                if (s6Var != null) {
                }
                return s6Var;
            }
        } catch (a unused3) {
        }
        fArr[0] = f;
        if (s6Var != null) {
            k2.a(g.b(), s6Var, f, i2Var);
        }
        return s6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
    
        r10 = r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.huawei.hms.scankit.p.m4] */
    /* JADX WARN: Type inference failed for: r10v10, types: [com.huawei.hms.scankit.p.s6] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v7, types: [com.huawei.hms.scankit.p.s6] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private s6 a(p pVar, m4 m4Var, Map<l1, Object> map, float[] fArr) throws a {
        p a;
        s6 s6Var;
        float min = (Math.min(pVar.c(), pVar.e()) * 1.0f) / 1080.0f;
        if (r3.a) {
            a = m4Var.a(pVar, min);
        } else {
            float f = min > 1.5f ? min : 1.0f;
            a = m4Var.a(pVar, f);
            min = f;
        }
        o6[] a2 = a(map);
        if (r3.b || !r3.a) {
            int i = 0;
            s6 s6Var2 = null;
            s6Var = m4Var;
            while (true) {
                if (i >= 2) {
                    break;
                }
                if (i == 1) {
                    s6Var2 = a(s6Var.c(l4.a(a)), a2, (Map<l1, ?>) map);
                    fArr[1] = 2.0f;
                    break;
                }
                try {
                    try {
                        s6Var = a(s6Var.b(a), a2, (Map<l1, ?>) map);
                        break;
                    } catch (a unused) {
                        if (r3.p) {
                            map.put(l1.PHOTO_MODE_NUM, 1);
                            s6Var = a(s6Var.d(a), a2, (Map<l1, ?>) map);
                            break;
                        }
                    }
                } catch (a unused2) {
                }
                i++;
                s6Var = s6Var;
            }
        } else {
            map.put(l1.PHOTO_MODE_NUM, 0);
            s6Var = a(a, a2, (Map<l1, ?>) map);
        }
        if (s6Var != 0) {
            k2.a(a.b(), s6Var, min, (i2) null);
        }
        fArr[0] = min;
        return s6Var;
    }

    public s6 a(p pVar, p pVar2, p pVar3, Map<l1, ?> map, m4 m4Var, i2 i2Var) throws a {
        s6 a = pVar3 != null ? a(pVar3, m4Var, map, i2Var) : null;
        if (a != null) {
            return a;
        }
        throw a.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.huawei.hms.scankit.p.u6[]] */
    private s6 a(p pVar, m4 m4Var, Map<l1, ?> map, i2 i2Var) throws a {
        u6[] u6VarArr;
        boolean z;
        s6 a;
        int e = pVar.e();
        int c = pVar.c();
        if (e >= c) {
            e = c;
        }
        float f = (e * 1.0f) / 900.0f;
        p i = m4Var.i(pVar, f);
        s6 s6Var = null;
        try {
            s6 a2 = a(i, a(map), map);
            if (a2 != null) {
                try {
                    if (a2.k() != null) {
                        k2.a(a2.j(), f, i2Var);
                        return a2;
                    }
                } catch (a unused) {
                    z = false;
                    u6VarArr = s6Var;
                    s6Var = a2;
                    try {
                        i.a(n1.a(i.d(), i.e(), i.c(), false));
                        a = a(i, a(map), map);
                        if (a == null && a.k() != null) {
                            k2.a(a.j(), f, i2Var);
                            return a;
                        }
                        throw a.a();
                    } catch (a unused2) {
                        if (s6Var == null) {
                            throw a.a();
                        }
                        if (z) {
                            s6Var.a();
                            s6Var.b(u6VarArr);
                            k2.a(s6Var.j(), f, i2Var);
                        }
                        return s6Var;
                    }
                }
            }
            if (r3.c || a2 == null || a2.k() != null || a2.j().length < 3) {
                z = false;
            } else {
                z = true;
                try {
                    s6Var = (u6[]) a2.j().clone();
                } catch (a unused3) {
                    u6VarArr = s6Var;
                    s6Var = a2;
                    i.a(n1.a(i.d(), i.e(), i.c(), false));
                    a = a(i, a(map), map);
                    if (a == null) {
                    }
                    throw a.a();
                }
            }
            throw a.a();
        } catch (a unused4) {
            u6VarArr = null;
            z = false;
        }
    }

    private s6 a(int i, p pVar, m4 m4Var, Map<l1, ?> map, i2 i2Var) throws a {
        float f = (i * 1.0f) / 250.0f;
        if (f < 1.0f) {
            f = 1.0f;
        }
        p f2 = m4Var.f(pVar, f);
        o6[] a = a(map);
        try {
            try {
                s6 a2 = a(m4Var.e(f2), a, map);
                if (a2 != null && a2.k() != null) {
                    k2.a(a2.j(), f, i2Var);
                    return a2;
                }
                throw a.a();
            } catch (a unused) {
                s6 a3 = a(new p(new e4(pVar.a().c())), a, map);
                if (a3 != null && a3.k() != null) {
                    k2.a(a3.j(), 1.0f, i2Var);
                }
                return a3;
            }
        } catch (a unused2) {
            s6 a4 = a(m4Var.f(f2), a, map);
            if (a4 != null && a4.k() != null) {
                k2.a(a4.j(), f, i2Var);
                return a4;
            }
            throw a.a();
        }
    }

    public s6 a(p pVar, p pVar2, m4 m4Var, Map<l1, ?> map) throws a {
        p a;
        int e = pVar.e();
        int c = pVar.c();
        int i = e < c ? e : c;
        float f = (i * 1.0f) / 1080.0f;
        if (f <= 1.0f) {
            f = 1.0f;
        }
        if (r3.a) {
            a = m4Var.a(pVar, f);
        } else {
            float f2 = f > 1.5f ? f : 1.0f;
            float f3 = f2;
            a = m4Var.a(pVar, f2);
            f = f3;
        }
        try {
            s6 a2 = a(a, a(map), map);
            if (a2 != null && a2.k() != null) {
                k2.a(a2.j(), f, (i2) null);
                return a2;
            }
            if (!r3.c && a2 != null && a2.k() == null && a2.j().length >= 3) {
            }
            throw a.a();
        } catch (a unused) {
            s6 a3 = a(i, m4Var, pVar, pVar2, map);
            if (a3 == null) {
                throw a.a();
            }
            if (0 != 0) {
                a3.a();
                a3.b((u6[]) null);
            }
            return a3;
        }
    }

    private s6 a(int i, m4 m4Var, p pVar, p pVar2, Map<l1, ?> map) throws a {
        o6[] a = a(map);
        try {
            if (r3.a) {
                float f = (i * 1.0f) / 500.0f;
                if (f <= 1.0f) {
                    f = 1.0f;
                }
                s6 a2 = a(m4Var.g(m4Var.g(pVar, f)), a, map);
                if (a2 != null && a2.k() != null) {
                    k2.a(a2.j(), f, (i2) null);
                    return a2;
                }
            }
            throw a.a();
        } catch (a unused) {
            float f2 = (i * 1.0f) / 1080.0f;
            float f3 = f2 > 1.0f ? f2 : 1.0f;
            s6 a3 = a(m4Var.b(pVar2, f3), a, map);
            if (a3 != null && a3.k() != null) {
                k2.a(a3.j(), f3, (i2) null);
            }
            return a3;
        }
    }
}
