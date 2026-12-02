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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class BaseCircleIndicator extends LinearLayout {

    /* renamed from: b, reason: collision with root package name */
    protected int f13701b;

    /* renamed from: e, reason: collision with root package name */
    protected int f13702e;

    /* renamed from: f, reason: collision with root package name */
    protected int f13703f;

    /* renamed from: g, reason: collision with root package name */
    protected int f13704g;

    /* renamed from: h, reason: collision with root package name */
    protected int f13705h;

    /* renamed from: i, reason: collision with root package name */
    protected ColorStateList f13706i;

    /* renamed from: j, reason: collision with root package name */
    protected ColorStateList f13707j;

    /* renamed from: k, reason: collision with root package name */
    protected Animator f13708k;

    /* renamed from: l, reason: collision with root package name */
    protected Animator f13709l;

    /* renamed from: m, reason: collision with root package name */
    protected Animator f13710m;

    /* renamed from: n, reason: collision with root package name */
    protected Animator f13711n;

    /* renamed from: o, reason: collision with root package name */
    protected int f13712o;

    /* renamed from: p, reason: collision with root package name */
    private IndicatorCreatedListener f13713p;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface IndicatorCreatedListener {
        void a(View view, int i6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
        this.f13701b = -1;
        this.f13702e = -1;
        this.f13703f = -1;
        this.f13712o = -1;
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.f15626t);
        aVar.f13720a = obtainStyledAttributes.getDimensionPixelSize(c.C, -1);
        aVar.f13721b = obtainStyledAttributes.getDimensionPixelSize(c.f15638z, -1);
        aVar.f13722c = obtainStyledAttributes.getDimensionPixelSize(c.A, -1);
        aVar.f13723d = obtainStyledAttributes.getResourceId(c.f15628u, z5.a.f15586a);
        aVar.f13724e = obtainStyledAttributes.getResourceId(c.f15630v, 0);
        int resourceId = obtainStyledAttributes.getResourceId(c.f15632w, b.f15587a);
        aVar.f13725f = resourceId;
        aVar.f13726g = obtainStyledAttributes.getResourceId(c.f15634x, resourceId);
        aVar.f13727h = obtainStyledAttributes.getInt(c.B, -1);
        aVar.f13728i = obtainStyledAttributes.getInt(c.f15636y, -1);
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
        generateDefaultLayoutParams.width = this.f13702e;
        generateDefaultLayoutParams.height = this.f13703f;
        if (i6 == 0) {
            int i7 = this.f13701b;
            generateDefaultLayoutParams.leftMargin = i7;
            generateDefaultLayoutParams.rightMargin = i7;
        } else {
            int i8 = this.f13701b;
            generateDefaultLayoutParams.topMargin = i8;
            generateDefaultLayoutParams.bottomMargin = i8;
        }
        addView(view, generateDefaultLayoutParams);
    }

    public void b(int i6) {
        View childAt;
        if (this.f13712o == i6) {
            return;
        }
        if (this.f13709l.isRunning()) {
            this.f13709l.end();
            this.f13709l.cancel();
        }
        if (this.f13708k.isRunning()) {
            this.f13708k.end();
            this.f13708k.cancel();
        }
        int i7 = this.f13712o;
        if (i7 >= 0 && (childAt = getChildAt(i7)) != null) {
            c(childAt, this.f13705h, this.f13707j);
            this.f13709l.setTarget(childAt);
            this.f13709l.start();
        }
        View childAt2 = getChildAt(i6);
        if (childAt2 != null) {
            c(childAt2, this.f13704g, this.f13706i);
            this.f13708k.setTarget(childAt2);
            this.f13708k.start();
        }
        this.f13712o = i6;
    }

    protected Animator d(me.relex.circleindicator.a aVar) {
        if (aVar.f13724e == 0) {
            Animator loadAnimator = AnimatorInflater.loadAnimator(getContext(), aVar.f13723d);
            loadAnimator.setInterpolator(new a());
            return loadAnimator;
        }
        return AnimatorInflater.loadAnimator(getContext(), aVar.f13724e);
    }

    protected Animator e(me.relex.circleindicator.a aVar) {
        return AnimatorInflater.loadAnimator(getContext(), aVar.f13723d);
    }

    public void f(int i6, int i7) {
        if (this.f13710m.isRunning()) {
            this.f13710m.end();
            this.f13710m.cancel();
        }
        if (this.f13711n.isRunning()) {
            this.f13711n.end();
            this.f13711n.cancel();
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
                c(childAt, this.f13704g, this.f13706i);
                this.f13710m.setTarget(childAt);
                this.f13710m.start();
                this.f13710m.end();
            } else {
                c(childAt, this.f13705h, this.f13707j);
                this.f13711n.setTarget(childAt);
                this.f13711n.start();
                this.f13711n.end();
            }
            IndicatorCreatedListener indicatorCreatedListener = this.f13713p;
            if (indicatorCreatedListener != null) {
                indicatorCreatedListener.a(childAt, i10);
            }
        }
        this.f13712o = i7;
    }

    public void i(me.relex.circleindicator.a aVar) {
        int i6;
        int i7 = 1;
        int applyDimension = (int) (TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics()) + 0.5f);
        int i8 = aVar.f13720a;
        if (i8 < 0) {
            i8 = applyDimension;
        }
        this.f13702e = i8;
        int i9 = aVar.f13721b;
        if (i9 < 0) {
            i9 = applyDimension;
        }
        this.f13703f = i9;
        int i10 = aVar.f13722c;
        if (i10 >= 0) {
            applyDimension = i10;
        }
        this.f13701b = applyDimension;
        this.f13708k = e(aVar);
        Animator e6 = e(aVar);
        this.f13710m = e6;
        e6.setDuration(0L);
        this.f13709l = d(aVar);
        Animator d6 = d(aVar);
        this.f13711n = d6;
        d6.setDuration(0L);
        int i11 = aVar.f13725f;
        if (i11 == 0) {
            i6 = b.f15587a;
        } else {
            i6 = i11;
        }
        this.f13704g = i6;
        int i12 = aVar.f13726g;
        if (i12 != 0) {
            i11 = i12;
        }
        this.f13705h = i11;
        if (aVar.f13727h != 1) {
            i7 = 0;
        }
        setOrientation(i7);
        int i13 = aVar.f13728i;
        if (i13 < 0) {
            i13 = 17;
        }
        setGravity(i13);
    }

    public void setIndicatorCreatedListener(IndicatorCreatedListener indicatorCreatedListener) {
        this.f13713p = indicatorCreatedListener;
    }
}
