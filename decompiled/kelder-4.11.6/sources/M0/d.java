package M0;

import android.util.Log;
import androidx.fragment.app.H;
import androidx.fragment.app.j0;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final c f2465a = c.f2464a;

    public static c a(H h6) {
        while (h6 != null) {
            if (h6.isAdded()) {
                l.e(h6.getParentFragmentManager(), "declaringFragment.parentFragmentManager");
            }
            h6 = h6.getParentFragment();
        }
        return f2465a;
    }

    public static void b(h hVar) {
        if (j0.J(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(hVar.f2466S.getClass().getName()), hVar);
        }
    }

    public static final void c(H fragment, String previousFragmentId) {
        l.f(fragment, "fragment");
        l.f(previousFragmentId, "previousFragmentId");
        b(new a(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + previousFragmentId));
        a(fragment).getClass();
    }
}
