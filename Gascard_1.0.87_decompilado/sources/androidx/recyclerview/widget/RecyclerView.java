package androidx.recyclerview.widget;

import B.AbstractC0025m0;
import B0.RunnableC0053p;
import D3.b;
import E2.a;
import F3.f;
import G2.d;
import G5.i;
import L0.AbstractC0128o;
import L0.B;
import L0.C;
import L0.C0115b;
import L0.C0120g;
import L0.D;
import L0.E;
import L0.G;
import L0.InterpolatorC0127n;
import L0.O;
import L0.RunnableC0122i;
import L0.p;
import L0.q;
import L0.r;
import L0.s;
import L0.t;
import L0.u;
import L0.v;
import L0.w;
import L0.x;
import L0.y;
import Q3.c;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.ScrollingView;
import j0.AbstractC1358f;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import n0.AbstractC1445A;
import n0.AbstractC1471s;
import n0.AbstractC1473u;
import n0.C1459f;
import n0.InterfaceC1458e;
import n0.z;
import n1.h;
import o4.C1501b;
import q2.C1567k;
import r0.AbstractC1632b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, InterfaceC1458e {

    /* renamed from: a1, reason: collision with root package name */
    public static final int[] f6098a1 = {R.attr.nestedScrollingEnabled};
    public static final int[] b1 = {R.attr.clipToPadding};

    /* renamed from: c1, reason: collision with root package name */
    public static final Class[] f6099c1;

    /* renamed from: d1, reason: collision with root package name */
    public static final InterpolatorC0127n f6100d1;

    /* renamed from: A0, reason: collision with root package name */
    public int f6101A0;

    /* renamed from: B0, reason: collision with root package name */
    public int f6102B0;

    /* renamed from: C0, reason: collision with root package name */
    public VelocityTracker f6103C0;

    /* renamed from: D0, reason: collision with root package name */
    public int f6104D0;

    /* renamed from: E0, reason: collision with root package name */
    public int f6105E0;

    /* renamed from: F0, reason: collision with root package name */
    public int f6106F0;

    /* renamed from: G0, reason: collision with root package name */
    public int f6107G0;

    /* renamed from: H, reason: collision with root package name */
    public final y f6108H;

    /* renamed from: H0, reason: collision with root package name */
    public int f6109H0;

    /* renamed from: I0, reason: collision with root package name */
    public final int f6110I0;

    /* renamed from: J0, reason: collision with root package name */
    public final int f6111J0;

    /* renamed from: K0, reason: collision with root package name */
    public final float f6112K0;

    /* renamed from: L, reason: collision with root package name */
    public B f6113L;

    /* renamed from: L0, reason: collision with root package name */
    public final float f6114L0;

    /* renamed from: M, reason: collision with root package name */
    public final C1567k f6115M;

    /* renamed from: M0, reason: collision with root package name */
    public boolean f6116M0;

    /* renamed from: N0, reason: collision with root package name */
    public final E f6117N0;

    /* renamed from: O0, reason: collision with root package name */
    public RunnableC0122i f6118O0;

    /* renamed from: P0, reason: collision with root package name */
    public final d f6119P0;

    /* renamed from: Q, reason: collision with root package name */
    public final C1567k f6120Q;

    /* renamed from: Q0, reason: collision with root package name */
    public final C f6121Q0;

    /* renamed from: R0, reason: collision with root package name */
    public ArrayList f6122R0;

    /* renamed from: S0, reason: collision with root package name */
    public final C1501b f6123S0;

    /* renamed from: T0, reason: collision with root package name */
    public G f6124T0;
    public C1459f U0;

    /* renamed from: V0, reason: collision with root package name */
    public final int[] f6125V0;

    /* renamed from: W0, reason: collision with root package name */
    public final int[] f6126W0;

    /* renamed from: X0, reason: collision with root package name */
    public final int[] f6127X0;

    /* renamed from: Y0, reason: collision with root package name */
    public final ArrayList f6128Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public final RunnableC0053p f6129Z0;

    /* renamed from: a0, reason: collision with root package name */
    public final f f6130a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f6131b0;

    /* renamed from: c0, reason: collision with root package name */
    public final Rect f6132c0;

    /* renamed from: d0, reason: collision with root package name */
    public final Rect f6133d0;

    /* renamed from: e0, reason: collision with root package name */
    public s f6134e0;

    /* renamed from: f0, reason: collision with root package name */
    public final ArrayList f6135f0;

    /* renamed from: g0, reason: collision with root package name */
    public final ArrayList f6136g0;
    public C0120g h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f6137i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f6138j0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f6139k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f6140l0;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f6141m0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f6142n0;

    /* renamed from: o0, reason: collision with root package name */
    public int f6143o0;

    /* renamed from: p0, reason: collision with root package name */
    public final AccessibilityManager f6144p0;

    /* renamed from: q0, reason: collision with root package name */
    public boolean f6145q0;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f6146r0;

    /* renamed from: s0, reason: collision with root package name */
    public int f6147s0;
    public final int t0;

    /* renamed from: u0, reason: collision with root package name */
    public q f6148u0;

    /* renamed from: v0, reason: collision with root package name */
    public EdgeEffect f6149v0;

    /* renamed from: w0, reason: collision with root package name */
    public EdgeEffect f6150w0;

    /* renamed from: x0, reason: collision with root package name */
    public EdgeEffect f6151x0;

    /* renamed from: y0, reason: collision with root package name */
    public EdgeEffect f6152y0;

    /* renamed from: z0, reason: collision with root package name */
    public r f6153z0;

    /* JADX WARN: Type inference failed for: r0v6, types: [L0.n, java.lang.Object] */
    static {
        Class cls = Integer.TYPE;
        f6099c1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f6100d1 = new Object();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [L0.q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, L0.c, L0.r] */
    /* JADX WARN: Type inference failed for: r2v15, types: [G2.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Object, L0.C] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object, o4.b] */
    public RecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        float a6;
        float a7;
        boolean z3;
        int i6;
        ClassLoader classLoader;
        Constructor constructor;
        this.f6108H = new y(this);
        this.f6130a0 = new f();
        this.f6132c0 = new Rect();
        this.f6133d0 = new Rect();
        new RectF();
        this.f6135f0 = new ArrayList();
        this.f6136g0 = new ArrayList();
        this.f6140l0 = 0;
        this.f6145q0 = false;
        this.f6146r0 = false;
        this.f6147s0 = 0;
        this.t0 = 0;
        this.f6148u0 = new Object();
        ?? obj = new Object();
        Object[] objArr = null;
        obj.f1846a = null;
        obj.f1847b = new ArrayList();
        obj.f1848c = 250L;
        obj.f1849d = 250L;
        obj.f1789e = new ArrayList();
        obj.f1790f = new ArrayList();
        obj.f1791g = new ArrayList();
        obj.f1792h = new ArrayList();
        obj.f1793i = new ArrayList();
        obj.j = new ArrayList();
        obj.f1794k = new ArrayList();
        obj.f1795l = new ArrayList();
        obj.f1796m = new ArrayList();
        obj.f1797n = new ArrayList();
        obj.f1798o = new ArrayList();
        this.f6153z0 = obj;
        this.f6101A0 = 0;
        this.f6102B0 = -1;
        this.f6112K0 = Float.MIN_VALUE;
        this.f6114L0 = Float.MIN_VALUE;
        boolean z4 = true;
        this.f6116M0 = true;
        this.f6117N0 = new E(this);
        this.f6119P0 = new Object();
        ?? obj2 = new Object();
        obj2.f1746a = 0;
        obj2.f1747b = false;
        obj2.f1748c = false;
        obj2.f1749d = false;
        obj2.f1750e = false;
        this.f6121Q0 = obj2;
        ?? obj3 = new Object();
        this.f6123S0 = obj3;
        this.f6125V0 = new int[2];
        this.f6126W0 = new int[2];
        this.f6127X0 = new int[2];
        this.f6128Y0 = new ArrayList();
        this.f6129Z0 = new RunnableC0053p(8, this);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b1, 0, 0);
            this.f6131b0 = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        } else {
            this.f6131b0 = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f6109H0 = viewConfiguration.getScaledTouchSlop();
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            Method method = AbstractC1445A.f12034a;
            a6 = a.f(viewConfiguration);
        } else {
            a6 = AbstractC1445A.a(viewConfiguration, context);
        }
        this.f6112K0 = a6;
        if (i7 >= 26) {
            a7 = a.g(viewConfiguration);
        } else {
            a7 = AbstractC1445A.a(viewConfiguration, context);
        }
        this.f6114L0 = a7;
        this.f6110I0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6111J0 = viewConfiguration.getScaledMaximumFlingVelocity();
        if (getOverScrollMode() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        setWillNotDraw(z3);
        this.f6153z0.f1846a = obj3;
        this.f6115M = new C1567k(new h(this));
        this.f6120Q = new C1567k(new c(11, this));
        Field field = z.f12105a;
        if (i7 >= 26) {
            i6 = AbstractC1473u.a(this);
        } else {
            i6 = 0;
        }
        if (i6 == 0 && i7 >= 26) {
            AbstractC1473u.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f6144p0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new G(this));
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, K0.a.f1625a, 0, 0);
            String string = obtainStyledAttributes2.getString(7);
            if (obtainStyledAttributes2.getInt(1, -1) == -1) {
                setDescendantFocusability(262144);
            }
            if (obtainStyledAttributes2.getBoolean(2, false)) {
                StateListDrawable stateListDrawable = (StateListDrawable) obtainStyledAttributes2.getDrawable(5);
                Drawable drawable = obtainStyledAttributes2.getDrawable(6);
                StateListDrawable stateListDrawable2 = (StateListDrawable) obtainStyledAttributes2.getDrawable(3);
                Drawable drawable2 = obtainStyledAttributes2.getDrawable(4);
                if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
                    Resources resources = getContext().getResources();
                    new C0120g(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.github.dart_lang.jni.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.github.dart_lang.jni.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.github.dart_lang.jni.R.dimen.fastscroll_margin));
                } else {
                    throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + h());
                }
            }
            obtainStyledAttributes2.recycle();
            if (string != null) {
                String trim = string.trim();
                if (!trim.isEmpty()) {
                    if (trim.charAt(0) == '.') {
                        trim = context.getPackageName() + trim;
                    } else if (!trim.contains(".")) {
                        trim = RecyclerView.class.getPackage().getName() + '.' + trim;
                    }
                    String str = trim;
                    try {
                        if (isInEditMode()) {
                            classLoader = getClass().getClassLoader();
                        } else {
                            classLoader = context.getClassLoader();
                        }
                        Class<? extends U> asSubclass = classLoader.loadClass(str).asSubclass(s.class);
                        try {
                            constructor = asSubclass.getConstructor(f6099c1);
                            objArr = new Object[]{context, attributeSet, 0, 0};
                        } catch (NoSuchMethodException e5) {
                            try {
                                constructor = asSubclass.getConstructor(null);
                            } catch (NoSuchMethodException e6) {
                                e6.initCause(e5);
                                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e6);
                            }
                        }
                        constructor.setAccessible(true);
                        setLayoutManager((s) constructor.newInstance(objArr));
                    } catch (ClassCastException e7) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e7);
                    } catch (ClassNotFoundException e8) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e8);
                    } catch (IllegalAccessException e9) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e9);
                    } catch (InstantiationException e10) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e10);
                    } catch (InvocationTargetException e11) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e11);
                    }
                }
            }
            TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f6098a1, 0, 0);
            z4 = obtainStyledAttributes3.getBoolean(0, true);
            obtainStyledAttributes3.recycle();
        } else {
            setDescendantFocusability(262144);
        }
        setNestedScrollingEnabled(z4);
    }

    private C1459f getScrollingChildHelper() {
        if (this.U0 == null) {
            this.U0 = new C1459f(this);
        }
        return this.U0;
    }

    public static void j(View view) {
        if (view == null) {
            return;
        }
        ((t) view.getLayoutParams()).getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i6, int i7) {
        s sVar = this.f6134e0;
        if (sVar != null) {
            sVar.getClass();
        }
        super.addFocusables(arrayList, i6, i7);
    }

    public final void b(String str) {
        if (this.f6147s0 > 0) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + h());
            }
            throw new IllegalStateException(str);
        }
        if (this.t0 > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + h()));
        }
    }

    public final void c(int i6, int i7) {
        boolean z3;
        EdgeEffect edgeEffect = this.f6149v0;
        if (edgeEffect != null && !edgeEffect.isFinished() && i6 > 0) {
            this.f6149v0.onRelease();
            z3 = this.f6149v0.isFinished();
        } else {
            z3 = false;
        }
        EdgeEffect edgeEffect2 = this.f6151x0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i6 < 0) {
            this.f6151x0.onRelease();
            z3 |= this.f6151x0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f6150w0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i7 > 0) {
            this.f6150w0.onRelease();
            z3 |= this.f6150w0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f6152y0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i7 < 0) {
            this.f6152y0.onRelease();
            z3 |= this.f6152y0.isFinished();
        }
        if (z3) {
            Field field = z.f12105a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof t) && this.f6134e0.d((t) layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        s sVar = this.f6134e0;
        if (sVar != null && sVar.b()) {
            return this.f6134e0.f(this.f6121Q0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        s sVar = this.f6134e0;
        if (sVar != null && sVar.b()) {
            this.f6134e0.g(this.f6121Q0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        s sVar = this.f6134e0;
        if (sVar != null && sVar.b()) {
            return this.f6134e0.h(this.f6121Q0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        s sVar = this.f6134e0;
        if (sVar != null && sVar.c()) {
            return this.f6134e0.i(this.f6121Q0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        s sVar = this.f6134e0;
        if (sVar != null && sVar.c()) {
            this.f6134e0.j(this.f6121Q0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
        s sVar = this.f6134e0;
        if (sVar != null && sVar.c()) {
            return this.f6134e0.k(this.f6121Q0);
        }
        return 0;
    }

    public final void d() {
        if (this.f6139k0 && !this.f6145q0) {
            C1567k c1567k = this.f6115M;
            if (((ArrayList) c1567k.f12439M).size() > 0) {
                c1567k.getClass();
                if (((ArrayList) c1567k.f12439M).size() > 0) {
                    int i6 = AbstractC1358f.f11354a;
                    Trace.beginSection("RV FullInvalidate");
                    Log.e("RecyclerView", "No adapter attached; skipping layout");
                    Trace.endSection();
                    return;
                }
                return;
            }
            return;
        }
        int i7 = AbstractC1358f.f11354a;
        Trace.beginSection("RV FullInvalidate");
        Log.e("RecyclerView", "No adapter attached; skipping layout");
        Trace.endSection();
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f2, float f6, boolean z3) {
        return getScrollingChildHelper().a(f2, f6, z3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f2, float f6) {
        return getScrollingChildHelper().b(f2, f6);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i6, i7, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return getScrollingChildHelper().d(i6, i7, i8, i9, iArr, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z3;
        boolean z4;
        int i6;
        boolean z6;
        boolean z7;
        int i7;
        super.draw(canvas);
        ArrayList arrayList = this.f6135f0;
        int size = arrayList.size();
        boolean z8 = false;
        int i8 = 0;
        while (true) {
            z3 = true;
            if (i8 >= size) {
                break;
            }
            C0120g c0120g = (C0120g) arrayList.get(i8);
            if (c0120g.f1814l == c0120g.f1816n.getWidth() && c0120g.f1815m == c0120g.f1816n.getHeight()) {
                if (c0120g.f1824v != 0) {
                    if (c0120g.f1817o) {
                        int i9 = c0120g.f1814l;
                        int i10 = c0120g.f1807d;
                        int i11 = i9 - i10;
                        int i12 = 0 - (0 / 2);
                        StateListDrawable stateListDrawable = c0120g.f1805b;
                        stateListDrawable.setBounds(0, 0, i10, 0);
                        Drawable drawable = c0120g.f1806c;
                        drawable.setBounds(0, 0, c0120g.f1808e, c0120g.f1815m);
                        RecyclerView recyclerView = c0120g.f1816n;
                        Field field = z.f12105a;
                        if (recyclerView.getLayoutDirection() == 1) {
                            drawable.draw(canvas);
                            canvas.translate(i10, i12);
                            canvas.scale(-1.0f, 1.0f);
                            stateListDrawable.draw(canvas);
                            canvas.scale(1.0f, 1.0f);
                            canvas.translate(-i10, -i12);
                        } else {
                            canvas.translate(i11, 0.0f);
                            drawable.draw(canvas);
                            canvas.translate(0.0f, i12);
                            stateListDrawable.draw(canvas);
                            canvas.translate(-i11, -i12);
                        }
                    }
                    if (c0120g.f1818p) {
                        int i13 = c0120g.f1815m;
                        int i14 = c0120g.f1811h;
                        int i15 = i13 - i14;
                        StateListDrawable stateListDrawable2 = c0120g.f1809f;
                        stateListDrawable2.setBounds(0, 0, 0, i14);
                        Drawable drawable2 = c0120g.f1810g;
                        drawable2.setBounds(0, 0, c0120g.f1814l, c0120g.f1812i);
                        canvas.translate(0.0f, i15);
                        drawable2.draw(canvas);
                        canvas.translate(0 - (0 / 2), 0.0f);
                        stateListDrawable2.draw(canvas);
                        canvas.translate(-r8, -i15);
                    }
                }
            } else {
                c0120g.f1814l = c0120g.f1816n.getWidth();
                c0120g.f1815m = c0120g.f1816n.getHeight();
                c0120g.e(0);
            }
            i8++;
        }
        EdgeEffect edgeEffect = this.f6149v0;
        if (edgeEffect != null && !edgeEffect.isFinished()) {
            int save = canvas.save();
            if (this.f6131b0) {
                i7 = getPaddingBottom();
            } else {
                i7 = 0;
            }
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + i7, 0.0f);
            EdgeEffect edgeEffect2 = this.f6149v0;
            if (edgeEffect2 != null && edgeEffect2.draw(canvas)) {
                z4 = true;
            } else {
                z4 = false;
            }
            canvas.restoreToCount(save);
        } else {
            z4 = false;
        }
        EdgeEffect edgeEffect3 = this.f6150w0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f6131b0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f6150w0;
            if (edgeEffect4 != null && edgeEffect4.draw(canvas)) {
                z7 = true;
            } else {
                z7 = false;
            }
            z4 |= z7;
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f6151x0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            if (this.f6131b0) {
                i6 = getPaddingTop();
            } else {
                i6 = 0;
            }
            canvas.rotate(90.0f);
            canvas.translate(-i6, -width);
            EdgeEffect edgeEffect6 = this.f6151x0;
            if (edgeEffect6 != null && edgeEffect6.draw(canvas)) {
                z6 = true;
            } else {
                z6 = false;
            }
            z4 |= z6;
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f6152y0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f6131b0) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f6152y0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z8 = true;
            }
            z4 |= z8;
            canvas.restoreToCount(save4);
        }
        if (z4 || this.f6153z0 == null || arrayList.size() <= 0 || !this.f6153z0.b()) {
            z3 = z4;
        }
        if (z3) {
            Field field2 = z.f12105a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(int i6, int i7) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        Field field = z.f12105a;
        setMeasuredDimension(s.e(i6, paddingRight, getMinimumWidth()), s.e(i7, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final boolean f(int i6, int i7, int i8, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i6, i7, i8, iArr, iArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c2, code lost:
    
        if (r4 > 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e0, code lost:
    
        if (r7 > 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e3, code lost:
    
        if (r4 < 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e6, code lost:
    
        if (r7 < 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ee, code lost:
    
        if ((r7 * r1) < 0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f6, code lost:
    
        if ((r7 * r1) > 0) goto L83;
     */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i6) {
        int i7;
        int i8;
        this.f6134e0.getClass();
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i6);
        if (findNextFocus != null && !findNextFocus.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i6);
            }
            o(findNextFocus, null);
            return view;
        }
        if (findNextFocus != null && findNextFocus != this && i(findNextFocus) != null) {
            if (view != null && i(view) != null) {
                int width = view.getWidth();
                int height = view.getHeight();
                Rect rect = this.f6132c0;
                char c6 = 0;
                rect.set(0, 0, width, height);
                int width2 = findNextFocus.getWidth();
                int height2 = findNextFocus.getHeight();
                Rect rect2 = this.f6133d0;
                rect2.set(0, 0, width2, height2);
                offsetDescendantRectToMyCoords(view, rect);
                offsetDescendantRectToMyCoords(findNextFocus, rect2);
                RecyclerView recyclerView = this.f6134e0.f1851b;
                Field field = z.f12105a;
                if (recyclerView.getLayoutDirection() == 1) {
                    i7 = -1;
                } else {
                    i7 = 1;
                }
                int i9 = rect.left;
                int i10 = rect2.left;
                if ((i9 < i10 || rect.right <= i10) && rect.right < rect2.right) {
                    i8 = 1;
                } else {
                    int i11 = rect.right;
                    int i12 = rect2.right;
                    if ((i11 > i12 || i9 >= i12) && i9 > i10) {
                        i8 = -1;
                    } else {
                        i8 = 0;
                    }
                }
                int i13 = rect.top;
                int i14 = rect2.top;
                if ((i13 < i14 || rect.bottom <= i14) && rect.bottom < rect2.bottom) {
                    c6 = 1;
                } else {
                    int i15 = rect.bottom;
                    int i16 = rect2.bottom;
                    if ((i15 > i16 || i13 >= i16) && i13 > i14) {
                        c6 = 65535;
                    }
                }
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 17) {
                            if (i6 != 33) {
                                if (i6 != 66) {
                                    if (i6 != 130) {
                                        throw new IllegalArgumentException("Invalid direction: " + i6 + h());
                                    }
                                }
                            }
                        }
                    } else if (c6 <= 0) {
                        if (c6 == 0) {
                        }
                    }
                } else if (c6 >= 0) {
                    if (c6 == 0) {
                    }
                }
            }
            return findNextFocus;
        }
        return super.focusSearch(view, i6);
    }

    public final boolean g(int[] iArr, int i6) {
        return getScrollingChildHelper().d(0, 0, 0, 0, iArr, i6, null);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        s sVar = this.f6134e0;
        if (sVar != null) {
            return sVar.l();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        s sVar = this.f6134e0;
        if (sVar != null) {
            return sVar.m(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    public AbstractC0128o getAdapter() {
        return null;
    }

    @Override // android.view.View
    public int getBaseline() {
        s sVar = this.f6134e0;
        if (sVar != null) {
            sVar.getClass();
            return -1;
        }
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i6, int i7) {
        return super.getChildDrawingOrder(i6, i7);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f6131b0;
    }

    public G getCompatAccessibilityDelegate() {
        return this.f6124T0;
    }

    public q getEdgeEffectFactory() {
        return this.f6148u0;
    }

    public r getItemAnimator() {
        return this.f6153z0;
    }

    public int getItemDecorationCount() {
        return this.f6135f0.size();
    }

    public s getLayoutManager() {
        return this.f6134e0;
    }

    public int getMaxFlingVelocity() {
        return this.f6111J0;
    }

    public int getMinFlingVelocity() {
        return this.f6110I0;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public u getOnFlingListener() {
        return null;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f6116M0;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, L0.x] */
    public x getRecycledViewPool() {
        y yVar = this.f6108H;
        if (yVar.f1865e == null) {
            ?? obj = new Object();
            obj.f1859a = new SparseArray();
            obj.f1860b = 0;
            yVar.f1865e = obj;
        }
        return yVar.f1865e;
    }

    public int getScrollState() {
        return this.f6101A0;
    }

    public final String h() {
        return " " + super.toString() + ", adapter:null, layout:" + this.f6134e0 + ", context:" + getContext();
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View i(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return null;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f6137i0;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f12082d;
    }

    public final boolean k() {
        return getScrollingChildHelper().f(1);
    }

    public final boolean l() {
        if (this.f6139k0 && !this.f6145q0 && ((ArrayList) this.f6115M.f12439M).size() <= 0) {
            return false;
        }
        return true;
    }

    public final void m() {
        int x6 = this.f6120Q.x();
        for (int i6 = 0; i6 < x6; i6++) {
            ((t) this.f6120Q.w(i6).getLayoutParams()).f1858b = true;
        }
        ArrayList arrayList = this.f6108H.f1862b;
        if (arrayList.size() > 0) {
            throw AbstractC0025m0.g(arrayList, 0);
        }
    }

    public final void n(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6102B0) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.f6102B0 = motionEvent.getPointerId(i6);
            int x6 = (int) (motionEvent.getX(i6) + 0.5f);
            this.f6106F0 = x6;
            this.f6104D0 = x6;
            int y2 = (int) (motionEvent.getY(i6) + 0.5f);
            this.f6107G0 = y2;
            this.f6105E0 = y2;
        }
    }

    public final void o(View view, View view2) {
        View view3;
        boolean z3;
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view;
        }
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f6132c0;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof t) {
            t tVar = (t) layoutParams;
            if (!tVar.f1858b) {
                Rect rect2 = tVar.f1857a;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        s sVar = this.f6134e0;
        boolean z4 = !this.f6139k0;
        if (view2 == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sVar.G(this, view, this.f6132c0, z4, z3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        if (r1 >= 30.0f) goto L19;
     */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, L0.i] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAttachedToWindow() {
        float f2;
        super.onAttachedToWindow();
        boolean z3 = false;
        this.f6147s0 = 0;
        this.f6137i0 = true;
        if (this.f6139k0 && !isLayoutRequested()) {
            z3 = true;
        }
        this.f6139k0 = z3;
        s sVar = this.f6134e0;
        if (sVar != null) {
            sVar.f1854e = true;
        }
        ThreadLocal threadLocal = RunnableC0122i.f1831X;
        RunnableC0122i runnableC0122i = (RunnableC0122i) threadLocal.get();
        this.f6118O0 = runnableC0122i;
        if (runnableC0122i == null) {
            ?? obj = new Object();
            obj.f1833H = new ArrayList();
            obj.f1836Q = new ArrayList();
            this.f6118O0 = obj;
            Field field = z.f12105a;
            Display display = getDisplay();
            if (!isInEditMode() && display != null) {
                f2 = display.getRefreshRate();
            }
            f2 = 60.0f;
            RunnableC0122i runnableC0122i2 = this.f6118O0;
            runnableC0122i2.f1835M = 1.0E9f / f2;
            threadLocal.set(runnableC0122i2);
        }
        this.f6118O0.f1833H.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Object obj;
        super.onDetachedFromWindow();
        r rVar = this.f6153z0;
        if (rVar != null) {
            rVar.a();
        }
        setScrollState(0);
        E e5 = this.f6117N0;
        e5.f1757Z.removeCallbacks(e5);
        e5.f1753M.abortAnimation();
        this.f6137i0 = false;
        s sVar = this.f6134e0;
        if (sVar != null) {
            sVar.f1854e = false;
            sVar.z(this);
        }
        this.f6128Y0.clear();
        removeCallbacks(this.f6129Z0);
        this.f6130a0.getClass();
        do {
            b bVar = O.f1785a;
            Object[] objArr = (Object[]) bVar.f748b;
            int i6 = bVar.f747a;
            obj = null;
            if (i6 > 0) {
                int i7 = i6 - 1;
                Object obj2 = objArr[i7];
                i.d("null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool", obj2);
                objArr[i7] = null;
                bVar.f747a--;
                obj = obj2;
            }
        } while (obj != null);
        RunnableC0122i runnableC0122i = this.f6118O0;
        if (runnableC0122i != null) {
            runnableC0122i.f1833H.remove(this);
            this.f6118O0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f6135f0;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C0120g) arrayList.get(i6)).getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        float f6;
        if (this.f6134e0 != null && !this.f6141m0 && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                if (this.f6134e0.c()) {
                    f2 = -motionEvent.getAxisValue(9);
                } else {
                    f2 = 0.0f;
                }
                if (this.f6134e0.b()) {
                    f6 = motionEvent.getAxisValue(10);
                    if (f2 == 0.0f || f6 != 0.0f) {
                        q((int) (f6 * this.f6112K0), (int) (f2 * this.f6114L0), motionEvent);
                    }
                }
                f6 = 0.0f;
                if (f2 == 0.0f) {
                }
                q((int) (f6 * this.f6112K0), (int) (f2 * this.f6114L0), motionEvent);
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.f6134e0.c()) {
                        f2 = -axisValue;
                        f6 = 0.0f;
                        if (f2 == 0.0f) {
                        }
                        q((int) (f6 * this.f6112K0), (int) (f2 * this.f6114L0), motionEvent);
                    } else if (this.f6134e0.b()) {
                        f6 = axisValue;
                        f2 = 0.0f;
                        if (f2 == 0.0f) {
                        }
                        q((int) (f6 * this.f6112K0), (int) (f2 * this.f6114L0), motionEvent);
                    }
                }
                f2 = 0.0f;
                f6 = 0.0f;
                if (f2 == 0.0f) {
                }
                q((int) (f6 * this.f6112K0), (int) (f2 * this.f6114L0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        if (!this.f6141m0) {
            int action = motionEvent.getAction();
            if (action == 3 || action == 0) {
                this.h0 = null;
            }
            ArrayList arrayList = this.f6136g0;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                C0120g c0120g = (C0120g) arrayList.get(i6);
                if (c0120g.c(motionEvent) && action != 3) {
                    this.h0 = c0120g;
                    p();
                    setScrollState(0);
                    return true;
                }
            }
            s sVar = this.f6134e0;
            if (sVar != null) {
                boolean b6 = sVar.b();
                boolean c6 = this.f6134e0.c();
                if (this.f6103C0 == null) {
                    this.f6103C0 = VelocityTracker.obtain();
                }
                this.f6103C0.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                if (actionMasked != 5) {
                                    if (actionMasked == 6) {
                                        n(motionEvent);
                                    }
                                } else {
                                    this.f6102B0 = motionEvent.getPointerId(actionIndex);
                                    int x6 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                                    this.f6106F0 = x6;
                                    this.f6104D0 = x6;
                                    int y2 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                                    this.f6107G0 = y2;
                                    this.f6105E0 = y2;
                                }
                            } else {
                                p();
                                setScrollState(0);
                            }
                        } else {
                            int findPointerIndex = motionEvent.findPointerIndex(this.f6102B0);
                            if (findPointerIndex < 0) {
                                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f6102B0 + " not found. Did any MotionEvents get skipped?");
                                return false;
                            }
                            int x7 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                            int y6 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                            if (this.f6101A0 != 1) {
                                int i7 = x7 - this.f6104D0;
                                int i8 = y6 - this.f6105E0;
                                if (b6 != 0 && Math.abs(i7) > this.f6109H0) {
                                    this.f6106F0 = x7;
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (c6 && Math.abs(i8) > this.f6109H0) {
                                    this.f6107G0 = y6;
                                    z3 = true;
                                }
                                if (z3) {
                                    setScrollState(1);
                                }
                            }
                        }
                    } else {
                        this.f6103C0.clear();
                        s(0);
                    }
                } else {
                    if (this.f6142n0) {
                        this.f6142n0 = false;
                    }
                    this.f6102B0 = motionEvent.getPointerId(0);
                    int x8 = (int) (motionEvent.getX() + 0.5f);
                    this.f6106F0 = x8;
                    this.f6104D0 = x8;
                    int y7 = (int) (motionEvent.getY() + 0.5f);
                    this.f6107G0 = y7;
                    this.f6105E0 = y7;
                    if (this.f6101A0 == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                    }
                    int[] iArr = this.f6127X0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i9 = b6;
                    if (c6) {
                        i9 = (b6 ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i9, 0);
                }
                if (this.f6101A0 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        int i10 = AbstractC1358f.f11354a;
        Trace.beginSection("RV OnLayout");
        Log.e("RecyclerView", "No adapter attached; skipping layout");
        Trace.endSection();
        this.f6139k0 = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        s sVar = this.f6134e0;
        if (sVar == null) {
            e(i6, i7);
            return;
        }
        if (sVar.y()) {
            View.MeasureSpec.getMode(i6);
            View.MeasureSpec.getMode(i7);
            this.f6134e0.f1851b.e(i6, i7);
        } else {
            if (this.f6138j0) {
                this.f6134e0.f1851b.e(i6, i7);
                return;
            }
            C c6 = this.f6121Q0;
            if (c6.f1750e) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            c6.getClass();
            this.f6140l0++;
            this.f6134e0.f1851b.e(i6, i7);
            if (this.f6140l0 < 1) {
                this.f6140l0 = 1;
            }
            this.f6140l0--;
            c6.f1748c = false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i6, Rect rect) {
        if (this.f6147s0 > 0) {
            return false;
        }
        return super.onRequestFocusInDescendants(i6, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof B)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        B b6 = (B) parcelable;
        this.f6113L = b6;
        super.onRestoreInstanceState(b6.f12485H);
        s sVar = this.f6134e0;
        if (sVar != null && (parcelable2 = this.f6113L.f1745M) != null) {
            sVar.B(parcelable2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Parcelable, r0.b, L0.B] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? abstractC1632b = new AbstractC1632b(super.onSaveInstanceState());
        B b6 = this.f6113L;
        if (b6 != null) {
            abstractC1632b.f1745M = b6.f1745M;
            return abstractC1632b;
        }
        s sVar = this.f6134e0;
        if (sVar != null) {
            abstractC1632b.f1745M = sVar.C();
            return abstractC1632b;
        }
        abstractC1632b.f1745M = null;
        return abstractC1632b;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 == i8 && i7 == i9) {
            return;
        }
        this.f6152y0 = null;
        this.f6150w0 = null;
        this.f6151x0 = null;
        this.f6149v0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0241  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f2;
        float f6;
        boolean z3;
        int i6;
        boolean z4;
        int i7 = 0;
        if (!this.f6141m0 && !this.f6142n0) {
            int action = motionEvent.getAction();
            C0120g c0120g = this.h0;
            if (c0120g != null) {
                if (action == 0) {
                    this.h0 = null;
                } else {
                    int i8 = c0120g.f1804a;
                    if (c0120g.f1819q != 0) {
                        if (motionEvent.getAction() == 0) {
                            boolean b6 = c0120g.b(motionEvent.getX(), motionEvent.getY());
                            boolean a6 = c0120g.a(motionEvent.getX(), motionEvent.getY());
                            if (b6 || a6) {
                                if (a6) {
                                    c0120g.f1820r = 1;
                                    c0120g.f1813k = (int) motionEvent.getX();
                                } else if (b6) {
                                    c0120g.f1820r = 2;
                                    c0120g.j = (int) motionEvent.getY();
                                }
                                c0120g.e(2);
                            }
                        } else if (motionEvent.getAction() == 1 && c0120g.f1819q == 2) {
                            c0120g.j = 0.0f;
                            c0120g.f1813k = 0.0f;
                            c0120g.e(1);
                            c0120g.f1820r = 0;
                        } else if (motionEvent.getAction() == 2 && c0120g.f1819q == 2) {
                            c0120g.f();
                            if (c0120g.f1820r == 1) {
                                float x6 = motionEvent.getX();
                                int[] iArr = c0120g.f1822t;
                                iArr[0] = i8;
                                int i9 = c0120g.f1814l - i8;
                                iArr[1] = i9;
                                float max = Math.max(i8, Math.min(i9, x6));
                                if (Math.abs(0 - max) >= 2.0f) {
                                    float f7 = c0120g.f1813k;
                                    int computeHorizontalScrollRange = c0120g.f1816n.computeHorizontalScrollRange();
                                    c0120g.f1816n.computeHorizontalScrollOffset();
                                    int d6 = C0120g.d(f7, max, iArr, computeHorizontalScrollRange, 0, c0120g.f1814l);
                                    if (d6 != 0) {
                                        c0120g.f1816n.scrollBy(d6, 0);
                                    }
                                    c0120g.f1813k = max;
                                }
                            }
                            if (c0120g.f1820r == 2) {
                                float y2 = motionEvent.getY();
                                int[] iArr2 = c0120g.f1821s;
                                iArr2[0] = i8;
                                int i10 = c0120g.f1815m - i8;
                                iArr2[1] = i10;
                                float max2 = Math.max(i8, Math.min(i10, y2));
                                if (Math.abs(0 - max2) >= 2.0f) {
                                    float f8 = c0120g.j;
                                    int computeVerticalScrollRange = c0120g.f1816n.computeVerticalScrollRange();
                                    c0120g.f1816n.computeVerticalScrollOffset();
                                    int d7 = C0120g.d(f8, max2, iArr2, computeVerticalScrollRange, 0, c0120g.f1815m);
                                    if (d7 != 0) {
                                        c0120g.f1816n.scrollBy(0, d7);
                                    }
                                    c0120g.j = max2;
                                }
                            }
                        }
                    }
                    if (action == 3 || action == 1) {
                        this.h0 = null;
                    }
                    p();
                    setScrollState(0);
                    return true;
                }
            }
            if (action != 0) {
                ArrayList arrayList = this.f6136g0;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C0120g c0120g2 = (C0120g) arrayList.get(i11);
                    if (c0120g2.c(motionEvent)) {
                        this.h0 = c0120g2;
                        p();
                        setScrollState(0);
                        return true;
                    }
                }
            }
            s sVar = this.f6134e0;
            if (sVar != null) {
                boolean b7 = sVar.b();
                boolean c6 = this.f6134e0.c();
                if (this.f6103C0 == null) {
                    this.f6103C0 = VelocityTracker.obtain();
                }
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr3 = this.f6127X0;
                if (actionMasked == 0) {
                    iArr3[1] = 0;
                    iArr3[0] = 0;
                }
                obtain.offsetLocation(iArr3[0], iArr3[1]);
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                if (actionMasked != 5) {
                                    if (actionMasked == 6) {
                                        n(motionEvent);
                                    }
                                } else {
                                    this.f6102B0 = motionEvent.getPointerId(actionIndex);
                                    int x7 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                                    this.f6106F0 = x7;
                                    this.f6104D0 = x7;
                                    int y6 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                                    this.f6107G0 = y6;
                                    this.f6105E0 = y6;
                                }
                            } else {
                                p();
                                setScrollState(0);
                            }
                        } else {
                            int findPointerIndex = motionEvent.findPointerIndex(this.f6102B0);
                            if (findPointerIndex < 0) {
                                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f6102B0 + " not found. Did any MotionEvents get skipped?");
                                return false;
                            }
                            int x8 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                            int y7 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                            int i12 = this.f6106F0 - x8;
                            int i13 = this.f6107G0 - y7;
                            boolean f9 = f(i12, i13, 0, this.f6126W0, this.f6125V0);
                            int[] iArr4 = this.f6125V0;
                            if (f9) {
                                int[] iArr5 = this.f6126W0;
                                i12 -= iArr5[0];
                                i13 -= iArr5[1];
                                obtain.offsetLocation(iArr4[0], iArr4[1]);
                                iArr3[0] = iArr3[0] + iArr4[0];
                                iArr3[1] = iArr3[1] + iArr4[1];
                            }
                            if (this.f6101A0 != 1) {
                                if (b7 != 0) {
                                    int abs = Math.abs(i12);
                                    int i14 = this.f6109H0;
                                    if (abs > i14) {
                                        if (i12 > 0) {
                                            i12 -= i14;
                                        } else {
                                            i12 += i14;
                                        }
                                        z4 = true;
                                        if (c6) {
                                            int abs2 = Math.abs(i13);
                                            int i15 = this.f6109H0;
                                            if (abs2 > i15) {
                                                if (i13 > 0) {
                                                    i13 -= i15;
                                                } else {
                                                    i13 += i15;
                                                }
                                                z4 = true;
                                            }
                                        }
                                        if (z4) {
                                            setScrollState(1);
                                        }
                                    }
                                }
                                z4 = false;
                                if (c6) {
                                }
                                if (z4) {
                                }
                            }
                            if (this.f6101A0 == 1) {
                                this.f6106F0 = x8 - iArr4[0];
                                this.f6107G0 = y7 - iArr4[1];
                                if (b7 != 0) {
                                    i6 = i12;
                                } else {
                                    i6 = 0;
                                }
                                if (c6) {
                                    i7 = i13;
                                }
                                q(i6, i7, obtain);
                                RunnableC0122i runnableC0122i = this.f6118O0;
                                if (runnableC0122i != null && (i12 != 0 || i13 != 0)) {
                                    runnableC0122i.a(this, i12, i13);
                                }
                            }
                        }
                    } else {
                        this.f6103C0.addMovement(obtain);
                        VelocityTracker velocityTracker = this.f6103C0;
                        int i16 = this.f6111J0;
                        velocityTracker.computeCurrentVelocity(1000, i16);
                        if (b7 != 0) {
                            f2 = -this.f6103C0.getXVelocity(this.f6102B0);
                        } else {
                            f2 = 0.0f;
                        }
                        if (c6) {
                            f6 = -this.f6103C0.getYVelocity(this.f6102B0);
                        } else {
                            f6 = 0.0f;
                        }
                        if (f2 != 0.0f || f6 != 0.0f) {
                            int i17 = (int) f2;
                            int i18 = (int) f6;
                            s sVar2 = this.f6134e0;
                            if (sVar2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.f6141m0) {
                                boolean b8 = sVar2.b();
                                boolean c7 = this.f6134e0.c();
                                int i19 = this.f6110I0;
                                if (b8 == 0 || Math.abs(i17) < i19) {
                                    i17 = 0;
                                }
                                if (!c7 || Math.abs(i18) < i19) {
                                    i18 = 0;
                                }
                                if (i17 != 0 || i18 != 0) {
                                    float f10 = i17;
                                    float f11 = i18;
                                    if (!dispatchNestedPreFling(f10, f11)) {
                                        if (b8 == 0 && !c7) {
                                            z3 = false;
                                        } else {
                                            z3 = true;
                                        }
                                        dispatchNestedFling(f10, f11, z3);
                                        int i20 = b8;
                                        if (z3) {
                                            if (c7) {
                                                i20 = (b8 ? 1 : 0) | 2;
                                            }
                                            getScrollingChildHelper().g(i20, 1);
                                            int i21 = -i16;
                                            int max3 = Math.max(i21, Math.min(i17, i16));
                                            int max4 = Math.max(i21, Math.min(i18, i16));
                                            E e5 = this.f6117N0;
                                            e5.f1757Z.setScrollState(2);
                                            e5.f1752L = 0;
                                            e5.f1751H = 0;
                                            e5.f1753M.fling(0, 0, max3, max4, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                            e5.a();
                                            p();
                                            obtain.recycle();
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                        setScrollState(0);
                        p();
                        obtain.recycle();
                        return true;
                    }
                } else {
                    this.f6102B0 = motionEvent.getPointerId(0);
                    int x9 = (int) (motionEvent.getX() + 0.5f);
                    this.f6106F0 = x9;
                    this.f6104D0 = x9;
                    int y8 = (int) (motionEvent.getY() + 0.5f);
                    this.f6107G0 = y8;
                    this.f6105E0 = y8;
                    int i22 = b7;
                    if (c6) {
                        i22 = (b7 ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i22, 0);
                }
                this.f6103C0.addMovement(obtain);
                obtain.recycle();
                return true;
            }
        }
        return false;
    }

    public final void p() {
        VelocityTracker velocityTracker = this.f6103C0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z3 = false;
        s(0);
        EdgeEffect edgeEffect = this.f6149v0;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z3 = this.f6149v0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f6150w0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z3 |= this.f6150w0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f6151x0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z3 |= this.f6151x0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f6152y0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z3 |= this.f6152y0.isFinished();
        }
        if (z3) {
            Field field = z.f12105a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(int i6, int i7, MotionEvent motionEvent) {
        d();
        if (!this.f6135f0.isEmpty()) {
            invalidate();
        }
        int[] iArr = this.f6125V0;
        boolean z3 = false;
        boolean z4 = true;
        if (g(iArr, 0)) {
            int i8 = this.f6106F0;
            int i9 = iArr[0];
            this.f6106F0 = i8 - i9;
            int i10 = this.f6107G0;
            int i11 = iArr[1];
            this.f6107G0 = i10 - i11;
            if (motionEvent != null) {
                motionEvent.offsetLocation(i9, i11);
            }
            int[] iArr2 = this.f6127X0;
            iArr2[0] = iArr2[0] + iArr[0];
            iArr2[1] = iArr2[1] + iArr[1];
        } else if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                float x6 = motionEvent.getX();
                float f2 = 0;
                float y2 = motionEvent.getY();
                if (f2 < 0.0f) {
                    if (this.f6149v0 == null) {
                        this.f6148u0.getClass();
                        EdgeEffect edgeEffect = new EdgeEffect(getContext());
                        this.f6149v0 = edgeEffect;
                        if (this.f6131b0) {
                            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                        } else {
                            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
                        }
                    }
                    q0.b.a(this.f6149v0, (-f2) / getWidth(), 1.0f - (y2 / getHeight()));
                } else {
                    if (f2 > 0.0f) {
                        if (this.f6151x0 == null) {
                            this.f6148u0.getClass();
                            EdgeEffect edgeEffect2 = new EdgeEffect(getContext());
                            this.f6151x0 = edgeEffect2;
                            if (this.f6131b0) {
                                edgeEffect2.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                            } else {
                                edgeEffect2.setSize(getMeasuredHeight(), getMeasuredWidth());
                            }
                        }
                        q0.b.a(this.f6151x0, f2 / getWidth(), y2 / getHeight());
                    }
                    if (f2 >= 0.0f) {
                        if (this.f6150w0 == null) {
                            this.f6148u0.getClass();
                            EdgeEffect edgeEffect3 = new EdgeEffect(getContext());
                            this.f6150w0 = edgeEffect3;
                            if (this.f6131b0) {
                                edgeEffect3.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
                            } else {
                                edgeEffect3.setSize(getMeasuredWidth(), getMeasuredHeight());
                            }
                        }
                        q0.b.a(this.f6150w0, (-f2) / getHeight(), x6 / getWidth());
                    } else if (f2 > 0.0f) {
                        if (this.f6152y0 == null) {
                            this.f6148u0.getClass();
                            EdgeEffect edgeEffect4 = new EdgeEffect(getContext());
                            this.f6152y0 = edgeEffect4;
                            if (this.f6131b0) {
                                edgeEffect4.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
                            } else {
                                edgeEffect4.setSize(getMeasuredWidth(), getMeasuredHeight());
                            }
                        }
                        q0.b.a(this.f6152y0, f2 / getHeight(), 1.0f - (x6 / getWidth()));
                    } else {
                        z4 = z3;
                    }
                    if (!z4 || f2 != 0.0f || f2 != 0.0f) {
                        Field field = z.f12105a;
                        postInvalidateOnAnimation();
                    }
                }
                z3 = true;
                if (f2 >= 0.0f) {
                }
                if (!z4) {
                }
                Field field2 = z.f12105a;
                postInvalidateOnAnimation();
            }
            c(i6, i7);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
    }

    public final void r(int i6, int i7) {
        int i8;
        int i9;
        boolean z3;
        int height;
        int i10;
        s sVar = this.f6134e0;
        if (sVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (!this.f6141m0) {
            if (!sVar.b()) {
                i8 = 0;
            } else {
                i8 = i6;
            }
            if (!this.f6134e0.c()) {
                i9 = 0;
            } else {
                i9 = i7;
            }
            if (i8 == 0 && i9 == 0) {
                return;
            }
            E e5 = this.f6117N0;
            RecyclerView recyclerView = e5.f1757Z;
            int abs = Math.abs(i8);
            int abs2 = Math.abs(i9);
            if (abs > abs2) {
                z3 = true;
            } else {
                z3 = false;
            }
            int sqrt = (int) Math.sqrt(0);
            int sqrt2 = (int) Math.sqrt((i9 * i9) + (i8 * i8));
            if (z3) {
                height = recyclerView.getWidth();
            } else {
                height = recyclerView.getHeight();
            }
            int i11 = height / 2;
            float f2 = height;
            float f6 = i11;
            float sin = (((float) Math.sin((Math.min(1.0f, (sqrt2 * 1.0f) / f2) - 0.5f) * 0.47123894f)) * f6) + f6;
            if (sqrt > 0) {
                i10 = Math.round(Math.abs(sin / sqrt) * 1000.0f) * 4;
            } else {
                if (!z3) {
                    abs = abs2;
                }
                i10 = (int) (((abs / f2) + 1.0f) * 300.0f);
            }
            int min = Math.min(i10, 2000);
            Interpolator interpolator = e5.f1754Q;
            InterpolatorC0127n interpolatorC0127n = f6100d1;
            if (interpolator != interpolatorC0127n) {
                e5.f1754Q = interpolatorC0127n;
                e5.f1753M = new OverScroller(recyclerView.getContext(), interpolatorC0127n);
            }
            recyclerView.setScrollState(2);
            e5.f1752L = 0;
            e5.f1751H = 0;
            e5.f1753M.startScroll(0, 0, i8, i9, min);
            e5.a();
        }
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z3) {
        j(view);
        view.clearAnimation();
        j(view);
        super.removeDetachedView(view, z3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        this.f6134e0.getClass();
        if (this.f6147s0 <= 0 && view2 != null) {
            o(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        return this.f6134e0.G(this, view, rect, z3, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        ArrayList arrayList = this.f6136g0;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C0120g) arrayList.get(i6)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f6140l0 == 0 && !this.f6141m0) {
            super.requestLayout();
        }
    }

    public final void s(int i6) {
        getScrollingChildHelper().h(i6);
    }

    @Override // android.view.View
    public final void scrollBy(int i6, int i7) {
        s sVar = this.f6134e0;
        if (sVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (!this.f6141m0) {
            boolean b6 = sVar.b();
            boolean c6 = this.f6134e0.c();
            if (!b6 && !c6) {
                return;
            }
            if (!b6) {
                i6 = 0;
            }
            if (!c6) {
                i7 = 0;
            }
            q(i6, i7, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i6, int i7) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int i6;
        if (this.f6147s0 > 0) {
            int i7 = 0;
            if (accessibilityEvent != null) {
                i6 = accessibilityEvent.getContentChangeTypes();
            } else {
                i6 = 0;
            }
            if (i6 != 0) {
                i7 = i6;
            }
            this.f6143o0 |= i7;
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(G g6) {
        this.f6124T0 = g6;
        z.e(this, g6);
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object, L0.x] */
    public void setAdapter(AbstractC0128o abstractC0128o) {
        setLayoutFrozen(false);
        r rVar = this.f6153z0;
        if (rVar != null) {
            rVar.a();
        }
        s sVar = this.f6134e0;
        y yVar = this.f6108H;
        if (sVar != null) {
            sVar.E();
            this.f6134e0.F(yVar);
        }
        yVar.f1861a.clear();
        ArrayList arrayList = yVar.f1862b;
        int size = arrayList.size() - 1;
        if (size < 0) {
            arrayList.clear();
            d dVar = yVar.f1866f.f6119P0;
            dVar.getClass();
            dVar.f1092c = 0;
            C1567k c1567k = this.f6115M;
            c1567k.F((ArrayList) c1567k.f12439M);
            c1567k.F((ArrayList) c1567k.f12440Q);
            ArrayList arrayList2 = yVar.f1861a;
            RecyclerView recyclerView = yVar.f1866f;
            ArrayList arrayList3 = yVar.f1862b;
            arrayList2.clear();
            int size2 = arrayList3.size() - 1;
            if (size2 < 0) {
                arrayList3.clear();
                d dVar2 = recyclerView.f6119P0;
                dVar2.getClass();
                dVar2.f1092c = 0;
                if (yVar.f1865e == null) {
                    ?? obj = new Object();
                    obj.f1859a = new SparseArray();
                    obj.f1860b = 0;
                    yVar.f1865e = obj;
                }
                x xVar = yVar.f1865e;
                if (xVar.f1860b == 0) {
                    SparseArray sparseArray = xVar.f1859a;
                    if (sparseArray.size() > 0) {
                        ((w) sparseArray.valueAt(0)).getClass();
                        throw null;
                    }
                }
                this.f6121Q0.f1747b = true;
                this.f6146r0 = this.f6146r0;
                this.f6145q0 = true;
                int x6 = this.f6120Q.x();
                for (int i6 = 0; i6 < x6; i6++) {
                    j(this.f6120Q.w(i6));
                }
                m();
                int size3 = arrayList3.size();
                for (int i7 = 0; i7 < size3; i7++) {
                    if (arrayList3.get(i7) != null) {
                        throw new ClassCastException();
                    }
                }
                int size4 = arrayList3.size() - 1;
                if (size4 < 0) {
                    arrayList3.clear();
                    d dVar3 = recyclerView.f6119P0;
                    dVar3.getClass();
                    dVar3.f1092c = 0;
                    requestLayout();
                    return;
                }
                throw AbstractC0025m0.g(arrayList3, size4);
            }
            throw AbstractC0025m0.g(arrayList3, size2);
        }
        throw AbstractC0025m0.g(arrayList, size);
    }

    public void setChildDrawingOrderCallback(p pVar) {
        if (pVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z3) {
        if (z3 != this.f6131b0) {
            this.f6152y0 = null;
            this.f6150w0 = null;
            this.f6151x0 = null;
            this.f6149v0 = null;
        }
        this.f6131b0 = z3;
        super.setClipToPadding(z3);
        if (this.f6139k0) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(q qVar) {
        qVar.getClass();
        this.f6148u0 = qVar;
        this.f6152y0 = null;
        this.f6150w0 = null;
        this.f6151x0 = null;
        this.f6149v0 = null;
    }

    public void setHasFixedSize(boolean z3) {
        this.f6138j0 = z3;
    }

    public void setItemAnimator(r rVar) {
        r rVar2 = this.f6153z0;
        if (rVar2 != null) {
            rVar2.a();
            this.f6153z0.f1846a = null;
        }
        this.f6153z0 = rVar;
        if (rVar != null) {
            rVar.f1846a = this.f6123S0;
        }
    }

    public void setItemViewCacheSize(int i6) {
        y yVar = this.f6108H;
        yVar.f1863c = i6;
        yVar.b();
    }

    public void setLayoutFrozen(boolean z3) {
        if (z3 != this.f6141m0) {
            b("Do not setLayoutFrozen in layout or scroll");
            if (!z3) {
                this.f6141m0 = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f6141m0 = true;
            this.f6142n0 = true;
            setScrollState(0);
            E e5 = this.f6117N0;
            e5.f1757Z.removeCallbacks(e5);
            e5.f1753M.abortAnimation();
        }
    }

    public void setLayoutManager(s sVar) {
        if (sVar == this.f6134e0) {
            return;
        }
        setScrollState(0);
        E e5 = this.f6117N0;
        e5.f1757Z.removeCallbacks(e5);
        e5.f1753M.abortAnimation();
        s sVar2 = this.f6134e0;
        y yVar = this.f6108H;
        if (sVar2 != null) {
            r rVar = this.f6153z0;
            if (rVar != null) {
                rVar.a();
            }
            this.f6134e0.E();
            this.f6134e0.F(yVar);
            yVar.f1861a.clear();
            ArrayList arrayList = yVar.f1862b;
            int size = arrayList.size() - 1;
            if (size < 0) {
                arrayList.clear();
                d dVar = yVar.f1866f.f6119P0;
                dVar.getClass();
                dVar.f1092c = 0;
                if (this.f6137i0) {
                    s sVar3 = this.f6134e0;
                    sVar3.f1854e = false;
                    sVar3.z(this);
                }
                this.f6134e0.I(null);
                this.f6134e0 = null;
            } else {
                throw AbstractC0025m0.g(arrayList, size);
            }
        } else {
            yVar.f1861a.clear();
            ArrayList arrayList2 = yVar.f1862b;
            int size2 = arrayList2.size() - 1;
            if (size2 < 0) {
                arrayList2.clear();
                d dVar2 = yVar.f1866f.f6119P0;
                dVar2.getClass();
                dVar2.f1092c = 0;
            } else {
                throw AbstractC0025m0.g(arrayList2, size2);
            }
        }
        C1567k c1567k = this.f6120Q;
        c cVar = (c) c1567k.f12438L;
        ((C0115b) c1567k.f12439M).d();
        ArrayList arrayList3 = (ArrayList) c1567k.f12440Q;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            j((View) arrayList3.get(size3));
            arrayList3.remove(size3);
        }
        RecyclerView recyclerView = (RecyclerView) cVar.f3867L;
        int childCount = recyclerView.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = recyclerView.getChildAt(i6);
            j(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f6134e0 = sVar;
        if (sVar != null) {
            if (sVar.f1851b == null) {
                sVar.I(this);
                if (this.f6137i0) {
                    this.f6134e0.f1854e = true;
                }
            } else {
                throw new IllegalArgumentException("LayoutManager " + sVar + " is already attached to a RecyclerView:" + sVar.f1851b.h());
            }
        }
        yVar.b();
        requestLayout();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        C1459f scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f12082d) {
            ViewGroup viewGroup = scrollingChildHelper.f12081c;
            Field field = z.f12105a;
            AbstractC1471s.f(viewGroup);
        }
        scrollingChildHelper.f12082d = z3;
    }

    public void setPreserveFocusAfterLayout(boolean z3) {
        this.f6116M0 = z3;
    }

    public void setRecycledViewPool(x xVar) {
        y yVar = this.f6108H;
        if (yVar.f1865e != null) {
            r1.f1860b--;
        }
        yVar.f1865e = xVar;
        if (xVar != null) {
            yVar.f1866f.getAdapter();
        }
    }

    public void setScrollState(int i6) {
        if (i6 != this.f6101A0) {
            this.f6101A0 = i6;
            if (i6 != 2) {
                E e5 = this.f6117N0;
                e5.f1757Z.removeCallbacks(e5);
                e5.f1753M.abortAnimation();
            }
            s sVar = this.f6134e0;
            if (sVar != null) {
                sVar.D(i6);
            }
            ArrayList arrayList = this.f6122R0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((v) this.f6122R0.get(size)).getClass();
                }
            }
        }
    }

    public void setScrollingTouchSlop(int i6) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i6 != 0) {
            if (i6 != 1) {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i6 + "; using default value");
            } else {
                this.f6109H0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
        }
        this.f6109H0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(D d6) {
        this.f6108H.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i6) {
        return getScrollingChildHelper().g(i6, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        s sVar = this.f6134e0;
        if (sVar != null) {
            return sVar.n(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    public void setOnFlingListener(u uVar) {
    }

    @Deprecated
    public void setOnScrollListener(v vVar) {
    }

    public void setRecyclerListener(L0.z zVar) {
    }
}
