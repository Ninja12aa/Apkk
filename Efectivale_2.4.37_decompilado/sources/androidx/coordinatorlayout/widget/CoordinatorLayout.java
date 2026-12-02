package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.util.Pools$Pool;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.m;
import androidx.customview.view.AbsSavedState;
import j$.util.DesugarCollections;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements NestedScrollingParent2, NestedScrollingParent3 {
    static final Comparator A;
    private static final Pools$Pool B;

    /* renamed from: x, reason: collision with root package name */
    static final String f2509x;

    /* renamed from: y, reason: collision with root package name */
    static final Class[] f2510y;

    /* renamed from: z, reason: collision with root package name */
    static final ThreadLocal f2511z;

    /* renamed from: b, reason: collision with root package name */
    private final List f2512b;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.coordinatorlayout.widget.a f2513e;

    /* renamed from: f, reason: collision with root package name */
    private final List f2514f;

    /* renamed from: g, reason: collision with root package name */
    private final List f2515g;

    /* renamed from: h, reason: collision with root package name */
    private Paint f2516h;

    /* renamed from: i, reason: collision with root package name */
    private final int[] f2517i;

    /* renamed from: j, reason: collision with root package name */
    private final int[] f2518j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f2519k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f2520l;

    /* renamed from: m, reason: collision with root package name */
    private int[] f2521m;

    /* renamed from: n, reason: collision with root package name */
    private View f2522n;

    /* renamed from: o, reason: collision with root package name */
    private View f2523o;

    /* renamed from: p, reason: collision with root package name */
    private e f2524p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f2525q;

    /* renamed from: r, reason: collision with root package name */
    private WindowInsetsCompat f2526r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f2527s;

    /* renamed from: t, reason: collision with root package name */
    private Drawable f2528t;

    /* renamed from: u, reason: collision with root package name */
    ViewGroup.OnHierarchyChangeListener f2529u;

    /* renamed from: v, reason: collision with root package name */
    private OnApplyWindowInsetsListener f2530v;

    /* renamed from: w, reason: collision with root package name */
    private final m f2531w;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface AttachedBehavior {
        b getBehavior();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* loaded from: classes.dex */
    public @interface DefaultBehavior {
        Class value();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface DispatchChangeEvent {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements OnApplyWindowInsetsListener {
        a() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            return CoordinatorLayout.this.X(windowInsetsCompat);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class b {
        public b() {
        }

        public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i7) {
            if (i7 == 0) {
                return z(coordinatorLayout, view, view2, view3, i6);
            }
            return false;
        }

        public void C(CoordinatorLayout coordinatorLayout, View view, View view2, int i6) {
            if (i6 == 0) {
                B(coordinatorLayout, view, view2);
            }
        }

        public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, View view) {
            if (d(coordinatorLayout, view) > 0.0f) {
                return true;
            }
            return false;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return false;
        }

        public int c(CoordinatorLayout coordinatorLayout, View view) {
            return -16777216;
        }

        public float d(CoordinatorLayout coordinatorLayout, View view) {
            return 0.0f;
        }

        public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public boolean l(CoordinatorLayout coordinatorLayout, View view, int i6) {
            return false;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8, int i9) {
            return false;
        }

        public boolean n(CoordinatorLayout coordinatorLayout, View view, View view2, float f6, float f7, boolean z6) {
            return false;
        }

        public boolean o(CoordinatorLayout coordinatorLayout, View view, View view2, float f6, float f7) {
            return false;
        }

        public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int[] iArr, int i8) {
            if (i8 == 0) {
                p(coordinatorLayout, view, view2, i6, i7, iArr);
            }
        }

        public void s(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int i8, int i9, int i10) {
            if (i10 == 0) {
                r(coordinatorLayout, view, view2, i6, i7, i8, i9);
            }
        }

        public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
            iArr[0] = iArr[0] + i8;
            iArr[1] = iArr[1] + i9;
            s(coordinatorLayout, view, view2, i6, i7, i8, i9, i10);
        }

        public void v(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i7) {
            if (i7 == 0) {
                u(coordinatorLayout, view, view2, view3, i6);
            }
        }

        public boolean w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z6) {
            return false;
        }

        public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean z(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6) {
            return false;
        }

        public b(Context context, AttributeSet attributeSet) {
        }

        public void j() {
        }

        public void g(d dVar) {
        }

        public void B(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        public WindowInsetsCompat f(CoordinatorLayout coordinatorLayout, View view, WindowInsetsCompat windowInsetsCompat) {
            return windowInsetsCompat;
        }

        public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        }

        public void u(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6) {
        }

        public void r(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int i8, int i9) {
        }

        public void p(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int[] iArr) {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class c implements ViewGroup.OnHierarchyChangeListener {
        c() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f2529u;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.I(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f2529u;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e implements ViewTreeObserver.OnPreDrawListener {
        e() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.I(0);
            return true;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class f implements Comparator {
        f() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float N = ViewCompat.N(view);
            float N2 = ViewCompat.N(view2);
            if (N > N2) {
                return -1;
            }
            if (N < N2) {
                return 1;
            }
            return 0;
        }
    }

    static {
        String str;
        Package r02 = CoordinatorLayout.class.getPackage();
        if (r02 != null) {
            str = r02.getName();
        } else {
            str = null;
        }
        f2509x = str;
        A = new f();
        f2510y = new Class[]{Context.class, AttributeSet.class};
        f2511z = new ThreadLocal();
        B = new androidx.core.util.e(12);
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, o.a.f13943a);
    }

    private void A(List list) {
        int i6;
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i7 = childCount - 1; i7 >= 0; i7--) {
            if (isChildrenDrawingOrderEnabled) {
                i6 = getChildDrawingOrder(childCount, i7);
            } else {
                i6 = i7;
            }
            list.add(getChildAt(i6));
        }
        Comparator comparator = A;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    private boolean B(View view) {
        return this.f2513e.j(view);
    }

    private void D(View view, int i6) {
        d dVar = (d) view.getLayoutParams();
        Rect a7 = a();
        a7.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) dVar).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
        if (this.f2526r != null && ViewCompat.y(this) && !ViewCompat.y(view)) {
            a7.left += this.f2526r.k();
            a7.top += this.f2526r.m();
            a7.right -= this.f2526r.l();
            a7.bottom -= this.f2526r.j();
        }
        Rect a8 = a();
        androidx.core.view.e.a(T(dVar.f2537c), view.getMeasuredWidth(), view.getMeasuredHeight(), a7, a8, i6);
        view.layout(a8.left, a8.top, a8.right, a8.bottom);
        P(a7);
        P(a8);
    }

    private void E(View view, View view2, int i6) {
        Rect a7 = a();
        Rect a8 = a();
        try {
            u(view2, a7);
            v(view, i6, a7, a8);
            view.layout(a8.left, a8.top, a8.right, a8.bottom);
        } finally {
            P(a7);
            P(a8);
        }
    }

    private void F(View view, int i6, int i7) {
        int i8;
        d dVar = (d) view.getLayoutParams();
        int b7 = androidx.core.view.e.b(U(dVar.f2537c), i7);
        int i9 = b7 & 7;
        int i10 = b7 & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i7 == 1) {
            i6 = width - i6;
        }
        int x6 = x(i6) - measuredWidth;
        if (i9 != 1) {
            if (i9 == 5) {
                x6 += measuredWidth;
            }
        } else {
            x6 += measuredWidth / 2;
        }
        if (i10 != 16) {
            if (i10 != 80) {
                i8 = 0;
            } else {
                i8 = measuredHeight;
            }
        } else {
            i8 = measuredHeight / 2;
        }
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin, Math.min(x6, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) dVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar).topMargin, Math.min(i8, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    private void G(View view, Rect rect, int i6) {
        boolean z6;
        boolean z7;
        int width;
        int i7;
        int i8;
        int i9;
        int height;
        int i10;
        int i11;
        int i12;
        if (ViewCompat.U(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            d dVar = (d) view.getLayoutParams();
            b f6 = dVar.f();
            Rect a7 = a();
            Rect a8 = a();
            a8.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (f6 != null && f6.b(this, view, a7)) {
                if (!a8.contains(a7)) {
                    throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + a7.toShortString() + " | Bounds:" + a8.toShortString());
                }
            } else {
                a7.set(a8);
            }
            P(a8);
            if (a7.isEmpty()) {
                P(a7);
                return;
            }
            int b7 = androidx.core.view.e.b(dVar.f2542h, i6);
            boolean z8 = true;
            if ((b7 & 48) == 48 && (i11 = (a7.top - ((ViewGroup.MarginLayoutParams) dVar).topMargin) - dVar.f2544j) < (i12 = rect.top)) {
                W(view, i12 - i11);
                z6 = true;
            } else {
                z6 = false;
            }
            if ((b7 & 80) == 80 && (height = ((getHeight() - a7.bottom) - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin) + dVar.f2544j) < (i10 = rect.bottom)) {
                W(view, height - i10);
                z6 = true;
            }
            if (!z6) {
                W(view, 0);
            }
            if ((b7 & 3) == 3 && (i8 = (a7.left - ((ViewGroup.MarginLayoutParams) dVar).leftMargin) - dVar.f2543i) < (i9 = rect.left)) {
                V(view, i9 - i8);
                z7 = true;
            } else {
                z7 = false;
            }
            if ((b7 & 5) == 5 && (width = ((getWidth() - a7.right) - ((ViewGroup.MarginLayoutParams) dVar).rightMargin) + dVar.f2543i) < (i7 = rect.right)) {
                V(view, width - i7);
            } else {
                z8 = z7;
            }
            if (!z8) {
                V(view, 0);
            }
            P(a7);
        }
    }

    static b L(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f2509x;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal threadLocal = f2511z;
            Map map = (Map) threadLocal.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(map);
            }
            Constructor<?> constructor = (Constructor) map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f2510y);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (b) constructor.newInstance(context, attributeSet);
        } catch (Exception e6) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e6);
        }
    }

    private boolean M(MotionEvent motionEvent, int i6) {
        int actionMasked = motionEvent.getActionMasked();
        List list = this.f2514f;
        A(list);
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z6 = false;
        boolean z7 = false;
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) list.get(i7);
            d dVar = (d) view.getLayoutParams();
            b f6 = dVar.f();
            if ((z6 || z7) && actionMasked != 0) {
                if (f6 != null) {
                    if (motionEvent2 == null) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    if (i6 != 0) {
                        if (i6 == 1) {
                            f6.D(this, view, motionEvent2);
                        }
                    } else {
                        f6.k(this, view, motionEvent2);
                    }
                }
            } else {
                if (!z6 && f6 != null) {
                    if (i6 != 0) {
                        if (i6 == 1) {
                            z6 = f6.D(this, view, motionEvent);
                        }
                    } else {
                        z6 = f6.k(this, view, motionEvent);
                    }
                    if (z6) {
                        this.f2522n = view;
                    }
                }
                boolean c7 = dVar.c();
                boolean i8 = dVar.i(this, view);
                if (i8 && !c7) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (i8 && !z7) {
                    break;
                }
            }
        }
        list.clear();
        return z6;
    }

    private void N() {
        this.f2512b.clear();
        this.f2513e.c();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            d z6 = z(childAt);
            z6.d(this, childAt);
            this.f2513e.b(childAt);
            for (int i7 = 0; i7 < childCount; i7++) {
                if (i7 != i6) {
                    View childAt2 = getChildAt(i7);
                    if (z6.b(this, childAt, childAt2)) {
                        if (!this.f2513e.d(childAt2)) {
                            this.f2513e.b(childAt2);
                        }
                        this.f2513e.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f2512b.addAll(this.f2513e.i());
        Collections.reverse(this.f2512b);
    }

    private static void P(Rect rect) {
        rect.setEmpty();
        B.a(rect);
    }

    private void R(boolean z6) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            b f6 = ((d) childAt.getLayoutParams()).f();
            if (f6 != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z6) {
                    f6.k(this, childAt, obtain);
                } else {
                    f6.D(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            ((d) getChildAt(i7).getLayoutParams()).m();
        }
        this.f2522n = null;
        this.f2519k = false;
    }

    private static int S(int i6) {
        if (i6 == 0) {
            return 17;
        }
        return i6;
    }

    private static int T(int i6) {
        if ((i6 & 7) == 0) {
            i6 |= 8388611;
        }
        if ((i6 & 112) == 0) {
            return i6 | 48;
        }
        return i6;
    }

    private static int U(int i6) {
        if (i6 == 0) {
            return 8388661;
        }
        return i6;
    }

    private void V(View view, int i6) {
        d dVar = (d) view.getLayoutParams();
        int i7 = dVar.f2543i;
        if (i7 != i6) {
            ViewCompat.Z(view, i6 - i7);
            dVar.f2543i = i6;
        }
    }

    private void W(View view, int i6) {
        d dVar = (d) view.getLayoutParams();
        int i7 = dVar.f2544j;
        if (i7 != i6) {
            ViewCompat.a0(view, i6 - i7);
            dVar.f2544j = i6;
        }
    }

    private void Y() {
        if (ViewCompat.y(this)) {
            if (this.f2530v == null) {
                this.f2530v = new a();
            }
            ViewCompat.C0(this, this.f2530v);
            setSystemUiVisibility(1280);
            return;
        }
        ViewCompat.C0(this, null);
    }

    private static Rect a() {
        Rect rect = (Rect) B.b();
        if (rect == null) {
            return new Rect();
        }
        return rect;
    }

    private static int c(int i6, int i7, int i8) {
        if (i6 < i7) {
            return i7;
        }
        if (i6 > i8) {
            return i8;
        }
        return i6;
    }

    private void d(d dVar, Rect rect, int i6, int i7) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i6) - ((ViewGroup.MarginLayoutParams) dVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i7) - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin));
        rect.set(max, max2, i6 + max, i7 + max2);
    }

    private WindowInsetsCompat e(WindowInsetsCompat windowInsetsCompat) {
        b f6;
        if (windowInsetsCompat.q()) {
            return windowInsetsCompat;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (ViewCompat.y(childAt) && (f6 = ((d) childAt.getLayoutParams()).f()) != null) {
                windowInsetsCompat = f6.f(this, childAt, windowInsetsCompat);
                if (windowInsetsCompat.q()) {
                    return windowInsetsCompat;
                }
            }
        }
        return windowInsetsCompat;
    }

    private void w(View view, int i6, Rect rect, Rect rect2, d dVar, int i7, int i8) {
        int width;
        int height;
        int b7 = androidx.core.view.e.b(S(dVar.f2537c), i6);
        int b8 = androidx.core.view.e.b(T(dVar.f2538d), i6);
        int i9 = b7 & 7;
        int i10 = b7 & 112;
        int i11 = b8 & 7;
        int i12 = b8 & 112;
        if (i11 != 1) {
            if (i11 != 5) {
                width = rect.left;
            } else {
                width = rect.right;
            }
        } else {
            width = rect.left + (rect.width() / 2);
        }
        if (i12 != 16) {
            if (i12 != 80) {
                height = rect.top;
            } else {
                height = rect.bottom;
            }
        } else {
            height = rect.top + (rect.height() / 2);
        }
        if (i9 != 1) {
            if (i9 != 5) {
                width -= i7;
            }
        } else {
            width -= i7 / 2;
        }
        if (i10 != 16) {
            if (i10 != 80) {
                height -= i8;
            }
        } else {
            height -= i8 / 2;
        }
        rect2.set(width, height, i7 + width, i8 + height);
    }

    private int x(int i6) {
        int[] iArr = this.f2521m;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i6);
            return 0;
        }
        if (i6 >= 0 && i6 < iArr.length) {
            return iArr[i6];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i6 + " out of range for " + this);
        return 0;
    }

    public boolean C(View view, int i6, int i7) {
        Rect a7 = a();
        u(view, a7);
        try {
            return a7.contains(i6, i7);
        } finally {
            P(a7);
        }
    }

    void H(View view, int i6) {
        b f6;
        d dVar = (d) view.getLayoutParams();
        if (dVar.f2545k != null) {
            Rect a7 = a();
            Rect a8 = a();
            Rect a9 = a();
            u(dVar.f2545k, a7);
            boolean z6 = false;
            r(view, false, a8);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            w(view, i6, a7, a9, dVar, measuredWidth, measuredHeight);
            if (a9.left != a8.left || a9.top != a8.top) {
                z6 = true;
            }
            d(dVar, a9, measuredWidth, measuredHeight);
            int i7 = a9.left - a8.left;
            int i8 = a9.top - a8.top;
            if (i7 != 0) {
                ViewCompat.Z(view, i7);
            }
            if (i8 != 0) {
                ViewCompat.a0(view, i8);
            }
            if (z6 && (f6 = dVar.f()) != null) {
                f6.h(this, view, dVar.f2545k);
            }
            P(a7);
            P(a8);
            P(a9);
        }
    }

    final void I(int i6) {
        boolean z6;
        int B2 = ViewCompat.B(this);
        int size = this.f2512b.size();
        Rect a7 = a();
        Rect a8 = a();
        Rect a9 = a();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) this.f2512b.get(i7);
            d dVar = (d) view.getLayoutParams();
            if (i6 != 0 || view.getVisibility() != 8) {
                for (int i8 = 0; i8 < i7; i8++) {
                    if (dVar.f2546l == ((View) this.f2512b.get(i8))) {
                        H(view, B2);
                    }
                }
                r(view, true, a8);
                if (dVar.f2541g != 0 && !a8.isEmpty()) {
                    int b7 = androidx.core.view.e.b(dVar.f2541g, B2);
                    int i9 = b7 & 112;
                    if (i9 != 48) {
                        if (i9 == 80) {
                            a7.bottom = Math.max(a7.bottom, getHeight() - a8.top);
                        }
                    } else {
                        a7.top = Math.max(a7.top, a8.bottom);
                    }
                    int i10 = b7 & 7;
                    if (i10 != 3) {
                        if (i10 == 5) {
                            a7.right = Math.max(a7.right, getWidth() - a8.left);
                        }
                    } else {
                        a7.left = Math.max(a7.left, a8.right);
                    }
                }
                if (dVar.f2542h != 0 && view.getVisibility() == 0) {
                    G(view, a7, B2);
                }
                if (i6 != 2) {
                    y(view, a9);
                    if (!a9.equals(a8)) {
                        O(view, a8);
                    }
                }
                for (int i11 = i7 + 1; i11 < size; i11++) {
                    View view2 = (View) this.f2512b.get(i11);
                    d dVar2 = (d) view2.getLayoutParams();
                    b f6 = dVar2.f();
                    if (f6 != null && f6.e(this, view2, view)) {
                        if (i6 == 0 && dVar2.g()) {
                            dVar2.k();
                        } else {
                            if (i6 != 2) {
                                z6 = f6.h(this, view2, view);
                            } else {
                                f6.i(this, view2, view);
                                z6 = true;
                            }
                            if (i6 == 1) {
                                dVar2.p(z6);
                            }
                        }
                    }
                }
            }
        }
        P(a7);
        P(a8);
        P(a9);
    }

    public void J(View view, int i6) {
        d dVar = (d) view.getLayoutParams();
        if (!dVar.a()) {
            View view2 = dVar.f2545k;
            if (view2 != null) {
                E(view, view2, i6);
                return;
            }
            int i7 = dVar.f2539e;
            if (i7 >= 0) {
                F(view, i7, i6);
                return;
            } else {
                D(view, i6);
                return;
            }
        }
        throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
    }

    public void K(View view, int i6, int i7, int i8, int i9) {
        measureChildWithMargins(view, i6, i7, i8, i9);
    }

    void O(View view, Rect rect) {
        ((d) view.getLayoutParams()).q(rect);
    }

    void Q() {
        if (this.f2520l && this.f2524p != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f2524p);
        }
        this.f2525q = false;
    }

    final WindowInsetsCompat X(WindowInsetsCompat windowInsetsCompat) {
        boolean z6;
        if (!androidx.core.util.b.a(this.f2526r, windowInsetsCompat)) {
            this.f2526r = windowInsetsCompat;
            boolean z7 = false;
            if (windowInsetsCompat != null && windowInsetsCompat.m() > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f2527s = z6;
            if (!z6 && getBackground() == null) {
                z7 = true;
            }
            setWillNotDraw(z7);
            WindowInsetsCompat e6 = e(windowInsetsCompat);
            requestLayout();
            return e6;
        }
        return windowInsetsCompat;
    }

    void b() {
        if (this.f2520l) {
            if (this.f2524p == null) {
                this.f2524p = new e();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f2524p);
        }
        this.f2525q = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof d) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j6) {
        d dVar = (d) view.getLayoutParams();
        b bVar = dVar.f2535a;
        if (bVar != null) {
            float d6 = bVar.d(this, view);
            if (d6 > 0.0f) {
                if (this.f2516h == null) {
                    this.f2516h = new Paint();
                }
                this.f2516h.setColor(dVar.f2535a.c(this, view));
                this.f2516h.setAlpha(c(Math.round(d6 * 255.0f), 0, 255));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f2516h);
                canvas.restoreToCount(save);
                return super.drawChild(canvas, view, j6);
            }
        }
        return super.drawChild(canvas, view, j6);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        boolean z6;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2528t;
        if (drawable != null && drawable.isStateful()) {
            z6 = drawable.setState(drawableState);
        } else {
            z6 = false;
        }
        if (z6) {
            invalidate();
        }
    }

    public void f(View view) {
        List g6 = this.f2513e.g(view);
        if (g6 != null && !g6.isEmpty()) {
            for (int i6 = 0; i6 < g6.size(); i6++) {
                View view2 = (View) g6.get(i6);
                b f6 = ((d) view2.getLayoutParams()).f();
                if (f6 != null) {
                    f6.h(this, view2, view);
                }
            }
        }
    }

    public boolean g(View view, View view2) {
        boolean z6;
        boolean z7;
        boolean z8 = false;
        if (view.getVisibility() != 0 || view2.getVisibility() != 0) {
            return false;
        }
        Rect a7 = a();
        if (view.getParent() != this) {
            z6 = true;
        } else {
            z6 = false;
        }
        r(view, z6, a7);
        Rect a8 = a();
        if (view2.getParent() != this) {
            z7 = true;
        } else {
            z7 = false;
        }
        r(view2, z7, a8);
        try {
            if (a7.left <= a8.right && a7.top <= a8.bottom && a7.right >= a8.left) {
                if (a7.bottom >= a8.top) {
                    z8 = true;
                }
            }
            return z8;
        } finally {
            P(a7);
            P(a8);
        }
    }

    @VisibleForTesting
    final List<View> getDependencySortedChildren() {
        N();
        return DesugarCollections.unmodifiableList(this.f2512b);
    }

    @RestrictTo
    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f2526r;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f2531w.a();
    }

    @Nullable
    public Drawable getStatusBarBackground() {
        return this.f2528t;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    void h() {
        int childCount = getChildCount();
        boolean z6 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= childCount) {
                break;
            }
            if (B(getChildAt(i6))) {
                z6 = true;
                break;
            }
            i6++;
        }
        if (z6 != this.f2525q) {
            if (z6) {
                b();
            } else {
                Q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public d generateDefaultLayoutParams() {
        return new d(-2, -2);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void j(View view, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
        b f6;
        int min;
        int min2;
        int childCount = getChildCount();
        boolean z6 = false;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.j(i10) && (f6 = dVar.f()) != null) {
                    int[] iArr2 = this.f2517i;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    f6.t(this, childAt, view, i6, i7, i8, i9, i10, iArr2);
                    int[] iArr3 = this.f2517i;
                    if (i8 > 0) {
                        min = Math.max(i11, iArr3[0]);
                    } else {
                        min = Math.min(i11, iArr3[0]);
                    }
                    i11 = min;
                    int[] iArr4 = this.f2517i;
                    if (i9 > 0) {
                        min2 = Math.max(i12, iArr4[1]);
                    } else {
                        min2 = Math.min(i12, iArr4[1]);
                    }
                    i12 = min2;
                    z6 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i11;
        iArr[1] = iArr[1] + i12;
        if (z6) {
            I(1);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void k(View view, int i6, int i7, int i8, int i9, int i10) {
        j(view, i6, i7, i8, i9, 0, this.f2518j);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean l(View view, View view2, int i6, int i7) {
        int childCount = getChildCount();
        boolean z6 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                b f6 = dVar.f();
                if (f6 != null) {
                    boolean A2 = f6.A(this, childAt, view, view2, i6, i7);
                    z6 |= A2;
                    dVar.r(i7, A2);
                } else {
                    dVar.r(i7, false);
                }
            }
        }
        return z6;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void m(View view, View view2, int i6, int i7) {
        b f6;
        View view3;
        View view4;
        int i8;
        int i9;
        this.f2531w.c(view, view2, i6, i7);
        this.f2523o = view2;
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            d dVar = (d) childAt.getLayoutParams();
            if (!dVar.j(i7) || (f6 = dVar.f()) == null) {
                view3 = view;
                view4 = view2;
                i8 = i6;
                i9 = i7;
            } else {
                view3 = view;
                view4 = view2;
                i8 = i6;
                i9 = i7;
                f6.v(this, childAt, view3, view4, i8, i9);
            }
            i10++;
            view = view3;
            view2 = view4;
            i6 = i8;
            i7 = i9;
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void n(View view, int i6) {
        this.f2531w.e(view, i6);
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            d dVar = (d) childAt.getLayoutParams();
            if (dVar.j(i6)) {
                b f6 = dVar.f();
                if (f6 != null) {
                    f6.C(this, childAt, view, i6);
                }
                dVar.l(i6);
                dVar.k();
            }
        }
        this.f2523o = null;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void o(View view, int i6, int i7, int[] iArr, int i8) {
        b f6;
        int min;
        int min2;
        int childCount = getChildCount();
        boolean z6 = false;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.j(i8) && (f6 = dVar.f()) != null) {
                    int[] iArr2 = this.f2517i;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    f6.q(this, childAt, view, i6, i7, iArr2, i8);
                    int[] iArr3 = this.f2517i;
                    if (i6 > 0) {
                        min = Math.max(i9, iArr3[0]);
                    } else {
                        min = Math.min(i9, iArr3[0]);
                    }
                    i9 = min;
                    int[] iArr4 = this.f2517i;
                    if (i7 > 0) {
                        min2 = Math.max(i10, iArr4[1]);
                    } else {
                        min2 = Math.min(i10, iArr4[1]);
                    }
                    i10 = min2;
                    z6 = true;
                }
            }
        }
        iArr[0] = i9;
        iArr[1] = i10;
        if (z6) {
            I(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        R(false);
        if (this.f2525q) {
            if (this.f2524p == null) {
                this.f2524p = new e();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f2524p);
        }
        if (this.f2526r == null && ViewCompat.y(this)) {
            ViewCompat.m0(this);
        }
        this.f2520l = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        R(false);
        if (this.f2525q && this.f2524p != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f2524p);
        }
        View view = this.f2523o;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f2520l = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i6;
        super.onDraw(canvas);
        if (this.f2527s && this.f2528t != null) {
            WindowInsetsCompat windowInsetsCompat = this.f2526r;
            if (windowInsetsCompat != null) {
                i6 = windowInsetsCompat.m();
            } else {
                i6 = 0;
            }
            if (i6 > 0) {
                this.f2528t.setBounds(0, 0, getWidth(), i6);
                this.f2528t.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            R(true);
        }
        boolean M = M(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return M;
        }
        R(true);
        return M;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        b f6;
        int B2 = ViewCompat.B(this);
        int size = this.f2512b.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = (View) this.f2512b.get(i10);
            if (view.getVisibility() != 8 && ((f6 = ((d) view.getLayoutParams()).f()) == null || !f6.l(this, view, B2))) {
                J(view, B2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x012f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i6, int i7) {
        boolean z6;
        boolean z7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        b f6;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        View view;
        int i22;
        int i23;
        int max;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.N();
        coordinatorLayout.h();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        int B2 = ViewCompat.B(coordinatorLayout);
        if (B2 == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        int i24 = paddingLeft + paddingRight;
        int i25 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        if (coordinatorLayout.f2526r != null && ViewCompat.y(coordinatorLayout)) {
            z7 = true;
        } else {
            z7 = false;
        }
        int size3 = coordinatorLayout.f2512b.size();
        int i26 = 0;
        int i27 = 0;
        while (i26 < size3) {
            View view2 = (View) coordinatorLayout.f2512b.get(i26);
            int i28 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                i16 = size3;
                i11 = i26;
                i18 = paddingLeft;
                i14 = B2;
                suggestedMinimumWidth = i28;
                i22 = paddingRight;
            } else {
                d dVar = (d) view2.getLayoutParams();
                int i29 = dVar.f2539e;
                if (i29 >= 0 && mode != 0) {
                    int x6 = coordinatorLayout.x(i29);
                    int b7 = androidx.core.view.e.b(U(dVar.f2537c), B2) & 7;
                    i8 = suggestedMinimumHeight;
                    if ((b7 == 3 && !z6) || (b7 == 5 && z6)) {
                        max = Math.max(0, (size - paddingRight) - x6);
                    } else if ((b7 == 5 && !z6) || (b7 == 3 && z6)) {
                        max = Math.max(0, x6 - paddingLeft);
                    }
                    int i30 = i26;
                    i10 = max;
                    i9 = i30;
                    if (!z7 && !ViewCompat.y(view2)) {
                        i11 = i9;
                        int k6 = coordinatorLayout.f2526r.k() + coordinatorLayout.f2526r.l();
                        int m6 = coordinatorLayout.f2526r.m() + coordinatorLayout.f2526r.j();
                        i12 = View.MeasureSpec.makeMeasureSpec(size - k6, mode);
                        i13 = View.MeasureSpec.makeMeasureSpec(size2 - m6, mode2);
                    } else {
                        i11 = i9;
                        i12 = i6;
                        i13 = i7;
                    }
                    f6 = dVar.f();
                    if (f6 == null) {
                        i16 = size3;
                        int i31 = i12;
                        view = view2;
                        int i32 = i8;
                        i14 = B2;
                        i15 = i32;
                        i18 = paddingLeft;
                        i19 = i28;
                        i22 = paddingRight;
                        i23 = i27;
                        int i33 = i13;
                        boolean m7 = f6.m(this, view, i31, i10, i33, 0);
                        i21 = i31;
                        i17 = i10;
                        i20 = i33;
                        if (m7) {
                            coordinatorLayout = this;
                            suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                            int max2 = Math.max(i15, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                            i27 = View.combineMeasuredStates(i23, view.getMeasuredState());
                            suggestedMinimumHeight = max2;
                        }
                    } else {
                        int i34 = i8;
                        i14 = B2;
                        i15 = i34;
                        i16 = size3;
                        i17 = i10;
                        i18 = paddingLeft;
                        i19 = i28;
                        i20 = i13;
                        i21 = i12;
                        view = view2;
                        i22 = paddingRight;
                        i23 = i27;
                    }
                    View view3 = view;
                    coordinatorLayout = this;
                    coordinatorLayout.K(view3, i21, i17, i20, 0);
                    view = view3;
                    suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                    int max22 = Math.max(i15, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                    i27 = View.combineMeasuredStates(i23, view.getMeasuredState());
                    suggestedMinimumHeight = max22;
                } else {
                    i8 = suggestedMinimumHeight;
                }
                i9 = i26;
                i10 = 0;
                if (!z7) {
                }
                i11 = i9;
                i12 = i6;
                i13 = i7;
                f6 = dVar.f();
                if (f6 == null) {
                }
                View view32 = view;
                coordinatorLayout = this;
                coordinatorLayout.K(view32, i21, i17, i20, 0);
                view = view32;
                suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                int max222 = Math.max(i15, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                i27 = View.combineMeasuredStates(i23, view.getMeasuredState());
                suggestedMinimumHeight = max222;
            }
            i26 = i11 + 1;
            paddingLeft = i18;
            paddingRight = i22;
            B2 = i14;
            size3 = i16;
        }
        int i35 = i27;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i6, (-16777216) & i35), View.resolveSizeAndState(suggestedMinimumHeight, i7, i35 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z6) {
        b f8;
        View view2;
        float f9;
        float f10;
        boolean z7;
        int childCount = getChildCount();
        int i6 = 0;
        boolean z8 = false;
        while (i6 < childCount) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.j(0) && (f8 = dVar.f()) != null) {
                    view2 = view;
                    f9 = f6;
                    f10 = f7;
                    z7 = z6;
                    z8 |= f8.n(this, childAt, view2, f9, f10, z7);
                    i6++;
                    view = view2;
                    f6 = f9;
                    f7 = f10;
                    z6 = z7;
                }
            }
            view2 = view;
            f9 = f6;
            f10 = f7;
            z7 = z6;
            i6++;
            view = view2;
            f6 = f9;
            f7 = f10;
            z6 = z7;
        }
        if (z8) {
            I(1);
        }
        return z8;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        b f8;
        View view2;
        float f9;
        float f10;
        int childCount = getChildCount();
        int i6 = 0;
        boolean z6 = false;
        while (i6 < childCount) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.j(0) && (f8 = dVar.f()) != null) {
                    view2 = view;
                    f9 = f6;
                    f10 = f7;
                    z6 |= f8.o(this, childAt, view2, f9, f10);
                    i6++;
                    view = view2;
                    f6 = f9;
                    f7 = f10;
                }
            }
            view2 = view;
            f9 = f6;
            f10 = f7;
            i6++;
            view = view2;
            f6 = f9;
            f7 = f10;
        }
        return z6;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        o(view, i6, i7, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        k(view, i6, i7, i8, i9, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        m(view, view2, i6, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        SparseArray sparseArray = savedState.f2532f;
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int id = childAt.getId();
            b f6 = z(childAt).f();
            if (id != -1 && f6 != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                f6.x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable y6;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int id = childAt.getId();
            b f6 = ((d) childAt.getLayoutParams()).f();
            if (id != -1 && f6 != null && (y6 = f6.y(this, childAt)) != null) {
                sparseArray.append(id, y6);
            }
        }
        savedState.f2532f = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        return l(view, view2, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        n(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r3 != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z6;
        boolean D;
        MotionEvent motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f2522n == null) {
            z6 = M(motionEvent, 1);
        } else {
            z6 = false;
        }
        b f6 = ((d) this.f2522n.getLayoutParams()).f();
        if (f6 != null) {
            D = f6.D(this, this.f2522n, motionEvent);
            motionEvent2 = null;
            if (this.f2522n != null) {
                D |= super.onTouchEvent(motionEvent);
            } else if (z6) {
                long uptimeMillis = SystemClock.uptimeMillis();
                motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEvent2);
            }
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return D;
            }
            R(false);
            return D;
        }
        D = false;
        motionEvent2 = null;
        if (this.f2522n != null) {
        }
        if (motionEvent2 != null) {
        }
        if (actionMasked == 1) {
        }
        R(false);
        return D;
    }

    @Override // android.view.ViewGroup
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public d generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public d generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof d) {
            return new d((d) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new d((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new d(layoutParams);
    }

    void r(View view, boolean z6, Rect rect) {
        if (!view.isLayoutRequested() && view.getVisibility() != 8) {
            if (z6) {
                u(view, rect);
                return;
            } else {
                rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                return;
            }
        }
        rect.setEmpty();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z6) {
        b f6 = ((d) view.getLayoutParams()).f();
        if (f6 != null && f6.w(this, view, rect, z6)) {
            return true;
        }
        return super.requestChildRectangleOnScreen(view, rect, z6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z6) {
        super.requestDisallowInterceptTouchEvent(z6);
        if (z6 && !this.f2519k) {
            R(false);
            this.f2519k = true;
        }
    }

    public List s(View view) {
        List h6 = this.f2513e.h(view);
        this.f2515g.clear();
        if (h6 != null) {
            this.f2515g.addAll(h6);
        }
        return this.f2515g;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z6) {
        super.setFitsSystemWindows(z6);
        Y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f2529u = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        boolean z6;
        Drawable drawable2 = this.f2528t;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f2528t = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f2528t.setState(getDrawableState());
                }
                androidx.core.graphics.drawable.a.m(this.f2528t, ViewCompat.B(this));
                Drawable drawable4 = this.f2528t;
                if (getVisibility() == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                drawable4.setVisible(z6, false);
                this.f2528t.setCallback(this);
            }
            ViewCompat.g0(this);
        }
    }

    public void setStatusBarBackgroundColor(@ColorInt int i6) {
        setStatusBarBackground(new ColorDrawable(i6));
    }

    public void setStatusBarBackgroundResource(@DrawableRes int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = ContextCompat.e(getContext(), i6);
        } else {
            drawable = null;
        }
        setStatusBarBackground(drawable);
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
        Drawable drawable = this.f2528t;
        if (drawable != null && drawable.isVisible() != z6) {
            this.f2528t.setVisible(z6, false);
        }
    }

    public List t(View view) {
        List g6 = this.f2513e.g(view);
        this.f2515g.clear();
        if (g6 != null) {
            this.f2515g.addAll(g6);
        }
        return this.f2515g;
    }

    void u(View view, Rect rect) {
        androidx.coordinatorlayout.widget.b.a(this, view, rect);
    }

    void v(View view, int i6, Rect rect, Rect rect2) {
        d dVar = (d) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        w(view, i6, rect, rect2, dVar, measuredWidth, measuredHeight);
        d(dVar, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f2528t) {
            return false;
        }
        return true;
    }

    void y(View view, Rect rect) {
        rect.set(((d) view.getLayoutParams()).h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    d z(View view) {
        d dVar = (d) view.getLayoutParams();
        if (!dVar.f2536b) {
            if (view instanceof AttachedBehavior) {
                b behavior = ((AttachedBehavior) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                dVar.o(behavior);
                dVar.f2536b = true;
                return dVar;
            }
            DefaultBehavior defaultBehavior = null;
            for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                defaultBehavior = (DefaultBehavior) cls.getAnnotation(DefaultBehavior.class);
                if (defaultBehavior != null) {
                    break;
                }
            }
            if (defaultBehavior != null) {
                try {
                    dVar.o((b) defaultBehavior.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e6) {
                    Log.e("CoordinatorLayout", "Default behavior class " + defaultBehavior.value().getName() + " could not be instantiated. Did you forget a default constructor?", e6);
                }
            }
            dVar.f2536b = true;
        }
        return dVar;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        TypedArray obtainStyledAttributes;
        CoordinatorLayout coordinatorLayout;
        Context context2;
        this.f2512b = new ArrayList();
        this.f2513e = new androidx.coordinatorlayout.widget.a();
        this.f2514f = new ArrayList();
        this.f2515g = new ArrayList();
        this.f2517i = new int[2];
        this.f2518j = new int[2];
        this.f2531w = new m(this);
        if (i6 == 0) {
            obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o.c.f13946b, 0, o.b.f13944a);
        } else {
            obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o.c.f13946b, i6, 0);
        }
        TypedArray typedArray = obtainStyledAttributes;
        if (Build.VERSION.SDK_INT < 29) {
            coordinatorLayout = this;
            context2 = context;
        } else if (i6 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, o.c.f13946b, attributeSet, typedArray, 0, o.b.f13944a);
        } else {
            context2 = context;
            coordinatorLayout = this;
            coordinatorLayout.saveAttributeDataForStyleable(context2, o.c.f13946b, attributeSet, typedArray, i6, 0);
        }
        int resourceId = typedArray.getResourceId(o.c.f13947c, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f2521m = resources.getIntArray(resourceId);
            float f6 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f2521m.length;
            for (int i7 = 0; i7 < length; i7++) {
                coordinatorLayout.f2521m[i7] = (int) (r12[i7] * f6);
            }
        }
        coordinatorLayout.f2528t = typedArray.getDrawable(o.c.f13948d);
        typedArray.recycle();
        Y();
        super.setOnHierarchyChangeListener(new c());
        if (ViewCompat.z(this) == 0) {
            ViewCompat.z0(this, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        SparseArray f2532f;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator {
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
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f2532f = new SparseArray(readInt);
            for (int i6 = 0; i6 < readInt; i6++) {
                this.f2532f.append(iArr[i6], readParcelableArray[i6]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            int i7;
            super.writeToParcel(parcel, i6);
            SparseArray sparseArray = this.f2532f;
            if (sparseArray != null) {
                i7 = sparseArray.size();
            } else {
                i7 = 0;
            }
            parcel.writeInt(i7);
            int[] iArr = new int[i7];
            Parcelable[] parcelableArr = new Parcelable[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                iArr[i8] = this.f2532f.keyAt(i8);
                parcelableArr[i8] = (Parcelable) this.f2532f.valueAt(i8);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i6);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        b f2535a;

        /* renamed from: b, reason: collision with root package name */
        boolean f2536b;

        /* renamed from: c, reason: collision with root package name */
        public int f2537c;

        /* renamed from: d, reason: collision with root package name */
        public int f2538d;

        /* renamed from: e, reason: collision with root package name */
        public int f2539e;

        /* renamed from: f, reason: collision with root package name */
        int f2540f;

        /* renamed from: g, reason: collision with root package name */
        public int f2541g;

        /* renamed from: h, reason: collision with root package name */
        public int f2542h;

        /* renamed from: i, reason: collision with root package name */
        int f2543i;

        /* renamed from: j, reason: collision with root package name */
        int f2544j;

        /* renamed from: k, reason: collision with root package name */
        View f2545k;

        /* renamed from: l, reason: collision with root package name */
        View f2546l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f2547m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f2548n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f2549o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f2550p;

        /* renamed from: q, reason: collision with root package name */
        final Rect f2551q;

        /* renamed from: r, reason: collision with root package name */
        Object f2552r;

        public d(int i6, int i7) {
            super(i6, i7);
            this.f2536b = false;
            this.f2537c = 0;
            this.f2538d = 0;
            this.f2539e = -1;
            this.f2540f = -1;
            this.f2541g = 0;
            this.f2542h = 0;
            this.f2551q = new Rect();
        }

        private void n(View view, CoordinatorLayout coordinatorLayout) {
            View findViewById = coordinatorLayout.findViewById(this.f2540f);
            this.f2545k = findViewById;
            if (findViewById != null) {
                if (findViewById == coordinatorLayout) {
                    if (coordinatorLayout.isInEditMode()) {
                        this.f2546l = null;
                        this.f2545k = null;
                        return;
                    }
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                for (ViewParent parent = findViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                    if (parent == view) {
                        if (coordinatorLayout.isInEditMode()) {
                            this.f2546l = null;
                            this.f2545k = null;
                            return;
                        }
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    if (parent instanceof View) {
                        findViewById = parent;
                    }
                }
                this.f2546l = findViewById;
                return;
            }
            if (coordinatorLayout.isInEditMode()) {
                this.f2546l = null;
                this.f2545k = null;
                return;
            }
            throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f2540f) + " to anchor view " + view);
        }

        private boolean s(View view, int i6) {
            int b7 = androidx.core.view.e.b(((d) view.getLayoutParams()).f2541g, i6);
            if (b7 != 0 && (androidx.core.view.e.b(this.f2542h, i6) & b7) == b7) {
                return true;
            }
            return false;
        }

        private boolean t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f2545k.getId() != this.f2540f) {
                return false;
            }
            View view2 = this.f2545k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent != null && parent != view) {
                    if (parent instanceof View) {
                        view2 = parent;
                    }
                } else {
                    this.f2546l = null;
                    this.f2545k = null;
                    return false;
                }
            }
            this.f2546l = view2;
            return true;
        }

        boolean a() {
            if (this.f2545k == null && this.f2540f != -1) {
                return true;
            }
            return false;
        }

        boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 != this.f2546l && !s(view2, ViewCompat.B(coordinatorLayout))) {
                b bVar = this.f2535a;
                if (bVar == null || !bVar.e(coordinatorLayout, view, view2)) {
                    return false;
                }
                return true;
            }
            return true;
        }

        boolean c() {
            if (this.f2535a == null) {
                this.f2547m = false;
            }
            return this.f2547m;
        }

        View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f2540f == -1) {
                this.f2546l = null;
                this.f2545k = null;
                return null;
            }
            if (this.f2545k == null || !t(view, coordinatorLayout)) {
                n(view, coordinatorLayout);
            }
            return this.f2545k;
        }

        public int e() {
            return this.f2540f;
        }

        public b f() {
            return this.f2535a;
        }

        boolean g() {
            return this.f2550p;
        }

        Rect h() {
            return this.f2551q;
        }

        boolean i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z6;
            boolean z7 = this.f2547m;
            if (z7) {
                return true;
            }
            b bVar = this.f2535a;
            if (bVar != null) {
                z6 = bVar.a(coordinatorLayout, view);
            } else {
                z6 = false;
            }
            boolean z8 = z6 | z7;
            this.f2547m = z8;
            return z8;
        }

        boolean j(int i6) {
            if (i6 != 0) {
                if (i6 != 1) {
                    return false;
                }
                return this.f2549o;
            }
            return this.f2548n;
        }

        void k() {
            this.f2550p = false;
        }

        void l(int i6) {
            r(i6, false);
        }

        void m() {
            this.f2547m = false;
        }

        public void o(b bVar) {
            b bVar2 = this.f2535a;
            if (bVar2 != bVar) {
                if (bVar2 != null) {
                    bVar2.j();
                }
                this.f2535a = bVar;
                this.f2552r = null;
                this.f2536b = true;
                if (bVar != null) {
                    bVar.g(this);
                }
            }
        }

        void p(boolean z6) {
            this.f2550p = z6;
        }

        void q(Rect rect) {
            this.f2551q.set(rect);
        }

        void r(int i6, boolean z6) {
            if (i6 != 0) {
                if (i6 != 1) {
                    return;
                }
                this.f2549o = z6;
                return;
            }
            this.f2548n = z6;
        }

        d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2536b = false;
            this.f2537c = 0;
            this.f2538d = 0;
            this.f2539e = -1;
            this.f2540f = -1;
            this.f2541g = 0;
            this.f2542h = 0;
            this.f2551q = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o.c.f13949e);
            this.f2537c = obtainStyledAttributes.getInteger(o.c.f13950f, 0);
            this.f2540f = obtainStyledAttributes.getResourceId(o.c.f13951g, -1);
            this.f2538d = obtainStyledAttributes.getInteger(o.c.f13952h, 0);
            this.f2539e = obtainStyledAttributes.getInteger(o.c.f13956l, -1);
            this.f2541g = obtainStyledAttributes.getInt(o.c.f13955k, 0);
            this.f2542h = obtainStyledAttributes.getInt(o.c.f13954j, 0);
            int i6 = o.c.f13953i;
            boolean hasValue = obtainStyledAttributes.hasValue(i6);
            this.f2536b = hasValue;
            if (hasValue) {
                this.f2535a = CoordinatorLayout.L(context, attributeSet, obtainStyledAttributes.getString(i6));
            }
            obtainStyledAttributes.recycle();
            b bVar = this.f2535a;
            if (bVar != null) {
                bVar.g(this);
            }
        }

        public d(d dVar) {
            super((ViewGroup.MarginLayoutParams) dVar);
            this.f2536b = false;
            this.f2537c = 0;
            this.f2538d = 0;
            this.f2539e = -1;
            this.f2540f = -1;
            this.f2541g = 0;
            this.f2542h = 0;
            this.f2551q = new Rect();
        }

        public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2536b = false;
            this.f2537c = 0;
            this.f2538d = 0;
            this.f2539e = -1;
            this.f2540f = -1;
            this.f2541g = 0;
            this.f2542h = 0;
            this.f2551q = new Rect();
        }

        public d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2536b = false;
            this.f2537c = 0;
            this.f2538d = 0;
            this.f2539e = -1;
            this.f2540f = -1;
            this.f2541g = 0;
            this.f2542h = 0;
            this.f2551q = new Rect();
        }
    }
}
