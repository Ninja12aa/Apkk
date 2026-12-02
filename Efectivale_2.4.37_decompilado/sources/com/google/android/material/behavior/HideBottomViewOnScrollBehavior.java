package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import t2.b;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.b {

    /* renamed from: j, reason: collision with root package name */
    private static final int f9113j = b.A;

    /* renamed from: k, reason: collision with root package name */
    private static final int f9114k = b.D;

    /* renamed from: l, reason: collision with root package name */
    private static final int f9115l = b.J;

    /* renamed from: a, reason: collision with root package name */
    private final LinkedHashSet f9116a;

    /* renamed from: b, reason: collision with root package name */
    private int f9117b;

    /* renamed from: c, reason: collision with root package name */
    private int f9118c;

    /* renamed from: d, reason: collision with root package name */
    private TimeInterpolator f9119d;

    /* renamed from: e, reason: collision with root package name */
    private TimeInterpolator f9120e;

    /* renamed from: f, reason: collision with root package name */
    private int f9121f;

    /* renamed from: g, reason: collision with root package name */
    private int f9122g;

    /* renamed from: h, reason: collision with root package name */
    private int f9123h;

    /* renamed from: i, reason: collision with root package name */
    private ViewPropertyAnimator f9124i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnScrollStateChangedListener {
        void a(View view, int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface ScrollState {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f9124i = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f9116a = new LinkedHashSet();
        this.f9121f = 0;
        this.f9122g = 2;
        this.f9123h = 0;
    }

    private void F(View view, int i6, long j6, TimeInterpolator timeInterpolator) {
        this.f9124i = view.animate().translationY(i6).setInterpolator(timeInterpolator).setDuration(j6).setListener(new a());
    }

    private void M(View view, int i6) {
        this.f9122g = i6;
        Iterator it = this.f9116a.iterator();
        while (it.hasNext()) {
            ((OnScrollStateChangedListener) it.next()).a(view, this.f9122g);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i7) {
        if (i6 == 2) {
            return true;
        }
        return false;
    }

    public boolean G() {
        if (this.f9122g == 1) {
            return true;
        }
        return false;
    }

    public boolean H() {
        if (this.f9122g == 2) {
            return true;
        }
        return false;
    }

    public void I(View view) {
        J(view, true);
    }

    public void J(View view, boolean z6) {
        if (G()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f9124i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        M(view, 1);
        int i6 = this.f9121f + this.f9123h;
        if (z6) {
            F(view, i6, this.f9118c, this.f9120e);
        } else {
            view.setTranslationY(i6);
        }
    }

    public void K(View view) {
        L(view, true);
    }

    public void L(View view, boolean z6) {
        if (H()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f9124i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        M(view, 2);
        if (z6) {
            F(view, 0, this.f9117b, this.f9119d);
        } else {
            view.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i6) {
        this.f9121f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f9117b = c3.a.f(view.getContext(), f9113j, 225);
        this.f9118c = c3.a.f(view.getContext(), f9114k, 175);
        Context context = view.getContext();
        int i7 = f9115l;
        this.f9119d = c3.a.g(context, i7, u2.a.f15240d);
        this.f9120e = c3.a.g(view.getContext(), i7, u2.a.f15239c);
        return super.l(coordinatorLayout, view, i6);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        if (i7 > 0) {
            I(view);
        } else if (i7 < 0) {
            K(view);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9116a = new LinkedHashSet();
        this.f9121f = 0;
        this.f9122g = 2;
        this.f9123h = 0;
    }
}
