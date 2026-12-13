package l0;

import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public int f13871a;

    /* renamed from: b, reason: collision with root package name */
    public int f13872b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractComponentCallbacksC0965x f13873c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f13874d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13875e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13876f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f13877g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f13878h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13879i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f13880j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f13881k;
    public final C0937U l;

    public a0(int i9, int i10, C0937U c0937u) {
        h.e.m(i9, "finalState");
        h.e.m(i10, "lifecycleImpact");
        AbstractComponentCallbacksC0965x fragment = c0937u.f13829c;
        kotlin.jvm.internal.k.e(fragment, "fragmentStateManager.fragment");
        h.e.m(i9, "finalState");
        h.e.m(i10, "lifecycleImpact");
        kotlin.jvm.internal.k.f(fragment, "fragment");
        this.f13871a = i9;
        this.f13872b = i10;
        this.f13873c = fragment;
        this.f13874d = new ArrayList();
        this.f13879i = true;
        ArrayList arrayList = new ArrayList();
        this.f13880j = arrayList;
        this.f13881k = arrayList;
        this.l = c0937u;
    }

    public final void a(ViewGroup container) {
        kotlin.jvm.internal.k.f(container, "container");
        this.f13878h = false;
        if (this.f13875e) {
            return;
        }
        this.f13875e = true;
        if (this.f13880j.isEmpty()) {
            b();
            return;
        }
        for (Z z8 : y7.g.c0(this.f13881k)) {
            z8.getClass();
            if (!z8.f13853b) {
                z8.a(container);
            }
            z8.f13853b = true;
        }
    }

    public final void b() {
        this.f13878h = false;
        if (!this.f13876f) {
            if (C0930M.J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f13876f = true;
            Iterator it = this.f13874d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f13873c.f14010z = false;
        this.l.k();
    }

    public final void c(Z effect) {
        kotlin.jvm.internal.k.f(effect, "effect");
        ArrayList arrayList = this.f13880j;
        if (arrayList.remove(effect) && arrayList.isEmpty()) {
            b();
        }
    }

    public final void d(int i9, int i10) {
        h.e.m(i9, "finalState");
        h.e.m(i10, "lifecycleImpact");
        int d4 = B.j.d(i10);
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13873c;
        if (d4 == 0) {
            if (this.f13871a != 1) {
                if (C0930M.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + abstractComponentCallbacksC0965x + " mFinalState = " + h.e.q(this.f13871a) + " -> " + h.e.q(i9) + '.');
                }
                this.f13871a = i9;
                return;
            }
            return;
        }
        if (d4 == 1) {
            if (this.f13871a == 1) {
                if (C0930M.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + abstractComponentCallbacksC0965x + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + h.e.p(this.f13872b) + " to ADDING.");
                }
                this.f13871a = 2;
                this.f13872b = 2;
                this.f13879i = true;
                return;
            }
            return;
        }
        if (d4 != 2) {
            return;
        }
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + abstractComponentCallbacksC0965x + " mFinalState = " + h.e.q(this.f13871a) + " -> REMOVED. mLifecycleImpact  = " + h.e.p(this.f13872b) + " to REMOVING.");
        }
        this.f13871a = 1;
        this.f13872b = 3;
        this.f13879i = true;
    }

    public final String toString() {
        StringBuilder l = h.e.l("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        l.append(h.e.q(this.f13871a));
        l.append(" lifecycleImpact = ");
        l.append(h.e.p(this.f13872b));
        l.append(" fragment = ");
        l.append(this.f13873c);
        l.append('}');
        return l.toString();
    }
}
