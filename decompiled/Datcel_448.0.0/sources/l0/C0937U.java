package l0;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.C0410v;
import androidx.lifecycle.EnumC0402m;
import androidx.lifecycle.EnumC0403n;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import m0.C0984a;
import o0.C1020a;
import o0.C1022c;
import org.apache.tika.utils.StringUtils;
import q0.C1151a;
import q0.C1152b;
import x.C1433k;

/* renamed from: l0.U, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0937U {

    /* renamed from: a, reason: collision with root package name */
    public final b5.m f13827a;

    /* renamed from: b, reason: collision with root package name */
    public final C0938V f13828b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractComponentCallbacksC0965x f13829c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f13830d = false;

    /* renamed from: e, reason: collision with root package name */
    public int f13831e = -1;

    public C0937U(b5.m mVar, C0938V c0938v, AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        this.f13827a = mVar;
        this.f13828b = c0938v;
        this.f13829c = abstractComponentCallbacksC0965x;
    }

    public final void a() {
        boolean J8 = C0930M.J(3);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (J8) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + abstractComponentCallbacksC0965x);
        }
        Bundle bundle = abstractComponentCallbacksC0965x.f13992b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        abstractComponentCallbacksC0965x.f13973I.Q();
        abstractComponentCallbacksC0965x.f13990a = 3;
        abstractComponentCallbacksC0965x.f13982S = false;
        abstractComponentCallbacksC0965x.A();
        if (!abstractComponentCallbacksC0965x.f13982S) {
            throw new c0(h.e.k("Fragment ", abstractComponentCallbacksC0965x, " did not call through to super.onActivityCreated()"));
        }
        if (C0930M.J(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + abstractComponentCallbacksC0965x);
        }
        if (abstractComponentCallbacksC0965x.f13984U != null) {
            Bundle bundle2 = abstractComponentCallbacksC0965x.f13992b;
            Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
            SparseArray<Parcelable> sparseArray = abstractComponentCallbacksC0965x.f13994c;
            if (sparseArray != null) {
                abstractComponentCallbacksC0965x.f13984U.restoreHierarchyState(sparseArray);
                abstractComponentCallbacksC0965x.f13994c = null;
            }
            abstractComponentCallbacksC0965x.f13982S = false;
            abstractComponentCallbacksC0965x.Q(bundle3);
            if (!abstractComponentCallbacksC0965x.f13982S) {
                throw new c0(h.e.k("Fragment ", abstractComponentCallbacksC0965x, " did not call through to super.onViewStateRestored()"));
            }
            if (abstractComponentCallbacksC0965x.f13984U != null) {
                abstractComponentCallbacksC0965x.d0.c(EnumC0402m.ON_CREATE);
            }
        }
        abstractComponentCallbacksC0965x.f13992b = null;
        C0930M c0930m = abstractComponentCallbacksC0965x.f13973I;
        c0930m.f13762H = false;
        c0930m.f13763I = false;
        c0930m.f13769O.f13809g = false;
        c0930m.u(4);
        this.f13827a.x(abstractComponentCallbacksC0965x, false);
    }

    public final void b() {
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x;
        View view;
        View view2;
        int i9 = -1;
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = this.f13829c;
        View view3 = abstractComponentCallbacksC0965x2.f13983T;
        while (true) {
            abstractComponentCallbacksC0965x = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x3 = tag instanceof AbstractComponentCallbacksC0965x ? (AbstractComponentCallbacksC0965x) tag : null;
            if (abstractComponentCallbacksC0965x3 != null) {
                abstractComponentCallbacksC0965x = abstractComponentCallbacksC0965x3;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x4 = abstractComponentCallbacksC0965x2.f13974J;
        if (abstractComponentCallbacksC0965x != null && !abstractComponentCallbacksC0965x.equals(abstractComponentCallbacksC0965x4)) {
            int i10 = abstractComponentCallbacksC0965x2.f13976L;
            m0.c cVar = m0.d.f14238a;
            StringBuilder sb = new StringBuilder("Attempting to nest fragment ");
            sb.append(abstractComponentCallbacksC0965x2);
            sb.append(" within the view of parent fragment ");
            sb.append(abstractComponentCallbacksC0965x);
            sb.append(" via container with ID ");
            m0.d.b(new C0984a(abstractComponentCallbacksC0965x2, B2.v.m(sb, i10, " without using parent's childFragmentManager")));
            m0.d.a(abstractComponentCallbacksC0965x2).getClass();
        }
        C0938V c0938v = this.f13828b;
        c0938v.getClass();
        ViewGroup viewGroup = abstractComponentCallbacksC0965x2.f13983T;
        if (viewGroup != null) {
            ArrayList arrayList = (ArrayList) c0938v.f13832a;
            int indexOf = arrayList.indexOf(abstractComponentCallbacksC0965x2);
            int i11 = indexOf - 1;
            while (true) {
                if (i11 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x5 = (AbstractComponentCallbacksC0965x) arrayList.get(indexOf);
                        if (abstractComponentCallbacksC0965x5.f13983T == viewGroup && (view = abstractComponentCallbacksC0965x5.f13984U) != null) {
                            i9 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x6 = (AbstractComponentCallbacksC0965x) arrayList.get(i11);
                    if (abstractComponentCallbacksC0965x6.f13983T == viewGroup && (view2 = abstractComponentCallbacksC0965x6.f13984U) != null) {
                        i9 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i11--;
                }
            }
        }
        abstractComponentCallbacksC0965x2.f13983T.addView(abstractComponentCallbacksC0965x2.f13984U, i9);
    }

    public final void c() {
        boolean J8 = C0930M.J(3);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (J8) {
            Log.d("FragmentManager", "moveto ATTACHED: " + abstractComponentCallbacksC0965x);
        }
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = abstractComponentCallbacksC0965x.f14004t;
        C0937U c0937u = null;
        C0938V c0938v = this.f13828b;
        if (abstractComponentCallbacksC0965x2 != null) {
            C0937U c0937u2 = (C0937U) ((HashMap) c0938v.f13833b).get(abstractComponentCallbacksC0965x2.f13997e);
            if (c0937u2 == null) {
                throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0965x + " declared target fragment " + abstractComponentCallbacksC0965x.f14004t + " that does not belong to this FragmentManager!");
            }
            abstractComponentCallbacksC0965x.f14005u = abstractComponentCallbacksC0965x.f14004t.f13997e;
            abstractComponentCallbacksC0965x.f14004t = null;
            c0937u = c0937u2;
        } else {
            String str = abstractComponentCallbacksC0965x.f14005u;
            if (str != null && (c0937u = (C0937U) ((HashMap) c0938v.f13833b).get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(abstractComponentCallbacksC0965x);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(B2.v.n(sb, abstractComponentCallbacksC0965x.f14005u, " that does not belong to this FragmentManager!"));
            }
        }
        if (c0937u != null) {
            c0937u.k();
        }
        C0930M c0930m = abstractComponentCallbacksC0965x.f13971G;
        abstractComponentCallbacksC0965x.f13972H = c0930m.f13790w;
        abstractComponentCallbacksC0965x.f13974J = c0930m.f13792y;
        b5.m mVar = this.f13827a;
        mVar.D(abstractComponentCallbacksC0965x, false);
        ArrayList arrayList = abstractComponentCallbacksC0965x.f14002h0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC0964w) it.next()).a();
        }
        arrayList.clear();
        abstractComponentCallbacksC0965x.f13973I.b(abstractComponentCallbacksC0965x.f13972H, abstractComponentCallbacksC0965x.l(), abstractComponentCallbacksC0965x);
        abstractComponentCallbacksC0965x.f13990a = 0;
        abstractComponentCallbacksC0965x.f13982S = false;
        abstractComponentCallbacksC0965x.C(abstractComponentCallbacksC0965x.f13972H.f14014c);
        if (!abstractComponentCallbacksC0965x.f13982S) {
            throw new c0(h.e.k("Fragment ", abstractComponentCallbacksC0965x, " did not call through to super.onAttach()"));
        }
        Iterator it2 = abstractComponentCallbacksC0965x.f13971G.f13783p.iterator();
        while (it2.hasNext()) {
            ((InterfaceC0934Q) it2.next()).e();
        }
        C0930M c0930m2 = abstractComponentCallbacksC0965x.f13973I;
        c0930m2.f13762H = false;
        c0930m2.f13763I = false;
        c0930m2.f13769O.f13809g = false;
        c0930m2.u(0);
        mVar.y(abstractComponentCallbacksC0965x, false);
    }

    public final int d() {
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (abstractComponentCallbacksC0965x.f13971G == null) {
            return abstractComponentCallbacksC0965x.f13990a;
        }
        int i9 = this.f13831e;
        int ordinal = abstractComponentCallbacksC0965x.f13993b0.ordinal();
        if (ordinal == 1) {
            i9 = Math.min(i9, 0);
        } else if (ordinal == 2) {
            i9 = Math.min(i9, 1);
        } else if (ordinal == 3) {
            i9 = Math.min(i9, 5);
        } else if (ordinal != 4) {
            i9 = Math.min(i9, -1);
        }
        if (abstractComponentCallbacksC0965x.f13965A) {
            if (abstractComponentCallbacksC0965x.f13966B) {
                i9 = Math.max(this.f13831e, 2);
                View view = abstractComponentCallbacksC0965x.f13984U;
                if (view != null && view.getParent() == null) {
                    i9 = Math.min(i9, 2);
                }
            } else {
                i9 = this.f13831e < 4 ? Math.min(i9, abstractComponentCallbacksC0965x.f13990a) : Math.min(i9, 1);
            }
        }
        if (abstractComponentCallbacksC0965x.f13967C && abstractComponentCallbacksC0965x.f13983T == null) {
            i9 = Math.min(i9, 4);
        }
        if (!abstractComponentCallbacksC0965x.f14008x) {
            i9 = Math.min(i9, 1);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC0965x.f13983T;
        if (viewGroup != null) {
            C0954m i10 = C0954m.i(viewGroup, abstractComponentCallbacksC0965x.s());
            i10.getClass();
            a0 f9 = i10.f(abstractComponentCallbacksC0965x);
            int i11 = f9 != null ? f9.f13872b : 0;
            a0 g2 = i10.g(abstractComponentCallbacksC0965x);
            r5 = g2 != null ? g2.f13872b : 0;
            int i12 = i11 == 0 ? -1 : b0.f13896a[B.j.d(i11)];
            if (i12 != -1 && i12 != 1) {
                r5 = i11;
            }
        }
        if (r5 == 2) {
            i9 = Math.min(i9, 6);
        } else if (r5 == 3) {
            i9 = Math.max(i9, 3);
        } else if (abstractComponentCallbacksC0965x.f14009y) {
            i9 = abstractComponentCallbacksC0965x.z() ? Math.min(i9, 1) : Math.min(i9, -1);
        }
        if (abstractComponentCallbacksC0965x.f13985V && abstractComponentCallbacksC0965x.f13990a < 5) {
            i9 = Math.min(i9, 4);
        }
        if (abstractComponentCallbacksC0965x.f14010z) {
            i9 = Math.max(i9, 3);
        }
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i9 + " for " + abstractComponentCallbacksC0965x);
        }
        return i9;
    }

    public final void e() {
        Bundle bundle;
        boolean J8 = C0930M.J(3);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (J8) {
            Log.d("FragmentManager", "moveto CREATED: " + abstractComponentCallbacksC0965x);
        }
        Bundle bundle2 = abstractComponentCallbacksC0965x.f13992b;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
        if (abstractComponentCallbacksC0965x.f13989Z) {
            abstractComponentCallbacksC0965x.f13990a = 1;
            Bundle bundle4 = abstractComponentCallbacksC0965x.f13992b;
            if (bundle4 == null || (bundle = bundle4.getBundle("childFragmentManager")) == null) {
                return;
            }
            abstractComponentCallbacksC0965x.f13973I.W(bundle);
            C0930M c0930m = abstractComponentCallbacksC0965x.f13973I;
            c0930m.f13762H = false;
            c0930m.f13763I = false;
            c0930m.f13769O.f13809g = false;
            c0930m.u(1);
            return;
        }
        b5.m mVar = this.f13827a;
        mVar.E(abstractComponentCallbacksC0965x, false);
        abstractComponentCallbacksC0965x.f13973I.Q();
        abstractComponentCallbacksC0965x.f13990a = 1;
        abstractComponentCallbacksC0965x.f13982S = false;
        abstractComponentCallbacksC0965x.f13995c0.a(new O1.b(abstractComponentCallbacksC0965x, 4));
        abstractComponentCallbacksC0965x.D(bundle3);
        abstractComponentCallbacksC0965x.f13989Z = true;
        if (!abstractComponentCallbacksC0965x.f13982S) {
            throw new c0(h.e.k("Fragment ", abstractComponentCallbacksC0965x, " did not call through to super.onCreate()"));
        }
        abstractComponentCallbacksC0965x.f13995c0.e(EnumC0402m.ON_CREATE);
        mVar.z(abstractComponentCallbacksC0965x, false);
    }

    public final void f() {
        String str;
        int i9 = 0;
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (abstractComponentCallbacksC0965x.f13965A) {
            return;
        }
        if (C0930M.J(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC0965x);
        }
        Bundle bundle = abstractComponentCallbacksC0965x.f13992b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater I8 = abstractComponentCallbacksC0965x.I(bundle2);
        ViewGroup viewGroup2 = abstractComponentCallbacksC0965x.f13983T;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = abstractComponentCallbacksC0965x.f13976L;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException(h.e.k("Cannot create fragment ", abstractComponentCallbacksC0965x, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) abstractComponentCallbacksC0965x.f13971G.f13791x.u(i10);
                if (viewGroup == null) {
                    if (!abstractComponentCallbacksC0965x.f13968D && !abstractComponentCallbacksC0965x.f13967C) {
                        try {
                            str = abstractComponentCallbacksC0965x.t().getResourceName(abstractComponentCallbacksC0965x.f13976L);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(abstractComponentCallbacksC0965x.f13976L) + " (" + str + ") for fragment " + abstractComponentCallbacksC0965x);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    m0.c cVar = m0.d.f14238a;
                    m0.d.b(new C0984a(abstractComponentCallbacksC0965x, "Attempting to add fragment " + abstractComponentCallbacksC0965x + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    m0.d.a(abstractComponentCallbacksC0965x).getClass();
                }
            }
        }
        abstractComponentCallbacksC0965x.f13983T = viewGroup;
        abstractComponentCallbacksC0965x.R(I8, viewGroup, bundle2);
        if (abstractComponentCallbacksC0965x.f13984U != null) {
            if (C0930M.J(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + abstractComponentCallbacksC0965x);
            }
            abstractComponentCallbacksC0965x.f13984U.setSaveFromParentEnabled(false);
            abstractComponentCallbacksC0965x.f13984U.setTag(R.id.fragment_container_view_tag, abstractComponentCallbacksC0965x);
            if (viewGroup != null) {
                b();
            }
            if (abstractComponentCallbacksC0965x.f13978N) {
                abstractComponentCallbacksC0965x.f13984U.setVisibility(8);
            }
            if (abstractComponentCallbacksC0965x.f13984U.isAttachedToWindow()) {
                View view = abstractComponentCallbacksC0965x.f13984U;
                WeakHashMap weakHashMap = U.L.f6624a;
                U.B.c(view);
            } else {
                View view2 = abstractComponentCallbacksC0965x.f13984U;
                view2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0936T(view2, i9));
            }
            Bundle bundle3 = abstractComponentCallbacksC0965x.f13992b;
            if (bundle3 != null) {
                bundle3.getBundle("savedInstanceState");
            }
            abstractComponentCallbacksC0965x.P(abstractComponentCallbacksC0965x.f13984U);
            abstractComponentCallbacksC0965x.f13973I.u(2);
            this.f13827a.J(abstractComponentCallbacksC0965x, abstractComponentCallbacksC0965x.f13984U, false);
            int visibility = abstractComponentCallbacksC0965x.f13984U.getVisibility();
            abstractComponentCallbacksC0965x.n().f13962j = abstractComponentCallbacksC0965x.f13984U.getAlpha();
            if (abstractComponentCallbacksC0965x.f13983T != null && visibility == 0) {
                View findFocus = abstractComponentCallbacksC0965x.f13984U.findFocus();
                if (findFocus != null) {
                    abstractComponentCallbacksC0965x.n().f13963k = findFocus;
                    if (C0930M.J(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + abstractComponentCallbacksC0965x);
                    }
                }
                abstractComponentCallbacksC0965x.f13984U.setAlpha(0.0f);
            }
        }
        abstractComponentCallbacksC0965x.f13990a = 2;
    }

    public final void g() {
        AbstractComponentCallbacksC0965x e9;
        boolean J8 = C0930M.J(3);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (J8) {
            Log.d("FragmentManager", "movefrom CREATED: " + abstractComponentCallbacksC0965x);
        }
        boolean z8 = true;
        boolean z9 = abstractComponentCallbacksC0965x.f14009y && !abstractComponentCallbacksC0965x.z();
        C0938V c0938v = this.f13828b;
        if (z9) {
            c0938v.s(abstractComponentCallbacksC0965x.f13997e, null);
        }
        if (!z9) {
            C0933P c0933p = (C0933P) c0938v.f13835d;
            if (!((c0933p.f13804b.containsKey(abstractComponentCallbacksC0965x.f13997e) && c0933p.f13807e) ? c0933p.f13808f : true)) {
                String str = abstractComponentCallbacksC0965x.f14005u;
                if (str != null && (e9 = c0938v.e(str)) != null && e9.P) {
                    abstractComponentCallbacksC0965x.f14004t = e9;
                }
                abstractComponentCallbacksC0965x.f13990a = 0;
                return;
            }
        }
        C0967z c0967z = abstractComponentCallbacksC0965x.f13972H;
        if (c0967z != null) {
            z8 = ((C0933P) c0938v.f13835d).f13808f;
        } else {
            AbstractActivityC0918A abstractActivityC0918A = c0967z.f14014c;
            if (abstractActivityC0918A != null) {
                z8 = true ^ abstractActivityC0918A.isChangingConfigurations();
            }
        }
        if (z9 || z8) {
            ((C0933P) c0938v.f13835d).e(abstractComponentCallbacksC0965x, false);
        }
        abstractComponentCallbacksC0965x.f13973I.l();
        abstractComponentCallbacksC0965x.f13995c0.e(EnumC0402m.ON_DESTROY);
        abstractComponentCallbacksC0965x.f13990a = 0;
        abstractComponentCallbacksC0965x.f13982S = false;
        abstractComponentCallbacksC0965x.f13989Z = false;
        abstractComponentCallbacksC0965x.F();
        if (!abstractComponentCallbacksC0965x.f13982S) {
            throw new c0(h.e.k("Fragment ", abstractComponentCallbacksC0965x, " did not call through to super.onDestroy()"));
        }
        this.f13827a.A(abstractComponentCallbacksC0965x, false);
        Iterator it = c0938v.k().iterator();
        while (it.hasNext()) {
            C0937U c0937u = (C0937U) it.next();
            if (c0937u != null) {
                String str2 = abstractComponentCallbacksC0965x.f13997e;
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = c0937u.f13829c;
                if (str2.equals(abstractComponentCallbacksC0965x2.f14005u)) {
                    abstractComponentCallbacksC0965x2.f14004t = abstractComponentCallbacksC0965x;
                    abstractComponentCallbacksC0965x2.f14005u = null;
                }
            }
        }
        String str3 = abstractComponentCallbacksC0965x.f14005u;
        if (str3 != null) {
            abstractComponentCallbacksC0965x.f14004t = c0938v.e(str3);
        }
        c0938v.o(this);
    }

    public final void h() {
        View view;
        boolean J8 = C0930M.J(3);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (J8) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + abstractComponentCallbacksC0965x);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC0965x.f13983T;
        if (viewGroup != null && (view = abstractComponentCallbacksC0965x.f13984U) != null) {
            viewGroup.removeView(view);
        }
        abstractComponentCallbacksC0965x.f13973I.u(1);
        if (abstractComponentCallbacksC0965x.f13984U != null && abstractComponentCallbacksC0965x.d0.k().f9115c.compareTo(EnumC0403n.f9106c) >= 0) {
            abstractComponentCallbacksC0965x.d0.c(EnumC0402m.ON_DESTROY);
        }
        abstractComponentCallbacksC0965x.f13990a = 1;
        abstractComponentCallbacksC0965x.f13982S = false;
        abstractComponentCallbacksC0965x.G();
        if (!abstractComponentCallbacksC0965x.f13982S) {
            throw new c0(h.e.k("Fragment ", abstractComponentCallbacksC0965x, " did not call through to super.onDestroyView()"));
        }
        androidx.lifecycle.Z store = abstractComponentCallbacksC0965x.j();
        C0932O c0932o = C1152b.f15422d;
        kotlin.jvm.internal.k.f(store, "store");
        C1020a defaultCreationExtras = C1020a.f14493b;
        kotlin.jvm.internal.k.f(defaultCreationExtras, "defaultCreationExtras");
        C1022c c1022c = new C1022c(store, (androidx.lifecycle.X) c0932o, (com.google.crypto.tink.internal.g) defaultCreationExtras);
        kotlin.jvm.internal.e a2 = kotlin.jvm.internal.s.a(C1152b.class);
        String b9 = a2.b();
        if (b9 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        C1433k c1433k = ((C1152b) c1022c.g(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b9))).f15423b;
        int i9 = c1433k.f17367c;
        for (int i10 = 0; i10 < i9; i10++) {
            ((C1151a) c1433k.f17366b[i10]).k();
        }
        abstractComponentCallbacksC0965x.f13969E = false;
        this.f13827a.K(abstractComponentCallbacksC0965x, false);
        abstractComponentCallbacksC0965x.f13983T = null;
        abstractComponentCallbacksC0965x.f13984U = null;
        abstractComponentCallbacksC0965x.d0 = null;
        abstractComponentCallbacksC0965x.f13998e0.j(null);
        abstractComponentCallbacksC0965x.f13966B = false;
    }

    public final void i() {
        boolean J8 = C0930M.J(3);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (J8) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + abstractComponentCallbacksC0965x);
        }
        abstractComponentCallbacksC0965x.f13990a = -1;
        abstractComponentCallbacksC0965x.f13982S = false;
        abstractComponentCallbacksC0965x.H();
        if (!abstractComponentCallbacksC0965x.f13982S) {
            throw new c0(h.e.k("Fragment ", abstractComponentCallbacksC0965x, " did not call through to super.onDetach()"));
        }
        C0930M c0930m = abstractComponentCallbacksC0965x.f13973I;
        if (!c0930m.f13764J) {
            c0930m.l();
            abstractComponentCallbacksC0965x.f13973I = new C0930M();
        }
        this.f13827a.B(abstractComponentCallbacksC0965x, false);
        abstractComponentCallbacksC0965x.f13990a = -1;
        abstractComponentCallbacksC0965x.f13972H = null;
        abstractComponentCallbacksC0965x.f13974J = null;
        abstractComponentCallbacksC0965x.f13971G = null;
        if (!abstractComponentCallbacksC0965x.f14009y || abstractComponentCallbacksC0965x.z()) {
            C0933P c0933p = (C0933P) this.f13828b.f13835d;
            if (!((c0933p.f13804b.containsKey(abstractComponentCallbacksC0965x.f13997e) && c0933p.f13807e) ? c0933p.f13808f : true)) {
                return;
            }
        }
        if (C0930M.J(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + abstractComponentCallbacksC0965x);
        }
        abstractComponentCallbacksC0965x.w();
    }

    public final void j() {
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (abstractComponentCallbacksC0965x.f13965A && abstractComponentCallbacksC0965x.f13966B && !abstractComponentCallbacksC0965x.f13969E) {
            if (C0930M.J(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC0965x);
            }
            Bundle bundle = abstractComponentCallbacksC0965x.f13992b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            abstractComponentCallbacksC0965x.R(abstractComponentCallbacksC0965x.I(bundle2), null, bundle2);
            View view = abstractComponentCallbacksC0965x.f13984U;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                abstractComponentCallbacksC0965x.f13984U.setTag(R.id.fragment_container_view_tag, abstractComponentCallbacksC0965x);
                if (abstractComponentCallbacksC0965x.f13978N) {
                    abstractComponentCallbacksC0965x.f13984U.setVisibility(8);
                }
                Bundle bundle3 = abstractComponentCallbacksC0965x.f13992b;
                if (bundle3 != null) {
                    bundle3.getBundle("savedInstanceState");
                }
                abstractComponentCallbacksC0965x.P(abstractComponentCallbacksC0965x.f13984U);
                abstractComponentCallbacksC0965x.f13973I.u(2);
                this.f13827a.J(abstractComponentCallbacksC0965x, abstractComponentCallbacksC0965x.f13984U, false);
                abstractComponentCallbacksC0965x.f13990a = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        C0938V c0938v = this.f13828b;
        boolean z8 = this.f13830d;
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (z8) {
            if (C0930M.J(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + abstractComponentCallbacksC0965x);
                return;
            }
            return;
        }
        try {
            this.f13830d = true;
            boolean z9 = false;
            while (true) {
                int d4 = d();
                int i9 = abstractComponentCallbacksC0965x.f13990a;
                int i10 = 3;
                if (d4 == i9) {
                    if (!z9 && i9 == -1 && abstractComponentCallbacksC0965x.f14009y && !abstractComponentCallbacksC0965x.z()) {
                        if (C0930M.J(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + abstractComponentCallbacksC0965x);
                        }
                        ((C0933P) c0938v.f13835d).e(abstractComponentCallbacksC0965x, true);
                        c0938v.o(this);
                        if (C0930M.J(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + abstractComponentCallbacksC0965x);
                        }
                        abstractComponentCallbacksC0965x.w();
                    }
                    if (abstractComponentCallbacksC0965x.f13988Y) {
                        if (abstractComponentCallbacksC0965x.f13984U != null && (viewGroup = abstractComponentCallbacksC0965x.f13983T) != null) {
                            C0954m i11 = C0954m.i(viewGroup, abstractComponentCallbacksC0965x.s());
                            if (abstractComponentCallbacksC0965x.f13978N) {
                                i11.getClass();
                                if (C0930M.J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + abstractComponentCallbacksC0965x);
                                }
                                i11.d(3, 1, this);
                            } else {
                                i11.getClass();
                                if (C0930M.J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + abstractComponentCallbacksC0965x);
                                }
                                i11.d(2, 1, this);
                            }
                        }
                        C0930M c0930m = abstractComponentCallbacksC0965x.f13971G;
                        if (c0930m != null && abstractComponentCallbacksC0965x.f14008x && C0930M.K(abstractComponentCallbacksC0965x)) {
                            c0930m.f13761G = true;
                        }
                        abstractComponentCallbacksC0965x.f13988Y = false;
                        abstractComponentCallbacksC0965x.f13973I.o();
                    }
                    this.f13830d = false;
                    return;
                }
                if (d4 <= i9) {
                    switch (i9 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            abstractComponentCallbacksC0965x.f13990a = 1;
                            break;
                        case 2:
                            abstractComponentCallbacksC0965x.f13966B = false;
                            abstractComponentCallbacksC0965x.f13990a = 2;
                            break;
                        case 3:
                            if (C0930M.J(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + abstractComponentCallbacksC0965x);
                            }
                            if (abstractComponentCallbacksC0965x.f13984U != null && abstractComponentCallbacksC0965x.f13994c == null) {
                                o();
                            }
                            if (abstractComponentCallbacksC0965x.f13984U != null && (viewGroup2 = abstractComponentCallbacksC0965x.f13983T) != null) {
                                C0954m i12 = C0954m.i(viewGroup2, abstractComponentCallbacksC0965x.s());
                                i12.getClass();
                                if (C0930M.J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + abstractComponentCallbacksC0965x);
                                }
                                i12.d(1, 3, this);
                            }
                            abstractComponentCallbacksC0965x.f13990a = 3;
                            break;
                        case 4:
                            q();
                            break;
                        case 5:
                            abstractComponentCallbacksC0965x.f13990a = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i9 + 1) {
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
                            if (abstractComponentCallbacksC0965x.f13984U != null && (viewGroup3 = abstractComponentCallbacksC0965x.f13983T) != null) {
                                C0954m i13 = C0954m.i(viewGroup3, abstractComponentCallbacksC0965x.s());
                                int visibility = abstractComponentCallbacksC0965x.f13984U.getVisibility();
                                if (visibility == 0) {
                                    i10 = 2;
                                } else if (visibility == 4) {
                                    i10 = 4;
                                } else if (visibility != 8) {
                                    throw new IllegalArgumentException("Unknown visibility " + visibility);
                                }
                                i13.getClass();
                                h.e.m(i10, "finalState");
                                if (C0930M.J(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + abstractComponentCallbacksC0965x);
                                }
                                i13.d(i10, 2, this);
                            }
                            abstractComponentCallbacksC0965x.f13990a = 4;
                            break;
                        case 5:
                            p();
                            break;
                        case 6:
                            abstractComponentCallbacksC0965x.f13990a = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
                z9 = true;
            }
        } catch (Throwable th) {
            this.f13830d = false;
            throw th;
        }
    }

    public final void l() {
        boolean J8 = C0930M.J(3);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (J8) {
            Log.d("FragmentManager", "movefrom RESUMED: " + abstractComponentCallbacksC0965x);
        }
        abstractComponentCallbacksC0965x.f13973I.u(5);
        if (abstractComponentCallbacksC0965x.f13984U != null) {
            abstractComponentCallbacksC0965x.d0.c(EnumC0402m.ON_PAUSE);
        }
        abstractComponentCallbacksC0965x.f13995c0.e(EnumC0402m.ON_PAUSE);
        abstractComponentCallbacksC0965x.f13990a = 6;
        abstractComponentCallbacksC0965x.f13982S = false;
        abstractComponentCallbacksC0965x.J();
        if (!abstractComponentCallbacksC0965x.f13982S) {
            throw new c0(h.e.k("Fragment ", abstractComponentCallbacksC0965x, " did not call through to super.onPause()"));
        }
        this.f13827a.C(abstractComponentCallbacksC0965x, false);
    }

    public final void m(ClassLoader classLoader) {
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        Bundle bundle = abstractComponentCallbacksC0965x.f13992b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (abstractComponentCallbacksC0965x.f13992b.getBundle("savedInstanceState") == null) {
            abstractComponentCallbacksC0965x.f13992b.putBundle("savedInstanceState", new Bundle());
        }
        try {
            abstractComponentCallbacksC0965x.f13994c = abstractComponentCallbacksC0965x.f13992b.getSparseParcelableArray("viewState");
            abstractComponentCallbacksC0965x.f13996d = abstractComponentCallbacksC0965x.f13992b.getBundle("viewRegistryState");
            C0935S c0935s = (C0935S) abstractComponentCallbacksC0965x.f13992b.getParcelable("state");
            if (c0935s != null) {
                abstractComponentCallbacksC0965x.f14005u = c0935s.f13824z;
                abstractComponentCallbacksC0965x.f14006v = c0935s.f13810A;
                abstractComponentCallbacksC0965x.f13986W = c0935s.f13811B;
            }
            if (abstractComponentCallbacksC0965x.f13986W) {
                return;
            }
            abstractComponentCallbacksC0965x.f13985V = true;
        } catch (BadParcelableException e9) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + abstractComponentCallbacksC0965x, e9);
        }
    }

    public final void n() {
        boolean J8 = C0930M.J(3);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (J8) {
            Log.d("FragmentManager", "moveto RESUMED: " + abstractComponentCallbacksC0965x);
        }
        C0963v c0963v = abstractComponentCallbacksC0965x.f13987X;
        View view = c0963v == null ? null : c0963v.f13963k;
        if (view != null) {
            if (view != abstractComponentCallbacksC0965x.f13984U) {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != abstractComponentCallbacksC0965x.f13984U) {
                    }
                }
            }
            boolean requestFocus = view.requestFocus();
            if (C0930M.J(2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(view);
                sb.append(StringUtils.SPACE);
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(abstractComponentCallbacksC0965x);
                sb.append(" resulting in focused view ");
                sb.append(abstractComponentCallbacksC0965x.f13984U.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        abstractComponentCallbacksC0965x.n().f13963k = null;
        abstractComponentCallbacksC0965x.f13973I.Q();
        abstractComponentCallbacksC0965x.f13973I.z(true);
        abstractComponentCallbacksC0965x.f13990a = 7;
        abstractComponentCallbacksC0965x.f13982S = false;
        abstractComponentCallbacksC0965x.L();
        if (!abstractComponentCallbacksC0965x.f13982S) {
            throw new c0(h.e.k("Fragment ", abstractComponentCallbacksC0965x, " did not call through to super.onResume()"));
        }
        C0410v c0410v = abstractComponentCallbacksC0965x.f13995c0;
        EnumC0402m enumC0402m = EnumC0402m.ON_RESUME;
        c0410v.e(enumC0402m);
        if (abstractComponentCallbacksC0965x.f13984U != null) {
            abstractComponentCallbacksC0965x.d0.f13848d.e(enumC0402m);
        }
        C0930M c0930m = abstractComponentCallbacksC0965x.f13973I;
        c0930m.f13762H = false;
        c0930m.f13763I = false;
        c0930m.f13769O.f13809g = false;
        c0930m.u(7);
        this.f13827a.F(abstractComponentCallbacksC0965x, false);
        this.f13828b.s(abstractComponentCallbacksC0965x.f13997e, null);
        abstractComponentCallbacksC0965x.f13992b = null;
        abstractComponentCallbacksC0965x.f13994c = null;
        abstractComponentCallbacksC0965x.f13996d = null;
    }

    public final void o() {
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (abstractComponentCallbacksC0965x.f13984U == null) {
            return;
        }
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + abstractComponentCallbacksC0965x + " with view " + abstractComponentCallbacksC0965x.f13984U);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        abstractComponentCallbacksC0965x.f13984U.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            abstractComponentCallbacksC0965x.f13994c = sparseArray;
        }
        Bundle bundle = new Bundle();
        abstractComponentCallbacksC0965x.d0.f13849e.d(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        abstractComponentCallbacksC0965x.f13996d = bundle;
    }

    public final void p() {
        boolean J8 = C0930M.J(3);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (J8) {
            Log.d("FragmentManager", "moveto STARTED: " + abstractComponentCallbacksC0965x);
        }
        abstractComponentCallbacksC0965x.f13973I.Q();
        abstractComponentCallbacksC0965x.f13973I.z(true);
        abstractComponentCallbacksC0965x.f13990a = 5;
        abstractComponentCallbacksC0965x.f13982S = false;
        abstractComponentCallbacksC0965x.N();
        if (!abstractComponentCallbacksC0965x.f13982S) {
            throw new c0(h.e.k("Fragment ", abstractComponentCallbacksC0965x, " did not call through to super.onStart()"));
        }
        C0410v c0410v = abstractComponentCallbacksC0965x.f13995c0;
        EnumC0402m enumC0402m = EnumC0402m.ON_START;
        c0410v.e(enumC0402m);
        if (abstractComponentCallbacksC0965x.f13984U != null) {
            abstractComponentCallbacksC0965x.d0.f13848d.e(enumC0402m);
        }
        C0930M c0930m = abstractComponentCallbacksC0965x.f13973I;
        c0930m.f13762H = false;
        c0930m.f13763I = false;
        c0930m.f13769O.f13809g = false;
        c0930m.u(5);
        this.f13827a.H(abstractComponentCallbacksC0965x, false);
    }

    public final void q() {
        boolean J8 = C0930M.J(3);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13829c;
        if (J8) {
            Log.d("FragmentManager", "movefrom STARTED: " + abstractComponentCallbacksC0965x);
        }
        C0930M c0930m = abstractComponentCallbacksC0965x.f13973I;
        c0930m.f13763I = true;
        c0930m.f13769O.f13809g = true;
        c0930m.u(4);
        if (abstractComponentCallbacksC0965x.f13984U != null) {
            abstractComponentCallbacksC0965x.d0.c(EnumC0402m.ON_STOP);
        }
        abstractComponentCallbacksC0965x.f13995c0.e(EnumC0402m.ON_STOP);
        abstractComponentCallbacksC0965x.f13990a = 4;
        abstractComponentCallbacksC0965x.f13982S = false;
        abstractComponentCallbacksC0965x.O();
        if (!abstractComponentCallbacksC0965x.f13982S) {
            throw new c0(h.e.k("Fragment ", abstractComponentCallbacksC0965x, " did not call through to super.onStop()"));
        }
        this.f13827a.I(abstractComponentCallbacksC0965x, false);
    }

    public C0937U(b5.m mVar, C0938V c0938v, ClassLoader classLoader, C0923F c0923f, Bundle bundle) {
        this.f13827a = mVar;
        this.f13828b = c0938v;
        C0935S c0935s = (C0935S) bundle.getParcelable("state");
        AbstractComponentCallbacksC0965x a2 = c0923f.a(c0935s.f13812a);
        a2.f13997e = c0935s.f13813b;
        a2.f13965A = c0935s.f13814c;
        a2.f13967C = c0935s.f13815d;
        a2.f13968D = true;
        a2.f13975K = c0935s.f13816e;
        a2.f13976L = c0935s.f13817f;
        a2.f13977M = c0935s.f13818t;
        a2.P = c0935s.f13819u;
        a2.f14009y = c0935s.f13820v;
        a2.f13979O = c0935s.f13821w;
        a2.f13978N = c0935s.f13822x;
        a2.f13993b0 = EnumC0403n.values()[c0935s.f13823y];
        a2.f14005u = c0935s.f13824z;
        a2.f14006v = c0935s.f13810A;
        a2.f13986W = c0935s.f13811B;
        this.f13829c = a2;
        a2.f13992b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a2.X(bundle2);
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a2);
        }
    }

    public C0937U(b5.m mVar, C0938V c0938v, AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x, Bundle bundle) {
        this.f13827a = mVar;
        this.f13828b = c0938v;
        this.f13829c = abstractComponentCallbacksC0965x;
        abstractComponentCallbacksC0965x.f13994c = null;
        abstractComponentCallbacksC0965x.f13996d = null;
        abstractComponentCallbacksC0965x.f13970F = 0;
        abstractComponentCallbacksC0965x.f13966B = false;
        abstractComponentCallbacksC0965x.f14008x = false;
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = abstractComponentCallbacksC0965x.f14004t;
        abstractComponentCallbacksC0965x.f14005u = abstractComponentCallbacksC0965x2 != null ? abstractComponentCallbacksC0965x2.f13997e : null;
        abstractComponentCallbacksC0965x.f14004t = null;
        abstractComponentCallbacksC0965x.f13992b = bundle;
        abstractComponentCallbacksC0965x.f13999f = bundle.getBundle("arguments");
    }
}
