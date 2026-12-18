package me.relex.circleindicator;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import z5.b;
import z5.c;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
abstract class BaseCircleIndicator extends LinearLayout {

    /* renamed from: b, reason: collision with root package name */
    protected int f13698b;

    /* renamed from: e, reason: collision with root package name */
    protected int f13699e;

    /* renamed from: f, reason: collision with root package name */
    protected int f13700f;

    /* renamed from: g, reason: collision with root package name */
    protected int f13701g;

    /* renamed from: h, reason: collision with root package name */
    protected int f13702h;

    /* renamed from: i, reason: collision with root package name */
    protected ColorStateList f13703i;

    /* renamed from: j, reason: collision with root package name */
    protected ColorStateList f13704j;

    /* renamed from: k, reason: collision with root package name */
    protected Animator f13705k;

    /* renamed from: l, reason: collision with root package name */
    protected Animator f13706l;

    /* renamed from: m, reason: collision with root package name */
    protected Animator f13707m;

    /* renamed from: n, reason: collision with root package name */
    protected Animator f13708n;

    /* renamed from: o, reason: collision with root package name */
    protected int f13709o;

    /* renamed from: p, reason: collision with root package name */
    private IndicatorCreatedListener f13710p;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public interface IndicatorCreatedListener {
        void a(View view, int i6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class a implements Interpolator {
        protected a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            return Math.abs(1.0f - f6);
        }
    }

    public BaseCircleIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13698b = -1;
        this.f13699e = -1;
        this.f13700f = -1;
        this.f13709o = -1;
        h(context, attributeSet);
    }

    private void c(View view, int i6, ColorStateList colorStateList) {
        if (colorStateList != null) {
            Drawable r6 = androidx.core.graphics.drawable.a.r(ContextCompat.e(getContext(), i6).mutate());
            androidx.core.graphics.drawable.a.o(r6, colorStateList);
            ViewCompat.t0(view, r6);
            return;
        }
        view.setBackgroundResource(i6);
    }

    private me.relex.circleindicator.a g(Context context, AttributeSet attributeSet) {
        me.relex.circleindicator.a aVar = new me.relex.circleindicator.a();
        if (attributeSet == null) {
            return aVar;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.f15612t);
        aVar.f13717a = obtainStyledAttributes.getDimensionPixelSize(c.C, -1);
        aVar.f13718b = obtainStyledAttributes.getDimensionPixelSize(c.f15624z, -1);
        aVar.f13719c = obtainStyledAttributes.getDimensionPixelSize(c.A, -1);
        aVar.f13720d = obtainStyledAttributes.getResourceId(c.f15614u, z5.a.f15572a);
        aVar.f13721e = obtainStyledAttributes.getResourceId(c.f15616v, 0);
        int resourceId = obtainStyledAttributes.getResourceId(c.f15618w, b.f15573a);
        aVar.f13722f = resourceId;
        aVar.f13723g = obtainStyledAttributes.getResourceId(c.f15620x, resourceId);
        aVar.f13724h = obtainStyledAttributes.getInt(c.B, -1);
        aVar.f13725i = obtainStyledAttributes.getInt(c.f15622y, -1);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private void h(Context context, AttributeSet attributeSet) {
        i(g(context, attributeSet));
        if (isInEditMode()) {
            f(3, 1);
        }
    }

    protected void a(int i6) {
        View view = new View(getContext());
        LinearLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = this.f13699e;
        generateDefaultLayoutParams.height = this.f13700f;
        if (i6 == 0) {
            int i7 = this.f13698b;
            generateDefaultLayoutParams.leftMargin = i7;
            generateDefaultLayoutParams.rightMargin = i7;
        } else {
            int i8 = this.f13698b;
            generateDefaultLayoutParams.topMargin = i8;
            generateDefaultLayoutParams.bottomMargin = i8;
        }
        addView(view, generateDefaultLayoutParams);
    }

    public void b(int i6) {
        View childAt;
        if (this.f13709o == i6) {
            return;
        }
        if (this.f13706l.isRunning()) {
            this.f13706l.end();
            this.f13706l.cancel();
        }
        if (this.f13705k.isRunning()) {
            this.f13705k.end();
            this.f13705k.cancel();
        }
        int i7 = this.f13709o;
        if (i7 >= 0 && (childAt = getChildAt(i7)) != null) {
            c(childAt, this.f13702h, this.f13704j);
            this.f13706l.setTarget(childAt);
            this.f13706l.start();
        }
        View childAt2 = getChildAt(i6);
        if (childAt2 != null) {
            c(childAt2, this.f13701g, this.f13703i);
            this.f13705k.setTarget(childAt2);
            this.f13705k.start();
        }
        this.f13709o = i6;
    }

    protected Animator d(me.relex.circleindicator.a aVar) {
        if (aVar.f13721e == 0) {
            Animator loadAnimator = AnimatorInflater.loadAnimator(getContext(), aVar.f13720d);
            loadAnimator.setInterpolator(new a());
            return loadAnimator;
        }
        return AnimatorInflater.loadAnimator(getContext(), aVar.f13721e);
    }

    protected Animator e(me.relex.circleindicator.a aVar) {
        return AnimatorInflater.loadAnimator(getContext(), aVar.f13720d);
    }

    public void f(int i6, int i7) {
        if (this.f13707m.isRunning()) {
            this.f13707m.end();
            this.f13707m.cancel();
        }
        if (this.f13708n.isRunning()) {
            this.f13708n.end();
            this.f13708n.cancel();
        }
        int childCount = getChildCount();
        if (i6 < childCount) {
            removeViews(i6, childCount - i6);
        } else if (i6 > childCount) {
            int i8 = i6 - childCount;
            int orientation = getOrientation();
            for (int i9 = 0; i9 < i8; i9++) {
                a(orientation);
            }
        }
        for (int i10 = 0; i10 < i6; i10++) {
            View childAt = getChildAt(i10);
            if (i7 == i10) {
                c(childAt, this.f13701g, this.f13703i);
                this.f13707m.setTarget(childAt);
                this.f13707m.start();
                this.f13707m.end();
            } else {
                c(childAt, this.f13702h, this.f13704j);
                this.f13708n.setTarget(childAt);
                this.f13708n.start();
                this.f13708n.end();
            }
            IndicatorCreatedListener indicatorCreatedListener = this.f13710p;
            if (indicatorCreatedListener != null) {
                indicatorCreatedListener.a(childAt, i10);
            }
        }
        this.f13709o = i7;
    }

    public void i(me.relex.circleindicator.a aVar) {
        int i6;
        int i7 = 1;
        int applyDimension = (int) (TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics()) + 0.5f);
        int i8 = aVar.f13717a;
        if (i8 < 0) {
            i8 = applyDimension;
        }
        this.f13699e = i8;
        int i9 = aVar.f13718b;
        if (i9 < 0) {
            i9 = applyDimension;
        }
        this.f13700f = i9;
        int i10 = aVar.f13719c;
        if (i10 >= 0) {
            applyDimension = i10;
        }
        this.f13698b = applyDimension;
        this.f13705k = e(aVar);
        Animator e6 = e(aVar);
        this.f13707m = e6;
        e6.setDuration(0L);
        this.f13706l = d(aVar);
        Animator d6 = d(aVar);
        this.f13708n = d6;
        d6.setDuration(0L);
        int i11 = aVar.f13722f;
        if (i11 == 0) {
            i6 = b.f15573a;
        } else {
            i6 = i11;
        }
        this.f13701g = i6;
        int i12 = aVar.f13723g;
        if (i12 != 0) {
            i11 = i12;
        }
        this.f13702h = i11;
        if (aVar.f13724h != 1) {
            i7 = 0;
        }
        setOrientation(i7);
        int i13 = aVar.f13725i;
        if (i13 < 0) {
            i13 = 17;
        }
        setGravity(i13);
    }

    public void setIndicatorCreatedListener(IndicatorCreatedListener indicatorCreatedListener) {
        this.f13710p = indicatorCreatedListener;
    }
}
