package androidx.appcompat.widget;

import X2.AbstractC0322s4;
import a1.C0611j;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import e1.p;
import java.lang.reflect.Field;
import mx.kelder.R;
import n.A0;
import n.C1595d;
import n.C1597e;
import n.H;
import n.InterfaceC1593c;
import n.RunnableC1591b;
import o0.b;
import w0.AbstractC1813B;
import w0.I;
import w0.InterfaceC1829n;
import w0.InterfaceC1830o;
import w0.L;
import w0.N;
import w0.O;
import w0.P;
import w0.Q;
import w0.S;
import w0.T;
import w0.U;
import w0.d0;
import w0.g0;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC1829n, InterfaceC1830o {

    /* renamed from: u0, reason: collision with root package name */
    public static final int[] f5375u0 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* renamed from: v0, reason: collision with root package name */
    public static final g0 f5376v0;

    /* renamed from: w0, reason: collision with root package name */
    public static final Rect f5377w0;

    /* renamed from: S, reason: collision with root package name */
    public int f5378S;

    /* renamed from: T, reason: collision with root package name */
    public ContentFrameLayout f5379T;

    /* renamed from: U, reason: collision with root package name */
    public ActionBarContainer f5380U;

    /* renamed from: V, reason: collision with root package name */
    public H f5381V;

    /* renamed from: W, reason: collision with root package name */
    public Drawable f5382W;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f5383a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f5384b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f5385c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f5386d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f5387e0;

    /* renamed from: f0, reason: collision with root package name */
    public final Rect f5388f0;

    /* renamed from: g0, reason: collision with root package name */
    public final Rect f5389g0;

    /* renamed from: h0, reason: collision with root package name */
    public final Rect f5390h0;

    /* renamed from: i0, reason: collision with root package name */
    public final Rect f5391i0;

    /* renamed from: j0, reason: collision with root package name */
    public g0 f5392j0;

    /* renamed from: k0, reason: collision with root package name */
    public g0 f5393k0;

    /* renamed from: l0, reason: collision with root package name */
    public g0 f5394l0;
    public g0 m0;

    /* renamed from: n0, reason: collision with root package name */
    public OverScroller f5395n0;

    /* renamed from: o0, reason: collision with root package name */
    public ViewPropertyAnimator f5396o0;
    public final p p0;
    public final RunnableC1591b q0;

    /* renamed from: r0, reason: collision with root package name */
    public final RunnableC1591b f5397r0;

    /* renamed from: s0, reason: collision with root package name */
    public final C0611j f5398s0;

    /* renamed from: t0, reason: collision with root package name */
    public final C1597e f5399t0;

    static {
        int i5 = Build.VERSION.SDK_INT;
        U t3 = i5 >= 36 ? new T() : i5 >= 35 ? new S() : i5 >= 34 ? new Q() : i5 >= 31 ? new P() : i5 >= 30 ? new O() : i5 >= 29 ? new N() : new L();
        t3.h(b.b(0, 1, 0, 1));
        f5376v0 = t3.b();
        f5377w0 = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5388f0 = new Rect();
        this.f5389g0 = new Rect();
        this.f5390h0 = new Rect();
        this.f5391i0 = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        g0 g0Var = g0.f12345b;
        this.f5392j0 = g0Var;
        this.f5393k0 = g0Var;
        this.f5394l0 = g0Var;
        this.m0 = g0Var;
        this.p0 = new p(1, this);
        this.q0 = new RunnableC1591b(this, 0);
        this.f5397r0 = new RunnableC1591b(this, 1);
        i(context);
        this.f5398s0 = new C0611j(4, (byte) 0);
        C1597e c1597e = new C1597e(context);
        c1597e.setWillNotDraw(true);
        this.f5399t0 = c1597e;
        addView(c1597e);
    }

    public static boolean g(View view, Rect rect, boolean z2) {
        boolean z6;
        C1595d c1595d = (C1595d) view.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) c1595d).leftMargin;
        int i6 = rect.left;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) c1595d).leftMargin = i6;
            z6 = true;
        } else {
            z6 = false;
        }
        int i7 = ((ViewGroup.MarginLayoutParams) c1595d).topMargin;
        int i8 = rect.top;
        if (i7 != i8) {
            ((ViewGroup.MarginLayoutParams) c1595d).topMargin = i8;
            z6 = true;
        }
        int i9 = ((ViewGroup.MarginLayoutParams) c1595d).rightMargin;
        int i10 = rect.right;
        if (i9 != i10) {
            ((ViewGroup.MarginLayoutParams) c1595d).rightMargin = i10;
            z6 = true;
        }
        if (z2) {
            int i11 = ((ViewGroup.MarginLayoutParams) c1595d).bottomMargin;
            int i12 = rect.bottom;
            if (i11 != i12) {
                ((ViewGroup.MarginLayoutParams) c1595d).bottomMargin = i12;
                return true;
            }
        }
        return z6;
    }

    @Override // w0.InterfaceC1829n
    public final void a(View view, View view2, int i5, int i6) {
        if (i6 == 0) {
            onNestedScrollAccepted(view, view2, i5);
        }
    }

    @Override // w0.InterfaceC1829n
    public final void b(ViewGroup viewGroup, int i5, int i6, int i7, int i8, int i9) {
        if (i9 == 0) {
            onNestedScroll(viewGroup, i5, i6, i7, i8);
        }
    }

    @Override // w0.InterfaceC1829n
    public final void c(View view, int i5) {
        if (i5 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1595d;
    }

    @Override // w0.InterfaceC1830o
    public final void d(ViewGroup viewGroup, int i5, int i6, int i7, int i8, int i9, int[] iArr) {
        b(viewGroup, i5, i6, i7, i8, i9);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i5;
        super.draw(canvas);
        if (this.f5382W != null) {
            if (this.f5380U.getVisibility() == 0) {
                i5 = (int) (this.f5380U.getTranslationY() + this.f5380U.getBottom() + 0.5f);
            } else {
                i5 = 0;
            }
            this.f5382W.setBounds(0, i5, getWidth(), this.f5382W.getIntrinsicHeight() + i5);
            this.f5382W.draw(canvas);
        }
    }

    @Override // w0.InterfaceC1829n
    public final boolean f(View view, View view2, int i5, int i6) {
        return i6 == 0 && onStartNestedScroll(view, view2, i5);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1595d(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1595d(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f5380U;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0611j c0611j = this.f5398s0;
        return c0611j.f5209c | c0611j.f5208b;
    }

    public CharSequence getTitle() {
        j();
        return ((A0) this.f5381V).f11009a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.q0);
        removeCallbacks(this.f5397r0);
        ViewPropertyAnimator viewPropertyAnimator = this.f5396o0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f5375u0);
        this.f5378S = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f5382W = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.f5395n0 = new OverScroller(context);
    }

    public final void j() {
        H wrapper;
        if (this.f5379T == null) {
            this.f5379T = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f5380U = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof H) {
                wrapper = (H) findViewById;
            } else {
                if (!(findViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) findViewById).getWrapper();
            }
            this.f5381V = wrapper;
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        j();
        g0 c6 = g0.c(windowInsets, this);
        d0 d0Var = c6.f12346a;
        boolean g2 = g(this.f5380U, new Rect(d0Var.l().f11396a, d0Var.l().f11397b, d0Var.l().f11398c, d0Var.l().f11399d), false);
        Field field = I.f12291a;
        Rect rect = this.f5388f0;
        AbstractC1813B.b(this, c6, rect);
        g0 p6 = d0Var.p(rect.left, rect.top, rect.right, rect.bottom);
        this.f5392j0 = p6;
        boolean z2 = true;
        if (!this.f5393k0.equals(p6)) {
            this.f5393k0 = this.f5392j0;
            g2 = true;
        }
        Rect rect2 = this.f5389g0;
        if (rect2.equals(rect)) {
            z2 = g2;
        } else {
            rect2.set(rect);
        }
        if (z2) {
            requestLayout();
        }
        return d0Var.a().f12346a.c().f12346a.b().b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        Field field = I.f12291a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i5, int i6, int i7, int i8) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                C1595d c1595d = (C1595d) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i10 = ((ViewGroup.MarginLayoutParams) c1595d).leftMargin + paddingLeft;
                int i11 = ((ViewGroup.MarginLayoutParams) c1595d).topMargin + paddingTop;
                childAt.layout(i10, i11, measuredWidth + i10, measuredHeight + i11);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0135  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r13, int r14) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f6, float f7, boolean z2) {
        if (!this.f5385c0 || !z2) {
            return false;
        }
        this.f5395n0.fling(0, 0, 0, (int) f7, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f5395n0.getFinalY() > this.f5380U.getHeight()) {
            h();
            this.f5397r0.run();
        } else {
            h();
            this.q0.run();
        }
        this.f5386d0 = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f6, float f7) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i5, int i6, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i5, int i6, int i7, int i8) {
        int i9 = this.f5387e0 + i6;
        this.f5387e0 = i9;
        setActionBarHideOffset(i9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i5) {
        this.f5398s0.f5208b = i5;
        this.f5387e0 = getActionBarHideOffset();
        h();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i5) {
        if ((i5 & 2) == 0 || this.f5380U.getVisibility() != 0) {
            return false;
        }
        return this.f5385c0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f5385c0 || this.f5386d0) {
            return;
        }
        if (this.f5387e0 <= this.f5380U.getHeight()) {
            h();
            postDelayed(this.q0, 600L);
        } else {
            h();
            postDelayed(this.f5397r0, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i5) {
        super.onWindowSystemUiVisibilityChanged(i5);
        j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i5) {
        super.onWindowVisibilityChanged(i5);
    }

    public void setActionBarHideOffset(int i5) {
        h();
        this.f5380U.setTranslationY(-Math.max(0, Math.min(i5, this.f5380U.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC1593c interfaceC1593c) {
        if (getWindowToken() != null) {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z2) {
        this.f5384b0 = z2;
    }

    public void setHideOnContentScrollEnabled(boolean z2) {
        if (z2 != this.f5385c0) {
            this.f5385c0 = z2;
            if (z2) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i5) {
        j();
        A0 a02 = (A0) this.f5381V;
        a02.f11012d = i5 != 0 ? AbstractC0322s4.b(a02.f11009a.getContext(), i5) : null;
        a02.c();
    }

    public void setLogo(int i5) {
        j();
        A0 a02 = (A0) this.f5381V;
        a02.f11013e = i5 != 0 ? AbstractC0322s4.b(a02.f11009a.getContext(), i5) : null;
        a02.c();
    }

    public void setOverlayMode(boolean z2) {
        this.f5383a0 = z2;
    }

    public void setShowingForActionMode(boolean z2) {
    }

    public void setUiOptions(int i5) {
    }

    public void setWindowCallback(Window.Callback callback) {
        j();
        ((A0) this.f5381V).f11018k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        j();
        A0 a02 = (A0) this.f5381V;
        if (a02.f11015g) {
            return;
        }
        a02.f11016h = charSequence;
        if ((a02.f11010b & 8) != 0) {
            Toolbar toolbar = a02.f11009a;
            toolbar.setTitle(charSequence);
            if (a02.f11015g) {
                I.f(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1595d(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        j();
        A0 a02 = (A0) this.f5381V;
        a02.f11012d = drawable;
        a02.c();
    }

    @Override // w0.InterfaceC1829n
    public final void e(int i5, int i6, int i7, int[] iArr) {
    }
}
