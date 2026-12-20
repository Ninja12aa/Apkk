package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.m;
import androidx.core.view.u0;
import com.google.android.gms.common.api.Api;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements l0, androidx.core.view.a0, androidx.core.view.b0 {
    static final int[] F = {f.a.f27453b, R.attr.windowContentOverlay};
    ViewPropertyAnimator A;
    final AnimatorListenerAdapter B;
    private final Runnable C;
    private final Runnable D;
    private final androidx.core.view.c0 E;

    /* renamed from: a, reason: collision with root package name */
    private int f1504a;

    /* renamed from: b, reason: collision with root package name */
    private int f1505b;

    /* renamed from: c, reason: collision with root package name */
    private ContentFrameLayout f1506c;

    /* renamed from: d, reason: collision with root package name */
    ActionBarContainer f1507d;

    /* renamed from: e, reason: collision with root package name */
    private m0 f1508e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f1509f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1510g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1511h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f1512i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f1513j;

    /* renamed from: k, reason: collision with root package name */
    boolean f1514k;

    /* renamed from: l, reason: collision with root package name */
    private int f1515l;

    /* renamed from: m, reason: collision with root package name */
    private int f1516m;

    /* renamed from: n, reason: collision with root package name */
    private final Rect f1517n;

    /* renamed from: o, reason: collision with root package name */
    private final Rect f1518o;

    /* renamed from: p, reason: collision with root package name */
    private final Rect f1519p;

    /* renamed from: q, reason: collision with root package name */
    private final Rect f1520q;

    /* renamed from: r, reason: collision with root package name */
    private final Rect f1521r;

    /* renamed from: s, reason: collision with root package name */
    private final Rect f1522s;

    /* renamed from: t, reason: collision with root package name */
    private final Rect f1523t;

    /* renamed from: u, reason: collision with root package name */
    private androidx.core.view.u0 f1524u;

    /* renamed from: v, reason: collision with root package name */
    private androidx.core.view.u0 f1525v;

    /* renamed from: w, reason: collision with root package name */
    private androidx.core.view.u0 f1526w;

    /* renamed from: x, reason: collision with root package name */
    private androidx.core.view.u0 f1527x;

    /* renamed from: y, reason: collision with root package name */
    private d f1528y;

    /* renamed from: z, reason: collision with root package name */
    private OverScroller f1529z;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.f1514k = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.f1514k = false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.o();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f1507d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.o();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f1507d.animate().translationY(-ActionBarOverlayLayout.this.f1507d.getHeight()).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    public interface d {
        void a();

        void b();

        void c(boolean z10);

        void d();

        void e();

        void f(int i10);
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(int i10, int i11) {
            super(i10, i11);
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1505b = 0;
        this.f1517n = new Rect();
        this.f1518o = new Rect();
        this.f1519p = new Rect();
        this.f1520q = new Rect();
        this.f1521r = new Rect();
        this.f1522s = new Rect();
        this.f1523t = new Rect();
        androidx.core.view.u0 u0Var = androidx.core.view.u0.f3110b;
        this.f1524u = u0Var;
        this.f1525v = u0Var;
        this.f1526w = u0Var;
        this.f1527x = u0Var;
        this.B = new a();
        this.C = new b();
        this.D = new c();
        p(context);
        this.E = new androidx.core.view.c0(this);
    }

    private void j() {
        o();
        this.D.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean k(View view, Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        e eVar = (e) view.getLayoutParams();
        if (z10) {
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i11 = rect.left;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i11;
                z14 = true;
                if (z11) {
                    int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                    int i13 = rect.top;
                    if (i12 != i13) {
                        ((ViewGroup.MarginLayoutParams) eVar).topMargin = i13;
                        z14 = true;
                    }
                }
                if (z13) {
                    int i14 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
                    int i15 = rect.right;
                    if (i14 != i15) {
                        ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i15;
                        z14 = true;
                    }
                }
                if (z12) {
                    int i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                    int i17 = rect.bottom;
                    if (i16 != i17) {
                        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i17;
                        return true;
                    }
                }
                return z14;
            }
        }
        z14 = false;
        if (z11) {
        }
        if (z13) {
        }
        if (z12) {
        }
        return z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private m0 n(View view) {
        if (view instanceof m0) {
            return (m0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void p(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(F);
        this.f1504a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f1509f = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.f1510g = context.getApplicationInfo().targetSdkVersion < 19;
        this.f1529z = new OverScroller(context);
    }

    private void r() {
        o();
        postDelayed(this.D, 600L);
    }

    private void s() {
        o();
        postDelayed(this.C, 600L);
    }

    private void u() {
        o();
        this.C.run();
    }

    private boolean v(float f10) {
        this.f1529z.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Api.BaseClientBuilder.API_PRIORITY_OTHER);
        return this.f1529z.getFinalY() > this.f1507d.getHeight();
    }

    @Override // androidx.appcompat.widget.l0
    public void a(Menu menu, m.a aVar) {
        t();
        this.f1508e.a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.l0
    public boolean b() {
        t();
        return this.f1508e.b();
    }

    @Override // androidx.appcompat.widget.l0
    public void c() {
        t();
        this.f1508e.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.l0
    public boolean d() {
        t();
        return this.f1508e.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f1509f == null || this.f1510g) {
            return;
        }
        int bottom = this.f1507d.getVisibility() == 0 ? (int) (this.f1507d.getBottom() + this.f1507d.getTranslationY() + 0.5f) : 0;
        this.f1509f.setBounds(0, bottom, getWidth(), this.f1509f.getIntrinsicHeight() + bottom);
        this.f1509f.draw(canvas);
    }

    @Override // androidx.appcompat.widget.l0
    public boolean e() {
        t();
        return this.f1508e.e();
    }

    @Override // androidx.appcompat.widget.l0
    public boolean f() {
        t();
        return this.f1508e.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.l0
    public boolean g() {
        t();
        return this.f1508e.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1507d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.E.a();
    }

    public CharSequence getTitle() {
        t();
        return this.f1508e.getTitle();
    }

    @Override // androidx.appcompat.widget.l0
    public void h(int i10) {
        t();
        if (i10 == 2) {
            this.f1508e.y();
        } else if (i10 == 5) {
            this.f1508e.z();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.l0
    public void i() {
        t();
        this.f1508e.h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    void o() {
        removeCallbacks(this.C);
        removeCallbacks(this.D);
        ViewPropertyAnimator viewPropertyAnimator = this.A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005b, code lost:
    
        if (r0 != false) goto L9;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        t();
        androidx.core.view.u0 x10 = androidx.core.view.u0.x(windowInsets, this);
        boolean k10 = k(this.f1507d, new Rect(x10.j(), x10.l(), x10.k(), x10.i()), true, true, false, true);
        androidx.core.view.k0.h(this, x10, this.f1517n);
        Rect rect = this.f1517n;
        androidx.core.view.u0 n10 = x10.n(rect.left, rect.top, rect.right, rect.bottom);
        this.f1524u = n10;
        if (!this.f1525v.equals(n10)) {
            this.f1525v = this.f1524u;
            k10 = true;
        }
        if (!this.f1518o.equals(this.f1517n)) {
            this.f1518o.set(this.f1517n);
        }
        requestLayout();
        return x10.a().c().b().v();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        p(getContext());
        androidx.core.view.k0.p0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredHeight;
        androidx.core.view.u0 a10;
        t();
        measureChildWithMargins(this.f1507d, i10, 0, i11, 0);
        e eVar = (e) this.f1507d.getLayoutParams();
        int max = Math.max(0, this.f1507d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int max2 = Math.max(0, this.f1507d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f1507d.getMeasuredState());
        boolean z10 = (androidx.core.view.k0.P(this) & 256) != 0;
        if (z10) {
            measuredHeight = this.f1504a;
            if (this.f1512i && this.f1507d.getTabContainer() != null) {
                measuredHeight += this.f1504a;
            }
        } else {
            measuredHeight = this.f1507d.getVisibility() != 8 ? this.f1507d.getMeasuredHeight() : 0;
        }
        this.f1519p.set(this.f1517n);
        androidx.core.view.u0 u0Var = this.f1524u;
        this.f1526w = u0Var;
        if (this.f1511h || z10) {
            a10 = new u0.b(this.f1526w).c(androidx.core.graphics.e.b(u0Var.j(), this.f1526w.l() + measuredHeight, this.f1526w.k(), this.f1526w.i())).a();
        } else {
            Rect rect = this.f1519p;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            a10 = u0Var.n(0, measuredHeight, 0, 0);
        }
        this.f1526w = a10;
        k(this.f1506c, this.f1519p, true, true, true, true);
        if (!this.f1527x.equals(this.f1526w)) {
            androidx.core.view.u0 u0Var2 = this.f1526w;
            this.f1527x = u0Var2;
            androidx.core.view.k0.i(this.f1506c, u0Var2);
        }
        measureChildWithMargins(this.f1506c, i10, 0, i11, 0);
        e eVar2 = (e) this.f1506c.getLayoutParams();
        int max3 = Math.max(max, this.f1506c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int max4 = Math.max(max2, this.f1506c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f1506c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f1513j || !z10) {
            return false;
        }
        if (v(f11)) {
            j();
        } else {
            u();
        }
        this.f1514k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f1515l + i11;
        this.f1515l = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.E.b(view, view2, i10);
        this.f1515l = getActionBarHideOffset();
        o();
        d dVar = this.f1528y;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f1507d.getVisibility() != 0) {
            return false;
        }
        return this.f1513j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f1513j && !this.f1514k) {
            if (this.f1515l <= this.f1507d.getHeight()) {
                s();
            } else {
                r();
            }
        }
        d dVar = this.f1528y;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        t();
        int i11 = this.f1516m ^ i10;
        this.f1516m = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & 256) != 0;
        d dVar = this.f1528y;
        if (dVar != null) {
            dVar.c(!z11);
            if (z10 || !z11) {
                this.f1528y.a();
            } else {
                this.f1528y.d();
            }
        }
        if ((i11 & 256) == 0 || this.f1528y == null) {
            return;
        }
        androidx.core.view.k0.p0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f1505b = i10;
        d dVar = this.f1528y;
        if (dVar != null) {
            dVar.f(i10);
        }
    }

    public boolean q() {
        return this.f1511h;
    }

    public void setActionBarHideOffset(int i10) {
        o();
        this.f1507d.setTranslationY(-Math.max(0, Math.min(i10, this.f1507d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f1528y = dVar;
        if (getWindowToken() != null) {
            this.f1528y.f(this.f1505b);
            int i10 = this.f1516m;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                androidx.core.view.k0.p0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f1512i = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f1513j) {
            this.f1513j = z10;
            if (z10) {
                return;
            }
            o();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        t();
        this.f1508e.setIcon(i10);
    }

    public void setLogo(int i10) {
        t();
        this.f1508e.o(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f1511h = z10;
        this.f1510g = z10 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // androidx.appcompat.widget.l0
    public void setWindowCallback(Window.Callback callback) {
        t();
        this.f1508e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.l0
    public void setWindowTitle(CharSequence charSequence) {
        t();
        this.f1508e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void t() {
        if (this.f1506c == null) {
            this.f1506c = (ContentFrameLayout) findViewById(f.f.f27527b);
            this.f1507d = (ActionBarContainer) findViewById(f.f.f27528c);
            this.f1508e = n(findViewById(f.f.f27526a));
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    @Override // androidx.core.view.a0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // androidx.core.view.a0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // androidx.core.view.a0
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // androidx.core.view.a0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // androidx.core.view.a0
    public void onStopNestedScroll(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    public void setIcon(Drawable drawable) {
        t();
        this.f1508e.setIcon(drawable);
    }

    @Override // androidx.core.view.b0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        onNestedScroll(view, i10, i11, i12, i13, i14);
    }
}
