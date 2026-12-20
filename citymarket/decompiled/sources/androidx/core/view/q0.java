package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference f3095a;

    /* renamed from: b, reason: collision with root package name */
    Runnable f3096b = null;

    /* renamed from: c, reason: collision with root package name */
    Runnable f3097c = null;

    /* renamed from: d, reason: collision with root package name */
    int f3098d = -1;

    class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r0 f3099a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3100b;

        a(r0 r0Var, View view) {
            this.f3099a = r0Var;
            this.f3100b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3099a.a(this.f3100b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3099a.b(this.f3100b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f3099a.c(this.f3100b);
        }
    }

    static class b {
        static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
            return viewPropertyAnimator.setUpdateListener(animatorUpdateListener);
        }
    }

    q0(View view) {
        this.f3095a = new WeakReference(view);
    }

    private void i(View view, r0 r0Var) {
        if (r0Var != null) {
            view.animate().setListener(new a(r0Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public q0 b(float f10) {
        View view = (View) this.f3095a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    public void c() {
        View view = (View) this.f3095a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = (View) this.f3095a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public q0 f(long j10) {
        View view = (View) this.f3095a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    public q0 g(Interpolator interpolator) {
        View view = (View) this.f3095a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public q0 h(r0 r0Var) {
        View view = (View) this.f3095a.get();
        if (view != null) {
            i(view, r0Var);
        }
        return this;
    }

    public q0 j(long j10) {
        View view = (View) this.f3095a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    public q0 k(final t0 t0Var) {
        final View view = (View) this.f3095a.get();
        if (view != null) {
            b.a(view.animate(), t0Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.p0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    t0.this.a(view);
                }
            } : null);
        }
        return this;
    }

    public void l() {
        View view = (View) this.f3095a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public q0 m(float f10) {
        View view = (View) this.f3095a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }
}
