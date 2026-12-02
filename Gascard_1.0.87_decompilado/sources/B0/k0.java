package B0;

import B.AbstractC0025m0;
import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public o0 f590a;

    /* renamed from: b, reason: collision with root package name */
    public l0 f591b;

    /* renamed from: c, reason: collision with root package name */
    public final C f592c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f593d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f594e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f595f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f596g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f597h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f598i;
    public final ArrayList j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f599k;

    /* renamed from: l, reason: collision with root package name */
    public final f0 f600l;

    public k0(o0 o0Var, l0 l0Var, f0 f0Var) {
        G5.i.f("finalState", o0Var);
        G5.i.f("lifecycleImpact", l0Var);
        C c6 = f0Var.f557c;
        G5.i.e("fragmentStateManager.fragment", c6);
        G5.i.f("finalState", o0Var);
        G5.i.f("lifecycleImpact", l0Var);
        G5.i.f("fragment", c6);
        this.f590a = o0Var;
        this.f591b = l0Var;
        this.f592c = c6;
        this.f593d = new ArrayList();
        this.f598i = true;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        this.f599k = arrayList;
        this.f600l = f0Var;
    }

    public final void a(ViewGroup viewGroup) {
        G5.i.f("container", viewGroup);
        this.f597h = false;
        if (!this.f594e) {
            this.f594e = true;
            if (this.j.isEmpty()) {
                b();
                return;
            }
            for (j0 j0Var : AbstractC1729h.x(this.f599k)) {
                j0Var.getClass();
                if (!j0Var.f588b) {
                    j0Var.a(viewGroup);
                }
                j0Var.f588b = true;
            }
        }
    }

    public final void b() {
        this.f597h = false;
        if (!this.f595f) {
            if (Y.K(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f595f = true;
            Iterator it = this.f593d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f592c.f374f0 = false;
        this.f600l.k();
    }

    public final void c(j0 j0Var) {
        G5.i.f("effect", j0Var);
        ArrayList arrayList = this.j;
        if (arrayList.remove(j0Var) && arrayList.isEmpty()) {
            b();
        }
    }

    public final void d(o0 o0Var, l0 l0Var) {
        G5.i.f("finalState", o0Var);
        G5.i.f("lifecycleImpact", l0Var);
        int i6 = p0.f611a[l0Var.ordinal()];
        C c6 = this.f592c;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3 && this.f590a != o0.REMOVED) {
                    if (Y.K(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + c6 + " mFinalState = " + this.f590a + " -> " + o0Var + '.');
                    }
                    this.f590a = o0Var;
                    return;
                }
                return;
            }
            if (Y.K(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + c6 + " mFinalState = " + this.f590a + " -> REMOVED. mLifecycleImpact  = " + this.f591b + " to REMOVING.");
            }
            this.f590a = o0.REMOVED;
            this.f591b = l0.REMOVING;
            this.f598i = true;
            return;
        }
        if (this.f590a == o0.REMOVED) {
            if (Y.K(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + c6 + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f591b + " to ADDING.");
            }
            this.f590a = o0.VISIBLE;
            this.f591b = l0.ADDING;
            this.f598i = true;
        }
    }

    public final String toString() {
        StringBuilder q6 = AbstractC0025m0.q("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        q6.append(this.f590a);
        q6.append(" lifecycleImpact = ");
        q6.append(this.f591b);
        q6.append(" fragment = ");
        q6.append(this.f592c);
        q6.append('}');
        return q6.toString();
    }
}
