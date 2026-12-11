package X2;

import android.os.Looper;

/* renamed from: X2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0264j {
    public static C2.k a(Object obj, Looper looper, String str) {
        F2.C.i(obj, "Listener must not be null");
        F2.C.i(looper, "Looper must not be null");
        C2.k kVar = new C2.k();
        kVar.f830a = new G.g(looper);
        F2.C.i(obj, "Listener must not be null");
        F2.C.e(str);
        kVar.f831b = new E2.g(obj, str);
        return kVar;
    }

    public static E2.g b(b3.c cVar, String str) {
        F2.C.i(cVar, "Listener must not be null");
        F2.C.f(str, "Listener type must not be empty");
        return new E2.g(cVar, str);
    }
}
