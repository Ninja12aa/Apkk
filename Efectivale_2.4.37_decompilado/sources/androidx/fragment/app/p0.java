package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.os.CancellationSignal;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.p0;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class p0 {

    /* renamed from: f, reason: collision with root package name */
    public static final a f3652f = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final ViewGroup f3653a;

    /* renamed from: b, reason: collision with root package name */
    private final List f3654b;

    /* renamed from: c, reason: collision with root package name */
    private final List f3655c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3656d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f3657e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public final p0 a(ViewGroup viewGroup, FragmentManager fragmentManager) {
            s5.h.f(viewGroup, "container");
            s5.h.f(fragmentManager, "fragmentManager");
            SpecialEffectsControllerFactory C0 = fragmentManager.C0();
            s5.h.e(C0, "fragmentManager.specialEffectsControllerFactory");
            return b(viewGroup, C0);
        }

        public final p0 b(ViewGroup viewGroup, SpecialEffectsControllerFactory specialEffectsControllerFactory) {
            s5.h.f(viewGroup, "container");
            s5.h.f(specialEffectsControllerFactory, "factory");
            int i6 = u.b.f15228b;
            Object tag = viewGroup.getTag(i6);
            if (tag instanceof p0) {
                return (p0) tag;
            }
            p0 a7 = specialEffectsControllerFactory.a(viewGroup);
            s5.h.e(a7, "factory.createController(container)");
            viewGroup.setTag(i6, a7);
            return a7;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends c {

        /* renamed from: h, reason: collision with root package name */
        private final f0 f3658h;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public b(c.b bVar, c.a aVar, f0 f0Var, CancellationSignal cancellationSignal) {
            super(bVar, aVar, r0, cancellationSignal);
            s5.h.f(bVar, "finalState");
            s5.h.f(aVar, "lifecycleImpact");
            s5.h.f(f0Var, "fragmentStateManager");
            s5.h.f(cancellationSignal, "cancellationSignal");
            Fragment k6 = f0Var.k();
            s5.h.e(k6, "fragmentStateManager.fragment");
            this.f3658h = f0Var;
        }

        @Override // androidx.fragment.app.p0.c
        public void e() {
            super.e();
            this.f3658h.m();
        }

        @Override // androidx.fragment.app.p0.c
        public void n() {
            if (i() == c.a.ADDING) {
                Fragment k6 = this.f3658h.k();
                s5.h.e(k6, "fragmentStateManager.fragment");
                View findFocus = k6.mView.findFocus();
                if (findFocus != null) {
                    k6.setFocusedView(findFocus);
                    if (FragmentManager.K0(2)) {
                        findFocus.toString();
                        k6.toString();
                    }
                }
                View requireView = h().requireView();
                s5.h.e(requireView, "this.fragment.requireView()");
                if (requireView.getParent() == null) {
                    this.f3658h.b();
                    requireView.setAlpha(0.0f);
                }
                if (requireView.getAlpha() == 0.0f && requireView.getVisibility() == 0) {
                    requireView.setVisibility(4);
                }
                requireView.setAlpha(k6.getPostOnViewCreatedAlpha());
                return;
            }
            if (i() == c.a.REMOVING) {
                Fragment k7 = this.f3658h.k();
                s5.h.e(k7, "fragmentStateManager.fragment");
                View requireView2 = k7.requireView();
                s5.h.e(requireView2, "fragment.requireView()");
                if (FragmentManager.K0(2)) {
                    Objects.toString(requireView2.findFocus());
                    requireView2.toString();
                    k7.toString();
                }
                requireView2.clearFocus();
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private b f3659a;

        /* renamed from: b, reason: collision with root package name */
        private a f3660b;

        /* renamed from: c, reason: collision with root package name */
        private final Fragment f3661c;

        /* renamed from: d, reason: collision with root package name */
        private final List f3662d;

        /* renamed from: e, reason: collision with root package name */
        private final Set f3663e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f3664f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f3665g;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* renamed from: b, reason: collision with root package name */
            public static final a f3670b = new a(null);

            /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
            /* loaded from: classes.dex */
            public static final class a {
                public /* synthetic */ a(s5.f fVar) {
                    this();
                }

                public final b a(View view) {
                    s5.h.f(view, "<this>");
                    if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
                        return b.INVISIBLE;
                    }
                    return b(view.getVisibility());
                }

                public final b b(int i6) {
                    if (i6 != 0) {
                        if (i6 != 4) {
                            if (i6 == 8) {
                                return b.GONE;
                            }
                            throw new IllegalArgumentException("Unknown visibility " + i6);
                        }
                        return b.INVISIBLE;
                    }
                    return b.VISIBLE;
                }

                private a() {
                }
            }

            /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
            /* renamed from: androidx.fragment.app.p0$c$b$b, reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public /* synthetic */ class C0038b {

                /* renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f3676a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f3676a = iArr;
                }
            }

            public static final b c(int i6) {
                return f3670b.b(i6);
            }

            public final void b(View view) {
                ViewGroup viewGroup;
                s5.h.f(view, "view");
                int i6 = C0038b.f3676a[ordinal()];
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4) {
                                if (FragmentManager.K0(2)) {
                                    Objects.toString(view);
                                }
                                view.setVisibility(4);
                                return;
                            }
                            return;
                        }
                        if (FragmentManager.K0(2)) {
                            Objects.toString(view);
                        }
                        view.setVisibility(8);
                        return;
                    }
                    if (FragmentManager.K0(2)) {
                        Objects.toString(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    if (FragmentManager.K0(2)) {
                        view.toString();
                        viewGroup.toString();
                    }
                    viewGroup.removeView(view);
                }
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: androidx.fragment.app.p0$c$c, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public /* synthetic */ class C0039c {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f3677a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f3677a = iArr;
            }
        }

        public c(b bVar, a aVar, Fragment fragment, CancellationSignal cancellationSignal) {
            s5.h.f(bVar, "finalState");
            s5.h.f(aVar, "lifecycleImpact");
            s5.h.f(fragment, "fragment");
            s5.h.f(cancellationSignal, "cancellationSignal");
            this.f3659a = bVar;
            this.f3660b = aVar;
            this.f3661c = fragment;
            this.f3662d = new ArrayList();
            this.f3663e = new LinkedHashSet();
            cancellationSignal.c(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.q0
                @Override // androidx.core.os.CancellationSignal.OnCancelListener
                public final void onCancel() {
                    p0.c.b(p0.c.this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(c cVar) {
            s5.h.f(cVar, "this$0");
            cVar.d();
        }

        public final void c(Runnable runnable) {
            s5.h.f(runnable, "listener");
            this.f3662d.add(runnable);
        }

        public final void d() {
            if (!this.f3664f) {
                this.f3664f = true;
                if (this.f3663e.isEmpty()) {
                    e();
                    return;
                }
                Iterator it = kotlin.collections.m.W(this.f3663e).iterator();
                while (it.hasNext()) {
                    ((CancellationSignal) it.next()).a();
                }
            }
        }

        public void e() {
            if (!this.f3665g) {
                if (FragmentManager.K0(2)) {
                    toString();
                }
                this.f3665g = true;
                Iterator it = this.f3662d.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        }

        public final void f(CancellationSignal cancellationSignal) {
            s5.h.f(cancellationSignal, "signal");
            if (this.f3663e.remove(cancellationSignal) && this.f3663e.isEmpty()) {
                e();
            }
        }

        public final b g() {
            return this.f3659a;
        }

        public final Fragment h() {
            return this.f3661c;
        }

        public final a i() {
            return this.f3660b;
        }

        public final boolean j() {
            return this.f3664f;
        }

        public final boolean k() {
            return this.f3665g;
        }

        public final void l(CancellationSignal cancellationSignal) {
            s5.h.f(cancellationSignal, "signal");
            n();
            this.f3663e.add(cancellationSignal);
        }

        public final void m(b bVar, a aVar) {
            s5.h.f(bVar, "finalState");
            s5.h.f(aVar, "lifecycleImpact");
            int i6 = C0039c.f3677a[aVar.ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 == 3 && this.f3659a != b.REMOVED) {
                        if (FragmentManager.K0(2)) {
                            Objects.toString(this.f3661c);
                            Objects.toString(this.f3659a);
                            Objects.toString(bVar);
                        }
                        this.f3659a = bVar;
                        return;
                    }
                    return;
                }
                if (FragmentManager.K0(2)) {
                    Objects.toString(this.f3661c);
                    Objects.toString(this.f3659a);
                    Objects.toString(this.f3660b);
                }
                this.f3659a = b.REMOVED;
                this.f3660b = a.REMOVING;
                return;
            }
            if (this.f3659a == b.REMOVED) {
                if (FragmentManager.K0(2)) {
                    Objects.toString(this.f3661c);
                    Objects.toString(this.f3660b);
                }
                this.f3659a = b.VISIBLE;
                this.f3660b = a.ADDING;
            }
        }

        public abstract void n();

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.f3659a + " lifecycleImpact = " + this.f3660b + " fragment = " + this.f3661c + '}';
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3678a;

        static {
            int[] iArr = new int[c.a.values().length];
            try {
                iArr[c.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f3678a = iArr;
        }
    }

    public p0(ViewGroup viewGroup) {
        s5.h.f(viewGroup, "container");
        this.f3653a = viewGroup;
        this.f3654b = new ArrayList();
        this.f3655c = new ArrayList();
    }

    private final void c(c.b bVar, c.a aVar, f0 f0Var) {
        synchronized (this.f3654b) {
            CancellationSignal cancellationSignal = new CancellationSignal();
            Fragment k6 = f0Var.k();
            s5.h.e(k6, "fragmentStateManager.fragment");
            c l6 = l(k6);
            if (l6 != null) {
                l6.m(bVar, aVar);
                return;
            }
            final b bVar2 = new b(bVar, aVar, f0Var, cancellationSignal);
            this.f3654b.add(bVar2);
            bVar2.c(new Runnable() { // from class: androidx.fragment.app.n0
                @Override // java.lang.Runnable
                public final void run() {
                    p0.d(p0.this, bVar2);
                }
            });
            bVar2.c(new Runnable() { // from class: androidx.fragment.app.o0
                @Override // java.lang.Runnable
                public final void run() {
                    p0.e(p0.this, bVar2);
                }
            });
            g5.r rVar = g5.r.f11914a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(p0 p0Var, b bVar) {
        s5.h.f(p0Var, "this$0");
        s5.h.f(bVar, "$operation");
        if (p0Var.f3654b.contains(bVar)) {
            c.b g6 = bVar.g();
            View view = bVar.h().mView;
            s5.h.e(view, "operation.fragment.mView");
            g6.b(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(p0 p0Var, b bVar) {
        s5.h.f(p0Var, "this$0");
        s5.h.f(bVar, "$operation");
        p0Var.f3654b.remove(bVar);
        p0Var.f3655c.remove(bVar);
    }

    private final c l(Fragment fragment) {
        Object obj;
        Iterator it = this.f3654b.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                c cVar = (c) obj;
                if (s5.h.a(cVar.h(), fragment) && !cVar.j()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (c) obj;
    }

    private final c m(Fragment fragment) {
        Object obj;
        Iterator it = this.f3655c.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                c cVar = (c) obj;
                if (s5.h.a(cVar.h(), fragment) && !cVar.j()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (c) obj;
    }

    public static final p0 r(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return f3652f.a(viewGroup, fragmentManager);
    }

    public static final p0 s(ViewGroup viewGroup, SpecialEffectsControllerFactory specialEffectsControllerFactory) {
        return f3652f.b(viewGroup, specialEffectsControllerFactory);
    }

    private final void u() {
        for (c cVar : this.f3654b) {
            if (cVar.i() == c.a.ADDING) {
                View requireView = cVar.h().requireView();
                s5.h.e(requireView, "fragment.requireView()");
                cVar.m(c.b.f3670b.b(requireView.getVisibility()), c.a.NONE);
            }
        }
    }

    public final void f(c.b bVar, f0 f0Var) {
        s5.h.f(bVar, "finalState");
        s5.h.f(f0Var, "fragmentStateManager");
        if (FragmentManager.K0(2)) {
            Objects.toString(f0Var.k());
        }
        c(bVar, c.a.ADDING, f0Var);
    }

    public final void g(f0 f0Var) {
        s5.h.f(f0Var, "fragmentStateManager");
        if (FragmentManager.K0(2)) {
            Objects.toString(f0Var.k());
        }
        c(c.b.GONE, c.a.NONE, f0Var);
    }

    public final void h(f0 f0Var) {
        s5.h.f(f0Var, "fragmentStateManager");
        if (FragmentManager.K0(2)) {
            Objects.toString(f0Var.k());
        }
        c(c.b.REMOVED, c.a.REMOVING, f0Var);
    }

    public final void i(f0 f0Var) {
        s5.h.f(f0Var, "fragmentStateManager");
        if (FragmentManager.K0(2)) {
            Objects.toString(f0Var.k());
        }
        c(c.b.VISIBLE, c.a.NONE, f0Var);
    }

    public abstract void j(List list, boolean z6);

    public final void k() {
        if (this.f3657e) {
            return;
        }
        if (!ViewCompat.T(this.f3653a)) {
            n();
            this.f3656d = false;
            return;
        }
        synchronized (this.f3654b) {
            try {
                if (!this.f3654b.isEmpty()) {
                    List<c> V = kotlin.collections.m.V(this.f3655c);
                    this.f3655c.clear();
                    for (c cVar : V) {
                        if (FragmentManager.K0(2)) {
                            Objects.toString(cVar);
                        }
                        cVar.d();
                        if (!cVar.k()) {
                            this.f3655c.add(cVar);
                        }
                    }
                    u();
                    List V2 = kotlin.collections.m.V(this.f3654b);
                    this.f3654b.clear();
                    this.f3655c.addAll(V2);
                    FragmentManager.K0(2);
                    Iterator it = V2.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).n();
                    }
                    j(V2, this.f3656d);
                    this.f3656d = false;
                    FragmentManager.K0(2);
                }
                g5.r rVar = g5.r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n() {
        FragmentManager.K0(2);
        boolean T = ViewCompat.T(this.f3653a);
        synchronized (this.f3654b) {
            try {
                u();
                Iterator it = this.f3654b.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).n();
                }
                for (c cVar : kotlin.collections.m.V(this.f3655c)) {
                    if (FragmentManager.K0(2)) {
                        if (!T) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Container ");
                            sb.append(this.f3653a);
                            sb.append(" is not attached to window. ");
                        }
                        Objects.toString(cVar);
                    }
                    cVar.d();
                }
                for (c cVar2 : kotlin.collections.m.V(this.f3654b)) {
                    if (FragmentManager.K0(2)) {
                        if (!T) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.f3653a);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(cVar2);
                    }
                    cVar2.d();
                }
                g5.r rVar = g5.r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        if (this.f3657e) {
            FragmentManager.K0(2);
            this.f3657e = false;
            k();
        }
    }

    public final c.a p(f0 f0Var) {
        c.a aVar;
        int i6;
        s5.h.f(f0Var, "fragmentStateManager");
        Fragment k6 = f0Var.k();
        s5.h.e(k6, "fragmentStateManager.fragment");
        c l6 = l(k6);
        c.a aVar2 = null;
        if (l6 != null) {
            aVar = l6.i();
        } else {
            aVar = null;
        }
        c m6 = m(k6);
        if (m6 != null) {
            aVar2 = m6.i();
        }
        if (aVar == null) {
            i6 = -1;
        } else {
            i6 = d.f3678a[aVar.ordinal()];
        }
        if (i6 != -1 && i6 != 1) {
            return aVar;
        }
        return aVar2;
    }

    public final ViewGroup q() {
        return this.f3653a;
    }

    public final void t() {
        Fragment fragment;
        Object obj;
        boolean z6;
        synchronized (this.f3654b) {
            try {
                u();
                List list = this.f3654b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    fragment = null;
                    if (listIterator.hasPrevious()) {
                        obj = listIterator.previous();
                        c cVar = (c) obj;
                        c.b.a aVar = c.b.f3670b;
                        View view = cVar.h().mView;
                        s5.h.e(view, "operation.fragment.mView");
                        c.b a7 = aVar.a(view);
                        c.b g6 = cVar.g();
                        c.b bVar = c.b.VISIBLE;
                        if (g6 == bVar && a7 != bVar) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                c cVar2 = (c) obj;
                if (cVar2 != null) {
                    fragment = cVar2.h();
                }
                if (fragment != null) {
                    z6 = fragment.isPostponed();
                } else {
                    z6 = false;
                }
                this.f3657e = z6;
                g5.r rVar = g5.r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(boolean z6) {
        this.f3656d = z6;
    }
}
