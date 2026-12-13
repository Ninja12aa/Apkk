package l0;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* renamed from: l0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0947f extends Z {

    /* renamed from: c, reason: collision with root package name */
    public final C0948g f13906c;

    public C0947f(C0948g c0948g) {
        this.f13906c = c0948g;
    }

    @Override // l0.Z
    public final void a(ViewGroup container) {
        kotlin.jvm.internal.k.f(container, "container");
        C0948g c0948g = this.f13906c;
        a0 a0Var = (a0) c0948g.f10757a;
        View view = a0Var.f13873c.f13984U;
        view.clearAnimation();
        container.endViewTransition(view);
        ((a0) c0948g.f10757a).c(this);
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Animation from operation " + a0Var + " has been cancelled.");
        }
    }

    @Override // l0.Z
    public final void b(ViewGroup container) {
        kotlin.jvm.internal.k.f(container, "container");
        C0948g c0948g = this.f13906c;
        boolean d4 = c0948g.d();
        a0 a0Var = (a0) c0948g.f10757a;
        if (d4) {
            a0Var.c(this);
            return;
        }
        Context context = container.getContext();
        View view = a0Var.f13873c.f13984U;
        kotlin.jvm.internal.k.e(context, "context");
        b5.m l = c0948g.l(context);
        if (l == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Animation animation = (Animation) l.f9451b;
        if (animation == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (a0Var.f13871a != 1) {
            view.startAnimation(animation);
            a0Var.c(this);
            return;
        }
        container.startViewTransition(view);
        RunnableC0919B runnableC0919B = new RunnableC0919B(animation, container, view);
        runnableC0919B.setAnimationListener(new AnimationAnimationListenerC0946e(a0Var, container, view, this));
        view.startAnimation(runnableC0919B);
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Animation from operation " + a0Var + " has started.");
        }
    }
}
