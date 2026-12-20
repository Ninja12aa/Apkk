package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.e;
import androidx.core.view.k0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    private final ViewGroup f3551a;

    /* renamed from: b, reason: collision with root package name */
    final ArrayList f3552b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f3553c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    boolean f3554d = false;

    /* renamed from: e, reason: collision with root package name */
    boolean f3555e = false;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f3556a;

        a(d dVar) {
            this.f3556a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c0.this.f3552b.contains(this.f3556a)) {
                this.f3556a.e().a(this.f3556a.f().mView);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f3558a;

        b(d dVar) {
            this.f3558a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c0.this.f3552b.remove(this.f3558a);
            c0.this.f3553c.remove(this.f3558a);
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3560a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f3561b;

        static {
            int[] iArr = new int[e.b.values().length];
            f3561b = iArr;
            try {
                iArr[e.b.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3561b[e.b.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3561b[e.b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[e.c.values().length];
            f3560a = iArr2;
            try {
                iArr2[e.c.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3560a[e.c.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3560a[e.c.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3560a[e.c.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static class d extends e {

        /* renamed from: h, reason: collision with root package name */
        private final u f3562h;

        d(e.c cVar, e.b bVar, u uVar, androidx.core.os.e eVar) {
            super(cVar, bVar, uVar.k(), eVar);
            this.f3562h = uVar;
        }

        @Override // androidx.fragment.app.c0.e
        public void c() {
            super.c();
            this.f3562h.m();
        }

        @Override // androidx.fragment.app.c0.e
        void l() {
            if (g() == e.b.ADDING) {
                Fragment k10 = this.f3562h.k();
                View findFocus = k10.mView.findFocus();
                if (findFocus != null) {
                    k10.setFocusedView(findFocus);
                    if (n.F0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + k10);
                    }
                }
                View requireView = f().requireView();
                if (requireView.getParent() == null) {
                    this.f3562h.b();
                    requireView.setAlpha(0.0f);
                }
                if (requireView.getAlpha() == 0.0f && requireView.getVisibility() == 0) {
                    requireView.setVisibility(4);
                }
                requireView.setAlpha(k10.getPostOnViewCreatedAlpha());
            }
        }
    }

    static class e {

        /* renamed from: a, reason: collision with root package name */
        private c f3563a;

        /* renamed from: b, reason: collision with root package name */
        private b f3564b;

        /* renamed from: c, reason: collision with root package name */
        private final Fragment f3565c;

        /* renamed from: d, reason: collision with root package name */
        private final List f3566d = new ArrayList();

        /* renamed from: e, reason: collision with root package name */
        private final HashSet f3567e = new HashSet();

        /* renamed from: f, reason: collision with root package name */
        private boolean f3568f = false;

        /* renamed from: g, reason: collision with root package name */
        private boolean f3569g = false;

        class a implements e.b {
            a() {
            }

            @Override // androidx.core.os.e.b
            public void onCancel() {
                e.this.b();
            }
        }

        enum b {
            NONE,
            ADDING,
            REMOVING
        }

        enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            static c b(int i10) {
                if (i10 == 0) {
                    return VISIBLE;
                }
                if (i10 == 4) {
                    return INVISIBLE;
                }
                if (i10 == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i10);
            }

            static c c(View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : b(view.getVisibility());
            }

            void a(View view) {
                int i10;
                int i11 = c.f3560a[ordinal()];
                if (i11 == 1) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (n.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i11 == 2) {
                    if (n.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    i10 = 0;
                } else {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            return;
                        }
                        if (n.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                        }
                        view.setVisibility(4);
                        return;
                    }
                    if (n.F0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    i10 = 8;
                }
                view.setVisibility(i10);
            }
        }

        e(c cVar, b bVar, Fragment fragment, androidx.core.os.e eVar) {
            this.f3563a = cVar;
            this.f3564b = bVar;
            this.f3565c = fragment;
            eVar.d(new a());
        }

        final void a(Runnable runnable) {
            this.f3566d.add(runnable);
        }

        final void b() {
            if (h()) {
                return;
            }
            this.f3568f = true;
            if (this.f3567e.isEmpty()) {
                c();
                return;
            }
            Iterator it = new ArrayList(this.f3567e).iterator();
            while (it.hasNext()) {
                ((androidx.core.os.e) it.next()).a();
            }
        }

        public void c() {
            if (this.f3569g) {
                return;
            }
            if (n.F0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f3569g = true;
            Iterator it = this.f3566d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void d(androidx.core.os.e eVar) {
            if (this.f3567e.remove(eVar) && this.f3567e.isEmpty()) {
                c();
            }
        }

        public c e() {
            return this.f3563a;
        }

        public final Fragment f() {
            return this.f3565c;
        }

        b g() {
            return this.f3564b;
        }

        final boolean h() {
            return this.f3568f;
        }

        final boolean i() {
            return this.f3569g;
        }

        public final void j(androidx.core.os.e eVar) {
            l();
            this.f3567e.add(eVar);
        }

        final void k(c cVar, b bVar) {
            b bVar2;
            int i10 = c.f3561b[bVar.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3 && this.f3563a != c.REMOVED) {
                        if (n.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f3565c + " mFinalState = " + this.f3563a + " -> " + cVar + ". ");
                        }
                        this.f3563a = cVar;
                        return;
                    }
                    return;
                }
                if (n.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f3565c + " mFinalState = " + this.f3563a + " -> REMOVED. mLifecycleImpact  = " + this.f3564b + " to REMOVING.");
                }
                this.f3563a = c.REMOVED;
                bVar2 = b.REMOVING;
            } else {
                if (this.f3563a != c.REMOVED) {
                    return;
                }
                if (n.F0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f3565c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f3564b + " to ADDING.");
                }
                this.f3563a = c.VISIBLE;
                bVar2 = b.ADDING;
            }
            this.f3564b = bVar2;
        }

        abstract void l();

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f3563a + "} {mLifecycleImpact = " + this.f3564b + "} {mFragment = " + this.f3565c + "}";
        }
    }

    c0(ViewGroup viewGroup) {
        this.f3551a = viewGroup;
    }

    private void a(e.c cVar, e.b bVar, u uVar) {
        synchronized (this.f3552b) {
            try {
                androidx.core.os.e eVar = new androidx.core.os.e();
                e h10 = h(uVar.k());
                if (h10 != null) {
                    h10.k(cVar, bVar);
                    return;
                }
                d dVar = new d(cVar, bVar, uVar, eVar);
                this.f3552b.add(dVar);
                dVar.a(new a(dVar));
                dVar.a(new b(dVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private e h(Fragment fragment) {
        Iterator it = this.f3552b.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (eVar.f().equals(fragment) && !eVar.h()) {
                return eVar;
            }
        }
        return null;
    }

    private e i(Fragment fragment) {
        Iterator it = this.f3553c.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (eVar.f().equals(fragment) && !eVar.h()) {
                return eVar;
            }
        }
        return null;
    }

    static c0 n(ViewGroup viewGroup, n nVar) {
        return o(viewGroup, nVar.y0());
    }

    static c0 o(ViewGroup viewGroup, d0 d0Var) {
        Object tag = viewGroup.getTag(f0.b.f27739b);
        if (tag instanceof c0) {
            return (c0) tag;
        }
        c0 a10 = d0Var.a(viewGroup);
        viewGroup.setTag(f0.b.f27739b, a10);
        return a10;
    }

    private void q() {
        Iterator it = this.f3552b.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (eVar.g() == e.b.ADDING) {
                eVar.k(e.c.b(eVar.f().requireView().getVisibility()), e.b.NONE);
            }
        }
    }

    void b(e.c cVar, u uVar) {
        if (n.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + uVar.k());
        }
        a(cVar, e.b.ADDING, uVar);
    }

    void c(u uVar) {
        if (n.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + uVar.k());
        }
        a(e.c.GONE, e.b.NONE, uVar);
    }

    void d(u uVar) {
        if (n.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + uVar.k());
        }
        a(e.c.REMOVED, e.b.REMOVING, uVar);
    }

    void e(u uVar) {
        if (n.F0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + uVar.k());
        }
        a(e.c.VISIBLE, e.b.NONE, uVar);
    }

    abstract void f(List list, boolean z10);

    void g() {
        if (this.f3555e) {
            return;
        }
        if (!k0.V(this.f3551a)) {
            j();
            this.f3554d = false;
            return;
        }
        synchronized (this.f3552b) {
            try {
                if (!this.f3552b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f3553c);
                    this.f3553c.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        e eVar = (e) it.next();
                        if (n.F0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + eVar);
                        }
                        eVar.b();
                        if (!eVar.i()) {
                            this.f3553c.add(eVar);
                        }
                    }
                    q();
                    ArrayList arrayList2 = new ArrayList(this.f3552b);
                    this.f3552b.clear();
                    this.f3553c.addAll(arrayList2);
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ((e) it2.next()).l();
                    }
                    f(arrayList2, this.f3554d);
                    this.f3554d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void j() {
        String str;
        String str2;
        boolean V = k0.V(this.f3551a);
        synchronized (this.f3552b) {
            try {
                q();
                Iterator it = this.f3552b.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).l();
                }
                Iterator it2 = new ArrayList(this.f3553c).iterator();
                while (it2.hasNext()) {
                    e eVar = (e) it2.next();
                    if (n.F0(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (V) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f3551a + " is not attached to window. ";
                        }
                        sb2.append(str2);
                        sb2.append("Cancelling running operation ");
                        sb2.append(eVar);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    eVar.b();
                }
                Iterator it3 = new ArrayList(this.f3552b).iterator();
                while (it3.hasNext()) {
                    e eVar2 = (e) it3.next();
                    if (n.F0(2)) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("SpecialEffectsController: ");
                        if (V) {
                            str = "";
                        } else {
                            str = "Container " + this.f3551a + " is not attached to window. ";
                        }
                        sb3.append(str);
                        sb3.append("Cancelling pending operation ");
                        sb3.append(eVar2);
                        Log.v("FragmentManager", sb3.toString());
                    }
                    eVar2.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void k() {
        if (this.f3555e) {
            this.f3555e = false;
            g();
        }
    }

    e.b l(u uVar) {
        e h10 = h(uVar.k());
        e.b g10 = h10 != null ? h10.g() : null;
        e i10 = i(uVar.k());
        return (i10 == null || !(g10 == null || g10 == e.b.NONE)) ? g10 : i10.g();
    }

    public ViewGroup m() {
        return this.f3551a;
    }

    void p() {
        synchronized (this.f3552b) {
            try {
                q();
                this.f3555e = false;
                int size = this.f3552b.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e eVar = (e) this.f3552b.get(size);
                    e.c c10 = e.c.c(eVar.f().mView);
                    e.c e10 = eVar.e();
                    e.c cVar = e.c.VISIBLE;
                    if (e10 == cVar && c10 != cVar) {
                        this.f3555e = eVar.f().isPostponed();
                        break;
                    }
                    size--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void r(boolean z10) {
        this.f3554d = z10;
    }
}
