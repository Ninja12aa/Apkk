package androidx.appcompat.widget;

import J4.c;
import O2.AbstractC0192d7;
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
import com.github.dart_lang.jni.R;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f0.C0929b;
import java.lang.reflect.Field;
import n.C1411b;
import n.C1417e;
import n.C1419f;
import n.D0;
import n.H;
import n.InterfaceC1415d;
import n.RunnableC1413c;
import n0.AbstractC1452H;
import n0.AbstractC1471s;
import n0.C1447C;
import n0.C1448D;
import n0.C1449E;
import n0.C1450F;
import n0.C1451G;
import n0.InterfaceC1460g;
import n0.InterfaceC1461h;
import n0.P;
import n0.T;
import n0.r;
import n0.z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC1460g, InterfaceC1461h {

    /* renamed from: v0, reason: collision with root package name */
    public static final int[] f5604v0 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* renamed from: w0, reason: collision with root package name */
    public static final T f5605w0;

    /* renamed from: x0, reason: collision with root package name */
    public static final Rect f5606x0;

    /* renamed from: H, reason: collision with root package name */
    public int f5607H;

    /* renamed from: L, reason: collision with root package name */
    public ContentFrameLayout f5608L;

    /* renamed from: M, reason: collision with root package name */
    public ActionBarContainer f5609M;

    /* renamed from: Q, reason: collision with root package name */
    public H f5610Q;

    /* renamed from: a0, reason: collision with root package name */
    public Drawable f5611a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f5612b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f5613c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f5614d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f5615e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f5616f0;

    /* renamed from: g0, reason: collision with root package name */
    public final Rect f5617g0;
    public final Rect h0;

    /* renamed from: i0, reason: collision with root package name */
    public final Rect f5618i0;

    /* renamed from: j0, reason: collision with root package name */
    public final Rect f5619j0;

    /* renamed from: k0, reason: collision with root package name */
    public T f5620k0;

    /* renamed from: l0, reason: collision with root package name */
    public T f5621l0;

    /* renamed from: m0, reason: collision with root package name */
    public T f5622m0;

    /* renamed from: n0, reason: collision with root package name */
    public T f5623n0;

    /* renamed from: o0, reason: collision with root package name */
    public OverScroller f5624o0;

    /* renamed from: p0, reason: collision with root package name */
    public ViewPropertyAnimator f5625p0;

    /* renamed from: q0, reason: collision with root package name */
    public final C1411b f5626q0;

    /* renamed from: r0, reason: collision with root package name */
    public final RunnableC1413c f5627r0;

    /* renamed from: s0, reason: collision with root package name */
    public final RunnableC1413c f5628s0;
    public final c t0;

    /* renamed from: u0, reason: collision with root package name */
    public final C1419f f5629u0;

    static {
        AbstractC1452H c1447c;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            c1447c = new C1451G();
        } else if (i6 >= 31) {
            c1447c = new C1450F();
        } else if (i6 >= 30) {
            c1447c = new C1449E();
        } else if (i6 >= 29) {
            c1447c = new C1448D();
        } else {
            c1447c = new C1447C();
        }
        c1447c.d(C0929b.a(0, 1, 0, 1));
        f5605w0 = c1447c.b();
        f5606x0 = new Rect();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14, types: [n.f, android.view.View] */
    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5617g0 = new Rect();
        this.h0 = new Rect();
        this.f5618i0 = new Rect();
        this.f5619j0 = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        T t6 = T.f12061b;
        this.f5620k0 = t6;
        this.f5621l0 = t6;
        this.f5622m0 = t6;
        this.f5623n0 = t6;
        this.f5626q0 = new C1411b(this);
        this.f5627r0 = new RunnableC1413c(this, 0);
        this.f5628s0 = new RunnableC1413c(this, 1);
        i(context);
        this.t0 = new c();
        ?? view = new View(context);
        view.setWillNotDraw(true);
        this.f5629u0 = view;
        addView(view);
    }

    public static boolean g(View view, Rect rect, boolean z3) {
        boolean z4;
        C1417e c1417e = (C1417e) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) c1417e).leftMargin;
        int i7 = rect.left;
        if (i6 != i7) {
            ((ViewGroup.MarginLayoutParams) c1417e).leftMargin = i7;
            z4 = true;
        } else {
            z4 = false;
        }
        int i8 = ((ViewGroup.MarginLayoutParams) c1417e).topMargin;
        int i9 = rect.top;
        if (i8 != i9) {
            ((ViewGroup.MarginLayoutParams) c1417e).topMargin = i9;
            z4 = true;
        }
        int i10 = ((ViewGroup.MarginLayoutParams) c1417e).rightMargin;
        int i11 = rect.right;
        if (i10 != i11) {
            ((ViewGroup.MarginLayoutParams) c1417e).rightMargin = i11;
            z4 = true;
        }
        if (z3) {
            int i12 = ((ViewGroup.MarginLayoutParams) c1417e).bottomMargin;
            int i13 = rect.bottom;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) c1417e).bottomMargin = i13;
                return true;
            }
        }
        return z4;
    }

    @Override // n0.InterfaceC1460g
    public final void a(View view, View view2, int i6, int i7) {
        if (i7 == 0) {
            onNestedScrollAccepted(view, view2, i6);
        }
    }

    @Override // n0.InterfaceC1460g
    public final void b(ViewGroup viewGroup, int i6, int i7, int i8, int i9, int i10) {
        if (i10 == 0) {
            onNestedScroll(viewGroup, i6, i7, i8, i9);
        }
    }

    @Override // n0.InterfaceC1460g
    public final void c(View view, int i6) {
        if (i6 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1417e;
    }

    @Override // n0.InterfaceC1461h
    public final void d(ViewGroup viewGroup, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        b(viewGroup, i6, i7, i8, i9, i10);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i6;
        super.draw(canvas);
        if (this.f5611a0 != null) {
            if (this.f5609M.getVisibility() == 0) {
                i6 = (int) (this.f5609M.getTranslationY() + this.f5609M.getBottom() + 0.5f);
            } else {
                i6 = 0;
            }
            this.f5611a0.setBounds(0, i6, getWidth(), this.f5611a0.getIntrinsicHeight() + i6);
            this.f5611a0.draw(canvas);
        }
    }

    @Override // n0.InterfaceC1460g
    public final boolean f(View view, View view2, int i6, int i7) {
        if (i7 == 0 && onStartNestedScroll(view, view2, i6)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f5609M;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        c cVar = this.t0;
        return cVar.f1585c | cVar.f1584b;
    }

    public CharSequence getTitle() {
        j();
        return ((D0) this.f5610Q).f11809a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.f5627r0);
        removeCallbacks(this.f5628s0);
        ViewPropertyAnimator viewPropertyAnimator = this.f5625p0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f5604v0);
        boolean z3 = false;
        this.f5607H = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f5611a0 = drawable;
        if (drawable == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        obtainStyledAttributes.recycle();
        this.f5624o0 = new OverScroller(context);
    }

    public final void j() {
        H wrapper;
        if (this.f5608L == null) {
            this.f5608L = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f5609M = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof H) {
                wrapper = (H) findViewById;
            } else if (findViewById instanceof Toolbar) {
                wrapper = ((Toolbar) findViewById).getWrapper();
            } else {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
            }
            this.f5610Q = wrapper;
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        j();
        T c6 = T.c(this, windowInsets);
        P p6 = c6.f12062a;
        boolean g6 = g(this.f5609M, new Rect(p6.i().f7367a, p6.i().f7368b, p6.i().f7369c, p6.i().f7370d), false);
        Field field = z.f12105a;
        Rect rect = this.f5617g0;
        AbstractC1471s.a(this, c6, rect);
        T k6 = p6.k(rect.left, rect.top, rect.right, rect.bottom);
        this.f5620k0 = k6;
        boolean z3 = true;
        if (!this.f5621l0.equals(k6)) {
            this.f5621l0 = this.f5620k0;
            g6 = true;
        }
        Rect rect2 = this.h0;
        if (!rect2.equals(rect)) {
            rect2.set(rect);
        } else {
            z3 = g6;
        }
        if (z3) {
            requestLayout();
        }
        return p6.a().f12062a.c().f12062a.b().b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        Field field = z.f12105a;
        r.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C1417e c1417e = (C1417e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i11 = ((ViewGroup.MarginLayoutParams) c1417e).leftMargin + paddingLeft;
                int i12 = ((ViewGroup.MarginLayoutParams) c1417e).topMargin + paddingTop;
                childAt.layout(i11, i12, measuredWidth + i11, measuredHeight + i12);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0120  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i6, int i7) {
        boolean z3;
        int measuredHeight;
        AbstractC1452H c1447c;
        j();
        measureChildWithMargins(this.f5609M, i6, 0, i7, 0);
        C1417e c1417e = (C1417e) this.f5609M.getLayoutParams();
        int max = Math.max(0, this.f5609M.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1417e).leftMargin + ((ViewGroup.MarginLayoutParams) c1417e).rightMargin);
        int max2 = Math.max(0, this.f5609M.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1417e).topMargin + ((ViewGroup.MarginLayoutParams) c1417e).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f5609M.getMeasuredState());
        Field field = z.f12105a;
        if ((getWindowSystemUiVisibility() & RecognitionOptions.QR_CODE) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            measuredHeight = this.f5607H;
            if (this.f5613c0 && this.f5609M.getTabContainer() != null) {
                measuredHeight += this.f5607H;
            }
        } else {
            measuredHeight = this.f5609M.getVisibility() != 8 ? this.f5609M.getMeasuredHeight() : 0;
        }
        Rect rect = this.f5617g0;
        Rect rect2 = this.f5618i0;
        rect2.set(rect);
        this.f5622m0 = this.f5620k0;
        if (!this.f5612b0 && !z3) {
            C1419f c1419f = this.f5629u0;
            T t6 = f5605w0;
            Rect rect3 = this.f5619j0;
            AbstractC1471s.a(c1419f, t6, rect3);
            if (!rect3.equals(f5606x0)) {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.f5622m0 = this.f5622m0.f12062a.k(0, measuredHeight, 0, 0);
                g(this.f5608L, rect2, true);
                if (!this.f5623n0.equals(this.f5622m0)) {
                    T t7 = this.f5622m0;
                    this.f5623n0 = t7;
                    z.a(this.f5608L, t7);
                }
                measureChildWithMargins(this.f5608L, i6, 0, i7, 0);
                C1417e c1417e2 = (C1417e) this.f5608L.getLayoutParams();
                int max3 = Math.max(max, this.f5608L.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1417e2).leftMargin + ((ViewGroup.MarginLayoutParams) c1417e2).rightMargin);
                int max4 = Math.max(max2, this.f5608L.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1417e2).topMargin + ((ViewGroup.MarginLayoutParams) c1417e2).bottomMargin);
                int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f5608L.getMeasuredState());
                setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i6, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i7, combineMeasuredStates2 << 16));
            }
        }
        C0929b a6 = C0929b.a(this.f5622m0.f12062a.i().f7367a, this.f5622m0.f12062a.i().f7368b + measuredHeight, this.f5622m0.f12062a.i().f7369c, this.f5622m0.f12062a.i().f7370d);
        T t8 = this.f5622m0;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 34) {
            c1447c = new C1451G(t8);
        } else if (i8 >= 31) {
            c1447c = new C1450F(t8);
        } else if (i8 >= 30) {
            c1447c = new C1449E(t8);
        } else if (i8 >= 29) {
            c1447c = new C1448D(t8);
        } else {
            c1447c = new C1447C(t8);
        }
        c1447c.d(a6);
        this.f5622m0 = c1447c.b();
        g(this.f5608L, rect2, true);
        if (!this.f5623n0.equals(this.f5622m0)) {
        }
        measureChildWithMargins(this.f5608L, i6, 0, i7, 0);
        C1417e c1417e22 = (C1417e) this.f5608L.getLayoutParams();
        int max32 = Math.max(max, this.f5608L.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1417e22).leftMargin + ((ViewGroup.MarginLayoutParams) c1417e22).rightMargin);
        int max42 = Math.max(max2, this.f5608L.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1417e22).topMargin + ((ViewGroup.MarginLayoutParams) c1417e22).bottomMargin);
        int combineMeasuredStates22 = View.combineMeasuredStates(combineMeasuredStates, this.f5608L.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max32, getSuggestedMinimumWidth()), i6, combineMeasuredStates22), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max42, getSuggestedMinimumHeight()), i7, combineMeasuredStates22 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f6, boolean z3) {
        if (this.f5614d0 && z3) {
            this.f5624o0.fling(0, 0, 0, (int) f6, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
            if (this.f5624o0.getFinalY() > this.f5609M.getHeight()) {
                h();
                this.f5628s0.run();
            } else {
                h();
                this.f5627r0.run();
            }
            this.f5615e0 = true;
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f6) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        int i10 = this.f5616f0 + i7;
        this.f5616f0 = i10;
        setActionBarHideOffset(i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i6) {
        this.t0.f1584b = i6;
        this.f5616f0 = getActionBarHideOffset();
        h();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i6) {
        if ((i6 & 2) != 0 && this.f5609M.getVisibility() == 0) {
            return this.f5614d0;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (this.f5614d0 && !this.f5615e0) {
            if (this.f5616f0 <= this.f5609M.getHeight()) {
                h();
                postDelayed(this.f5627r0, 600L);
            } else {
                h();
                postDelayed(this.f5628s0, 600L);
            }
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i6) {
        super.onWindowSystemUiVisibilityChanged(i6);
        j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
    }

    public void setActionBarHideOffset(int i6) {
        h();
        this.f5609M.setTranslationY(-Math.max(0, Math.min(i6, this.f5609M.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC1415d interfaceC1415d) {
        if (getWindowToken() == null) {
        } else {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z3) {
        this.f5613c0 = z3;
    }

    public void setHideOnContentScrollEnabled(boolean z3) {
        if (z3 != this.f5614d0) {
            this.f5614d0 = z3;
            if (!z3) {
                h();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i6) {
        j();
        D0 d02 = (D0) this.f5610Q;
        d02.f11812d = i6 != 0 ? AbstractC0192d7.b(d02.f11809a.getContext(), i6) : null;
        d02.c();
    }

    public void setLogo(int i6) {
        Drawable drawable;
        j();
        D0 d02 = (D0) this.f5610Q;
        if (i6 != 0) {
            drawable = AbstractC0192d7.b(d02.f11809a.getContext(), i6);
        } else {
            drawable = null;
        }
        d02.f11813e = drawable;
        d02.c();
    }

    public void setOverlayMode(boolean z3) {
        this.f5612b0 = z3;
    }

    public void setWindowCallback(Window.Callback callback) {
        j();
        ((D0) this.f5610Q).f11818k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        j();
        D0 d02 = (D0) this.f5610Q;
        if (!d02.f11815g) {
            Toolbar toolbar = d02.f11809a;
            d02.f11816h = charSequence;
            if ((d02.f11810b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (d02.f11815g) {
                    z.f(toolbar.getRootView(), charSequence);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        j();
        D0 d02 = (D0) this.f5610Q;
        d02.f11812d = drawable;
        d02.c();
    }

    public void setShowingForActionMode(boolean z3) {
    }

    public void setUiOptions(int i6) {
    }

    @Override // n0.InterfaceC1460g
    public final void e(int i6, int i7, int i8, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
    }
}
