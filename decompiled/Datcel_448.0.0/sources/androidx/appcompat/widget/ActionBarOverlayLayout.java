package androidx.appcompat.widget;

import D0.j;
import L.c;
import Q6.b;
import R3.a;
import U.B;
import U.D;
import U.InterfaceC0287l;
import U.InterfaceC0288m;
import U.L;
import U.Z;
import U.a0;
import U.b0;
import U.c0;
import U.d0;
import U.e0;
import U.m0;
import U.q0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.google.android.gms.common.api.f;
import com.linn.datcel.R;
import java.util.WeakHashMap;
import k.C0890J;
import p.l;
import p.w;
import q.C1108e;
import q.C1110f;
import q.C1120k;
import q.InterfaceC1106d;
import q.InterfaceC1115h0;
import q.InterfaceC1117i0;
import q.RunnableC1104c;
import q.W0;
import q.b1;
import w0.AbstractC1404c;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC1115h0, InterfaceC0287l, InterfaceC0288m {
    public static final int[] P = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* renamed from: Q, reason: collision with root package name */
    public static final q0 f8611Q;

    /* renamed from: R, reason: collision with root package name */
    public static final Rect f8612R;

    /* renamed from: A, reason: collision with root package name */
    public final Rect f8613A;

    /* renamed from: B, reason: collision with root package name */
    public final Rect f8614B;

    /* renamed from: C, reason: collision with root package name */
    public final Rect f8615C;

    /* renamed from: D, reason: collision with root package name */
    public q0 f8616D;

    /* renamed from: E, reason: collision with root package name */
    public q0 f8617E;

    /* renamed from: F, reason: collision with root package name */
    public q0 f8618F;

    /* renamed from: G, reason: collision with root package name */
    public q0 f8619G;

    /* renamed from: H, reason: collision with root package name */
    public InterfaceC1106d f8620H;

    /* renamed from: I, reason: collision with root package name */
    public OverScroller f8621I;

    /* renamed from: J, reason: collision with root package name */
    public ViewPropertyAnimator f8622J;

    /* renamed from: K, reason: collision with root package name */
    public final a f8623K;

    /* renamed from: L, reason: collision with root package name */
    public final RunnableC1104c f8624L;

    /* renamed from: M, reason: collision with root package name */
    public final RunnableC1104c f8625M;

    /* renamed from: N, reason: collision with root package name */
    public final j f8626N;

    /* renamed from: O, reason: collision with root package name */
    public final C1110f f8627O;

    /* renamed from: a, reason: collision with root package name */
    public int f8628a;

    /* renamed from: b, reason: collision with root package name */
    public int f8629b;

    /* renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f8630c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContainer f8631d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC1117i0 f8632e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f8633f;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8634t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f8635u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f8636v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f8637w;

    /* renamed from: x, reason: collision with root package name */
    public int f8638x;

    /* renamed from: y, reason: collision with root package name */
    public int f8639y;

    /* renamed from: z, reason: collision with root package name */
    public final Rect f8640z;

    static {
        int i9 = Build.VERSION.SDK_INT;
        e0 d0Var = i9 >= 34 ? new d0() : i9 >= 31 ? new c0() : i9 >= 30 ? new b0() : i9 >= 29 ? new a0() : new Z();
        d0Var.g(c.b(0, 1, 0, 1));
        f8611Q = d0Var.b();
        f8612R = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8629b = 0;
        this.f8640z = new Rect();
        this.f8613A = new Rect();
        this.f8614B = new Rect();
        this.f8615C = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        q0 q0Var = q0.f6711b;
        this.f8616D = q0Var;
        this.f8617E = q0Var;
        this.f8618F = q0Var;
        this.f8619G = q0Var;
        this.f8623K = new a(this, 5);
        this.f8624L = new RunnableC1104c(this, 0);
        this.f8625M = new RunnableC1104c(this, 1);
        i(context);
        this.f8626N = new j(3);
        C1110f c1110f = new C1110f(context);
        c1110f.setWillNotDraw(true);
        this.f8627O = c1110f;
        addView(c1110f);
    }

    public static boolean g(View view, Rect rect, boolean z8) {
        boolean z9;
        C1108e c1108e = (C1108e) view.getLayoutParams();
        int i9 = ((ViewGroup.MarginLayoutParams) c1108e).leftMargin;
        int i10 = rect.left;
        if (i9 != i10) {
            ((ViewGroup.MarginLayoutParams) c1108e).leftMargin = i10;
            z9 = true;
        } else {
            z9 = false;
        }
        int i11 = ((ViewGroup.MarginLayoutParams) c1108e).topMargin;
        int i12 = rect.top;
        if (i11 != i12) {
            ((ViewGroup.MarginLayoutParams) c1108e).topMargin = i12;
            z9 = true;
        }
        int i13 = ((ViewGroup.MarginLayoutParams) c1108e).rightMargin;
        int i14 = rect.right;
        if (i13 != i14) {
            ((ViewGroup.MarginLayoutParams) c1108e).rightMargin = i14;
            z9 = true;
        }
        if (z8) {
            int i15 = ((ViewGroup.MarginLayoutParams) c1108e).bottomMargin;
            int i16 = rect.bottom;
            if (i15 != i16) {
                ((ViewGroup.MarginLayoutParams) c1108e).bottomMargin = i16;
                return true;
            }
        }
        return z9;
    }

    @Override // U.InterfaceC0287l
    public final void a(View view, View view2, int i9, int i10) {
        if (i10 == 0) {
            onNestedScrollAccepted(view, view2, i9);
        }
    }

    @Override // U.InterfaceC0287l
    public final void b(View view, int i9) {
        if (i9 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // U.InterfaceC0287l
    public final void c(View view, int i9, int i10, int[] iArr, int i11) {
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1108e;
    }

    @Override // U.InterfaceC0288m
    public final void d(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        e(view, i9, i10, i11, i12, i13);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i9;
        super.draw(canvas);
        if (this.f8633f != null) {
            if (this.f8631d.getVisibility() == 0) {
                i9 = (int) (this.f8631d.getTranslationY() + this.f8631d.getBottom() + 0.5f);
            } else {
                i9 = 0;
            }
            this.f8633f.setBounds(0, i9, getWidth(), this.f8633f.getIntrinsicHeight() + i9);
            this.f8633f.draw(canvas);
        }
    }

    @Override // U.InterfaceC0287l
    public final void e(View view, int i9, int i10, int i11, int i12, int i13) {
        if (i13 == 0) {
            onNestedScroll(view, i9, i10, i11, i12);
        }
    }

    @Override // U.InterfaceC0287l
    public final boolean f(View view, View view2, int i9, int i10) {
        return i10 == 0 && onStartNestedScroll(view, view2, i9);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1108e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1108e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f8631d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        j jVar = this.f8626N;
        return jVar.f1283c | jVar.f1282b;
    }

    public CharSequence getTitle() {
        k();
        return ((b1) this.f8632e).f15245a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.f8624L);
        removeCallbacks(this.f8625M);
        ViewPropertyAnimator viewPropertyAnimator = this.f8622J;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(P);
        this.f8628a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f8633f = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.f8621I = new OverScroller(context);
    }

    public final void j(int i9) {
        k();
        if (i9 == 2) {
            ((b1) this.f8632e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i9 == 5) {
            ((b1) this.f8632e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i9 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        InterfaceC1117i0 wrapper;
        if (this.f8630c == null) {
            this.f8630c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f8631d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof InterfaceC1117i0) {
                wrapper = (InterfaceC1117i0) findViewById;
            } else {
                if (!(findViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) findViewById).getWrapper();
            }
            this.f8632e = wrapper;
        }
    }

    public final void l(l lVar, w wVar) {
        k();
        b1 b1Var = (b1) this.f8632e;
        C1120k c1120k = b1Var.m;
        Toolbar toolbar = b1Var.f15245a;
        if (c1120k == null) {
            b1Var.m = new C1120k(toolbar.getContext());
        }
        C1120k c1120k2 = b1Var.m;
        c1120k2.f15317e = wVar;
        if (lVar == null && toolbar.f8735a == null) {
            return;
        }
        toolbar.f();
        l lVar2 = toolbar.f8735a.f8641C;
        if (lVar2 == lVar) {
            return;
        }
        if (lVar2 != null) {
            lVar2.r(toolbar.f8736a0);
            lVar2.r(toolbar.f8738b0);
        }
        if (toolbar.f8738b0 == null) {
            toolbar.f8738b0 = new W0(toolbar);
        }
        c1120k2.f15306D = true;
        if (lVar != null) {
            lVar.b(c1120k2, toolbar.f8750w);
            lVar.b(toolbar.f8738b0, toolbar.f8750w);
        } else {
            c1120k2.g(toolbar.f8750w, null);
            toolbar.f8738b0.g(toolbar.f8750w, null);
            c1120k2.d();
            toolbar.f8738b0.d();
        }
        toolbar.f8735a.setPopupTheme(toolbar.f8751x);
        toolbar.f8735a.setPresenter(c1120k2);
        toolbar.f8736a0 = c1120k2;
        toolbar.u();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        q0 g2 = q0.g(this, windowInsets);
        boolean g9 = g(this.f8631d, new Rect(g2.b(), g2.d(), g2.c(), g2.a()), false);
        WeakHashMap weakHashMap = L.f6624a;
        Rect rect = this.f8640z;
        D.b(this, g2, rect);
        int i9 = rect.left;
        int i10 = rect.top;
        int i11 = rect.right;
        int i12 = rect.bottom;
        m0 m0Var = g2.f6712a;
        q0 l = m0Var.l(i9, i10, i11, i12);
        this.f8616D = l;
        boolean z8 = true;
        if (!this.f8617E.equals(l)) {
            this.f8617E = this.f8616D;
            g9 = true;
        }
        Rect rect2 = this.f8613A;
        if (rect2.equals(rect)) {
            z8 = g9;
        } else {
            rect2.set(rect);
        }
        if (z8) {
            requestLayout();
        }
        return m0Var.a().f6712a.c().f6712a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        WeakHashMap weakHashMap = L.f6624a;
        B.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C1108e c1108e = (C1108e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i14 = ((ViewGroup.MarginLayoutParams) c1108e).leftMargin + paddingLeft;
                int i15 = ((ViewGroup.MarginLayoutParams) c1108e).topMargin + paddingTop;
                childAt.layout(i14, i15, measuredWidth + i14, measuredHeight + i15);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0110  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i9, int i10) {
        int measuredHeight;
        k();
        measureChildWithMargins(this.f8631d, i9, 0, i10, 0);
        C1108e c1108e = (C1108e) this.f8631d.getLayoutParams();
        int max = Math.max(0, this.f8631d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1108e).leftMargin + ((ViewGroup.MarginLayoutParams) c1108e).rightMargin);
        int max2 = Math.max(0, this.f8631d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1108e).topMargin + ((ViewGroup.MarginLayoutParams) c1108e).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f8631d.getMeasuredState());
        WeakHashMap weakHashMap = L.f6624a;
        boolean z8 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z8) {
            measuredHeight = this.f8628a;
            if (this.f8635u && this.f8631d.getTabContainer() != null) {
                measuredHeight += this.f8628a;
            }
        } else {
            measuredHeight = this.f8631d.getVisibility() != 8 ? this.f8631d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f8640z;
        Rect rect2 = this.f8614B;
        rect2.set(rect);
        this.f8618F = this.f8616D;
        if (!this.f8634t && !z8) {
            C1110f c1110f = this.f8627O;
            q0 q0Var = f8611Q;
            Rect rect3 = this.f8615C;
            D.b(c1110f, q0Var, rect3);
            if (!rect3.equals(f8612R)) {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.f8618F = this.f8618F.f6712a.l(0, measuredHeight, 0, 0);
                g(this.f8630c, rect2, true);
                if (!this.f8619G.equals(this.f8618F)) {
                    q0 q0Var2 = this.f8618F;
                    this.f8619G = q0Var2;
                    L.b(this.f8630c, q0Var2);
                }
                measureChildWithMargins(this.f8630c, i9, 0, i10, 0);
                C1108e c1108e2 = (C1108e) this.f8630c.getLayoutParams();
                int max3 = Math.max(max, this.f8630c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1108e2).leftMargin + ((ViewGroup.MarginLayoutParams) c1108e2).rightMargin);
                int max4 = Math.max(max2, this.f8630c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1108e2).topMargin + ((ViewGroup.MarginLayoutParams) c1108e2).bottomMargin);
                int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f8630c.getMeasuredState());
                setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i9, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i10, combineMeasuredStates2 << 16));
            }
        }
        c b9 = c.b(this.f8618F.b(), this.f8618F.d() + measuredHeight, this.f8618F.c(), this.f8618F.a());
        q0 q0Var3 = this.f8618F;
        int i11 = Build.VERSION.SDK_INT;
        e0 d0Var = i11 >= 34 ? new d0(q0Var3) : i11 >= 31 ? new c0(q0Var3) : i11 >= 30 ? new b0(q0Var3) : i11 >= 29 ? new a0(q0Var3) : new Z(q0Var3);
        d0Var.g(b9);
        this.f8618F = d0Var.b();
        g(this.f8630c, rect2, true);
        if (!this.f8619G.equals(this.f8618F)) {
        }
        measureChildWithMargins(this.f8630c, i9, 0, i10, 0);
        C1108e c1108e22 = (C1108e) this.f8630c.getLayoutParams();
        int max32 = Math.max(max, this.f8630c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1108e22).leftMargin + ((ViewGroup.MarginLayoutParams) c1108e22).rightMargin);
        int max42 = Math.max(max2, this.f8630c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1108e22).topMargin + ((ViewGroup.MarginLayoutParams) c1108e22).bottomMargin);
        int combineMeasuredStates22 = View.combineMeasuredStates(combineMeasuredStates, this.f8630c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max32, getSuggestedMinimumWidth()), i9, combineMeasuredStates22), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max42, getSuggestedMinimumHeight()), i10, combineMeasuredStates22 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f9, float f10, boolean z8) {
        if (!this.f8636v || !z8) {
            return false;
        }
        this.f8621I.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, f.API_PRIORITY_OTHER);
        if (this.f8621I.getFinalY() > this.f8631d.getHeight()) {
            h();
            this.f8625M.run();
        } else {
            h();
            this.f8624L.run();
        }
        this.f8637w = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f9, float f10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i9, int i10, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i9, int i10, int i11, int i12) {
        int i13 = this.f8638x + i10;
        this.f8638x = i13;
        setActionBarHideOffset(i13);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i9) {
        C0890J c0890j;
        b bVar;
        this.f8626N.f1282b = i9;
        this.f8638x = getActionBarHideOffset();
        h();
        InterfaceC1106d interfaceC1106d = this.f8620H;
        if (interfaceC1106d == null || (bVar = (c0890j = (C0890J) interfaceC1106d).f13511t) == null) {
            return;
        }
        bVar.b();
        c0890j.f13511t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i9) {
        if ((i9 & 2) == 0 || this.f8631d.getVisibility() != 0) {
            return false;
        }
        return this.f8636v;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f8636v || this.f8637w) {
            return;
        }
        if (this.f8638x <= this.f8631d.getHeight()) {
            h();
            postDelayed(this.f8624L, 600L);
        } else {
            h();
            postDelayed(this.f8625M, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i9) {
        super.onWindowSystemUiVisibilityChanged(i9);
        k();
        int i10 = this.f8639y ^ i9;
        this.f8639y = i9;
        boolean z8 = (i9 & 4) == 0;
        boolean z9 = (i9 & 256) != 0;
        InterfaceC1106d interfaceC1106d = this.f8620H;
        if (interfaceC1106d != null) {
            C0890J c0890j = (C0890J) interfaceC1106d;
            c0890j.f13507p = !z9;
            if (z8 || !z9) {
                if (c0890j.f13508q) {
                    c0890j.f13508q = false;
                    c0890j.M(true);
                }
            } else if (!c0890j.f13508q) {
                c0890j.f13508q = true;
                c0890j.M(true);
            }
        }
        if ((i10 & 256) == 0 || this.f8620H == null) {
            return;
        }
        WeakHashMap weakHashMap = L.f6624a;
        B.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        this.f8629b = i9;
        InterfaceC1106d interfaceC1106d = this.f8620H;
        if (interfaceC1106d != null) {
            ((C0890J) interfaceC1106d).f13506o = i9;
        }
    }

    public void setActionBarHideOffset(int i9) {
        h();
        this.f8631d.setTranslationY(-Math.max(0, Math.min(i9, this.f8631d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC1106d interfaceC1106d) {
        this.f8620H = interfaceC1106d;
        if (getWindowToken() != null) {
            ((C0890J) this.f8620H).f13506o = this.f8629b;
            int i9 = this.f8639y;
            if (i9 != 0) {
                onWindowSystemUiVisibilityChanged(i9);
                WeakHashMap weakHashMap = L.f6624a;
                B.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z8) {
        this.f8635u = z8;
    }

    public void setHideOnContentScrollEnabled(boolean z8) {
        if (z8 != this.f8636v) {
            this.f8636v = z8;
            if (z8) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i9) {
        k();
        b1 b1Var = (b1) this.f8632e;
        b1Var.f15248d = i9 != 0 ? AbstractC1404c.l(b1Var.f15245a.getContext(), i9) : null;
        b1Var.c();
    }

    public void setLogo(int i9) {
        k();
        b1 b1Var = (b1) this.f8632e;
        b1Var.f15249e = i9 != 0 ? AbstractC1404c.l(b1Var.f15245a.getContext(), i9) : null;
        b1Var.c();
    }

    public void setOverlayMode(boolean z8) {
        this.f8634t = z8;
    }

    public void setShowingForActionMode(boolean z8) {
    }

    public void setUiOptions(int i9) {
    }

    @Override // q.InterfaceC1115h0
    public void setWindowCallback(Window.Callback callback) {
        k();
        ((b1) this.f8632e).f15255k = callback;
    }

    @Override // q.InterfaceC1115h0
    public void setWindowTitle(CharSequence charSequence) {
        k();
        b1 b1Var = (b1) this.f8632e;
        if (b1Var.f15251g) {
            return;
        }
        b1Var.f15252h = charSequence;
        if ((b1Var.f15246b & 8) != 0) {
            Toolbar toolbar = b1Var.f15245a;
            toolbar.setTitle(charSequence);
            if (b1Var.f15251g) {
                L.n(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1108e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        b1 b1Var = (b1) this.f8632e;
        b1Var.f15248d = drawable;
        b1Var.c();
    }
}
