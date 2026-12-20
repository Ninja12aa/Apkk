package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.citymarket.nuevaapp.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p022b6.b;
import p340v6.i;

/* JADX INFO: loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinkedHashSet<a> f19564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f19567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TimeInterpolator f19568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ViewPropertyAnimator f19572i;

    public interface a {
        void a();
    }

    public HideBottomViewOnScrollBehavior() {
        this.f19564a = new LinkedHashSet<>();
        this.f19569f = 0;
        this.f19570g = 2;
        this.f19571h = 0;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19564a = new LinkedHashSet<>();
        this.f19569f = 0;
        this.f19570g = 2;
        this.f19571h = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
        this.f19569f = v10.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v10.getLayoutParams()).bottomMargin;
        this.f19565b = i.c(v10.getContext(), R.attr.motionDurationLong2, 225);
        this.f19566c = i.c(v10.getContext(), R.attr.motionDurationMedium4, 175);
        this.f19567d = i.d(v10.getContext(), R.attr.motionEasingEmphasizedInterpolator, b.f16266d);
        this.f19568e = i.d(v10.getContext(), R.attr.motionEasingEmphasizedInterpolator, b.f16265c);
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void p(CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12, @NonNull int[] iArr) {
        LinkedHashSet<a> linkedHashSet = this.f19564a;
        if (i10 > 0) {
            if (this.f19570g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f19572i;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f19570g = 1;
            Iterator<a> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.f19572i = view.animate().translationY(this.f19569f + this.f19571h).setInterpolator(this.f19568e).setDuration(this.f19566c).setListener(new p054d6.a(this));
            return;
        }
        if (i10 >= 0 || this.f19570g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f19572i;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f19570g = 2;
        Iterator<a> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
        this.f19572i = view.animate().translationY(0).setInterpolator(this.f19567d).setDuration(this.f19565b).setListener(new p054d6.a(this));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean t(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, @NonNull View view2, int i10, int i11) {
        return i10 == 2;
    }
}
