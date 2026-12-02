package B0;

import B.AbstractC0025m0;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.C0724w;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.EnumC0717o;
import com.github.dart_lang.jni.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f555a;

    /* renamed from: b, reason: collision with root package name */
    public final O3.y f556b;

    /* renamed from: c, reason: collision with root package name */
    public final C f557c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f558d = false;

    /* renamed from: e, reason: collision with root package name */
    public int f559e = -1;

    public f0(io.sentry.internal.debugmeta.b bVar, O3.y yVar, C c6) {
        this.f555a = bVar;
        this.f556b = yVar;
        this.f557c = c6;
    }

    public final void a() {
        Bundle bundle;
        boolean K6 = Y.K(3);
        C c6 = this.f557c;
        if (K6) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + c6);
        }
        Bundle bundle2 = c6.f360L;
        if (bundle2 != null) {
            bundle2.getBundle("savedInstanceState");
        }
        c6.f381n0.Q();
        c6.f355H = 3;
        c6.f390x0 = false;
        c6.w();
        if (c6.f390x0) {
            if (Y.K(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + c6);
            }
            if (c6.f392z0 != null) {
                Bundle bundle3 = c6.f360L;
                if (bundle3 != null) {
                    bundle = bundle3.getBundle("savedInstanceState");
                } else {
                    bundle = null;
                }
                SparseArray<Parcelable> sparseArray = c6.f362M;
                if (sparseArray != null) {
                    c6.f392z0.restoreHierarchyState(sparseArray);
                    c6.f362M = null;
                }
                c6.f390x0 = false;
                c6.K(bundle);
                if (c6.f390x0) {
                    if (c6.f392z0 != null) {
                        c6.f357I0.d(EnumC0716n.ON_CREATE);
                    }
                } else {
                    throw new AndroidRuntimeException("Fragment " + c6 + " did not call through to super.onViewStateRestored()");
                }
            }
            c6.f360L = null;
            Y y2 = c6.f381n0;
            y2.f446G = false;
            y2.f447H = false;
            y2.f453N.f510i = false;
            y2.u(4);
            this.f555a.g(c6, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + c6 + " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        C c6;
        View view;
        View view2;
        C c7;
        C c8 = this.f557c;
        View view3 = c8.f391y0;
        while (true) {
            c6 = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            if (tag instanceof C) {
                c7 = (C) tag;
            } else {
                c7 = null;
            }
            if (c7 != null) {
                c6 = c7;
                break;
            }
            Object parent = view3.getParent();
            if (parent instanceof View) {
                view3 = (View) parent;
            } else {
                view3 = null;
            }
        }
        C c9 = c8.f382o0;
        if (c6 != null && !c6.equals(c9)) {
            int i6 = c8.f384q0;
            C0.b bVar = C0.c.f674a;
            StringBuilder sb = new StringBuilder("Attempting to nest fragment ");
            sb.append(c8);
            sb.append(" within the view of parent fragment ");
            sb.append(c6);
            sb.append(" via container with ID ");
            C0.c.b(new C0.h(c8, AbstractC0025m0.n(sb, i6, " without using parent's childFragmentManager")));
            C0.c.a(c8).getClass();
        }
        ArrayList arrayList = (ArrayList) this.f556b.f3284H;
        ViewGroup viewGroup = c8.f391y0;
        int i7 = -1;
        if (viewGroup != null) {
            int indexOf = arrayList.indexOf(c8);
            int i8 = indexOf - 1;
            while (true) {
                if (i8 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        C c10 = (C) arrayList.get(indexOf);
                        if (c10.f391y0 == viewGroup && (view = c10.f392z0) != null) {
                            i7 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    C c11 = (C) arrayList.get(i8);
                    if (c11.f391y0 == viewGroup && (view2 = c11.f392z0) != null) {
                        i7 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i8--;
                }
            }
        }
        c8.f391y0.addView(c8.f392z0, i7);
    }

    public final void c() {
        boolean K6 = Y.K(3);
        C c6 = this.f557c;
        if (K6) {
            Log.d("FragmentManager", "moveto ATTACHED: " + c6);
        }
        C c7 = c6.f368Z;
        f0 f0Var = null;
        O3.y yVar = this.f556b;
        if (c7 != null) {
            f0 f0Var2 = (f0) ((HashMap) yVar.f3285L).get(c7.f366X);
            if (f0Var2 != null) {
                c6.f369a0 = c6.f368Z.f366X;
                c6.f368Z = null;
                f0Var = f0Var2;
            } else {
                throw new IllegalStateException("Fragment " + c6 + " declared target fragment " + c6.f368Z + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = c6.f369a0;
            if (str != null && (f0Var = (f0) ((HashMap) yVar.f3285L).get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(c6);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(AbstractC0025m0.o(sb, c6.f369a0, " that does not belong to this FragmentManager!"));
            }
        }
        if (f0Var != null) {
            f0Var.k();
        }
        Y y2 = c6.f379l0;
        c6.f380m0 = y2.f475v;
        c6.f382o0 = y2.f477x;
        io.sentry.internal.debugmeta.b bVar = this.f555a;
        bVar.p(c6, false);
        ArrayList arrayList = c6.f363M0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((B) it.next()).a();
        }
        arrayList.clear();
        c6.f381n0.b(c6.f380m0, c6.i(), c6);
        c6.f355H = 0;
        c6.f390x0 = false;
        c6.y(c6.f380m0.f400Q);
        if (c6.f390x0) {
            Iterator it2 = c6.f379l0.f468o.iterator();
            while (it2.hasNext()) {
                ((b0) it2.next()).f();
            }
            Y y6 = c6.f381n0;
            y6.f446G = false;
            y6.f447H = false;
            y6.f453N.f510i = false;
            y6.u(0);
            bVar.h(c6, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + c6 + " did not call through to super.onAttach()");
    }

    public final int d() {
        l0 l0Var;
        int i6;
        C c6 = this.f557c;
        if (c6.f379l0 == null) {
            return c6.f355H;
        }
        int i7 = this.f559e;
        int i8 = e0.f550a[c6.f354G0.ordinal()];
        if (i8 != 1) {
            if (i8 != 2) {
                if (i8 != 3) {
                    if (i8 != 4) {
                        i7 = Math.min(i7, -1);
                    } else {
                        i7 = Math.min(i7, 0);
                    }
                } else {
                    i7 = Math.min(i7, 1);
                }
            } else {
                i7 = Math.min(i7, 5);
            }
        }
        if (c6.f375g0) {
            if (c6.h0) {
                i7 = Math.max(this.f559e, 2);
                View view = c6.f392z0;
                if (view != null && view.getParent() == null) {
                    i7 = Math.min(i7, 2);
                }
            } else {
                i7 = this.f559e < 4 ? Math.min(i7, c6.f355H) : Math.min(i7, 1);
            }
        }
        if (!c6.f372d0) {
            i7 = Math.min(i7, 1);
        }
        ViewGroup viewGroup = c6.f391y0;
        l0 l0Var2 = null;
        if (viewGroup != null) {
            C0052o i9 = C0052o.i(viewGroup, c6.p());
            k0 f2 = i9.f(c6);
            if (f2 != null) {
                l0Var = f2.f591b;
            } else {
                l0Var = null;
            }
            k0 g6 = i9.g(c6);
            if (g6 != null) {
                l0Var2 = g6.f591b;
            }
            if (l0Var == null) {
                i6 = -1;
            } else {
                i6 = q0.f613a[l0Var.ordinal()];
            }
            if (i6 != -1 && i6 != 1) {
                l0Var2 = l0Var;
            }
        }
        if (l0Var2 == l0.ADDING) {
            i7 = Math.min(i7, 6);
        } else if (l0Var2 == l0.REMOVING) {
            i7 = Math.max(i7, 3);
        } else if (c6.f373e0) {
            if (c6.v()) {
                i7 = Math.min(i7, 1);
            } else {
                i7 = Math.min(i7, -1);
            }
        }
        if (c6.f348A0 && c6.f355H < 5) {
            i7 = Math.min(i7, 4);
        }
        if (c6.f374f0 && c6.f391y0 != null) {
            i7 = Math.max(i7, 3);
        }
        if (Y.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i7 + " for " + c6);
        }
        return i7;
    }

    public final void e() {
        Bundle bundle;
        Bundle bundle2;
        boolean K6 = Y.K(3);
        C c6 = this.f557c;
        if (K6) {
            Log.d("FragmentManager", "moveto CREATED: " + c6);
        }
        Bundle bundle3 = c6.f360L;
        if (bundle3 != null) {
            bundle = bundle3.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!c6.f352E0) {
            io.sentry.internal.debugmeta.b bVar = this.f555a;
            bVar.q(c6, false);
            c6.f381n0.Q();
            c6.f355H = 1;
            c6.f390x0 = false;
            c6.f356H0.a(new M0.b(1, c6));
            c6.z(bundle);
            c6.f352E0 = true;
            if (c6.f390x0) {
                c6.f356H0.e(EnumC0716n.ON_CREATE);
                bVar.i(c6, false);
                return;
            } else {
                throw new AndroidRuntimeException("Fragment " + c6 + " did not call through to super.onCreate()");
            }
        }
        c6.f355H = 1;
        Bundle bundle4 = c6.f360L;
        if (bundle4 != null && (bundle2 = bundle4.getBundle("childFragmentManager")) != null) {
            c6.f381n0.V(bundle2);
            Y y2 = c6.f381n0;
            y2.f446G = false;
            y2.f447H = false;
            y2.f453N.f510i = false;
            y2.u(1);
        }
    }

    public final void f() {
        Bundle bundle;
        String str;
        C c6 = this.f557c;
        if (c6.f375g0) {
            return;
        }
        if (Y.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + c6);
        }
        Bundle bundle2 = c6.f360L;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater E6 = c6.E(bundle);
        ViewGroup viewGroup2 = c6.f391y0;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i6 = c6.f384q0;
            if (i6 != 0) {
                if (i6 != -1) {
                    viewGroup = (ViewGroup) c6.f379l0.f476w.h(i6);
                    if (viewGroup == null) {
                        if (!c6.f376i0) {
                            try {
                                str = c6.q().getResourceName(c6.f384q0);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(c6.f384q0) + " (" + str + ") for fragment " + c6);
                        }
                    } else if (!(viewGroup instanceof J)) {
                        C0.b bVar = C0.c.f674a;
                        C0.c.b(new C0.h(c6, "Attempting to add fragment " + c6 + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        C0.c.a(c6).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + c6 + " for a container view with no id");
                }
            }
        }
        c6.f391y0 = viewGroup;
        c6.L(E6, viewGroup, bundle);
        if (c6.f392z0 != null) {
            if (Y.K(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + c6);
            }
            c6.f392z0.setSaveFromParentEnabled(false);
            c6.f392z0.setTag(R.id.fragment_container_view_tag, c6);
            if (viewGroup != null) {
                b();
            }
            if (c6.f386s0) {
                c6.f392z0.setVisibility(8);
            }
            if (c6.f392z0.isAttachedToWindow()) {
                View view = c6.f392z0;
                Field field = n0.z.f12105a;
                n0.r.c(view);
            } else {
                View view2 = c6.f392z0;
                view2.addOnAttachStateChangeListener(new d0(0, view2));
            }
            Bundle bundle3 = c6.f360L;
            if (bundle3 != null) {
                bundle3.getBundle("savedInstanceState");
            }
            c6.f381n0.u(2);
            this.f555a.v(c6, c6.f392z0, false);
            int visibility = c6.f392z0.getVisibility();
            c6.k().j = c6.f392z0.getAlpha();
            if (c6.f391y0 != null && visibility == 0) {
                View findFocus = c6.f392z0.findFocus();
                if (findFocus != null) {
                    c6.k().f647k = findFocus;
                    if (Y.K(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + c6);
                    }
                }
                c6.f392z0.setAlpha(0.0f);
            }
        }
        c6.f355H = 2;
    }

    public final void g() {
        boolean z3;
        boolean z4;
        C q6;
        boolean K6 = Y.K(3);
        C c6 = this.f557c;
        if (K6) {
            Log.d("FragmentManager", "movefrom CREATED: " + c6);
        }
        boolean z6 = true;
        if (c6.f373e0 && !c6.v()) {
            z3 = true;
        } else {
            z3 = false;
        }
        O3.y yVar = this.f556b;
        if (z3) {
            yVar.K(c6.f366X, null);
        }
        if (!z3) {
            a0 a0Var = (a0) yVar.f3287Q;
            if (a0Var.f505d.containsKey(c6.f366X) && a0Var.f508g) {
                z4 = a0Var.f509h;
            } else {
                z4 = true;
            }
            if (!z4) {
                String str = c6.f369a0;
                if (str != null && (q6 = yVar.q(str)) != null && q6.f387u0) {
                    c6.f368Z = q6;
                }
                c6.f355H = 0;
                return;
            }
        }
        G g6 = c6.f380m0;
        if (g6 != null) {
            z6 = ((a0) yVar.f3287Q).f509h;
        } else {
            H h6 = g6.f400Q;
            if (h6 != null) {
                z6 = true ^ h6.isChangingConfigurations();
            }
        }
        if (z3 || z6) {
            ((a0) yVar.f3287Q).d(c6, false);
        }
        c6.f381n0.l();
        c6.f356H0.e(EnumC0716n.ON_DESTROY);
        c6.f355H = 0;
        c6.f390x0 = false;
        c6.f352E0 = false;
        c6.B();
        if (c6.f390x0) {
            this.f555a.j(c6, false);
            Iterator it = yVar.s().iterator();
            while (it.hasNext()) {
                f0 f0Var = (f0) it.next();
                if (f0Var != null) {
                    C c7 = f0Var.f557c;
                    if (c6.f366X.equals(c7.f369a0)) {
                        c7.f368Z = c6;
                        c7.f369a0 = null;
                    }
                }
            }
            String str2 = c6.f369a0;
            if (str2 != null) {
                c6.f368Z = yVar.q(str2);
            }
            yVar.B(this);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + c6 + " did not call through to super.onDestroy()");
    }

    public final void h() {
        View view;
        boolean K6 = Y.K(3);
        C c6 = this.f557c;
        if (K6) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + c6);
        }
        ViewGroup viewGroup = c6.f391y0;
        if (viewGroup != null && (view = c6.f392z0) != null) {
            viewGroup.removeView(view);
        }
        c6.f381n0.u(1);
        if (c6.f392z0 != null) {
            h0 h0Var = c6.f357I0;
            h0Var.e();
            if (h0Var.f576Q.f6056c.a(EnumC0717o.CREATED)) {
                c6.f357I0.d(EnumC0716n.ON_DESTROY);
            }
        }
        c6.f355H = 1;
        c6.f390x0 = false;
        c6.C();
        if (c6.f390x0) {
            C1567k c1567k = new C1567k(c6.g(), E0.c.f784f);
            String canonicalName = E0.c.class.getCanonicalName();
            if (canonicalName != null) {
                Y.l lVar = ((E0.c) c1567k.n(E0.c.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName))).f785d;
                int i6 = lVar.f5262M;
                for (int i7 = 0; i7 < i6; i7++) {
                    ((E0.a) lVar.f5261L[i7]).m();
                }
                c6.f377j0 = false;
                this.f555a.w(c6, false);
                c6.f391y0 = null;
                c6.f392z0 = null;
                c6.f357I0 = null;
                c6.f358J0.l(null);
                c6.h0 = false;
                return;
            }
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        throw new AndroidRuntimeException("Fragment " + c6 + " did not call through to super.onDestroyView()");
    }

    public final void i() {
        boolean z3;
        boolean K6 = Y.K(3);
        C c6 = this.f557c;
        if (K6) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + c6);
        }
        c6.f355H = -1;
        c6.f390x0 = false;
        c6.D();
        if (c6.f390x0) {
            Y y2 = c6.f381n0;
            if (!y2.f448I) {
                y2.l();
                c6.f381n0 = new Y();
            }
            this.f555a.l(c6, false);
            c6.f355H = -1;
            c6.f380m0 = null;
            c6.f382o0 = null;
            c6.f379l0 = null;
            if (!c6.f373e0 || c6.v()) {
                a0 a0Var = (a0) this.f556b.f3287Q;
                if (a0Var.f505d.containsKey(c6.f366X) && a0Var.f508g) {
                    z3 = a0Var.f509h;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    return;
                }
            }
            if (Y.K(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + c6);
            }
            c6.s();
            return;
        }
        throw new AndroidRuntimeException("Fragment " + c6 + " did not call through to super.onDetach()");
    }

    public final void j() {
        Bundle bundle;
        C c6 = this.f557c;
        if (c6.f375g0 && c6.h0 && !c6.f377j0) {
            if (Y.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + c6);
            }
            Bundle bundle2 = c6.f360L;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            c6.L(c6.E(bundle), null, bundle);
            View view = c6.f392z0;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                c6.f392z0.setTag(R.id.fragment_container_view_tag, c6);
                if (c6.f386s0) {
                    c6.f392z0.setVisibility(8);
                }
                Bundle bundle3 = c6.f360L;
                if (bundle3 != null) {
                    bundle3.getBundle("savedInstanceState");
                }
                c6.f381n0.u(2);
                this.f555a.v(c6, c6.f392z0, false);
                c6.f355H = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        O3.y yVar = this.f556b;
        boolean z3 = this.f558d;
        C c6 = this.f557c;
        if (z3) {
            if (Y.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + c6);
                return;
            }
            return;
        }
        try {
            this.f558d = true;
            boolean z4 = false;
            while (true) {
                int d6 = d();
                int i6 = c6.f355H;
                if (d6 != i6) {
                    if (d6 > i6) {
                        switch (i6 + 1) {
                            case 0:
                                c();
                                break;
                            case 1:
                                e();
                                break;
                            case 2:
                                j();
                                f();
                                break;
                            case 3:
                                a();
                                break;
                            case 4:
                                if (c6.f392z0 != null && (viewGroup3 = c6.f391y0) != null) {
                                    C0052o i7 = C0052o.i(viewGroup3, c6.p());
                                    int visibility = c6.f392z0.getVisibility();
                                    o0.Companion.getClass();
                                    o0 b6 = m0.b(visibility);
                                    G5.i.f("finalState", b6);
                                    if (Y.K(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + c6);
                                    }
                                    i7.d(b6, l0.ADDING, this);
                                }
                                c6.f355H = 4;
                                break;
                            case 5:
                                p();
                                break;
                            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                c6.f355H = 6;
                                break;
                            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                n();
                                break;
                        }
                    } else {
                        switch (i6 - 1) {
                            case -1:
                                i();
                                break;
                            case 0:
                                g();
                                break;
                            case 1:
                                h();
                                c6.f355H = 1;
                                break;
                            case 2:
                                c6.h0 = false;
                                c6.f355H = 2;
                                break;
                            case 3:
                                if (Y.K(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + c6);
                                }
                                if (c6.f392z0 != null && c6.f362M == null) {
                                    o();
                                }
                                if (c6.f392z0 != null && (viewGroup2 = c6.f391y0) != null) {
                                    C0052o i8 = C0052o.i(viewGroup2, c6.p());
                                    if (Y.K(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + c6);
                                    }
                                    i8.d(o0.REMOVED, l0.REMOVING, this);
                                }
                                c6.f355H = 3;
                                break;
                            case 4:
                                q();
                                break;
                            case 5:
                                c6.f355H = 5;
                                break;
                            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                l();
                                break;
                        }
                    }
                    z4 = true;
                } else {
                    if (!z4 && i6 == -1 && c6.f373e0 && !c6.v()) {
                        if (Y.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + c6);
                        }
                        ((a0) yVar.f3287Q).d(c6, true);
                        yVar.B(this);
                        if (Y.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + c6);
                        }
                        c6.s();
                    }
                    if (c6.f351D0) {
                        if (c6.f392z0 != null && (viewGroup = c6.f391y0) != null) {
                            C0052o i9 = C0052o.i(viewGroup, c6.p());
                            if (c6.f386s0) {
                                if (Y.K(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + c6);
                                }
                                i9.d(o0.GONE, l0.NONE, this);
                            } else {
                                if (Y.K(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + c6);
                                }
                                i9.d(o0.VISIBLE, l0.NONE, this);
                            }
                        }
                        Y y2 = c6.f379l0;
                        if (y2 != null && c6.f372d0 && Y.L(c6)) {
                            y2.f445F = true;
                        }
                        c6.f351D0 = false;
                        c6.f381n0.o();
                    }
                    this.f558d = false;
                    return;
                }
            }
        } catch (Throwable th) {
            this.f558d = false;
            throw th;
        }
    }

    public final void l() {
        boolean K6 = Y.K(3);
        C c6 = this.f557c;
        if (K6) {
            Log.d("FragmentManager", "movefrom RESUMED: " + c6);
        }
        c6.f381n0.u(5);
        if (c6.f392z0 != null) {
            c6.f357I0.d(EnumC0716n.ON_PAUSE);
        }
        c6.f356H0.e(EnumC0716n.ON_PAUSE);
        c6.f355H = 6;
        c6.f390x0 = false;
        c6.F();
        if (c6.f390x0) {
            this.f555a.m(c6, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + c6 + " did not call through to super.onPause()");
    }

    public final void m(ClassLoader classLoader) {
        C c6 = this.f557c;
        Bundle bundle = c6.f360L;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (c6.f360L.getBundle("savedInstanceState") == null) {
                c6.f360L.putBundle("savedInstanceState", new Bundle());
            }
            try {
                c6.f362M = c6.f360L.getSparseParcelableArray("viewState");
                c6.f365Q = c6.f360L.getBundle("viewRegistryState");
                c0 c0Var = (c0) c6.f360L.getParcelable("state");
                if (c0Var != null) {
                    c6.f369a0 = c0Var.f538e0;
                    c6.f370b0 = c0Var.f539f0;
                    c6.f349B0 = c0Var.f540g0;
                }
                if (!c6.f349B0) {
                    c6.f348A0 = true;
                }
            } catch (BadParcelableException e5) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + c6, e5);
            }
        }
    }

    public final void n() {
        View view;
        String str;
        boolean K6 = Y.K(3);
        C c6 = this.f557c;
        if (K6) {
            Log.d("FragmentManager", "moveto RESUMED: " + c6);
        }
        C0062z c0062z = c6.f350C0;
        if (c0062z == null) {
            view = null;
        } else {
            view = c0062z.f647k;
        }
        if (view != null) {
            if (view != c6.f392z0) {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != c6.f392z0) {
                    }
                }
            }
            boolean requestFocus = view.requestFocus();
            if (Y.K(2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(view);
                sb.append(" ");
                if (requestFocus) {
                    str = "succeeded";
                } else {
                    str = "failed";
                }
                sb.append(str);
                sb.append(" on Fragment ");
                sb.append(c6);
                sb.append(" resulting in focused view ");
                sb.append(c6.f392z0.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        c6.k().f647k = null;
        c6.f381n0.Q();
        c6.f381n0.A(true);
        c6.f355H = 7;
        c6.f390x0 = false;
        c6.G();
        if (c6.f390x0) {
            C0724w c0724w = c6.f356H0;
            EnumC0716n enumC0716n = EnumC0716n.ON_RESUME;
            c0724w.e(enumC0716n);
            if (c6.f392z0 != null) {
                c6.f357I0.f576Q.e(enumC0716n);
            }
            Y y2 = c6.f381n0;
            y2.f446G = false;
            y2.f447H = false;
            y2.f453N.f510i = false;
            y2.u(7);
            this.f555a.r(c6, false);
            this.f556b.K(c6.f366X, null);
            c6.f360L = null;
            c6.f362M = null;
            c6.f365Q = null;
            return;
        }
        throw new AndroidRuntimeException("Fragment " + c6 + " did not call through to super.onResume()");
    }

    public final void o() {
        C c6 = this.f557c;
        if (c6.f392z0 != null) {
            if (Y.K(2)) {
                Log.v("FragmentManager", "Saving view state for fragment " + c6 + " with view " + c6.f392z0);
            }
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            c6.f392z0.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                c6.f362M = sparseArray;
            }
            Bundle bundle = new Bundle();
            c6.f357I0.f577X.j(bundle);
            if (!bundle.isEmpty()) {
                c6.f365Q = bundle;
            }
        }
    }

    public final void p() {
        boolean K6 = Y.K(3);
        C c6 = this.f557c;
        if (K6) {
            Log.d("FragmentManager", "moveto STARTED: " + c6);
        }
        c6.f381n0.Q();
        c6.f381n0.A(true);
        c6.f355H = 5;
        c6.f390x0 = false;
        c6.I();
        if (c6.f390x0) {
            C0724w c0724w = c6.f356H0;
            EnumC0716n enumC0716n = EnumC0716n.ON_START;
            c0724w.e(enumC0716n);
            if (c6.f392z0 != null) {
                c6.f357I0.f576Q.e(enumC0716n);
            }
            Y y2 = c6.f381n0;
            y2.f446G = false;
            y2.f447H = false;
            y2.f453N.f510i = false;
            y2.u(5);
            this.f555a.t(c6, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + c6 + " did not call through to super.onStart()");
    }

    public final void q() {
        boolean K6 = Y.K(3);
        C c6 = this.f557c;
        if (K6) {
            Log.d("FragmentManager", "movefrom STARTED: " + c6);
        }
        Y y2 = c6.f381n0;
        y2.f447H = true;
        y2.f453N.f510i = true;
        y2.u(4);
        if (c6.f392z0 != null) {
            c6.f357I0.d(EnumC0716n.ON_STOP);
        }
        c6.f356H0.e(EnumC0716n.ON_STOP);
        c6.f355H = 4;
        c6.f390x0 = false;
        c6.J();
        if (c6.f390x0) {
            this.f555a.u(c6, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + c6 + " did not call through to super.onStop()");
    }

    public f0(io.sentry.internal.debugmeta.b bVar, O3.y yVar, ClassLoader classLoader, Q q6, Bundle bundle) {
        this.f555a = bVar;
        this.f556b = yVar;
        c0 c0Var = (c0) bundle.getParcelable("state");
        C a6 = q6.a(c0Var.f527H);
        a6.f366X = c0Var.f528L;
        a6.f375g0 = c0Var.f529M;
        a6.f376i0 = true;
        a6.f383p0 = c0Var.f530Q;
        a6.f384q0 = c0Var.f531X;
        a6.f385r0 = c0Var.f532Y;
        a6.f387u0 = c0Var.f533Z;
        a6.f373e0 = c0Var.f534a0;
        a6.t0 = c0Var.f535b0;
        a6.f386s0 = c0Var.f536c0;
        a6.f354G0 = EnumC0717o.values()[c0Var.f537d0];
        a6.f369a0 = c0Var.f538e0;
        a6.f370b0 = c0Var.f539f0;
        a6.f349B0 = c0Var.f540g0;
        this.f557c = a6;
        a6.f360L = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        Y y2 = a6.f379l0;
        if (y2 != null && (y2.f446G || y2.f447H)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        a6.f367Y = bundle2;
        if (Y.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a6);
        }
    }

    public f0(io.sentry.internal.debugmeta.b bVar, O3.y yVar, C c6, Bundle bundle) {
        this.f555a = bVar;
        this.f556b = yVar;
        this.f557c = c6;
        c6.f362M = null;
        c6.f365Q = null;
        c6.f378k0 = 0;
        c6.h0 = false;
        c6.f372d0 = false;
        C c7 = c6.f368Z;
        c6.f369a0 = c7 != null ? c7.f366X : null;
        c6.f368Z = null;
        c6.f360L = bundle;
        c6.f367Y = bundle.getBundle("arguments");
    }
}
