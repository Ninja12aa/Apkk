package C0;

import B0.C;
import B0.Y;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final b f674a = b.f673a;

    public static b a(C c6) {
        while (c6 != null) {
            if (c6.t()) {
                c6.p();
            }
            c6 = c6.f382o0;
        }
        return f674a;
    }

    public static void b(h hVar) {
        if (Y.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(hVar.f675H.getClass().getName()), hVar);
        }
    }

    public static final void c(C c6, String str) {
        G5.i.f("previousFragmentId", str);
        b(new h(c6, "Attempting to reuse fragment " + c6 + " with previous ID " + str));
        a(c6).getClass();
    }
}
