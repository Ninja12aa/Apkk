package m0;

import android.util.Log;
import kotlin.jvm.internal.k;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0930M;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final c f14238a = c.f14237a;

    public static c a(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        while (abstractComponentCallbacksC0965x != null) {
            if (abstractComponentCallbacksC0965x.x()) {
                abstractComponentCallbacksC0965x.s();
            }
            abstractComponentCallbacksC0965x = abstractComponentCallbacksC0965x.f13974J;
        }
        return f14238a;
    }

    public static void b(f fVar) {
        if (C0930M.J(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(fVar.f14239a.getClass().getName()), fVar);
        }
    }

    public static final void c(AbstractComponentCallbacksC0965x fragment, String previousFragmentId) {
        k.f(fragment, "fragment");
        k.f(previousFragmentId, "previousFragmentId");
        b(new C0984a(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + previousFragmentId));
        a(fragment).getClass();
    }
}
