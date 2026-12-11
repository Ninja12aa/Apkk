package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public final Object f5870a;

    /* renamed from: b, reason: collision with root package name */
    public final Cloneable f5871b;

    public N(j0 fragmentManager) {
        kotlin.jvm.internal.l.f(fragmentManager, "fragmentManager");
        this.f5870a = fragmentManager;
        this.f5871b = new CopyOnWriteArrayList();
    }

    public void a(H f6, Bundle bundle, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.a(f6, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentActivityCreated(j0Var, f6, bundle);
        }
    }

    public void b(H f6, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        M m6 = j0Var.f5990v.f5883T;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.b(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentAttached(j0Var, f6, m6);
        }
    }

    public void c(H f6, Bundle bundle, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.c(f6, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentCreated(j0Var, f6, bundle);
        }
    }

    public void d(H f6, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.d(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentDestroyed(j0Var, f6);
        }
    }

    public void e(H f6, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.e(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentDetached(j0Var, f6);
        }
    }

    public void f(H f6, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.f(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentPaused(j0Var, f6);
        }
    }

    public void g(H f6, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        M m6 = j0Var.f5990v.f5883T;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.g(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentPreAttached(j0Var, f6, m6);
        }
    }

    public void h(H f6, Bundle bundle, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.h(f6, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentPreCreated(j0Var, f6, bundle);
        }
    }

    public void i(H f6, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.i(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentResumed(j0Var, f6);
        }
    }

    public void j(H f6, Bundle bundle, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.j(f6, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentSaveInstanceState(j0Var, f6, bundle);
        }
    }

    public void k(H f6, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.k(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentStarted(j0Var, f6);
        }
    }

    public void l(H f6, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.l(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentStopped(j0Var, f6);
        }
    }

    public void m(H f6, View v3, Bundle bundle, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        kotlin.jvm.internal.l.f(v3, "v");
        j0 j0Var = (j0) this.f5870a;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.m(f6, v3, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentViewCreated(j0Var, f6, v3, bundle);
        }
    }

    public void n(H f6, boolean z2) {
        kotlin.jvm.internal.l.f(f6, "f");
        j0 j0Var = (j0) this.f5870a;
        H h6 = j0Var.f5992x;
        if (h6 != null) {
            j0 parentFragmentManager = h6.getParentFragmentManager();
            kotlin.jvm.internal.l.e(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f5982n.n(f6, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f5871b).iterator();
        while (it.hasNext()) {
            W w3 = (W) it.next();
            if (z2) {
                w3.getClass();
            }
            w3.f5889a.onFragmentViewDestroyed(j0Var, f6);
        }
    }

    public N(Animation animation) {
        this.f5870a = animation;
        this.f5871b = null;
    }

    public N(Animator animator) {
        this.f5870a = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f5871b = animatorSet;
        animatorSet.play(animator);
    }
}
