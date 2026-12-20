package x2;

import android.util.Pair;
import g3.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public abstract class h {
    private static Pair a(String str) {
        String[] strArr = {"\"", "'"};
        for (int i10 = 0; i10 < 2; i10++) {
            String str2 = strArr[i10];
            if (str.startsWith(str2) && str.endsWith(str2)) {
                return new Pair(Boolean.TRUE, str.substring(1, str.length() - 1));
            }
        }
        return str.matches("^(-)?[0-9.]+$") ? new Pair(Boolean.TRUE, str) : (str.equalsIgnoreCase("true") || str.equalsIgnoreCase("false")) ? new Pair(Boolean.TRUE, str) : (str.equalsIgnoreCase("nowait") || str.equalsIgnoreCase("status") || str.equalsIgnoreCase("keep")) ? new Pair(Boolean.TRUE, str) : new Pair(Boolean.FALSE, str);
    }

    private static q.b b(r3.b bVar, e3.b bVar2) {
        return c(bVar, bVar2.c());
    }

    public static q.b c(r3.b bVar, String str) {
        Object a10;
        if (!u3.g0.f34473r.i(str)) {
            return q.b.f28082e;
        }
        String trim = str.trim();
        Pair a11 = a(trim);
        return ((Boolean) a11.first).booleanValue() ? q.b.G((String) a11.second) : (bVar == null || (a10 = bVar.a(trim)) == null) ? q.b.f28082e : q.b.H(a10);
    }

    public static Object d(r3.k kVar, String str) {
        if (u3.g0.f34473r.i(str)) {
            return g(str.trim(), kVar);
        }
        return null;
    }

    public static Map e(b bVar) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        if (bVar.p().c().size() == 1 && x3.v.d(((e3.b) bVar.p().c().get(0)).getName()) && ((e3.b) bVar.p().c().get(0)).getName().equals("InitialValues")) {
            q.b u10 = bVar.u((e3.b) bVar.p().c().get(0));
            if (u10.o() == q.a.BC && (u10.p() instanceof r3.b)) {
                treeMap.put("InitialValues", ((r3.b) u10.p()).u0((short) 4).toString());
                return treeMap;
            }
        }
        for (e3.b bVar2 : bVar.p().c()) {
            if (x3.v.d(bVar2.getName())) {
                Object h10 = g3.v.h(bVar.u(bVar2), bVar2.d());
                treeMap.put(bVar2.getName(), h10 != null ? h10.toString() : "");
            }
        }
        return treeMap;
    }

    public static List f(List list, r3.b bVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e3.b bVar2 = (e3.b) it.next();
            q.b b10 = b(bVar, bVar2);
            if (b10 == q.b.f28082e) {
                throw new IllegalArgumentException(String.format("Parameter not supported '%s'", bVar2));
            }
            arrayList.add(b10 != null ? b10.l() : "");
        }
        return arrayList;
    }

    private static Object g(String str, r3.k kVar) {
        Object a10;
        if (kVar == null || (a10 = kVar.a(str)) == null) {
            return null;
        }
        return a10;
    }

    public static boolean h(String str) {
        return ((Boolean) a(str).first).booleanValue();
    }
}
