package androidx.appcompat.widget;

import E0.C0599u;
import E0.InterfaceC0597s;
import E0.InterfaceC0598t;
import E0.L;
import E0.V;
import E0.a0;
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
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.j;
import com.citymarket.nuevaapp.R;
import java.util.WeakHashMap;
import p158k.t;
import p221o.h;
import p253q.H;
import p253q.I;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements H, InterfaceC0597s, InterfaceC0598t {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f11226C = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final a0 f11227D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final Rect f11228E;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C0599u f11229A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final f f11230B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f11233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f11234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I f11235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f11236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11238h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11239i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11240j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11241k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11242l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f11243m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f11244n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f11245o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f11246p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public a0 f11247q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public a0 f11248r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public a0 f11249s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NonNull
    public a0 f11250t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public d f11251u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public OverScroller f11252v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ViewPropertyAnimator f11253w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a f11254x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final b f11255y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final c f11256z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f11253w = null;
            actionBarOverlayLayout.f11240j = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f11253w = null;
            actionBarOverlayLayout.f11240j = false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.q();
            actionBarOverlayLayout.f11253w = actionBarOverlayLayout.f11234d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f11254x);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.q();
            actionBarOverlayLayout.f11253w = actionBarOverlayLayout.f11234d.animate().translationY(-actionBarOverlayLayout.f11234d.getHeight()).setListener(actionBarOverlayLayout.f11254x);
        }
    }

    public interface d {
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

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public static final class f extends View {
        public f(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public final int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    static {
        a0.b bVar = new a0.b();
        p318u0.b bVarB = p318u0.b.b(0, 1, 0, 1);
        a0.f fVar = bVar.f1533a;
        fVar.g(bVarB);
        f11227D = fVar.b();
        f11228E = new Rect();
    }

    public ActionBarOverlayLayout(@NonNull Context context) {
        this(context, null);
    }

    public ActionBarOverlayLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11232b = 0;
        this.f11243m = new Rect();
        this.f11244n = new Rect();
        this.f11245o = new Rect();
        this.f11246p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        a0 a0Var = a0.f1527b;
        this.f11247q = a0Var;
        this.f11248r = a0Var;
        this.f11249s = a0Var;
        this.f11250t = a0Var;
        this.f11254x = new a();
        this.f11255y = new b();
        this.f11256z = new c();
        r(context);
        this.f11229A = new C0599u(this);
        f fVar = new f(context);
        this.f11230B = fVar;
        addView(fVar);
    }

    public static boolean p(@NonNull View view, @NonNull Rect rect, boolean z10) {
        boolean z11;
        e eVar = (e) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        int i11 = rect.left;
        if (i10 != i11) {
            ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i11;
            z11 = true;
        } else {
            z11 = false;
        }
        int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        int i13 = rect.top;
        if (i12 != i13) {
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = i13;
            z11 = true;
        }
        int i14 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        int i15 = rect.right;
        if (i14 != i15) {
            ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i15;
            z11 = true;
        }
        if (z10) {
            int i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i17;
                return true;
            }
        }
        return z11;
    }

    @Override // p253q.H
    public final boolean a() {
        s();
        return this.f11235e.a();
    }

    @Override // p253q.H
    public final void b() {
        s();
        this.f11235e.b();
    }

    @Override // p253q.H
    public final boolean c() {
        s();
        return this.f11235e.c();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // p253q.H
    public final void d(androidx.appcompat.view.menu.f fVar, j.a aVar) {
        s();
        this.f11235e.d(fVar, aVar);
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f11236f != null) {
            if (this.f11234d.getVisibility() == 0) {
                translationY = (int) (this.f11234d.getTranslationY() + this.f11234d.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.f11236f.setBounds(0, translationY, getWidth(), this.f11236f.getIntrinsicHeight() + translationY);
            this.f11236f.draw(canvas);
        }
    }

    @Override // p253q.H
    public final boolean e() {
        s();
        return this.f11235e.e();
    }

    @Override // p253q.H
    public final boolean f() {
        s();
        return this.f11235e.f();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // p253q.H
    public final boolean g() {
        s();
        return this.f11235e.g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f11234d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0599u c0599u = this.f11229A;
        return c0599u.f1612b | c0599u.f1611a;
    }

    public CharSequence getTitle() {
        s();
        return this.f11235e.getTitle();
    }

    @Override // p253q.H
    public final void h(int i10) {
        s();
        if (i10 == 2) {
            this.f11235e.p();
        } else if (i10 == 5) {
            this.f11235e.r();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // p253q.H
    public final void i() {
        s();
        this.f11235e.h();
    }

    @Override // E0.InterfaceC0597s
    public final void j(int i10, View view) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // E0.InterfaceC0598t
    public final void k(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        l(view, i10, i11, i12, i13, i14);
    }

    @Override // E0.InterfaceC0597s
    public final void l(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // E0.InterfaceC0597s
    public final boolean m(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // E0.InterfaceC0597s
    public final void n(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // E0.InterfaceC0597s
    public final void o(View view, int i10, int i11, int[] iArr, int i12) {
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(@NonNull WindowInsets windowInsets) {
        s();
        a0 a0VarG = a0.g(this, windowInsets);
        boolean zP = p(this.f11234d, new Rect(a0VarG.b(), a0VarG.d(), a0VarG.c(), a0VarG.a()), false);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        Rect rect = this.f11243m;
        L.d.b(this, a0VarG, rect);
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        a0.l lVar = a0VarG.f1528a;
        a0 a0VarM = lVar.m(i10, i11, i12, i13);
        this.f11247q = a0VarM;
        boolean z10 = true;
        if (!this.f11248r.equals(a0VarM)) {
            this.f11248r = this.f11247q;
            zP = true;
        }
        Rect rect2 = this.f11244n;
        if (rect2.equals(rect)) {
            z10 = zP;
        } else {
            rect2.set(rect);
        }
        if (z10) {
            requestLayout();
        }
        return lVar.a().f1528a.c().f1528a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r(getContext());
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        L.c.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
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

    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int measuredHeight;
        s();
        measureChildWithMargins(this.f11234d, i10, 0, i11, 0);
        e eVar = (e) this.f11234d.getLayoutParams();
        int iMax = Math.max(0, this.f11234d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f11234d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f11234d.getMeasuredState());
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        boolean z10 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z10) {
            measuredHeight = this.f11231a;
            if (this.f11238h && this.f11234d.getTabContainer() != null) {
                measuredHeight += this.f11231a;
            }
        } else {
            measuredHeight = this.f11234d.getVisibility() != 8 ? this.f11234d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f11243m;
        Rect rect2 = this.f11245o;
        rect2.set(rect);
        this.f11249s = this.f11247q;
        if (this.f11237g || z10) {
            p318u0.b bVarB = p318u0.b.b(this.f11249s.b(), this.f11249s.d() + measuredHeight, this.f11249s.c(), this.f11249s.a());
            a0.f fVar = new a0.b(this.f11249s).f1533a;
            fVar.g(bVarB);
            this.f11249s = fVar.b();
        } else {
            f fVar2 = this.f11230B;
            a0 a0Var = f11227D;
            Rect rect3 = this.f11246p;
            L.d.b(fVar2, a0Var, rect3);
            if (rect3.equals(f11228E)) {
                p318u0.b bVarB2 = p318u0.b.b(this.f11249s.b(), this.f11249s.d() + measuredHeight, this.f11249s.c(), this.f11249s.a());
                a0.f fVar3 = new a0.b(this.f11249s).f1533a;
                fVar3.g(bVarB2);
                this.f11249s = fVar3.b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.f11249s = this.f11249s.f1528a.m(0, measuredHeight, 0, 0);
            }
        }
        p(this.f11233c, rect2, true);
        if (!this.f11250t.equals(this.f11249s)) {
            a0 a0Var2 = this.f11249s;
            this.f11250t = a0Var2;
            ContentFrameLayout contentFrameLayout = this.f11233c;
            WindowInsets windowInsetsF = a0Var2.f();
            if (windowInsetsF != null) {
                WindowInsets windowInsetsA = L.c.a(contentFrameLayout, windowInsetsF);
                if (!windowInsetsA.equals(windowInsetsF)) {
                    a0.g(contentFrameLayout, windowInsetsA);
                }
            }
        }
        measureChildWithMargins(this.f11233c, i10, 0, i11, 0);
        e eVar2 = (e) this.f11233c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f11233c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f11233c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f11233c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f11239i || !z10) {
            return false;
        }
        this.f11252v.fling(0, 0, 0, (int) f11, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f11252v.getFinalY() > this.f11234d.getHeight()) {
            q();
            this.f11256z.run();
        } else {
            q();
            this.f11255y.run();
        }
        this.f11240j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f11241k + i11;
        this.f11241k = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        t tVar;
        h hVar;
        this.f11229A.f1611a = i10;
        this.f11241k = getActionBarHideOffset();
        q();
        d dVar = this.f11251u;
        if (dVar == null || (hVar = (tVar = (t) dVar).f30986s) == null) {
            return;
        }
        hVar.a();
        tVar.f30986s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f11234d.getVisibility() != 0) {
            return false;
        }
        return this.f11239i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f11239i || this.f11240j) {
            return;
        }
        if (this.f11241k <= this.f11234d.getHeight()) {
            q();
            postDelayed(this.f11255y, 600L);
        } else {
            q();
            postDelayed(this.f11256z, 600L);
        }
    }

    @Override // android.view.View
    @Deprecated
    public final void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        s();
        int i11 = this.f11242l ^ i10;
        this.f11242l = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & 256) != 0;
        d dVar = this.f11251u;
        if (dVar != null) {
            t tVar = (t) dVar;
            tVar.f30982o = !z11;
            if (z10 || !z11) {
                if (tVar.f30983p) {
                    tVar.f30983p = false;
                    tVar.x(true);
                }
            } else if (!tVar.f30983p) {
                tVar.f30983p = true;
                tVar.x(true);
            }
        }
        if ((i11 & 256) == 0 || this.f11251u == null) {
            return;
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        L.c.c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f11232b = i10;
        d dVar = this.f11251u;
        if (dVar != null) {
            ((t) dVar).f30981n = i10;
        }
    }

    public final void q() {
        removeCallbacks(this.f11255y);
        removeCallbacks(this.f11256z);
        ViewPropertyAnimator viewPropertyAnimator = this.f11253w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void r(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f11226C);
        this.f11231a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f11236f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f11252v = new OverScroller(context);
    }

    public final void s() {
        I wrapper;
        if (this.f11233c == null) {
            this.f11233c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f11234d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof I) {
                wrapper = (I) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f11235e = wrapper;
        }
    }

    public void setActionBarHideOffset(int i10) {
        q();
        this.f11234d.setTranslationY(-Math.max(0, Math.min(i10, this.f11234d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f11251u = dVar;
        if (getWindowToken() != null) {
            ((t) this.f11251u).f30981n = this.f11232b;
            int i10 = this.f11242l;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                L.c.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f11238h = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f11239i) {
            this.f11239i = z10;
            if (z10) {
                return;
            }
            q();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        s();
        this.f11235e.setIcon(i10);
    }

    public void setIcon(Drawable drawable) {
        s();
        this.f11235e.setIcon(drawable);
    }

    public void setLogo(int i10) {
        s();
        this.f11235e.l(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f11237g = z10;
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // p253q.H
    public void setWindowCallback(Window.Callback callback) {
        s();
        this.f11235e.setWindowCallback(callback);
    }

    @Override // p253q.H
    public void setWindowTitle(CharSequence charSequence) {
        s();
        this.f11235e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
