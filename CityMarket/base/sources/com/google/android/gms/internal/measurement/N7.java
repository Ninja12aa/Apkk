package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class N7 {
    public static InterfaceC1858s4 a(Object obj) {
        if (obj == null) {
            return InterfaceC1858s4.f18328Y2;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (C1828q7.f18270b) {
                str = (String) C1828q7.f18269a.a(str);
            }
            return new C1926w4(str);
        }
        if (obj instanceof Double) {
            return new C1839r2((Double) obj);
        }
        if (obj instanceof Long) {
            return new C1839r2(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C1839r2(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C1889u1((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            X0 x10 = new X0();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                x10.q(x10.i(), a(it.next()));
            }
            return x10;
        }
        C1808p4 c1808p4 = new C1808p4();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            InterfaceC1858s4 interfaceC1858s4A = a(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                c1808p4.c((String) string, interfaceC1858s4A);
            }
        }
        return c1808p4;
    }

    public static InterfaceC1858s4 b(C1813p9 c1813p9) {
        if (c1813p9 == null) {
            return InterfaceC1858s4.f18327X2;
        }
        int iH = c1813p9.H() - 1;
        if (iH == 1) {
            if (!c1813p9.A()) {
                return InterfaceC1858s4.f18334e3;
            }
            String strB = c1813p9.B();
            if (C1828q7.f18270b) {
                strB = (String) C1828q7.f18269a.a(strB);
            }
            return new C1926w4(strB);
        }
        if (iH == 2) {
            return c1813p9.E() ? new C1839r2(Double.valueOf(c1813p9.F())) : new C1839r2(null);
        }
        if (iH == 3) {
            return c1813p9.C() ? new C1889u1(Boolean.valueOf(c1813p9.D())) : new C1889u1(null);
        }
        if (iH != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listY = c1813p9.y();
        ArrayList arrayList = new ArrayList();
        Iterator it = listY.iterator();
        while (it.hasNext()) {
            arrayList.add(b((C1813p9) it.next()));
        }
        return new C1875t4(c1813p9.z(), arrayList);
    }
}
