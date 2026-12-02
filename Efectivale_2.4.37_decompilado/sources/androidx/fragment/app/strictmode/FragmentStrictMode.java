package androidx.fragment.app.strictmode;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.c0;
import kotlin.collections.i0;
import s5.f;
import s5.h;
import v.d;
import v.e;
import v.g;
import v.i;
import v.j;
import v.k;
import v.m;
import v.n;
import v.o;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class FragmentStrictMode {

    /* renamed from: a, reason: collision with root package name */
    public static final FragmentStrictMode f3688a = new FragmentStrictMode();

    /* renamed from: b, reason: collision with root package name */
    private static b f3689b = b.f3701e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface OnViolationListener {
        void a(m mVar);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: d, reason: collision with root package name */
        public static final a f3700d = new a(null);

        /* renamed from: e, reason: collision with root package name */
        public static final b f3701e = new b(i0.b(), null, c0.d());

        /* renamed from: a, reason: collision with root package name */
        private final Set f3702a;

        /* renamed from: b, reason: collision with root package name */
        private final OnViolationListener f3703b;

        /* renamed from: c, reason: collision with root package name */
        private final Map f3704c;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class a {
            public /* synthetic */ a(f fVar) {
                this();
            }

            private a() {
            }
        }

        public b(Set set, OnViolationListener onViolationListener, Map map) {
            h.f(set, "flags");
            h.f(map, "allowedViolations");
            this.f3702a = set;
            this.f3703b = onViolationListener;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.f3704c = linkedHashMap;
        }

        public final Set a() {
            return this.f3702a;
        }

        public final OnViolationListener b() {
            return this.f3703b;
        }

        public final Map c() {
            return this.f3704c;
        }
    }

    private FragmentStrictMode() {
    }

    private final b c(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
                h.e(parentFragmentManager, "declaringFragment.parentFragmentManager");
                if (parentFragmentManager.D0() != null) {
                    b D0 = parentFragmentManager.D0();
                    h.c(D0);
                    return D0;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return f3689b;
    }

    private final void d(final b bVar, final m mVar) {
        Fragment a7 = mVar.a();
        final String name = a7.getClass().getName();
        bVar.a().contains(a.PENALTY_LOG);
        if (bVar.b() != null) {
            r(a7, new Runnable() { // from class: v.b
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentStrictMode.e(FragmentStrictMode.b.this, mVar);
                }
            });
        }
        if (bVar.a().contains(a.PENALTY_DEATH)) {
            r(a7, new Runnable() { // from class: v.c
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentStrictMode.f(name, mVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(b bVar, m mVar) {
        h.f(bVar, "$policy");
        h.f(mVar, "$violation");
        bVar.b().a(mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(String str, m mVar) {
        h.f(mVar, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, mVar);
        throw mVar;
    }

    private final void g(m mVar) {
        if (FragmentManager.K0(3)) {
            mVar.a().getClass();
        }
    }

    public static final void h(Fragment fragment, String str) {
        h.f(fragment, "fragment");
        h.f(str, "previousFragmentId");
        v.a aVar = new v.a(fragment, str);
        FragmentStrictMode fragmentStrictMode = f3688a;
        fragmentStrictMode.g(aVar);
        b c7 = fragmentStrictMode.c(fragment);
        if (c7.a().contains(a.DETECT_FRAGMENT_REUSE) && fragmentStrictMode.s(c7, fragment.getClass(), aVar.getClass())) {
            fragmentStrictMode.d(c7, aVar);
        }
    }

    public static final void i(Fragment fragment, ViewGroup viewGroup) {
        h.f(fragment, "fragment");
        d dVar = new d(fragment, viewGroup);
        FragmentStrictMode fragmentStrictMode = f3688a;
        fragmentStrictMode.g(dVar);
        b c7 = fragmentStrictMode.c(fragment);
        if (c7.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && fragmentStrictMode.s(c7, fragment.getClass(), dVar.getClass())) {
            fragmentStrictMode.d(c7, dVar);
        }
    }

    public static final void j(Fragment fragment) {
        h.f(fragment, "fragment");
        e eVar = new e(fragment);
        FragmentStrictMode fragmentStrictMode = f3688a;
        fragmentStrictMode.g(eVar);
        b c7 = fragmentStrictMode.c(fragment);
        if (c7.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && fragmentStrictMode.s(c7, fragment.getClass(), eVar.getClass())) {
            fragmentStrictMode.d(c7, eVar);
        }
    }

    public static final void k(Fragment fragment) {
        h.f(fragment, "fragment");
        v.f fVar = new v.f(fragment);
        FragmentStrictMode fragmentStrictMode = f3688a;
        fragmentStrictMode.g(fVar);
        b c7 = fragmentStrictMode.c(fragment);
        if (c7.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && fragmentStrictMode.s(c7, fragment.getClass(), fVar.getClass())) {
            fragmentStrictMode.d(c7, fVar);
        }
    }

    public static final void l(Fragment fragment) {
        h.f(fragment, "fragment");
        g gVar = new g(fragment);
        FragmentStrictMode fragmentStrictMode = f3688a;
        fragmentStrictMode.g(gVar);
        b c7 = fragmentStrictMode.c(fragment);
        if (c7.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && fragmentStrictMode.s(c7, fragment.getClass(), gVar.getClass())) {
            fragmentStrictMode.d(c7, gVar);
        }
    }

    public static final void m(Fragment fragment) {
        h.f(fragment, "fragment");
        i iVar = new i(fragment);
        FragmentStrictMode fragmentStrictMode = f3688a;
        fragmentStrictMode.g(iVar);
        b c7 = fragmentStrictMode.c(fragment);
        if (c7.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && fragmentStrictMode.s(c7, fragment.getClass(), iVar.getClass())) {
            fragmentStrictMode.d(c7, iVar);
        }
    }

    public static final void n(Fragment fragment, Fragment fragment2, int i6) {
        h.f(fragment, "violatingFragment");
        h.f(fragment2, "targetFragment");
        j jVar = new j(fragment, fragment2, i6);
        FragmentStrictMode fragmentStrictMode = f3688a;
        fragmentStrictMode.g(jVar);
        b c7 = fragmentStrictMode.c(fragment);
        if (c7.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && fragmentStrictMode.s(c7, fragment.getClass(), jVar.getClass())) {
            fragmentStrictMode.d(c7, jVar);
        }
    }

    public static final void o(Fragment fragment, boolean z6) {
        h.f(fragment, "fragment");
        k kVar = new k(fragment, z6);
        FragmentStrictMode fragmentStrictMode = f3688a;
        fragmentStrictMode.g(kVar);
        b c7 = fragmentStrictMode.c(fragment);
        if (c7.a().contains(a.DETECT_SET_USER_VISIBLE_HINT) && fragmentStrictMode.s(c7, fragment.getClass(), kVar.getClass())) {
            fragmentStrictMode.d(c7, kVar);
        }
    }

    public static final void p(Fragment fragment, ViewGroup viewGroup) {
        h.f(fragment, "fragment");
        h.f(viewGroup, "container");
        n nVar = new n(fragment, viewGroup);
        FragmentStrictMode fragmentStrictMode = f3688a;
        fragmentStrictMode.g(nVar);
        b c7 = fragmentStrictMode.c(fragment);
        if (c7.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && fragmentStrictMode.s(c7, fragment.getClass(), nVar.getClass())) {
            fragmentStrictMode.d(c7, nVar);
        }
    }

    public static final void q(Fragment fragment, Fragment fragment2, int i6) {
        h.f(fragment, "fragment");
        h.f(fragment2, "expectedParentFragment");
        o oVar = new o(fragment, fragment2, i6);
        FragmentStrictMode fragmentStrictMode = f3688a;
        fragmentStrictMode.g(oVar);
        b c7 = fragmentStrictMode.c(fragment);
        if (c7.a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && fragmentStrictMode.s(c7, fragment.getClass(), oVar.getClass())) {
            fragmentStrictMode.d(c7, oVar);
        }
    }

    private final void r(Fragment fragment, Runnable runnable) {
        if (fragment.isAdded()) {
            Handler g6 = fragment.getParentFragmentManager().x0().g();
            h.e(g6, "fragment.parentFragmentManager.host.handler");
            if (h.a(g6.getLooper(), Looper.myLooper())) {
                runnable.run();
                return;
            } else {
                g6.post(runnable);
                return;
            }
        }
        runnable.run();
    }

    private final boolean s(b bVar, Class cls, Class cls2) {
        Set set = (Set) bVar.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (!h.a(cls2.getSuperclass(), m.class) && kotlin.collections.m.D(set, cls2.getSuperclass())) {
            return false;
        }
        return !set.contains(cls2);
    }
}
