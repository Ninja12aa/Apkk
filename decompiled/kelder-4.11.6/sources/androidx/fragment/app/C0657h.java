package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import e.C1276a;

/* renamed from: androidx.fragment.app.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0657h extends E0 {

    /* renamed from: c, reason: collision with root package name */
    public final C0653f f5948c;

    /* renamed from: d, reason: collision with root package name */
    public AnimatorSet f5949d;

    public C0657h(C0653f c0653f) {
        this.f5948c = c0653f;
    }

    @Override // androidx.fragment.app.E0
    public final void b(ViewGroup container) {
        kotlin.jvm.internal.l.f(container, "container");
        AnimatorSet animatorSet = this.f5949d;
        F0 f02 = this.f5948c.f5995a;
        if (animatorSet == null) {
            f02.c(this);
            return;
        }
        if (!f02.f5857g) {
            animatorSet.end();
        } else if (Build.VERSION.SDK_INT >= 26) {
            C0660j.f5954a.a(animatorSet);
        }
        if (j0.J(2)) {
            StringBuilder sb = new StringBuilder("Animator from operation ");
            sb.append(f02);
            sb.append(" has been canceled");
            sb.append(f02.f5857g ? " with seeking." : ".");
            sb.append(' ');
            Log.v("FragmentManager", sb.toString());
        }
    }

    @Override // androidx.fragment.app.E0
    public final void c(ViewGroup container) {
        kotlin.jvm.internal.l.f(container, "container");
        F0 f02 = this.f5948c.f5995a;
        AnimatorSet animatorSet = this.f5949d;
        if (animatorSet == null) {
            f02.c(this);
            return;
        }
        animatorSet.start();
        if (j0.J(2)) {
            Log.v("FragmentManager", "Animator from operation " + f02 + " has started.");
        }
    }

    @Override // androidx.fragment.app.E0
    public final void d(C1276a c1276a, ViewGroup container) {
        kotlin.jvm.internal.l.f(container, "container");
        C0653f c0653f = this.f5948c;
        AnimatorSet animatorSet = this.f5949d;
        F0 f02 = c0653f.f5995a;
        if (animatorSet == null) {
            f02.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !f02.f5853c.mTransitioning) {
            return;
        }
        if (j0.J(2)) {
            Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + f02);
        }
        long a3 = C0659i.f5952a.a(animatorSet);
        long j = (long) (c1276a.f8460c * a3);
        if (j == 0) {
            j = 1;
        }
        if (j == a3) {
            j = a3 - 1;
        }
        if (j0.J(2)) {
            Log.v("FragmentManager", "Setting currentPlayTime to " + j + " for Animator " + animatorSet + " on operation " + f02);
        }
        C0660j.f5954a.b(animatorSet, j);
    }

    @Override // androidx.fragment.app.E0
    public final void e(ViewGroup container) {
        C0657h c0657h;
        kotlin.jvm.internal.l.f(container, "container");
        C0653f c0653f = this.f5948c;
        if (c0653f.a()) {
            return;
        }
        Context context = container.getContext();
        kotlin.jvm.internal.l.e(context, "context");
        N b2 = c0653f.b(context);
        this.f5949d = b2 != null ? (AnimatorSet) b2.f5871b : null;
        F0 f02 = c0653f.f5995a;
        H h6 = f02.f5853c;
        boolean z2 = f02.f5851a == 3;
        View view = h6.mView;
        container.startViewTransition(view);
        AnimatorSet animatorSet = this.f5949d;
        if (animatorSet != null) {
            c0657h = this;
            animatorSet.addListener(new C0655g(container, view, z2, f02, c0657h));
        } else {
            c0657h = this;
        }
        AnimatorSet animatorSet2 = c0657h.f5949d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
