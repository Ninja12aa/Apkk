package androidx.fragment.app;

import E0.ViewTreeObserverOnPreDrawListenerC0603y;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.fragment.app.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentAnim.java */
/* JADX INFO: loaded from: classes.dex */
public class C1474k {

    /* JADX INFO: renamed from: androidx.fragment.app.k$a */
    /* JADX INFO: compiled from: FragmentAnim.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f15104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AnimatorSet f15105b;

        public a(Animator animator) {
            this.f15104a = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.f15105b = animatorSet;
            animatorSet.play(animator);
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }

        public a(Animation animation) {
            this.f15104a = animation;
            this.f15105b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.k$b */
    /* JADX INFO: compiled from: FragmentAnim.java */
    public static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewGroup f15106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f15107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f15108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f15109d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f15110e;

        public b(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.f15110e = true;
            this.f15106a = viewGroup;
            this.f15107b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public final boolean getTransformation(long j10, @NonNull Transformation transformation) {
            this.f15110e = true;
            if (this.f15108c) {
                return !this.f15109d;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f15108c = true;
                ViewTreeObserverOnPreDrawListenerC0603y.a(this.f15106a, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public final boolean getTransformation(long j10, @NonNull Transformation transformation, float f10) {
            this.f15110e = true;
            if (this.f15108c) {
                return !this.f15109d;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f15108c = true;
                ViewTreeObserverOnPreDrawListenerC0603y.a(this.f15106a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10 = this.f15108c;
            ViewGroup viewGroup = this.f15106a;
            if (z10 || !this.f15110e) {
                viewGroup.endViewTransition(this.f15107b);
                this.f15109d = true;
            } else {
                this.f15110e = false;
                viewGroup.post(this);
            }
        }
    }

    private C1474k() {
    }

    public static int a(@NonNull Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }
}
