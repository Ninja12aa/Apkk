package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.annotation.DoNotInline;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference f3054a;

    /* renamed from: b, reason: collision with root package name */
    Runnable f3055b = null;

    /* renamed from: c, reason: collision with root package name */
    Runnable f3056c = null;

    /* renamed from: d, reason: collision with root package name */
    int f3057d = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimatorListener f3058a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3059b;

        a(ViewPropertyAnimatorListener viewPropertyAnimatorListener, View view) {
            this.f3058a = viewPropertyAnimatorListener;
            this.f3059b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3058a.a(this.f3059b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3058a.b(this.f3059b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f3058a.c(this.f3059b);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class b {
        @DoNotInline
        static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
            return viewPropertyAnimator.setUpdateListener(animatorUpdateListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(View view) {
        this.f3054a = new WeakReference(view);
    }

    private void h(View view, ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        if (viewPropertyAnimatorListener != null) {
            view.animate().setListener(new a(viewPropertyAnimatorListener, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public u b(float f6) {
        View view = (View) this.f3054a.get();
        if (view != null) {
            view.animate().alpha(f6);
        }
        return this;
    }

    public void c() {
        View view = (View) this.f3054a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = (View) this.f3054a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public u e(long j6) {
        View view = (View) this.f3054a.get();
        if (view != null) {
            view.animate().setDuration(j6);
        }
        return this;
    }

    public u f(Interpolator interpolator) {
        View view = (View) this.f3054a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public u g(ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        View view = (View) this.f3054a.get();
        if (view != null) {
            h(view, viewPropertyAnimatorListener);
        }
        return this;
    }

    public u i(long j6) {
        View view = (View) this.f3054a.get();
        if (view != null) {
            view.animate().setStartDelay(j6);
        }
        return this;
    }

    public u j(final ViewPropertyAnimatorUpdateListener viewPropertyAnimatorUpdateListener) {
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
        final View view = (View) this.f3054a.get();
        if (view != null) {
            if (viewPropertyAnimatorUpdateListener != null) {
                animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.t
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ViewPropertyAnimatorUpdateListener.this.a(view);
                    }
                };
            } else {
                animatorUpdateListener = null;
            }
            b.a(view.animate(), animatorUpdateListener);
        }
        return this;
    }

    public void k() {
        View view = (View) this.f3054a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public u l(float f6) {
        View view = (View) this.f3054a.get();
        if (view != null) {
            view.animate().translationY(f6);
        }
        return this;
    }
}
