package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0634q {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C0634q f5780a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0634q f5781b;

    static {
        C0634q c0634q = new C0634q();
        Map map = Collections.EMPTY_MAP;
        f5781b = c0634q;
    }

    public static C0634q a() {
        C0634q c0634q;
        V v3 = V.f5691c;
        C0634q c0634q2 = f5780a;
        if (c0634q2 != null) {
            return c0634q2;
        }
        synchronized (C0634q.class) {
            try {
                c0634q = f5780a;
                if (c0634q == null) {
                    Class cls = AbstractC0633p.f5779a;
                    C0634q c0634q3 = null;
                    if (cls != null) {
                        try {
                            c0634q3 = (C0634q) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c0634q = c0634q3 != null ? c0634q3 : f5781b;
                    f5780a = c0634q;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0634q;
    }
}
