package com.genexus.android.core.externalobjects;

/* loaded from: classes.dex */
public class ClientStorageAPIOffline {

    /* renamed from: a, reason: collision with root package name */
    private static final x3.l f7158a = new x3.l();

    private static synchronized u3.a a() {
        u3.a aVar;
        synchronized (ClientStorageAPIOffline.class) {
            if (u3.g0.f34456a.n()) {
                u3.g0.f34456a.u();
                throw null;
            }
            x3.l lVar = f7158a;
            aVar = (u3.a) lVar.get("ClientStorageApi");
            if (aVar == null) {
                aVar = u3.g0.f34456a.d("ClientStorageApi");
                lVar.put("ClientStorageApi", aVar);
            }
        }
        return aVar;
    }

    public static void clear() {
        a().clear();
    }

    public static String get(String str) {
        return a().d(str, "");
    }

    public static void remove(String str) {
        a().a(str);
    }

    public static void secureSet(String str, String str2) {
        a().e(str, str2);
    }

    public static void set(String str, String str2) {
        a().c(str, str2);
    }
}
