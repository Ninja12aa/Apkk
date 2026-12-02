package androidx.fragment.app;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public static final i0 f3585a;

    /* renamed from: b, reason: collision with root package name */
    public static final k0 f3586b;

    /* renamed from: c, reason: collision with root package name */
    public static final k0 f3587c;

    static {
        i0 i0Var = new i0();
        f3585a = i0Var;
        f3586b = new j0();
        f3587c = i0Var.b();
    }

    private i0() {
    }

    public static final void a(Fragment fragment, Fragment fragment2, boolean z6, k.a aVar, boolean z7) {
        s5.h.f(fragment, "inFragment");
        s5.h.f(fragment2, "outFragment");
        s5.h.f(aVar, "sharedElements");
        if (z6) {
            fragment2.getEnterTransitionCallback();
        } else {
            fragment.getEnterTransitionCallback();
        }
    }

    private final k0 b() {
        try {
            s5.h.d(androidx.transition.d.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (k0) androidx.transition.d.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void c(k.a aVar, k.a aVar2) {
        s5.h.f(aVar, "<this>");
        s5.h.f(aVar2, "namedViews");
        int size = aVar.size();
        while (true) {
            size--;
            if (-1 < size) {
                if (!aVar2.containsKey((String) aVar.m(size))) {
                    aVar.k(size);
                }
            } else {
                return;
            }
        }
    }

    public static final void d(List list, int i6) {
        s5.h.f(list, "views");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i6);
        }
    }
}
