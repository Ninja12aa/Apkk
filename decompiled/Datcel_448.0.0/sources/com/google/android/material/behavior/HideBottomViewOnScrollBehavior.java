package com.google.android.material.behavior;

import G.a;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.linn.datcel.R;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends a {

    /* renamed from: b, reason: collision with root package name */
    public int f10245b;

    /* renamed from: c, reason: collision with root package name */
    public int f10246c;

    /* renamed from: d, reason: collision with root package name */
    public TimeInterpolator f10247d;

    /* renamed from: e, reason: collision with root package name */
    public TimeInterpolator f10248e;

    /* renamed from: h, reason: collision with root package name */
    public ViewPropertyAnimator f10251h;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f10244a = new LinkedHashSet();

    /* renamed from: f, reason: collision with root package name */
    public int f10249f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f10250g = 2;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // G.a
    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        this.f10249f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f10245b = p8.a.x(R.attr.motionDurationLong2, 225, view.getContext());
        this.f10246c = p8.a.x(R.attr.motionDurationMedium4, 175, view.getContext());
        this.f10247d = p8.a.y(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, P3.a.f5308d);
        this.f10248e = p8.a.y(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, P3.a.f5307c);
        return false;
    }

    @Override // G.a
    public final void k(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11, int[] iArr) {
        LinkedHashSet linkedHashSet = this.f10244a;
        if (i9 > 0) {
            if (this.f10250g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f10251h;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f10250g = 1;
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            this.f10251h = view.animate().translationY(this.f10249f).setInterpolator(this.f10248e).setDuration(this.f10246c).setListener(new R3.a(this, 0));
            return;
        }
        if (i9 >= 0 || this.f10250g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f10251h;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f10250g = 2;
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            it2.next().getClass();
            throw new ClassCastException();
        }
        this.f10251h = view.animate().translationY(0).setInterpolator(this.f10247d).setDuration(this.f10245b).setListener(new R3.a(this, 0));
    }

    @Override // G.a
    public boolean o(View view, int i9, int i10) {
        return i9 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
