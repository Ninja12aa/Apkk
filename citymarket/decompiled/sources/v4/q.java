package v4;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private static ConcurrentHashMap f34639a = new ConcurrentHashMap();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        long f34640a;

        /* renamed from: b, reason: collision with root package name */
        JSONArray f34641b;

        a() {
        }
    }

    public static List a(String str, Map map) {
        return b.a(c(str, map));
    }

    public static List b(String str, Map map) {
        return b.b(c(str, map));
    }

    private static JSONArray c(String str, Map map) {
        if (!v.d(str)) {
            return new JSONArray();
        }
        String p10 = g0.f34456a.get().f27247h.p(str, map);
        a aVar = (a) f34639a.get(p10);
        if (aVar != null && aVar.f34640a + 5000 >= System.currentTimeMillis()) {
            return aVar.f34641b;
        }
        JSONArray i10 = g0.f34461f.i(p10);
        if (i10 != null) {
            a aVar2 = new a();
            aVar2.f34641b = i10;
            aVar2.f34640a = System.currentTimeMillis();
            f34639a.put(p10, aVar2);
        }
        return i10;
    }

    public static d3.m d(String str, Map map) {
        return b.c(c(str, map));
    }

    public static List e(String str, Map map) {
        return b.a(c(str, map));
    }
}
