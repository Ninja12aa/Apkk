package androidx.fragment.app;

import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class F0 {

    /* renamed from: a, reason: collision with root package name */
    public int f5851a;

    /* renamed from: b, reason: collision with root package name */
    public int f5852b;

    /* renamed from: c, reason: collision with root package name */
    public final H f5853c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f5854d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f5855e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5856f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5857g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f5858h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f5859i;
    public final ArrayList j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f5860k;

    /* renamed from: l, reason: collision with root package name */
    public final q0 f5861l;

    public F0(int i5, int i6, q0 q0Var) {
        android.support.v4.media.session.a.p(i5, "finalState");
        android.support.v4.media.session.a.p(i6, "lifecycleImpact");
        H fragment = q0Var.f6056c;
        kotlin.jvm.internal.l.e(fragment, "fragmentStateManager.fragment");
        android.support.v4.media.session.a.p(i5, "finalState");
        android.support.v4.media.session.a.p(i6, "lifecycleImpact");
        kotlin.jvm.internal.l.f(fragment, "fragment");
        this.f5851a = i5;
        this.f5852b = i6;
        this.f5853c = fragment;
        this.f5854d = new ArrayList();
        this.f5859i = true;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        this.f5860k = arrayList;
        this.f5861l = q0Var;
    }

    public final void a(ViewGroup container) {
        kotlin.jvm.internal.l.f(container, "container");
        this.f5858h = false;
        if (this.f5855e) {
            return;
        }
        this.f5855e = true;
        if (this.j.isEmpty()) {
            b();
            return;
        }
        for (E0 e02 : G4.k.t(this.f5860k)) {
            e02.getClass();
            if (!e02.f5850b) {
                e02.b(container);
            }
            e02.f5850b = true;
        }
    }

    public final void b() {
        this.f5858h = false;
        if (!this.f5856f) {
            if (j0.J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f5856f = true;
            Iterator it = this.f5854d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f5853c.mTransitioning = false;
        this.f5861l.k();
    }

    public final void c(E0 effect) {
        kotlin.jvm.internal.l.f(effect, "effect");
        ArrayList arrayList = this.j;
        if (arrayList.remove(effect) && arrayList.isEmpty()) {
            b();
        }
    }

    public final void d(int i5, int i6) {
        android.support.v4.media.session.a.p(i5, "finalState");
        android.support.v4.media.session.a.p(i6, "lifecycleImpact");
        int j = AbstractC1781v.j(i6);
        H h6 = this.f5853c;
        if (j == 0) {
            if (this.f5851a != 1) {
                if (j0.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + h6 + " mFinalState = " + android.support.v4.media.session.a.A(this.f5851a) + " -> " + android.support.v4.media.session.a.A(i5) + '.');
                }
                this.f5851a = i5;
                return;
            }
            return;
        }
        if (j == 1) {
            if (this.f5851a == 1) {
                if (j0.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + h6 + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + android.support.v4.media.session.a.z(this.f5852b) + " to ADDING.");
                }
                this.f5851a = 2;
                this.f5852b = 2;
                this.f5859i = true;
                return;
            }
            return;
        }
        if (j != 2) {
            return;
        }
        if (j0.J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + h6 + " mFinalState = " + android.support.v4.media.session.a.A(this.f5851a) + " -> REMOVED. mLifecycleImpact  = " + android.support.v4.media.session.a.z(this.f5852b) + " to REMOVING.");
        }
        this.f5851a = 1;
        this.f5852b = 3;
        this.f5859i = true;
    }

    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + android.support.v4.media.session.a.A(this.f5851a) + " lifecycleImpact = " + android.support.v4.media.session.a.z(this.f5852b) + " fragment = " + this.f5853c + '}';
    }
}
