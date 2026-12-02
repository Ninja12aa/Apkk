package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.accessibility.p;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.m;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t2.j;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.AttachedBehavior {
    private static final int B = j.f14863c;
    private Behavior A;

    /* renamed from: b, reason: collision with root package name */
    private int f9002b;

    /* renamed from: e, reason: collision with root package name */
    private int f9003e;

    /* renamed from: f, reason: collision with root package name */
    private int f9004f;

    /* renamed from: g, reason: collision with root package name */
    private int f9005g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9006h;

    /* renamed from: i, reason: collision with root package name */
    private int f9007i;

    /* renamed from: j, reason: collision with root package name */
    private WindowInsetsCompat f9008j;

    /* renamed from: k, reason: collision with root package name */
    private List f9009k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f9010l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f9011m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f9012n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f9013o;

    /* renamed from: p, reason: collision with root package name */
    private int f9014p;

    /* renamed from: q, reason: collision with root package name */
    private WeakReference f9015q;

    /* renamed from: r, reason: collision with root package name */
    private final ColorStateList f9016r;

    /* renamed from: s, reason: collision with root package name */
    private ValueAnimator f9017s;

    /* renamed from: t, reason: collision with root package name */
    private ValueAnimator.AnimatorUpdateListener f9018t;

    /* renamed from: u, reason: collision with root package name */
    private final List f9019u;

    /* renamed from: v, reason: collision with root package name */
    private final long f9020v;

    /* renamed from: w, reason: collision with root package name */
    private final TimeInterpolator f9021w;

    /* renamed from: x, reason: collision with root package name */
    private int[] f9022x;

    /* renamed from: y, reason: collision with root package name */
    private Drawable f9023y;

    /* renamed from: z, reason: collision with root package name */
    private final float f9024z;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends e {

        /* renamed from: k, reason: collision with root package name */
        private int f9025k;

        /* renamed from: l, reason: collision with root package name */
        private int f9026l;

        /* renamed from: m, reason: collision with root package name */
        private ValueAnimator f9027m;

        /* renamed from: n, reason: collision with root package name */
        private SavedState f9028n;

        /* renamed from: o, reason: collision with root package name */
        private WeakReference f9029o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f9030p;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f9036a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f9037b;

            a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f9036a = coordinatorLayout;
                this.f9037b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.P(this.f9036a, this.f9037b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class b extends androidx.core.view.a {
            b() {
            }

            @Override // androidx.core.view.a
            public void g(View view, p pVar) {
                super.g(view, pVar);
                pVar.t0(BaseBehavior.this.f9030p);
                pVar.b0(ScrollView.class.getName());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class c implements AccessibilityViewCommand {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f9040a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f9041b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ View f9042c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f9043d;

            c(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i6) {
                this.f9040a = coordinatorLayout;
                this.f9041b = appBarLayout;
                this.f9042c = view;
                this.f9043d = i6;
            }

            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            public boolean a(View view, AccessibilityViewCommand.a aVar) {
                BaseBehavior.this.q(this.f9040a, this.f9041b, this.f9042c, 0, this.f9043d, new int[]{0, 0}, 1);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class d implements AccessibilityViewCommand {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ AppBarLayout f9045a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f9046b;

            d(AppBarLayout appBarLayout, boolean z6) {
                this.f9045a = appBarLayout;
                this.f9046b = z6;
            }

            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            public boolean a(View view, AccessibilityViewCommand.a aVar) {
                this.f9045a.setExpanded(this.f9046b);
                return true;
            }
        }

        public BaseBehavior() {
        }

        private void A0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            View i02;
            ViewCompat.j0(coordinatorLayout, p.a.f3002q.b());
            ViewCompat.j0(coordinatorLayout, p.a.f3003r.b());
            if (appBarLayout.getTotalScrollRange() == 0 || (i02 = i0(coordinatorLayout)) == null || !d0(appBarLayout)) {
                return;
            }
            if (!ViewCompat.O(coordinatorLayout)) {
                ViewCompat.p0(coordinatorLayout, new b());
            }
            this.f9030p = V(coordinatorLayout, appBarLayout, i02);
        }

        private void B0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i6, int i7, boolean z6) {
            View g02 = g0(appBarLayout, i6);
            boolean z7 = false;
            if (g02 != null) {
                int c7 = ((LayoutParams) g02.getLayoutParams()).c();
                if ((c7 & 1) != 0) {
                    int C = ViewCompat.C(g02);
                    if (i7 <= 0 || (c7 & 12) == 0 ? !((c7 & 2) == 0 || (-i6) < (g02.getBottom() - C) - appBarLayout.getTopInset()) : (-i6) >= (g02.getBottom() - C) - appBarLayout.getTopInset()) {
                        z7 = true;
                    }
                }
            }
            if (appBarLayout.n()) {
                z7 = appBarLayout.x(f0(coordinatorLayout));
            }
            boolean u6 = appBarLayout.u(z7);
            if (!z6 && (!u6 || !y0(coordinatorLayout, appBarLayout))) {
                return;
            }
            appBarLayout.jumpDrawablesToCurrentState();
        }

        public static /* synthetic */ boolean R(BaseBehavior baseBehavior, View view, AppBarLayout appBarLayout, View view2, KeyEvent keyEvent) {
            baseBehavior.e0(keyEvent, view, appBarLayout);
            return false;
        }

        public static /* synthetic */ boolean S(BaseBehavior baseBehavior, View view, AppBarLayout appBarLayout, View view2, int i6, KeyEvent keyEvent) {
            baseBehavior.e0(keyEvent, view, appBarLayout);
            return false;
        }

        private boolean V(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view) {
            boolean z6 = false;
            if (M() != (-appBarLayout.getTotalScrollRange())) {
                W(coordinatorLayout, appBarLayout, p.a.f3002q, false);
                z6 = true;
            }
            if (M() != 0) {
                if (view.canScrollVertically(-1)) {
                    int i6 = -appBarLayout.getDownNestedPreScrollRange();
                    if (i6 != 0) {
                        ViewCompat.l0(coordinatorLayout, p.a.f3003r, null, new c(coordinatorLayout, appBarLayout, view, i6));
                        return true;
                    }
                } else {
                    W(coordinatorLayout, appBarLayout, p.a.f3003r, true);
                    return true;
                }
            }
            return z6;
        }

        private void W(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, p.a aVar, boolean z6) {
            ViewCompat.l0(coordinatorLayout, aVar, null, new d(appBarLayout, z6));
        }

        private void X(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i6, float f6) {
            int height;
            int abs = Math.abs(M() - i6);
            float abs2 = Math.abs(f6);
            if (abs2 > 0.0f) {
                height = Math.round((abs / abs2) * 1000.0f) * 3;
            } else {
                height = (int) (((abs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            }
            Y(coordinatorLayout, appBarLayout, i6, height);
        }

        private void Y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i6, int i7) {
            int M = M();
            if (M == i6) {
                ValueAnimator valueAnimator = this.f9027m;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f9027m.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f9027m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f9027m = valueAnimator3;
                valueAnimator3.setInterpolator(u2.a.f15241e);
                this.f9027m.addUpdateListener(new a(coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f9027m.setDuration(Math.min(i7, 600));
            this.f9027m.setIntValues(M, i6);
            this.f9027m.start();
        }

        private int Z(int i6, int i7, int i8) {
            if (i6 < (i7 + i8) / 2) {
                return i7;
            }
            return i8;
        }

        private boolean b0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view) {
            if (appBarLayout.j() && coordinatorLayout.getHeight() - view.getHeight() <= appBarLayout.getHeight()) {
                return true;
            }
            return false;
        }

        private static boolean c0(int i6, int i7) {
            if ((i6 & i7) == i7) {
                return true;
            }
            return false;
        }

        private boolean d0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                if (((LayoutParams) appBarLayout.getChildAt(i6).getLayoutParams()).f9048a != 0) {
                    return true;
                }
            }
            return false;
        }

        private void e0(KeyEvent keyEvent, View view, AppBarLayout appBarLayout) {
            if (keyEvent.getAction() == 0 || keyEvent.getAction() == 1) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 19 && keyCode != 280 && keyCode != 92) {
                    if ((keyCode == 20 || keyCode == 281 || keyCode == 93) && view.getScrollY() > 0) {
                        appBarLayout.setExpanded(false);
                        return;
                    }
                    return;
                }
                if (view.getScrollY() < view.getMeasuredHeight() * 0.1d) {
                    appBarLayout.setExpanded(true);
                }
            }
        }

        private View f0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = coordinatorLayout.getChildAt(i6);
                if ((childAt instanceof NestedScrollingChild) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View g0(AppBarLayout appBarLayout, int i6) {
            int abs = Math.abs(i6);
            int childCount = appBarLayout.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = appBarLayout.getChildAt(i7);
                if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int h0(AppBarLayout appBarLayout, int i6) {
            int childCount = appBarLayout.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = appBarLayout.getChildAt(i7);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (c0(layoutParams.c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    bottom += ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                }
                int i8 = -i6;
                if (top <= i8 && bottom >= i8) {
                    return i7;
                }
            }
            return -1;
        }

        private View i0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = coordinatorLayout.getChildAt(i6);
                if (((CoordinatorLayout.d) childAt.getLayoutParams()).f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        private int l0(AppBarLayout appBarLayout, int i6) {
            int abs = Math.abs(i6);
            int childCount = appBarLayout.getChildCount();
            int i7 = 0;
            int i8 = 0;
            while (true) {
                if (i8 >= childCount) {
                    break;
                }
                View childAt = appBarLayout.getChildAt(i8);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator d6 = layoutParams.d();
                if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                    if (d6 != null) {
                        int c7 = layoutParams.c();
                        if ((c7 & 1) != 0) {
                            i7 = childAt.getHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                            if ((c7 & 2) != 0) {
                                i7 -= ViewCompat.C(childAt);
                            }
                        }
                        if (ViewCompat.y(childAt)) {
                            i7 -= appBarLayout.getTopInset();
                        }
                        if (i7 > 0) {
                            float f6 = i7;
                            return Integer.signum(i6) * (childAt.getTop() + Math.round(f6 * d6.getInterpolation((abs - childAt.getTop()) / f6)));
                        }
                    }
                } else {
                    i8++;
                }
            }
            return i6;
        }

        private boolean y0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            List t6 = coordinatorLayout.t(appBarLayout);
            int size = t6.size();
            for (int i6 = 0; i6 < size; i6++) {
                CoordinatorLayout.b f6 = ((CoordinatorLayout.d) ((View) t6.get(i6)).getLayoutParams()).f();
                if (f6 instanceof ScrollingViewBehavior) {
                    if (((ScrollingViewBehavior) f6).K() == 0) {
                        return false;
                    }
                    return true;
                }
            }
            return false;
        }

        private void z0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int topInset = appBarLayout.getTopInset() + appBarLayout.getPaddingTop();
            int M = M() - topInset;
            int h02 = h0(appBarLayout, M);
            if (h02 >= 0) {
                View childAt = appBarLayout.getChildAt(h02);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int c7 = layoutParams.c();
                if ((c7 & 17) == 17) {
                    int i6 = -childAt.getTop();
                    int i7 = -childAt.getBottom();
                    if (h02 == 0 && ViewCompat.y(appBarLayout) && ViewCompat.y(childAt)) {
                        i6 -= appBarLayout.getTopInset();
                    }
                    if (c0(c7, 2)) {
                        i7 += ViewCompat.C(childAt);
                    } else if (c0(c7, 5)) {
                        int C = ViewCompat.C(childAt) + i7;
                        if (M < C) {
                            i6 = C;
                        } else {
                            i7 = C;
                        }
                    }
                    if (c0(c7, 32)) {
                        i6 += ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        i7 -= ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    }
                    X(coordinatorLayout, appBarLayout, q.a.b(Z(M, i7, i6) + topInset, -appBarLayout.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        @Override // com.google.android.material.appbar.e
        int M() {
            return E() + this.f9025k;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.e
        /* renamed from: a0, reason: merged with bridge method [inline-methods] */
        public boolean H(AppBarLayout appBarLayout) {
            WeakReference weakReference = this.f9029o;
            if (weakReference == null) {
                return true;
            }
            View view = (View) weakReference.get();
            if (view != null && view.isShown() && !view.canScrollVertically(-1)) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.e
        /* renamed from: j0, reason: merged with bridge method [inline-methods] */
        public int K(AppBarLayout appBarLayout) {
            return -appBarLayout.getDownNestedScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.e
        /* renamed from: k0, reason: merged with bridge method [inline-methods] */
        public int L(AppBarLayout appBarLayout) {
            return appBarLayout.getTotalScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.e
        /* renamed from: m0, reason: merged with bridge method [inline-methods] */
        public void N(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            z0(coordinatorLayout, appBarLayout);
            if (appBarLayout.n()) {
                appBarLayout.u(appBarLayout.x(f0(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.g, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        /* renamed from: n0, reason: merged with bridge method [inline-methods] */
        public boolean l(CoordinatorLayout coordinatorLayout, final AppBarLayout appBarLayout, int i6) {
            boolean z6;
            int round;
            boolean l6 = super.l(coordinatorLayout, appBarLayout, i6);
            int pendingAction = appBarLayout.getPendingAction();
            SavedState savedState = this.f9028n;
            if (savedState != null && (pendingAction & 8) == 0) {
                if (savedState.f9031f) {
                    P(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
                } else if (savedState.f9032g) {
                    P(coordinatorLayout, appBarLayout, 0);
                } else {
                    View childAt = appBarLayout.getChildAt(savedState.f9033h);
                    int i7 = -childAt.getBottom();
                    if (this.f9028n.f9035j) {
                        round = ViewCompat.C(childAt) + appBarLayout.getTopInset();
                    } else {
                        round = Math.round(childAt.getHeight() * this.f9028n.f9034i);
                    }
                    P(coordinatorLayout, appBarLayout, i7 + round);
                }
            } else if (pendingAction != 0) {
                if ((pendingAction & 4) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((pendingAction & 2) != 0) {
                    int i8 = -appBarLayout.getUpNestedPreScrollRange();
                    if (z6) {
                        X(coordinatorLayout, appBarLayout, i8, 0.0f);
                    } else {
                        P(coordinatorLayout, appBarLayout, i8);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z6) {
                        X(coordinatorLayout, appBarLayout, 0, 0.0f);
                    } else {
                        P(coordinatorLayout, appBarLayout, 0);
                    }
                }
            }
            appBarLayout.q();
            this.f9028n = null;
            G(q.a.b(E(), -appBarLayout.getTotalScrollRange(), 0));
            B0(coordinatorLayout, appBarLayout, E(), 0, true);
            appBarLayout.o(E());
            A0(coordinatorLayout, appBarLayout);
            final View f02 = f0(coordinatorLayout);
            if (f02 != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    f02.addOnUnhandledKeyEventListener(new View.OnUnhandledKeyEventListener() { // from class: com.google.android.material.appbar.c
                        @Override // android.view.View.OnUnhandledKeyEventListener
                        public final boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent) {
                            return AppBarLayout.BaseBehavior.R(AppBarLayout.BaseBehavior.this, f02, appBarLayout, view, keyEvent);
                        }
                    });
                    return l6;
                }
                f02.setOnKeyListener(new View.OnKeyListener() { // from class: com.google.android.material.appbar.d
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
                        return AppBarLayout.BaseBehavior.S(AppBarLayout.BaseBehavior.this, f02, appBarLayout, view, i9, keyEvent);
                    }
                });
            }
            return l6;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        /* renamed from: o0, reason: merged with bridge method [inline-methods] */
        public boolean m(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i6, int i7, int i8, int i9) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.d) appBarLayout.getLayoutParams())).height == -2) {
                coordinatorLayout.K(appBarLayout, i6, i7, View.MeasureSpec.makeMeasureSpec(0, 0), i9);
                return true;
            }
            return super.m(coordinatorLayout, appBarLayout, i6, i7, i8, i9);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        /* renamed from: p0, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i6, int i7, int[] iArr, int i8) {
            AppBarLayout appBarLayout2;
            int i9;
            int i10;
            if (i7 != 0) {
                if (i7 < 0) {
                    i9 = -appBarLayout.getTotalScrollRange();
                    i10 = appBarLayout.getDownNestedPreScrollRange() + i9;
                } else {
                    i9 = -appBarLayout.getUpNestedPreScrollRange();
                    i10 = 0;
                }
                int i11 = i9;
                int i12 = i10;
                if (i11 != i12) {
                    appBarLayout2 = appBarLayout;
                    iArr[1] = O(coordinatorLayout, appBarLayout2, i7, i11, i12);
                    if (!appBarLayout2.n()) {
                        appBarLayout2.u(appBarLayout2.x(view));
                        return;
                    }
                    return;
                }
            }
            appBarLayout2 = appBarLayout;
            if (!appBarLayout2.n()) {
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        /* renamed from: q0, reason: merged with bridge method [inline-methods] */
        public void t(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout2;
            int i11;
            if (i9 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                appBarLayout2 = appBarLayout;
                i11 = i9;
                iArr[1] = O(coordinatorLayout2, appBarLayout2, i11, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
                appBarLayout2 = appBarLayout;
                i11 = i9;
            }
            if (i11 == 0) {
                A0(coordinatorLayout2, appBarLayout2);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        /* renamed from: r0, reason: merged with bridge method [inline-methods] */
        public void x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                v0((SavedState) parcelable, true);
                super.x(coordinatorLayout, appBarLayout, this.f9028n.a());
            } else {
                super.x(coordinatorLayout, appBarLayout, parcelable);
                this.f9028n = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        /* renamed from: s0, reason: merged with bridge method [inline-methods] */
        public Parcelable y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            Parcelable y6 = super.y(coordinatorLayout, appBarLayout);
            SavedState w02 = w0(y6, appBarLayout);
            if (w02 == null) {
                return y6;
            }
            return w02;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        /* renamed from: t0, reason: merged with bridge method [inline-methods] */
        public boolean A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i6, int i7) {
            boolean z6;
            ValueAnimator valueAnimator;
            if ((i6 & 2) != 0 && (appBarLayout.n() || b0(coordinatorLayout, appBarLayout, view))) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6 && (valueAnimator = this.f9027m) != null) {
                valueAnimator.cancel();
            }
            this.f9029o = null;
            this.f9026l = i7;
            return z6;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        /* renamed from: u0, reason: merged with bridge method [inline-methods] */
        public void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i6) {
            if (this.f9026l == 0 || i6 == 1) {
                z0(coordinatorLayout, appBarLayout);
                if (appBarLayout.n()) {
                    appBarLayout.u(appBarLayout.x(view));
                }
            }
            this.f9029o = new WeakReference(view);
        }

        void v0(SavedState savedState, boolean z6) {
            if (this.f9028n != null && !z6) {
                return;
            }
            this.f9028n = savedState;
        }

        SavedState w0(Parcelable parcelable, AppBarLayout appBarLayout) {
            boolean z6;
            boolean z7;
            int E = E();
            int childCount = appBarLayout.getChildCount();
            boolean z8 = false;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = appBarLayout.getChildAt(i6);
                int bottom = childAt.getBottom() + E;
                if (childAt.getTop() + E <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.f3136e;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    if (E == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    savedState.f9032g = z6;
                    if (!z6 && (-E) >= appBarLayout.getTotalScrollRange()) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    savedState.f9031f = z7;
                    savedState.f9033h = i6;
                    if (bottom == ViewCompat.C(childAt) + appBarLayout.getTopInset()) {
                        z8 = true;
                    }
                    savedState.f9035j = z8;
                    savedState.f9034i = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.e
        /* renamed from: x0, reason: merged with bridge method [inline-methods] */
        public int Q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i6, int i7, int i8) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout2;
            int i9;
            int M = M();
            int i10 = 0;
            if (i7 != 0 && M >= i7 && M <= i8) {
                int b7 = q.a.b(i6, i7, i8);
                if (M != b7) {
                    if (appBarLayout.h()) {
                        i9 = l0(appBarLayout, b7);
                    } else {
                        i9 = b7;
                    }
                    boolean G = G(i9);
                    int i11 = M - b7;
                    this.f9025k = b7 - i9;
                    int i12 = 1;
                    if (G) {
                        while (i10 < appBarLayout.getChildCount()) {
                            LayoutParams layoutParams = (LayoutParams) appBarLayout.getChildAt(i10).getLayoutParams();
                            b b8 = layoutParams.b();
                            if (b8 != null && (layoutParams.c() & 1) != 0) {
                                b8.a(appBarLayout, appBarLayout.getChildAt(i10), E());
                            }
                            i10++;
                        }
                    }
                    if (!G && appBarLayout.h()) {
                        coordinatorLayout.f(appBarLayout);
                    }
                    appBarLayout.o(E());
                    if (b7 < M) {
                        i12 = -1;
                    }
                    coordinatorLayout2 = coordinatorLayout;
                    appBarLayout2 = appBarLayout;
                    B0(coordinatorLayout2, appBarLayout2, b7, i12, false);
                    i10 = i11;
                } else {
                    coordinatorLayout2 = coordinatorLayout;
                    appBarLayout2 = appBarLayout;
                }
            } else {
                coordinatorLayout2 = coordinatorLayout;
                appBarLayout2 = appBarLayout;
                this.f9025k = 0;
            }
            A0(coordinatorLayout2, appBarLayout2);
            return i10;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();

            /* renamed from: f, reason: collision with root package name */
            boolean f9031f;

            /* renamed from: g, reason: collision with root package name */
            boolean f9032g;

            /* renamed from: h, reason: collision with root package name */
            int f9033h;

            /* renamed from: i, reason: collision with root package name */
            float f9034i;

            /* renamed from: j, reason: collision with root package name */
            boolean f9035j;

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
                this.f9031f = parcel.readByte() != 0;
                this.f9032g = parcel.readByte() != 0;
                this.f9033h = parcel.readInt();
                this.f9034i = parcel.readFloat();
                this.f9035j = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i6) {
                super.writeToParcel(parcel, i6);
                parcel.writeByte(this.f9031f ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f9032g ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f9033h);
                parcel.writeFloat(this.f9034i);
                parcel.writeByte(this.f9035j ? (byte) 1 : (byte) 0);
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface BaseOnOffsetChangedListener<T extends AppBarLayout> {
        void a(AppBarLayout appBarLayout, int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.e, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public /* bridge */ /* synthetic */ boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.D(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ int E() {
            return super.E();
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ boolean G(int i6) {
            return super.G(i6);
        }

        @Override // com.google.android.material.appbar.e, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public /* bridge */ /* synthetic */ boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.k(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: n0 */
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i6) {
            return super.l(coordinatorLayout, appBarLayout, i6);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: o0 */
        public /* bridge */ /* synthetic */ boolean m(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i6, int i7, int i8, int i9) {
            return super.m(coordinatorLayout, appBarLayout, i6, i7, i8, i9);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: p0 */
        public /* bridge */ /* synthetic */ void q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i6, int i7, int[] iArr, int i8) {
            super.q(coordinatorLayout, appBarLayout, view, i6, i7, iArr, i8);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: q0 */
        public /* bridge */ /* synthetic */ void t(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
            super.t(coordinatorLayout, appBarLayout, view, i6, i7, i8, i9, i10, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: r0 */
        public /* bridge */ /* synthetic */ void x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.x(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: s0 */
        public /* bridge */ /* synthetic */ Parcelable y(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.y(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: t0 */
        public /* bridge */ /* synthetic */ boolean A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i6, int i7) {
            return super.A(coordinatorLayout, appBarLayout, view, view2, i6, i7);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: u0 */
        public /* bridge */ /* synthetic */ void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i6) {
            super.C(coordinatorLayout, appBarLayout, view, i6);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface LiftOnScrollListener {
        void a(float f6, int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnOffsetChangedListener extends BaseOnOffsetChangedListener<AppBarLayout> {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class ScrollingViewBehavior extends f {
        public ScrollingViewBehavior() {
        }

        private static int R(AppBarLayout appBarLayout) {
            CoordinatorLayout.b f6 = ((CoordinatorLayout.d) appBarLayout.getLayoutParams()).f();
            if (f6 instanceof BaseBehavior) {
                return ((BaseBehavior) f6).M();
            }
            return 0;
        }

        private void S(View view, View view2) {
            CoordinatorLayout.b f6 = ((CoordinatorLayout.d) view2.getLayoutParams()).f();
            if (f6 instanceof BaseBehavior) {
                ViewCompat.a0(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) f6).f9025k) + M()) - I(view2));
            }
        }

        private void T(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.n()) {
                    appBarLayout.u(appBarLayout.x(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.f
        float J(View view) {
            int i6;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int R = R(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + R > downNestedPreScrollRange) && (i6 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (R / i6) + 1.0f;
                }
            }
            return 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.f
        public int L(View view) {
            if (view instanceof AppBarLayout) {
                return ((AppBarLayout) view).getTotalScrollRange();
            }
            return super.L(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.f
        /* renamed from: Q, reason: merged with bridge method [inline-methods] */
        public AppBarLayout H(List list) {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view = (View) list.get(i6);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            S(view, view2);
            T(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                ViewCompat.j0(coordinatorLayout, p.a.f3002q.b());
                ViewCompat.j0(coordinatorLayout, p.a.f3003r.b());
                ViewCompat.p0(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.g, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, View view, int i6) {
            return super.l(coordinatorLayout, view, i6);
        }

        @Override // com.google.android.material.appbar.f, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public /* bridge */ /* synthetic */ boolean m(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8, int i9) {
            return super.m(coordinatorLayout, view, i6, i7, i8, i9);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public boolean w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z6) {
            AppBarLayout H = H(coordinatorLayout.s(view));
            if (H != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f9081d;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    H.r(false, !z6);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f14946i5);
            O(obtainStyledAttributes.getDimensionPixelSize(k.f14953j5, 0));
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements OnApplyWindowInsetsListener {
        a() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            return AppBarLayout.this.p(windowInsetsCompat);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class b {
        public abstract void a(AppBarLayout appBarLayout, View view, float f6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c extends b {

        /* renamed from: a, reason: collision with root package name */
        private final Rect f9052a = new Rect();

        /* renamed from: b, reason: collision with root package name */
        private final Rect f9053b = new Rect();

        private static void b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.b
        public void a(AppBarLayout appBarLayout, View view, float f6) {
            b(this.f9052a, appBarLayout, view);
            float abs = this.f9052a.top - Math.abs(f6);
            if (abs <= 0.0f) {
                float a7 = 1.0f - q.a.a(Math.abs(abs / this.f9052a.height()), 0.0f, 1.0f);
                float height = (-abs) - ((this.f9052a.height() * 0.3f) * (1.0f - (a7 * a7)));
                view.setTranslationY(height);
                view.getDrawingRect(this.f9053b);
                this.f9053b.offset(0, (int) (-height));
                ViewCompat.w0(view, this.f9053b);
                return;
            }
            ViewCompat.w0(view, null);
            view.setTranslationY(0.0f);
        }
    }

    public AppBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, t2.b.f14709a);
    }

    private void A() {
        setWillNotDraw(!w());
    }

    public static /* synthetic */ void a(AppBarLayout appBarLayout, MaterialShapeDrawable materialShapeDrawable, ValueAnimator valueAnimator) {
        appBarLayout.getClass();
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        materialShapeDrawable.S(floatValue);
        Drawable drawable = appBarLayout.f9023y;
        if (drawable instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) drawable).S(floatValue);
        }
        Iterator it = appBarLayout.f9019u.iterator();
        while (it.hasNext()) {
            ((LiftOnScrollListener) it.next()).a(floatValue, materialShapeDrawable.y());
        }
    }

    public static /* synthetic */ void b(AppBarLayout appBarLayout, MaterialShapeDrawable materialShapeDrawable, ValueAnimator valueAnimator) {
        appBarLayout.getClass();
        int floatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        materialShapeDrawable.setAlpha(floatValue);
        for (LiftOnScrollListener liftOnScrollListener : appBarLayout.f9019u) {
            if (materialShapeDrawable.v() != null) {
                liftOnScrollListener.a(0.0f, materialShapeDrawable.v().withAlpha(floatValue).getDefaultColor());
            }
        }
    }

    private void c() {
        WeakReference weakReference = this.f9015q;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f9015q = null;
    }

    private View d(View view) {
        int i6;
        View view2;
        if (this.f9015q == null && (i6 = this.f9014p) != -1) {
            if (view != null) {
                view2 = view.findViewById(i6);
            } else {
                view2 = null;
            }
            if (view2 == null && (getParent() instanceof ViewGroup)) {
                view2 = ((ViewGroup) getParent()).findViewById(this.f9014p);
            }
            if (view2 != null) {
                this.f9015q = new WeakReference(view2);
            }
        }
        WeakReference weakReference = this.f9015q;
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    private boolean i() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (((LayoutParams) getChildAt(i6).getLayoutParams()).e()) {
                return true;
            }
        }
        return false;
    }

    private void k(final MaterialShapeDrawable materialShapeDrawable) {
        int i6;
        if (this.f9012n) {
            i6 = 255;
        } else {
            i6 = 0;
        }
        materialShapeDrawable.setAlpha(i6);
        materialShapeDrawable.T(this.f9016r);
        this.f9018t = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.b(AppBarLayout.this, materialShapeDrawable, valueAnimator);
            }
        };
    }

    private void l(Context context, final MaterialShapeDrawable materialShapeDrawable) {
        materialShapeDrawable.J(context);
        this.f9018t = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.a(AppBarLayout.this, materialShapeDrawable, valueAnimator);
            }
        };
    }

    private void m() {
        BaseBehavior.SavedState savedState;
        Behavior behavior = this.A;
        if (behavior != null && this.f9003e != -1 && this.f9007i == 0) {
            savedState = behavior.w0(AbsSavedState.f3136e, this);
        } else {
            savedState = null;
        }
        this.f9003e = -1;
        this.f9004f = -1;
        this.f9005g = -1;
        if (savedState != null) {
            this.A.v0(savedState, false);
        }
    }

    private void s(boolean z6, boolean z7, boolean z8) {
        int i6;
        int i7;
        if (z6) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        int i8 = 0;
        if (z7) {
            i7 = 4;
        } else {
            i7 = 0;
        }
        int i9 = i6 | i7;
        if (z8) {
            i8 = 8;
        }
        this.f9007i = i9 | i8;
        requestLayout();
    }

    private boolean t(boolean z6) {
        if (this.f9011m != z6) {
            this.f9011m = z6;
            refreshDrawableState();
            return true;
        }
        return false;
    }

    private boolean w() {
        if (this.f9023y != null && getTopInset() > 0) {
            return true;
        }
        return false;
    }

    private boolean y() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !ViewCompat.y(childAt)) {
                return true;
            }
        }
        return false;
    }

    private void z(float f6, float f7) {
        ValueAnimator valueAnimator = this.f9017s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f6, f7);
        this.f9017s = ofFloat;
        ofFloat.setDuration(this.f9020v);
        this.f9017s.setInterpolator(this.f9021w);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f9018t;
        if (animatorUpdateListener != null) {
            this.f9017s.addUpdateListener(animatorUpdateListener);
        }
        this.f9017s.start();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (w()) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.f9002b);
            this.f9023y.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f9023y;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new LayoutParams((LinearLayout.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public CoordinatorLayout.b getBehavior() {
        Behavior behavior = new Behavior();
        this.A = behavior;
        return behavior;
    }

    int getDownNestedPreScrollRange() {
        int i6;
        int C;
        int i7 = this.f9004f;
        if (i7 != -1) {
            return i7;
        }
        int i8 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i9 = layoutParams.f9048a;
                if ((i9 & 5) == 5) {
                    int i10 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    if ((i9 & 8) != 0) {
                        C = ViewCompat.C(childAt);
                    } else if ((i9 & 2) != 0) {
                        C = measuredHeight - ViewCompat.C(childAt);
                    } else {
                        i6 = i10 + measuredHeight;
                        if (childCount == 0 && ViewCompat.y(childAt)) {
                            i6 = Math.min(i6, measuredHeight - getTopInset());
                        }
                        i8 += i6;
                    }
                    i6 = i10 + C;
                    if (childCount == 0) {
                        i6 = Math.min(i6, measuredHeight - getTopInset());
                    }
                    i8 += i6;
                } else if (i8 > 0) {
                    break;
                }
            }
        }
        int max = Math.max(0, i8);
        this.f9004f = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i6 = this.f9005g;
        if (i6 != -1) {
            return i6;
        }
        int childCount = getChildCount();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i7 >= childCount) {
                break;
            }
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                int i9 = layoutParams.f9048a;
                if ((i9 & 1) == 0) {
                    break;
                }
                i8 += measuredHeight;
                if ((i9 & 2) != 0) {
                    i8 -= ViewCompat.C(childAt);
                    break;
                }
            }
            i7++;
        }
        int max = Math.max(0, i8);
        this.f9005g = max;
        return max;
    }

    @IdRes
    public int getLiftOnScrollTargetViewId() {
        return this.f9014p;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int C = ViewCompat.C(this);
        if (C == 0) {
            int childCount = getChildCount();
            if (childCount >= 1) {
                C = ViewCompat.C(getChildAt(childCount - 1));
            } else {
                C = 0;
            }
            if (C == 0) {
                return getHeight() / 3;
            }
        }
        return (C * 2) + topInset;
    }

    int getPendingAction() {
        return this.f9007i;
    }

    @Nullable
    public Drawable getStatusBarForeground() {
        return this.f9023y;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    @VisibleForTesting
    final int getTopInset() {
        WindowInsetsCompat windowInsetsCompat = this.f9008j;
        if (windowInsetsCompat != null) {
            return windowInsetsCompat.m();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i6 = this.f9003e;
        if (i6 != -1) {
            return i6;
        }
        int childCount = getChildCount();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i7 >= childCount) {
                break;
            }
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i9 = layoutParams.f9048a;
                if ((i9 & 1) == 0) {
                    break;
                }
                i8 += measuredHeight + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                if (i7 == 0 && ViewCompat.y(childAt)) {
                    i8 -= getTopInset();
                }
                if ((i9 & 2) != 0) {
                    i8 -= ViewCompat.C(childAt);
                    break;
                }
            }
            i7++;
        }
        int max = Math.max(0, i8);
        this.f9003e = max;
        return max;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    boolean h() {
        return this.f9006h;
    }

    boolean j() {
        if (getTotalScrollRange() != 0) {
            return true;
        }
        return false;
    }

    public boolean n() {
        return this.f9013o;
    }

    void o(int i6) {
        this.f9002b = i6;
        if (!willNotDraw()) {
            ViewCompat.g0(this);
        }
        List list = this.f9009k;
        if (list != null) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                BaseOnOffsetChangedListener baseOnOffsetChangedListener = (BaseOnOffsetChangedListener) this.f9009k.get(i7);
                if (baseOnOffsetChangedListener != null) {
                    baseOnOffsetChangedListener.a(this, i6);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.google.android.material.shape.c.e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int i7;
        int i8;
        if (this.f9022x == null) {
            this.f9022x = new int[4];
        }
        int[] iArr = this.f9022x;
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + iArr.length);
        boolean z6 = this.f9011m;
        int i9 = t2.b.U;
        if (!z6) {
            i9 = -i9;
        }
        iArr[0] = i9;
        if (z6 && this.f9012n) {
            i7 = t2.b.V;
        } else {
            i7 = -t2.b.V;
        }
        iArr[1] = i7;
        int i10 = t2.b.R;
        if (!z6) {
            i10 = -i10;
        }
        iArr[2] = i10;
        if (z6 && this.f9012n) {
            i8 = t2.b.Q;
        } else {
            i8 = -t2.b.Q;
        }
        iArr[3] = i8;
        return View.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        boolean z7 = true;
        if (ViewCompat.y(this) && y()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                ViewCompat.a0(getChildAt(childCount), topInset);
            }
        }
        m();
        this.f9006h = false;
        int childCount2 = getChildCount();
        int i10 = 0;
        while (true) {
            if (i10 >= childCount2) {
                break;
            }
            if (((LayoutParams) getChildAt(i10).getLayoutParams()).d() != null) {
                this.f9006h = true;
                break;
            }
            i10++;
        }
        Drawable drawable = this.f9023y;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f9010l) {
            if (!this.f9013o && !i()) {
                z7 = false;
            }
            t(z7);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i7);
        if (mode != 1073741824 && ViewCompat.y(this) && y()) {
            int measuredHeight = getMeasuredHeight();
            if (mode != Integer.MIN_VALUE) {
                if (mode == 0) {
                    measuredHeight += getTopInset();
                }
            } else {
                measuredHeight = q.a.b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i7));
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m();
    }

    WindowInsetsCompat p(WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2;
        if (ViewCompat.y(this)) {
            windowInsetsCompat2 = windowInsetsCompat;
        } else {
            windowInsetsCompat2 = null;
        }
        if (!androidx.core.util.b.a(this.f9008j, windowInsetsCompat2)) {
            this.f9008j = windowInsetsCompat2;
            A();
            requestLayout();
        }
        return windowInsetsCompat;
    }

    void q() {
        this.f9007i = 0;
    }

    public void r(boolean z6, boolean z7) {
        s(z6, z7, true);
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f6) {
        super.setElevation(f6);
        com.google.android.material.shape.c.d(this, f6);
    }

    public void setExpanded(boolean z6) {
        r(z6, ViewCompat.U(this));
    }

    public void setLiftOnScroll(boolean z6) {
        this.f9013o = z6;
    }

    public void setLiftOnScrollTargetView(@Nullable View view) {
        this.f9014p = -1;
        if (view == null) {
            c();
        } else {
            this.f9015q = new WeakReference(view);
        }
    }

    public void setLiftOnScrollTargetViewId(@IdRes int i6) {
        this.f9014p = i6;
        c();
    }

    public void setLiftableOverrideEnabled(boolean z6) {
        this.f9010l = z6;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i6) {
        if (i6 == 1) {
            super.setOrientation(i6);
            return;
        }
        throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
    }

    public void setStatusBarForeground(@Nullable Drawable drawable) {
        boolean z6;
        Drawable drawable2 = this.f9023y;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f9023y = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f9023y.setState(getDrawableState());
                }
                androidx.core.graphics.drawable.a.m(this.f9023y, ViewCompat.B(this));
                Drawable drawable4 = this.f9023y;
                if (getVisibility() == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                drawable4.setVisible(z6, false);
                this.f9023y.setCallback(this);
            }
            A();
            ViewCompat.g0(this);
        }
    }

    public void setStatusBarForegroundColor(@ColorInt int i6) {
        setStatusBarForeground(new ColorDrawable(i6));
    }

    public void setStatusBarForegroundResource(@DrawableRes int i6) {
        setStatusBarForeground(d.a.b(getContext(), i6));
    }

    @Deprecated
    public void setTargetElevation(float f6) {
        i.b(this, f6);
    }

    @Override // android.view.View
    public void setVisibility(int i6) {
        boolean z6;
        super.setVisibility(i6);
        if (i6 == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        Drawable drawable = this.f9023y;
        if (drawable != null) {
            drawable.setVisible(z6, false);
        }
    }

    boolean u(boolean z6) {
        return v(z6, !this.f9010l);
    }

    boolean v(boolean z6, boolean z7) {
        float f6;
        float f7;
        if (z7 && this.f9012n != z6) {
            this.f9012n = z6;
            refreshDrawableState();
            if (this.f9013o && (getBackground() instanceof MaterialShapeDrawable)) {
                float f8 = 0.0f;
                if (this.f9016r != null) {
                    if (z6) {
                        f7 = 0.0f;
                    } else {
                        f7 = 255.0f;
                    }
                    if (z6) {
                        f8 = 255.0f;
                    }
                    z(f7, f8);
                    return true;
                }
                if (z6) {
                    f6 = 0.0f;
                } else {
                    f6 = this.f9024z;
                }
                if (z6) {
                    f8 = this.f9024z;
                }
                z(f6, f8);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f9023y) {
            return false;
        }
        return true;
    }

    boolean x(View view) {
        View d6 = d(view);
        if (d6 != null) {
            view = d6;
        }
        if (view != null) {
            if (view.canScrollVertically(-1) || view.getScrollY() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AppBarLayout(Context context, AttributeSet attributeSet, int i6) {
        super(j3.a.c(context, attributeSet, i6, r4), attributeSet, i6);
        int i7 = B;
        this.f9003e = -1;
        this.f9004f = -1;
        this.f9005g = -1;
        this.f9007i = 0;
        this.f9019u = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        int i8 = Build.VERSION.SDK_INT;
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            i.a(this);
        }
        i.c(this, attributeSet, i6, i7);
        TypedArray i9 = m.i(context2, attributeSet, k.f14954k, i6, i7, new int[0]);
        ViewCompat.t0(this, i9.getDrawable(k.f14961l));
        ColorStateList a7 = e3.b.a(context2, i9, k.f15003r);
        this.f9016r = a7;
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.T(ColorStateList.valueOf(colorDrawable.getColor()));
            if (a7 != null) {
                k(materialShapeDrawable);
            } else {
                l(context2, materialShapeDrawable);
            }
            ViewCompat.t0(this, materialShapeDrawable);
        }
        this.f9020v = c3.a.f(context2, t2.b.C, getResources().getInteger(t2.g.f14807a));
        this.f9021w = c3.a.g(context2, t2.b.L, u2.a.f15237a);
        int i10 = k.f14989p;
        if (i9.hasValue(i10)) {
            s(i9.getBoolean(i10, false), false, false);
        }
        if (i9.hasValue(k.f14982o)) {
            i.b(this, i9.getDimensionPixelSize(r11, 0));
        }
        if (i8 >= 26) {
            int i11 = k.f14975n;
            if (i9.hasValue(i11)) {
                setKeyboardNavigationCluster(i9.getBoolean(i11, false));
            }
            int i12 = k.f14968m;
            if (i9.hasValue(i12)) {
                setTouchscreenBlocksFocus(i9.getBoolean(i12, false));
            }
        }
        this.f9024z = getResources().getDimension(t2.d.f14745a);
        this.f9013o = i9.getBoolean(k.f14996q, false);
        this.f9014p = i9.getResourceId(k.f15010s, -1);
        setStatusBarForeground(i9.getDrawable(k.f15017t));
        i9.recycle();
        ViewCompat.C0(this, new a());
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* renamed from: a, reason: collision with root package name */
        int f9048a;

        /* renamed from: b, reason: collision with root package name */
        private b f9049b;

        /* renamed from: c, reason: collision with root package name */
        Interpolator f9050c;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        /* loaded from: classes.dex */
        public @interface ScrollEffect {
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        /* loaded from: classes.dex */
        public @interface ScrollFlags {
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f9048a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f15031v);
            this.f9048a = obtainStyledAttributes.getInt(k.f15045x, 0);
            f(obtainStyledAttributes.getInt(k.f15038w, 0));
            int i6 = k.f15052y;
            if (obtainStyledAttributes.hasValue(i6)) {
                this.f9050c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(i6, 0));
            }
            obtainStyledAttributes.recycle();
        }

        private b a(int i6) {
            if (i6 != 1) {
                return null;
            }
            return new c();
        }

        public b b() {
            return this.f9049b;
        }

        public int c() {
            return this.f9048a;
        }

        public Interpolator d() {
            return this.f9050c;
        }

        boolean e() {
            int i6 = this.f9048a;
            if ((i6 & 1) == 1 && (i6 & 10) != 0) {
                return true;
            }
            return false;
        }

        public void f(int i6) {
            this.f9049b = a(i6);
        }

        public LayoutParams(int i6, int i7) {
            super(i6, i7);
            this.f9048a = 1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f9048a = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f9048a = 1;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f9048a = 1;
        }
    }
}
