package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.core.os.e;
import androidx.core.view.g0;
import androidx.fragment.app.x;

/* loaded from: classes.dex */
abstract class f {

    class a implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f3589a;

        a(Fragment fragment) {
            this.f3589a = fragment;
        }

        @Override // androidx.core.os.e.b
        public void onCancel() {
            if (this.f3589a.getAnimatingAway() != null) {
                View animatingAway = this.f3589a.getAnimatingAway();
                this.f3589a.setAnimatingAway(null);
                animatingAway.clearAnimation();
            }
            this.f3589a.setAnimator(null);
        }
    }

    class b implements Animation.AnimationListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f3590a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Fragment f3591b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ x.g f3592c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.core.os.e f3593d;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f3591b.getAnimatingAway() != null) {
                    b.this.f3591b.setAnimatingAway(null);
                    b bVar = b.this;
                    bVar.f3592c.a(bVar.f3591b, bVar.f3593d);
                }
            }
        }

        b(ViewGroup viewGroup, Fragment fragment, x.g gVar, androidx.core.os.e eVar) {
            this.f3590a = viewGroup;
            this.f3591b = fragment;
            this.f3592c = gVar;
            this.f3593d = eVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f3590a.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f3595a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f3596b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Fragment f3597c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ x.g f3598d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.core.os.e f3599e;

        c(ViewGroup viewGroup, View view, Fragment fragment, x.g gVar, androidx.core.os.e eVar) {
            this.f3595a = viewGroup;
            this.f3596b = view;
            this.f3597c = fragment;
            this.f3598d = gVar;
            this.f3599e = eVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3595a.endViewTransition(this.f3596b);
            Animator animator2 = this.f3597c.getAnimator();
            this.f3597c.setAnimator(null);
            if (animator2 == null || this.f3595a.indexOfChild(this.f3596b) >= 0) {
                return;
            }
            this.f3598d.a(this.f3597c, this.f3599e);
        }
    }

    static class d {

        /* renamed from: a, reason: collision with root package name */
        public final Animation f3600a;

        /* renamed from: b, reason: collision with root package name */
        public final Animator f3601b;

        d(Animator animator) {
            this.f3600a = null;
            this.f3601b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }

        d(Animation animation) {
            this.f3600a = animation;
            this.f3601b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }
    }

    static class e extends AnimationSet implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final ViewGroup f3602a;

        /* renamed from: b, reason: collision with root package name */
        private final View f3603b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f3604c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f3605d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f3606e;

        e(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f3606e = true;
            this.f3602a = viewGroup;
            this.f3603b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation) {
            this.f3606e = true;
            if (this.f3604c) {
                return !this.f3605d;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f3604c = true;
                g0.a(this.f3602a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3604c || !this.f3606e) {
                this.f3602a.endViewTransition(this.f3603b);
                this.f3605d = true;
            } else {
                this.f3606e = false;
                this.f3602a.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation, float f10) {
            this.f3606e = true;
            if (this.f3604c) {
                return !this.f3605d;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f3604c = true;
                g0.a(this.f3602a, this);
            }
            return true;
        }
    }

    static void a(Fragment fragment, d dVar, x.g gVar) {
        View view = fragment.mView;
        ViewGroup viewGroup = fragment.mContainer;
        viewGroup.startViewTransition(view);
        androidx.core.os.e eVar = new androidx.core.os.e();
        eVar.d(new a(fragment));
        gVar.b(fragment, eVar);
        if (dVar.f3600a != null) {
            e eVar2 = new e(dVar.f3600a, viewGroup, view);
            fragment.setAnimatingAway(fragment.mView);
            eVar2.setAnimationListener(new b(viewGroup, fragment, gVar, eVar));
            fragment.mView.startAnimation(eVar2);
            return;
        }
        Animator animator = dVar.f3601b;
        fragment.setAnimator(animator);
        animator.addListener(new c(viewGroup, view, fragment, gVar, eVar));
        animator.setTarget(fragment.mView);
        animator.start();
    }

    private static int b(Fragment fragment, boolean z10, boolean z11) {
        return z11 ? z10 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim() : z10 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    static d c(Context context, Fragment fragment, boolean z10, boolean z11) {
        int nextTransition = fragment.getNextTransition();
        int b10 = b(fragment, z10, z11);
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getTag(f0.b.f27740c) != null) {
            fragment.mContainer.setTag(f0.b.f27740c, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation onCreateAnimation = fragment.onCreateAnimation(nextTransition, z10, b10);
        if (onCreateAnimation != null) {
            return new d(onCreateAnimation);
        }
        Animator onCreateAnimator = fragment.onCreateAnimator(nextTransition, z10, b10);
        if (onCreateAnimator != null) {
            return new d(onCreateAnimator);
        }
        if (b10 == 0 && nextTransition != 0) {
            b10 = d(nextTransition, z10);
        }
        if (b10 != 0) {
            boolean equals = "anim".equals(context.getResources().getResourceTypeName(b10));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, b10);
                    if (loadAnimation != null) {
                        return new d(loadAnimation);
                    }
                } catch (Resources.NotFoundException e10) {
                    throw e10;
                } catch (RuntimeException unused) {
                }
            }
            try {
                Animator loadAnimator = AnimatorInflater.loadAnimator(context, b10);
                if (loadAnimator != null) {
                    return new d(loadAnimator);
                }
            } catch (RuntimeException e11) {
                if (equals) {
                    throw e11;
                }
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, b10);
                if (loadAnimation2 != null) {
                    return new d(loadAnimation2);
                }
            }
        }
        return null;
    }

    private static int d(int i10, boolean z10) {
        if (i10 == 4097) {
            return z10 ? f0.a.f27736e : f0.a.f27737f;
        }
        if (i10 == 4099) {
            return z10 ? f0.a.f27734c : f0.a.f27735d;
        }
        if (i10 != 8194) {
            return -1;
        }
        return z10 ? f0.a.f27732a : f0.a.f27733b;
    }
}
