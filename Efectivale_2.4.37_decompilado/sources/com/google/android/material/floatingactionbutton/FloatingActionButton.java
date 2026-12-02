package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.p;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.util.f;
import androidx.core.view.TintableBackgroundView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TintableImageSourceView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.expandable.ExpandableTransformationWidget;
import com.google.android.material.floatingactionbutton.FloatingActionButtonImpl;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.c;
import com.google.android.material.internal.m;
import com.google.android.material.internal.o;
import com.google.android.material.shadow.ShadowViewDelegate;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.stateful.ExtendableSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import t2.d;
import t2.j;
import t2.k;
import u2.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class FloatingActionButton extends o implements TintableBackgroundView, TintableImageSourceView, ExpandableTransformationWidget, Shapeable, CoordinatorLayout.AttachedBehavior {

    /* renamed from: u, reason: collision with root package name */
    private static final int f9516u = j.f14865e;

    /* renamed from: e, reason: collision with root package name */
    private ColorStateList f9517e;

    /* renamed from: f, reason: collision with root package name */
    private PorterDuff.Mode f9518f;

    /* renamed from: g, reason: collision with root package name */
    private ColorStateList f9519g;

    /* renamed from: h, reason: collision with root package name */
    private PorterDuff.Mode f9520h;

    /* renamed from: i, reason: collision with root package name */
    private ColorStateList f9521i;

    /* renamed from: j, reason: collision with root package name */
    private int f9522j;

    /* renamed from: k, reason: collision with root package name */
    private int f9523k;

    /* renamed from: l, reason: collision with root package name */
    private int f9524l;

    /* renamed from: m, reason: collision with root package name */
    private int f9525m;

    /* renamed from: n, reason: collision with root package name */
    private int f9526n;

    /* renamed from: o, reason: collision with root package name */
    boolean f9527o;

    /* renamed from: p, reason: collision with root package name */
    final Rect f9528p;

    /* renamed from: q, reason: collision with root package name */
    private final Rect f9529q;

    /* renamed from: r, reason: collision with root package name */
    private final p f9530r;

    /* renamed from: s, reason: collision with root package name */
    private final a3.a f9531s;

    /* renamed from: t, reason: collision with root package name */
    private FloatingActionButtonImpl f9532t;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: E */
        public /* bridge */ /* synthetic */ boolean b(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.b(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: H */
        public /* bridge */ /* synthetic */ boolean h(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.h(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: I */
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i6) {
            return super.l(coordinatorLayout, floatingActionButton, i6);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public /* bridge */ /* synthetic */ void g(CoordinatorLayout.d dVar) {
            super.g(dVar);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface Size {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements ShadowViewDelegate {
        b() {
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        public void a(int i6, int i7, int i8, int i9) {
            FloatingActionButton.this.f9528p.set(i6, i7, i8, i9);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i6 + floatingActionButton.f9525m, i7 + FloatingActionButton.this.f9525m, i8 + FloatingActionButton.this.f9525m, i9 + FloatingActionButton.this.f9525m);
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        public void b(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        public boolean c() {
            return FloatingActionButton.this.f9527o;
        }
    }

    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, t2.b.f14725q);
    }

    private FloatingActionButtonImpl e() {
        return new com.google.android.material.floatingactionbutton.b(this, new b());
    }

    private int g(int i6) {
        int i7 = this.f9524l;
        if (i7 != 0) {
            return i7;
        }
        Resources resources = getResources();
        if (i6 != -1) {
            if (i6 != 1) {
                return resources.getDimensionPixelSize(d.f14748d);
            }
            return resources.getDimensionPixelSize(d.f14747c);
        }
        if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470) {
            return g(1);
        }
        return g(0);
    }

    private FloatingActionButtonImpl getImpl() {
        if (this.f9532t == null) {
            this.f9532t = e();
        }
        return this.f9532t;
    }

    private void i(Rect rect) {
        int i6 = rect.left;
        Rect rect2 = this.f9528p;
        rect.left = i6 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    private void j() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f9519g;
        if (colorStateList == null) {
            androidx.core.graphics.drawable.a.c(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f9520h;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(androidx.appcompat.widget.j.e(colorForState, mode));
    }

    private FloatingActionButtonImpl.InternalVisibilityChangedListener l(a aVar) {
        return null;
    }

    @Override // com.google.android.material.expandable.ExpandableWidget
    public boolean a() {
        return this.f9531s.c();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().A(getDrawableState());
    }

    public boolean f(Rect rect) {
        if (!ViewCompat.U(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        i(rect);
        return true;
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return this.f9517e;
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f9518f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public CoordinatorLayout.b getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().j();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().m();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().p();
    }

    @Nullable
    public Drawable getContentBackground() {
        return getImpl().i();
    }

    @Px
    public int getCustomSize() {
        return this.f9524l;
    }

    public int getExpandedComponentIdHint() {
        return this.f9531s.b();
    }

    @Nullable
    public h getHideMotionSpec() {
        return getImpl().l();
    }

    @ColorInt
    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f9521i;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @Nullable
    public ColorStateList getRippleColorStateList() {
        return this.f9521i;
    }

    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return (ShapeAppearanceModel) f.f(getImpl().q());
    }

    @Nullable
    public h getShowMotionSpec() {
        return getImpl().r();
    }

    public int getSize() {
        return this.f9523k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSizeDimension() {
        return g(this.f9523k);
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Nullable
    public ColorStateList getSupportImageTintList() {
        return this.f9519g;
    }

    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f9520h;
    }

    public boolean getUseCompatPadding() {
        return this.f9527o;
    }

    void h(a aVar, boolean z6) {
        getImpl().s(l(aVar), z6);
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().w();
    }

    void k(a aVar, boolean z6) {
        getImpl().Y(l(aVar), z6);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().x();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().z();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i6, int i7) {
        int sizeDimension = getSizeDimension();
        this.f9525m = (sizeDimension - this.f9526n) / 2;
        getImpl().b0();
        int min = Math.min(View.resolveSize(sizeDimension, i6), View.resolveSize(sizeDimension, i7));
        Rect rect = this.f9528p;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.a());
        this.f9531s.d((Bundle) f.f((Bundle) extendableSavedState.f9981f.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(onSaveInstanceState);
        extendableSavedState.f9981f.put("expandableWidgetHelper", this.f9531s.e());
        return extendableSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && f(this.f9529q) && !this.f9529q.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (this.f9517e != colorStateList) {
            this.f9517e = colorStateList;
            getImpl().H(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f9518f != mode) {
            this.f9518f = mode;
            getImpl().I(mode);
        }
    }

    public void setCompatElevation(float f6) {
        getImpl().J(f6);
    }

    public void setCompatElevationResource(@DimenRes int i6) {
        setCompatElevation(getResources().getDimension(i6));
    }

    public void setCompatHoveredFocusedTranslationZ(float f6) {
        getImpl().M(f6);
    }

    public void setCompatHoveredFocusedTranslationZResource(@DimenRes int i6) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i6));
    }

    public void setCompatPressedTranslationZ(float f6) {
        getImpl().Q(f6);
    }

    public void setCompatPressedTranslationZResource(@DimenRes int i6) {
        setCompatPressedTranslationZ(getResources().getDimension(i6));
    }

    public void setCustomSize(@Px int i6) {
        if (i6 >= 0) {
            if (i6 != this.f9524l) {
                this.f9524l = i6;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Custom size must be non-negative");
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f6) {
        super.setElevation(f6);
        getImpl().c0(f6);
    }

    public void setEnsureMinTouchTargetSize(boolean z6) {
        if (z6 != getImpl().k()) {
            getImpl().K(z6);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(@IdRes int i6) {
        this.f9531s.f(i6);
    }

    public void setHideMotionSpec(@Nullable h hVar) {
        getImpl().L(hVar);
    }

    public void setHideMotionSpecResource(@AnimatorRes int i6) {
        setHideMotionSpec(h.c(getContext(), i6));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().a0();
            if (this.f9519g != null) {
                j();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i6) {
        this.f9530r.i(i6);
        j();
    }

    public void setMaxImageSize(int i6) {
        this.f9526n = i6;
        getImpl().O(i6);
    }

    public void setRippleColor(@ColorInt int i6) {
        setRippleColor(ColorStateList.valueOf(i6));
    }

    @Override // android.view.View
    public void setScaleX(float f6) {
        super.setScaleX(f6);
        getImpl().E();
    }

    @Override // android.view.View
    public void setScaleY(float f6) {
        super.setScaleY(f6);
        getImpl().E();
    }

    @RestrictTo
    @VisibleForTesting
    public void setShadowPaddingEnabled(boolean z6) {
        getImpl().S(z6);
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        getImpl().T(shapeAppearanceModel);
    }

    public void setShowMotionSpec(@Nullable h hVar) {
        getImpl().U(hVar);
    }

    public void setShowMotionSpecResource(@AnimatorRes int i6) {
        setShowMotionSpec(h.c(getContext(), i6));
    }

    public void setSize(int i6) {
        this.f9524l = 0;
        if (i6 != this.f9523k) {
            this.f9523k = i6;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        if (this.f9519g != colorStateList) {
            this.f9519g = colorStateList;
            j();
        }
    }

    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f9520h != mode) {
            this.f9520h = mode;
            j();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f6) {
        super.setTranslationX(f6);
        getImpl().F();
    }

    @Override // android.view.View
    public void setTranslationY(float f6) {
        super.setTranslationY(f6);
        getImpl().F();
    }

    @Override // android.view.View
    public void setTranslationZ(float f6) {
        super.setTranslationZ(f6);
        getImpl().F();
    }

    public void setUseCompatPadding(boolean z6) {
        if (this.f9527o != z6) {
            this.f9527o = z6;
            getImpl().y();
        }
    }

    @Override // com.google.android.material.internal.o, android.widget.ImageView, android.view.View
    public void setVisibility(int i6) {
        super.setVisibility(i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.b {

        /* renamed from: a, reason: collision with root package name */
        private Rect f9533a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f9534b;

        public BaseBehavior() {
            this.f9534b = true;
        }

        private static boolean F(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.d) {
                return ((CoordinatorLayout.d) layoutParams).f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        private void G(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            int i6;
            Rect rect = floatingActionButton.f9528p;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                CoordinatorLayout.d dVar = (CoordinatorLayout.d) floatingActionButton.getLayoutParams();
                int i7 = 0;
                if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) dVar).rightMargin) {
                    i6 = rect.right;
                } else if (floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) dVar).leftMargin) {
                    i6 = -rect.left;
                } else {
                    i6 = 0;
                }
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin) {
                    i7 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) dVar).topMargin) {
                    i7 = -rect.top;
                }
                if (i7 != 0) {
                    ViewCompat.a0(floatingActionButton, i7);
                }
                if (i6 != 0) {
                    ViewCompat.Z(floatingActionButton, i6);
                }
            }
        }

        private boolean J(View view, FloatingActionButton floatingActionButton) {
            CoordinatorLayout.d dVar = (CoordinatorLayout.d) floatingActionButton.getLayoutParams();
            if (!this.f9534b || dVar.e() != view.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            return true;
        }

        private boolean K(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!J(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f9533a == null) {
                this.f9533a = new Rect();
            }
            Rect rect = this.f9533a;
            c.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.h(null, false);
                return true;
            }
            floatingActionButton.k(null, false);
            return true;
        }

        private boolean L(View view, FloatingActionButton floatingActionButton) {
            if (!J(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.d) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.h(null, false);
                return true;
            }
            floatingActionButton.k(null, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        /* renamed from: E, reason: merged with bridge method [inline-methods] */
        public boolean b(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.f9528p;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public boolean h(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                K(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (F(view)) {
                L(view, floatingActionButton);
                return false;
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public boolean l(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i6) {
            List s6 = coordinatorLayout.s(floatingActionButton);
            int size = s6.size();
            for (int i7 = 0; i7 < size; i7++) {
                View view = (View) s6.get(i7);
                if (view instanceof AppBarLayout) {
                    if (K(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (F(view) && L(view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.J(floatingActionButton, i6);
            G(coordinatorLayout, floatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public void g(CoordinatorLayout.d dVar) {
            if (dVar.f2542h == 0) {
                dVar.f2542h = 80;
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.Q1);
            this.f9534b = obtainStyledAttributes.getBoolean(k.R1, true);
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FloatingActionButton(Context context, AttributeSet attributeSet, int i6) {
        super(j3.a.c(context, attributeSet, i6, r4), attributeSet, i6);
        int i7 = f9516u;
        this.f9528p = new Rect();
        this.f9529q = new Rect();
        Context context2 = getContext();
        TypedArray i8 = m.i(context2, attributeSet, k.A1, i6, i7, new int[0]);
        this.f9517e = e3.b.a(context2, i8, k.C1);
        this.f9518f = ViewUtils.i(i8.getInt(k.D1, -1), null);
        this.f9521i = e3.b.a(context2, i8, k.N1);
        this.f9523k = i8.getInt(k.I1, -1);
        this.f9524l = i8.getDimensionPixelSize(k.H1, 0);
        this.f9522j = i8.getDimensionPixelSize(k.E1, 0);
        float dimension = i8.getDimension(k.F1, 0.0f);
        float dimension2 = i8.getDimension(k.K1, 0.0f);
        float dimension3 = i8.getDimension(k.M1, 0.0f);
        this.f9527o = i8.getBoolean(k.P1, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(d.O);
        setMaxImageSize(i8.getDimensionPixelSize(k.L1, 0));
        h b7 = h.b(context2, i8, k.O1);
        h b8 = h.b(context2, i8, k.J1);
        ShapeAppearanceModel m6 = ShapeAppearanceModel.g(context2, attributeSet, i6, i7, ShapeAppearanceModel.f9837m).m();
        boolean z6 = i8.getBoolean(k.G1, false);
        setEnabled(i8.getBoolean(k.B1, true));
        i8.recycle();
        p pVar = new p(this);
        this.f9530r = pVar;
        pVar.g(attributeSet, i6);
        this.f9531s = new a3.a(this);
        getImpl().T(m6);
        getImpl().t(this.f9517e, this.f9518f, this.f9521i, this.f9522j);
        getImpl().P(dimensionPixelSize);
        getImpl().J(dimension);
        getImpl().M(dimension2);
        getImpl().Q(dimension3);
        getImpl().U(b7);
        getImpl().L(b8);
        getImpl().K(z6);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f9521i != colorStateList) {
            this.f9521i = colorStateList;
            getImpl().R(this.f9521i);
        }
    }
}
