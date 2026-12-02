package com.google.android.material.navigation;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.e;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.p0;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.android.material.internal.g;
import com.google.android.material.internal.i;
import com.google.android.material.internal.m;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.shape.c;
import t2.j;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class NavigationView extends i {

    /* renamed from: x, reason: collision with root package name */
    private static final int[] f9763x = {R.attr.state_checked};

    /* renamed from: y, reason: collision with root package name */
    private static final int[] f9764y = {-16842910};

    /* renamed from: z, reason: collision with root package name */
    private static final int f9765z = j.f14866f;

    /* renamed from: k, reason: collision with root package name */
    private final g f9766k;

    /* renamed from: l, reason: collision with root package name */
    private final NavigationMenuPresenter f9767l;

    /* renamed from: m, reason: collision with root package name */
    OnNavigationItemSelectedListener f9768m;

    /* renamed from: n, reason: collision with root package name */
    private final int f9769n;

    /* renamed from: o, reason: collision with root package name */
    private final int[] f9770o;

    /* renamed from: p, reason: collision with root package name */
    private MenuInflater f9771p;

    /* renamed from: q, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f9772q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f9773r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f9774s;

    /* renamed from: t, reason: collision with root package name */
    private int f9775t;

    /* renamed from: u, reason: collision with root package name */
    private int f9776u;

    /* renamed from: v, reason: collision with root package name */
    private Path f9777v;

    /* renamed from: w, reason: collision with root package name */
    private final RectF f9778w;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnNavigationItemSelectedListener {
        boolean a(MenuItem menuItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11;
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.f9770o);
            boolean z12 = true;
            if (NavigationView.this.f9770o[1] == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            NavigationView.this.f9767l.D(z6);
            NavigationView navigationView2 = NavigationView.this;
            if (z6 && navigationView2.l()) {
                z7 = true;
            } else {
                z7 = false;
            }
            navigationView2.setDrawTopInsetForeground(z7);
            if (NavigationView.this.f9770o[0] != 0 && NavigationView.this.f9770o[0] + NavigationView.this.getWidth() != 0) {
                z8 = false;
            } else {
                z8 = true;
            }
            NavigationView.this.setDrawLeftInsetForeground(z8);
            Activity a7 = com.google.android.material.internal.b.a(NavigationView.this.getContext());
            if (a7 != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                a7.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                if (displayMetrics.heightPixels - NavigationView.this.getHeight() == NavigationView.this.f9770o[1]) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (Color.alpha(a7.getWindow().getNavigationBarColor()) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                NavigationView navigationView3 = NavigationView.this;
                if (z9 && z10 && navigationView3.k()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                navigationView3.setDrawBottomInsetForeground(z11);
                if (displayMetrics.widthPixels != NavigationView.this.f9770o[0] && displayMetrics.widthPixels - NavigationView.this.getWidth() != NavigationView.this.f9770o[0]) {
                    z12 = false;
                }
                NavigationView.this.setDrawRightInsetForeground(z12);
            }
        }
    }

    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, t2.b.M);
    }

    private ColorStateList d(int i6) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i6, typedValue, true)) {
            return null;
        }
        ColorStateList a7 = d.a.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(c.a.f5445v, typedValue, true)) {
            return null;
        }
        int i7 = typedValue.data;
        int defaultColor = a7.getDefaultColor();
        int[] iArr = f9764y;
        return new ColorStateList(new int[][]{iArr, f9763x, FrameLayout.EMPTY_STATE_SET}, new int[]{a7.getColorForState(iArr, defaultColor), i7, defaultColor});
    }

    private Drawable e(p0 p0Var) {
        return f(p0Var, e3.b.b(getContext(), p0Var, k.I4));
    }

    private Drawable f(p0 p0Var, ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(ShapeAppearanceModel.b(getContext(), p0Var.n(k.G4, 0), p0Var.n(k.H4, 0)).m());
        materialShapeDrawable.T(colorStateList);
        return new InsetDrawable((Drawable) materialShapeDrawable, p0Var.f(k.L4, 0), p0Var.f(k.M4, 0), p0Var.f(k.K4, 0), p0Var.f(k.J4, 0));
    }

    private MenuInflater getMenuInflater() {
        if (this.f9771p == null) {
            this.f9771p = new e(getContext());
        }
        return this.f9771p;
    }

    private boolean h(p0 p0Var) {
        if (!p0Var.s(k.G4) && !p0Var.s(k.H4)) {
            return false;
        }
        return true;
    }

    private void m(int i6, int i7) {
        if ((getParent() instanceof DrawerLayout) && this.f9776u > 0 && (getBackground() instanceof MaterialShapeDrawable)) {
            MaterialShapeDrawable materialShapeDrawable = (MaterialShapeDrawable) getBackground();
            ShapeAppearanceModel.b v6 = materialShapeDrawable.B().v();
            if (androidx.core.view.e.b(this.f9775t, ViewCompat.B(this)) == 3) {
                v6.E(this.f9776u);
                v6.w(this.f9776u);
            } else {
                v6.A(this.f9776u);
                v6.s(this.f9776u);
            }
            materialShapeDrawable.setShapeAppearanceModel(v6.m());
            if (this.f9777v == null) {
                this.f9777v = new Path();
            }
            this.f9777v.reset();
            this.f9778w.set(0.0f, 0.0f, i6, i7);
            ShapeAppearancePathProvider.k().d(materialShapeDrawable.B(), materialShapeDrawable.w(), this.f9778w, this.f9777v);
            invalidate();
            return;
        }
        this.f9777v = null;
        this.f9778w.setEmpty();
    }

    private void n() {
        this.f9772q = new b();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f9772q);
    }

    @Override // com.google.android.material.internal.i
    protected void a(WindowInsetsCompat windowInsetsCompat) {
        this.f9767l.k(windowInsetsCompat);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.f9777v == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.clipPath(this.f9777v);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(save);
    }

    public View g(int i6) {
        return this.f9767l.r(i6);
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.f9767l.n();
    }

    @Px
    public int getDividerInsetEnd() {
        return this.f9767l.o();
    }

    @Px
    public int getDividerInsetStart() {
        return this.f9767l.p();
    }

    public int getHeaderCount() {
        return this.f9767l.q();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f9767l.s();
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.f9767l.t();
    }

    @Dimension
    public int getItemIconPadding() {
        return this.f9767l.u();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f9767l.x();
    }

    public int getItemMaxLines() {
        return this.f9767l.v();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f9767l.w();
    }

    @Px
    public int getItemVerticalPadding() {
        return this.f9767l.y();
    }

    @NonNull
    public Menu getMenu() {
        return this.f9766k;
    }

    @Px
    public int getSubheaderInsetEnd() {
        return this.f9767l.A();
    }

    @Px
    public int getSubheaderInsetStart() {
        return this.f9767l.B();
    }

    public View i(int i6) {
        return this.f9767l.C(i6);
    }

    public void j(int i6) {
        this.f9767l.X(true);
        getMenuInflater().inflate(i6, this.f9766k);
        this.f9767l.X(false);
        this.f9767l.c(false);
    }

    public boolean k() {
        return this.f9774s;
    }

    public boolean l() {
        return this.f9773r;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.internal.i, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        c.e(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.internal.i, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f9772q);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i6 = View.MeasureSpec.makeMeasureSpec(this.f9769n, 1073741824);
            }
        } else {
            i6 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i6), this.f9769n), 1073741824);
        }
        super.onMeasure(i6, i7);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        this.f9766k.S(savedState.f9779f);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f9779f = bundle;
        this.f9766k.U(bundle);
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        m(i6, i7);
    }

    public void setBottomInsetScrimEnabled(boolean z6) {
        this.f9774s = z6;
    }

    public void setCheckedItem(@IdRes int i6) {
        MenuItem findItem = this.f9766k.findItem(i6);
        if (findItem != null) {
            this.f9767l.E((androidx.appcompat.view.menu.g) findItem);
        }
    }

    public void setDividerInsetEnd(@Px int i6) {
        this.f9767l.F(i6);
    }

    public void setDividerInsetStart(@Px int i6) {
        this.f9767l.G(i6);
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        c.d(this, f6);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f9767l.I(drawable);
    }

    public void setItemBackgroundResource(@DrawableRes int i6) {
        setItemBackground(ContextCompat.e(getContext(), i6));
    }

    public void setItemHorizontalPadding(@Dimension int i6) {
        this.f9767l.K(i6);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i6) {
        this.f9767l.K(getResources().getDimensionPixelSize(i6));
    }

    public void setItemIconPadding(@Dimension int i6) {
        this.f9767l.L(i6);
    }

    public void setItemIconPaddingResource(int i6) {
        this.f9767l.L(getResources().getDimensionPixelSize(i6));
    }

    public void setItemIconSize(@Dimension int i6) {
        this.f9767l.M(i6);
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f9767l.N(colorStateList);
    }

    public void setItemMaxLines(int i6) {
        this.f9767l.O(i6);
    }

    public void setItemTextAppearance(@StyleRes int i6) {
        this.f9767l.P(i6);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f9767l.Q(colorStateList);
    }

    public void setItemVerticalPadding(@Px int i6) {
        this.f9767l.R(i6);
    }

    public void setItemVerticalPaddingResource(@DimenRes int i6) {
        this.f9767l.R(getResources().getDimensionPixelSize(i6));
    }

    public void setNavigationItemSelectedListener(@Nullable OnNavigationItemSelectedListener onNavigationItemSelectedListener) {
        this.f9768m = onNavigationItemSelectedListener;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i6) {
        super.setOverScrollMode(i6);
        NavigationMenuPresenter navigationMenuPresenter = this.f9767l;
        if (navigationMenuPresenter != null) {
            navigationMenuPresenter.S(i6);
        }
    }

    public void setSubheaderInsetEnd(@Px int i6) {
        this.f9767l.U(i6);
    }

    public void setSubheaderInsetStart(@Px int i6) {
        this.f9767l.V(i6);
    }

    public void setTopInsetScrimEnabled(boolean z6) {
        this.f9773r = z6;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        public Bundle f9779f;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f9779f = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeBundle(this.f9779f);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NavigationView(Context context, AttributeSet attributeSet, int i6) {
        super(j3.a.c(context, attributeSet, i6, r5), attributeSet, i6);
        ColorStateList d6;
        int i7 = f9765z;
        NavigationMenuPresenter navigationMenuPresenter = new NavigationMenuPresenter();
        this.f9767l = navigationMenuPresenter;
        this.f9770o = new int[2];
        this.f9773r = true;
        this.f9774s = true;
        this.f9775t = 0;
        this.f9776u = 0;
        this.f9778w = new RectF();
        Context context2 = getContext();
        g gVar = new g(context2);
        this.f9766k = gVar;
        p0 j6 = m.j(context2, attributeSet, k.f14987o4, i6, i7, new int[0]);
        int i8 = k.f15001q4;
        if (j6.s(i8)) {
            ViewCompat.t0(this, j6.g(i8));
        }
        this.f9776u = j6.f(k.f15043w4, 0);
        this.f9775t = j6.k(k.f14994p4, 0);
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            ShapeAppearanceModel m6 = ShapeAppearanceModel.e(context2, attributeSet, i6, i7).m();
            Drawable background = getBackground();
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(m6);
            if (background instanceof ColorDrawable) {
                materialShapeDrawable.T(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            materialShapeDrawable.J(context2);
            ViewCompat.t0(this, materialShapeDrawable);
        }
        if (j6.s(k.f15050x4)) {
            setElevation(j6.f(r2, 0));
        }
        setFitsSystemWindows(j6.a(k.f15008r4, false));
        this.f9769n = j6.f(k.f15015s4, 0);
        int i9 = k.R4;
        ColorStateList c7 = j6.s(i9) ? j6.c(i9) : null;
        int i10 = k.U4;
        int n6 = j6.s(i10) ? j6.n(i10, 0) : 0;
        if (n6 == 0 && c7 == null) {
            c7 = d(R.attr.textColorSecondary);
        }
        int i11 = k.D4;
        if (j6.s(i11)) {
            d6 = j6.c(i11);
        } else {
            d6 = d(R.attr.textColorSecondary);
        }
        int i12 = k.N4;
        int n7 = j6.s(i12) ? j6.n(i12, 0) : 0;
        int i13 = k.C4;
        if (j6.s(i13)) {
            setItemIconSize(j6.f(i13, 0));
        }
        int i14 = k.O4;
        ColorStateList c8 = j6.s(i14) ? j6.c(i14) : null;
        if (n7 == 0 && c8 == null) {
            c8 = d(R.attr.textColorPrimary);
        }
        Drawable g6 = j6.g(k.f15064z4);
        if (g6 == null && h(j6)) {
            g6 = e(j6);
            ColorStateList b7 = e3.b.b(context2, j6, k.F4);
            if (b7 != null) {
                navigationMenuPresenter.J(new RippleDrawable(f3.b.a(b7), null, f(j6, null)));
            }
        }
        int i15 = k.A4;
        if (j6.s(i15)) {
            setItemHorizontalPadding(j6.f(i15, 0));
        }
        int i16 = k.P4;
        if (j6.s(i16)) {
            setItemVerticalPadding(j6.f(i16, 0));
        }
        setDividerInsetStart(j6.f(k.f15036v4, 0));
        setDividerInsetEnd(j6.f(k.f15029u4, 0));
        setSubheaderInsetStart(j6.f(k.T4, 0));
        setSubheaderInsetEnd(j6.f(k.S4, 0));
        setTopInsetScrimEnabled(j6.a(k.V4, this.f9773r));
        setBottomInsetScrimEnabled(j6.a(k.f15022t4, this.f9774s));
        int f6 = j6.f(k.B4, 0);
        setItemMaxLines(j6.k(k.E4, 1));
        gVar.V(new a());
        navigationMenuPresenter.H(1);
        navigationMenuPresenter.i(context2, gVar);
        if (n6 != 0) {
            navigationMenuPresenter.W(n6);
        }
        navigationMenuPresenter.T(c7);
        navigationMenuPresenter.N(d6);
        navigationMenuPresenter.S(getOverScrollMode());
        if (n7 != 0) {
            navigationMenuPresenter.P(n7);
        }
        navigationMenuPresenter.Q(c8);
        navigationMenuPresenter.I(g6);
        navigationMenuPresenter.L(f6);
        gVar.b(navigationMenuPresenter);
        addView((View) navigationMenuPresenter.z(this));
        int i17 = k.Q4;
        if (j6.s(i17)) {
            j(j6.n(i17, 0));
        }
        int i18 = k.f15057y4;
        if (j6.s(i18)) {
            i(j6.n(i18, 0));
        }
        j6.w();
        n();
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem findItem = this.f9766k.findItem(menuItem.getItemId());
        if (findItem != null) {
            this.f9767l.E((androidx.appcompat.view.menu.g) findItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements MenuBuilder.Callback {
        a() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public boolean a(MenuBuilder menuBuilder, MenuItem menuItem) {
            OnNavigationItemSelectedListener onNavigationItemSelectedListener = NavigationView.this.f9768m;
            if (onNavigationItemSelectedListener != null && onNavigationItemSelectedListener.a(menuItem)) {
                return true;
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public void b(MenuBuilder menuBuilder) {
        }
    }
}
