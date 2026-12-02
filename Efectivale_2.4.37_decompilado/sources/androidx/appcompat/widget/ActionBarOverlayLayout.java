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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SuppressLint({"UnknownNullness"})
@RestrictTo
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements DecorContentParent, NestedScrollingParent, NestedScrollingParent2, NestedScrollingParent3 {
    static final int[] I = {c.a.f5425b, R.attr.windowContentOverlay};
    private WindowInsetsCompat A;
    private ActionBarVisibilityCallback B;
    private OverScroller C;
    ViewPropertyAnimator D;
    final AnimatorListenerAdapter E;
    private final Runnable F;
    private final Runnable G;
    private final androidx.core.view.m H;

    /* renamed from: b, reason: collision with root package name */
    private int f1158b;

    /* renamed from: e, reason: collision with root package name */
    private int f1159e;

    /* renamed from: f, reason: collision with root package name */
    private ContentFrameLayout f1160f;

    /* renamed from: g, reason: collision with root package name */
    ActionBarContainer f1161g;

    /* renamed from: h, reason: collision with root package name */
    private DecorToolbar f1162h;

    /* renamed from: i, reason: collision with root package name */
    private Drawable f1163i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f1164j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1165k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f1166l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1167m;

    /* renamed from: n, reason: collision with root package name */
    boolean f1168n;

    /* renamed from: o, reason: collision with root package name */
    private int f1169o;

    /* renamed from: p, reason: collision with root package name */
    private int f1170p;

    /* renamed from: q, reason: collision with root package name */
    private final Rect f1171q;

    /* renamed from: r, reason: collision with root package name */
    private final Rect f1172r;

    /* renamed from: s, reason: collision with root package name */
    private final Rect f1173s;

    /* renamed from: t, reason: collision with root package name */
    private final Rect f1174t;

    /* renamed from: u, reason: collision with root package name */
    private final Rect f1175u;

    /* renamed from: v, reason: collision with root package name */
    private final Rect f1176v;

    /* renamed from: w, reason: collision with root package name */
    private final Rect f1177w;

    /* renamed from: x, reason: collision with root package name */
    private WindowInsetsCompat f1178x;

    /* renamed from: y, reason: collision with root package name */
    private WindowInsetsCompat f1179y;

    /* renamed from: z, reason: collision with root package name */
    private WindowInsetsCompat f1180z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface ActionBarVisibilityCallback {
        void a();

        void b();

        void c(boolean z6);

        void d();

        void e();

        void onWindowVisibilityChanged(int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.D = null;
            actionBarOverlayLayout.f1168n = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.D = null;
            actionBarOverlayLayout.f1168n = false;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.D = actionBarOverlayLayout.f1161g.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.E);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.D = actionBarOverlayLayout.f1161g.animate().translationY(-ActionBarOverlayLayout.this.f1161g.getHeight()).setListener(ActionBarOverlayLayout.this.E);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d extends ViewGroup.MarginLayoutParams {
        public d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public d(int i6, int i7) {
            super(i6, i7);
        }

        public d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1159e = 0;
        this.f1171q = new Rect();
        this.f1172r = new Rect();
        this.f1173s = new Rect();
        this.f1174t = new Rect();
        this.f1175u = new Rect();
        this.f1176v = new Rect();
        this.f1177w = new Rect();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.f2938b;
        this.f1178x = windowInsetsCompat;
        this.f1179y = windowInsetsCompat;
        this.f1180z = windowInsetsCompat;
        this.A = windowInsetsCompat;
        this.E = new a();
        this.F = new b();
        this.G = new c();
        v(context);
        this.H = new androidx.core.view.m(this);
    }

    private void A() {
        u();
        this.F.run();
    }

    private boolean B(float f6) {
        this.C.fling(0, 0, 0, (int) f6, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.C.getFinalY() > this.f1161g.getHeight()) {
            return true;
        }
        return false;
    }

    private void p() {
        u();
        this.G.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean q(View view, Rect rect, boolean z6, boolean z7, boolean z8, boolean z9) {
        boolean z10;
        d dVar = (d) view.getLayoutParams();
        if (z6) {
            int i6 = ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
            int i7 = rect.left;
            if (i6 != i7) {
                ((ViewGroup.MarginLayoutParams) dVar).leftMargin = i7;
                z10 = true;
                if (z7) {
                    int i8 = ((ViewGroup.MarginLayoutParams) dVar).topMargin;
                    int i9 = rect.top;
                    if (i8 != i9) {
                        ((ViewGroup.MarginLayoutParams) dVar).topMargin = i9;
                        z10 = true;
                    }
                }
                if (z9) {
                    int i10 = ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
                    int i11 = rect.right;
                    if (i10 != i11) {
                        ((ViewGroup.MarginLayoutParams) dVar).rightMargin = i11;
                        z10 = true;
                    }
                }
                if (z8) {
                    int i12 = ((ViewGroup.MarginLayoutParams) dVar).bottomMargin;
                    int i13 = rect.bottom;
                    if (i12 != i13) {
                        ((ViewGroup.MarginLayoutParams) dVar).bottomMargin = i13;
                        return true;
                    }
                }
                return z10;
            }
        }
        z10 = false;
        if (z7) {
        }
        if (z9) {
        }
        if (z8) {
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private DecorToolbar t(View view) {
        if (view instanceof DecorToolbar) {
            return (DecorToolbar) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void v(Context context) {
        boolean z6;
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(I);
        boolean z7 = false;
        this.f1158b = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f1163i = drawable;
        if (drawable == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        setWillNotDraw(z6);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z7 = true;
        }
        this.f1164j = z7;
        this.C = new OverScroller(context);
    }

    private void x() {
        u();
        postDelayed(this.G, 600L);
    }

    private void y() {
        u();
        postDelayed(this.F, 600L);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void a(Menu menu, MenuPresenter.Callback callback) {
        z();
        this.f1162h.a(menu, callback);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public boolean b() {
        z();
        return this.f1162h.b();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void c() {
        z();
        this.f1162h.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d;
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public boolean d() {
        z();
        return this.f1162h.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i6;
        super.draw(canvas);
        if (this.f1163i != null && !this.f1164j) {
            if (this.f1161g.getVisibility() == 0) {
                i6 = (int) (this.f1161g.getBottom() + this.f1161g.getTranslationY() + 0.5f);
            } else {
                i6 = 0;
            }
            this.f1163i.setBounds(0, i6, getWidth(), this.f1163i.getIntrinsicHeight() + i6);
            this.f1163i.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public boolean e() {
        z();
        return this.f1162h.e();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public boolean f() {
        z();
        return this.f1162h.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public boolean g() {
        z();
        return this.f1162h.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1161g;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.H.a();
    }

    public CharSequence getTitle() {
        z();
        return this.f1162h.getTitle();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void h(int i6) {
        z();
        if (i6 != 2) {
            if (i6 != 5) {
                if (i6 != 109) {
                    return;
                }
                setOverlayMode(true);
                return;
            }
            this.f1162h.v();
            return;
        }
        this.f1162h.u();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void i() {
        z();
        this.f1162h.h();
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void j(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        k(view, i6, i7, i8, i9, i10);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void k(View view, int i6, int i7, int i8, int i9, int i10) {
        if (i10 == 0) {
            onNestedScroll(view, i6, i7, i8, i9);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean l(View view, View view2, int i6, int i7) {
        if (i7 == 0 && onStartNestedScroll(view, view2, i6)) {
            return true;
        }
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void m(View view, View view2, int i6, int i7) {
        if (i7 == 0) {
            onNestedScrollAccepted(view, view2, i6);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void n(View view, int i6) {
        if (i6 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void o(View view, int i6, int i7, int[] iArr, int i8) {
        if (i8 == 0) {
            onNestedPreScroll(view, i6, i7, iArr);
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        z();
        WindowInsetsCompat y6 = WindowInsetsCompat.y(windowInsets, this);
        boolean q6 = q(this.f1161g, new Rect(y6.k(), y6.m(), y6.l(), y6.j()), true, true, false, true);
        ViewCompat.f(this, y6, this.f1171q);
        Rect rect = this.f1171q;
        WindowInsetsCompat o6 = y6.o(rect.left, rect.top, rect.right, rect.bottom);
        this.f1178x = o6;
        boolean z6 = true;
        if (!this.f1179y.equals(o6)) {
            this.f1179y = this.f1178x;
            q6 = true;
        }
        if (!this.f1172r.equals(this.f1171q)) {
            this.f1172r.set(this.f1171q);
        } else {
            z6 = q6;
        }
        if (z6) {
            requestLayout();
        }
        return y6.a().c().b().w();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v(getContext());
        ViewCompat.m0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i11 = ((ViewGroup.MarginLayoutParams) dVar).leftMargin + paddingLeft;
                int i12 = ((ViewGroup.MarginLayoutParams) dVar).topMargin + paddingTop;
                childAt.layout(i11, i12, measuredWidth + i11, measuredHeight + i12);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        boolean z6;
        int measuredHeight;
        z();
        measureChildWithMargins(this.f1161g, i6, 0, i7, 0);
        d dVar = (d) this.f1161g.getLayoutParams();
        int max = Math.max(0, this.f1161g.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
        int max2 = Math.max(0, this.f1161g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f1161g.getMeasuredState());
        if ((ViewCompat.M(this) & 256) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            measuredHeight = this.f1158b;
            if (this.f1166l && this.f1161g.getTabContainer() != null) {
                measuredHeight += this.f1158b;
            }
        } else {
            measuredHeight = this.f1161g.getVisibility() != 8 ? this.f1161g.getMeasuredHeight() : 0;
        }
        this.f1173s.set(this.f1171q);
        WindowInsetsCompat windowInsetsCompat = this.f1178x;
        this.f1180z = windowInsetsCompat;
        if (!this.f1165k && !z6) {
            Rect rect = this.f1173s;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f1180z = windowInsetsCompat.o(0, measuredHeight, 0, 0);
        } else {
            this.f1180z = new WindowInsetsCompat.b(this.f1180z).c(androidx.core.graphics.f.b(windowInsetsCompat.k(), this.f1180z.m() + measuredHeight, this.f1180z.l(), this.f1180z.j())).a();
        }
        q(this.f1160f, this.f1173s, true, true, true, true);
        if (!this.A.equals(this.f1180z)) {
            WindowInsetsCompat windowInsetsCompat2 = this.f1180z;
            this.A = windowInsetsCompat2;
            ViewCompat.g(this.f1160f, windowInsetsCompat2);
        }
        measureChildWithMargins(this.f1160f, i6, 0, i7, 0);
        d dVar2 = (d) this.f1160f.getLayoutParams();
        int max3 = Math.max(max, this.f1160f.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) dVar2).leftMargin + ((ViewGroup.MarginLayoutParams) dVar2).rightMargin);
        int max4 = Math.max(max2, this.f1160f.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) dVar2).topMargin + ((ViewGroup.MarginLayoutParams) dVar2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f1160f.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i6, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i7, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z6) {
        if (this.f1167m && z6) {
            if (B(f7)) {
                p();
            } else {
                A();
            }
            this.f1168n = true;
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        int i10 = this.f1169o + i7;
        this.f1169o = i10;
        setActionBarHideOffset(i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        this.H.b(view, view2, i6);
        this.f1169o = getActionBarHideOffset();
        u();
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.B;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        if ((i6 & 2) != 0 && this.f1161g.getVisibility() == 0) {
            return this.f1167m;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f1167m && !this.f1168n) {
            if (this.f1169o <= this.f1161g.getHeight()) {
                y();
            } else {
                x();
            }
        }
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.B;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i6) {
        boolean z6;
        super.onWindowSystemUiVisibilityChanged(i6);
        z();
        int i7 = this.f1170p ^ i6;
        this.f1170p = i6;
        boolean z7 = false;
        if ((i6 & 4) == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if ((i6 & 256) != 0) {
            z7 = true;
        }
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.B;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.c(!z7);
            if (!z6 && z7) {
                this.B.d();
            } else {
                this.B.a();
            }
        }
        if ((i7 & 256) != 0 && this.B != null) {
            ViewCompat.m0(this);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        this.f1159e = i6;
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.B;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.onWindowVisibilityChanged(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public d generateDefaultLayoutParams() {
        return new d(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public d generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    public void setActionBarHideOffset(int i6) {
        u();
        this.f1161g.setTranslationY(-Math.max(0, Math.min(i6, this.f1161g.getHeight())));
    }

    public void setActionBarVisibilityCallback(ActionBarVisibilityCallback actionBarVisibilityCallback) {
        this.B = actionBarVisibilityCallback;
        if (getWindowToken() != null) {
            this.B.onWindowVisibilityChanged(this.f1159e);
            int i6 = this.f1170p;
            if (i6 != 0) {
                onWindowSystemUiVisibilityChanged(i6);
                ViewCompat.m0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z6) {
        this.f1166l = z6;
    }

    public void setHideOnContentScrollEnabled(boolean z6) {
        if (z6 != this.f1167m) {
            this.f1167m = z6;
            if (!z6) {
                u();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i6) {
        z();
        this.f1162h.setIcon(i6);
    }

    public void setLogo(int i6) {
        z();
        this.f1162h.m(i6);
    }

    public void setOverlayMode(boolean z6) {
        boolean z7;
        this.f1165k = z6;
        if (z6 && getContext().getApplicationInfo().targetSdkVersion < 19) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.f1164j = z7;
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setWindowCallback(Window.Callback callback) {
        z();
        this.f1162h.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setWindowTitle(CharSequence charSequence) {
        z();
        this.f1162h.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void u() {
        removeCallbacks(this.F);
        removeCallbacks(this.G);
        ViewPropertyAnimator viewPropertyAnimator = this.D;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean w() {
        return this.f1165k;
    }

    void z() {
        if (this.f1160f == null) {
            this.f1160f = (ContentFrameLayout) findViewById(c.f.f5499b);
            this.f1161g = (ActionBarContainer) findViewById(c.f.f5500c);
            this.f1162h = t(findViewById(c.f.f5498a));
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new d(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        z();
        this.f1162h.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z6) {
    }

    public void setUiOptions(int i6) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
    }
}
