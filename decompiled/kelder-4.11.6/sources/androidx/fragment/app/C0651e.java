package androidx.fragment.app;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* renamed from: androidx.fragment.app.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0651e extends E0 {

    /* renamed from: c, reason: collision with root package name */
    public final C0653f f5937c;

    public C0651e(C0653f c0653f) {
        this.f5937c = c0653f;
    }

    @Override // androidx.fragment.app.E0
    public final void b(ViewGroup container) {
        kotlin.jvm.internal.l.f(container, "container");
        C0653f c0653f = this.f5937c;
        F0 f02 = c0653f.f5995a;
        View view = f02.f5853c.mView;
        view.clearAnimation();
        container.endViewTransition(view);
        c0653f.f5995a.c(this);
        if (j0.J(2)) {
            Log.v("FragmentManager", "Animation from operation " + f02 + " has been cancelled.");
        }
    }

    @Override // androidx.fragment.app.E0
    public final void c(ViewGroup container) {
        kotlin.jvm.internal.l.f(container, "container");
        C0653f c0653f = this.f5937c;
        boolean a3 = c0653f.a();
        F0 f02 = c0653f.f5995a;
        if (a3) {
            f02.c(this);
            return;
        }
        Context context = container.getContext();
        View view = f02.f5853c.mView;
        kotlin.jvm.internal.l.e(context, "context");
        N b2 = c0653f.b(context);
        if (b2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Animation animation = (Animation) b2.f5870a;
        if (animation == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (f02.f5851a != 1) {
            view.startAnimation(animation);
            f02.c(this);
            return;
        }
        container.startViewTransition(view);
        O o6 = new O(animation, container, view);
        o6.setAnimationListener(new AnimationAnimationListenerC0649d(f02, container, view, this));
        view.startAnimation(o6);
        if (j0.J(2)) {
            Log.v("FragmentManager", "Animation from operation " + f02 + " has started.");
        }
    }
}
