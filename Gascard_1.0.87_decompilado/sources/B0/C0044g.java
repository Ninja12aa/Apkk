package B0;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0044g extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public final C0045h f560c;

    public C0044g(C0045h c0045h) {
        this.f560c = c0045h;
    }

    @Override // B0.j0
    public final void a(ViewGroup viewGroup) {
        G5.i.f("container", viewGroup);
        C0045h c0045h = this.f560c;
        k0 k0Var = (k0) c0045h.f602a;
        View view = k0Var.f592c.f392z0;
        view.clearAnimation();
        viewGroup.endViewTransition(view);
        ((k0) c0045h.f602a).c(this);
        if (Y.K(2)) {
            Log.v("FragmentManager", "Animation from operation " + k0Var + " has been cancelled.");
        }
    }

    @Override // B0.j0
    public final void b(ViewGroup viewGroup) {
        G5.i.f("container", viewGroup);
        C0045h c0045h = this.f560c;
        k0 k0Var = (k0) c0045h.f602a;
        if (c0045h.j()) {
            k0Var.c(this);
            return;
        }
        Context context = viewGroup.getContext();
        View view = k0Var.f592c.f392z0;
        G5.i.e("context", context);
        io.sentry.internal.debugmeta.b o6 = c0045h.o(context);
        if (o6 != null) {
            Animation animation = (Animation) o6.f9933L;
            if (animation != null) {
                if (k0Var.f590a != o0.REMOVED) {
                    view.startAnimation(animation);
                    k0Var.c(this);
                    return;
                }
                viewGroup.startViewTransition(view);
                I i6 = new I(animation, viewGroup, view);
                i6.setAnimationListener(new AnimationAnimationListenerC0043f(k0Var, viewGroup, view, this));
                view.startAnimation(i6);
                if (Y.K(2)) {
                    Log.v("FragmentManager", "Animation from operation " + k0Var + " has started.");
                    return;
                }
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
