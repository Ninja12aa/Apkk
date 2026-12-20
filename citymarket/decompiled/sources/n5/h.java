package n5;

import u3.g0;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f31569a = new h();

    private h() {
    }

    public final com.genexus.xml.c a(String str, String str2) {
        aa.k.f(str, "clazz");
        try {
            com.genexus.xml.c b10 = g.b(str, true);
            aa.k.e(b10, "{\n            GXInstance…le(clazz, true)\n        }");
            return b10;
        } catch (IllegalStateException unused) {
            if (str2 == null) {
                throw new IllegalArgumentException("Fallback class is null");
            }
            com.genexus.xml.c b11 = g.b(str2, true);
            aa.k.e(b11, "{\n            if (fallba…ackClazz, true)\n        }");
            return b11;
        }
    }

    public final h2.p b(String str, String str2, String str3, String str4) {
        aa.k.f(str, "clazz");
        aa.k.f(str3, "elementsName");
        aa.k.f(str4, "xmlNamespace");
        int x10 = g0.f34456a.m().x();
        try {
            h2.p a10 = g.a(str, str3, str4, x10);
            aa.k.e(a10, "{\n            GXInstance…, remoteHandle)\n        }");
            return a10;
        } catch (IllegalStateException unused) {
            if (str2 == null) {
                throw new IllegalArgumentException("Fallback class is null");
            }
            h2.p a11 = g.a(str2, str3, str4, x10);
            aa.k.e(a11, "{\n            if (fallba…, remoteHandle)\n        }");
            return a11;
        }
    }
}
