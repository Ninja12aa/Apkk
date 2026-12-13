package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0380p {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C0380p f8997a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0380p f8998b;

    static {
        C0380p c0380p = new C0380p();
        Map map = Collections.EMPTY_MAP;
        f8998b = c0380p;
    }

    public static C0380p a() {
        C0380p c0380p;
        U u6 = U.f8909c;
        C0380p c0380p2 = f8997a;
        if (c0380p2 != null) {
            return c0380p2;
        }
        synchronized (C0380p.class) {
            try {
                c0380p = f8997a;
                if (c0380p == null) {
                    Class cls = AbstractC0379o.f8996a;
                    C0380p c0380p3 = null;
                    if (cls != null) {
                        try {
                            c0380p3 = (C0380p) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c0380p = c0380p3 != null ? c0380p3 : f8998b;
                    f8997a = c0380p;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0380p;
    }
}
