package androidx.recyclerview.widget;

import B.B0;
import C0.AbstractC0038a;
import I3.a;
import P2.d;
import U2.C0184d;
import W2.u;
import Y2.U7;
import a1.C;
import a1.C0601B;
import a1.C0603b;
import a1.C0607f;
import a1.D;
import a1.E;
import a1.G;
import a1.InterfaceC0600A;
import a1.M;
import a1.RunnableC0609h;
import a1.n;
import a1.o;
import a1.p;
import a1.q;
import a1.r;
import a1.t;
import a1.v;
import a1.w;
import a1.x;
import a1.y;
import a1.z;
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
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import s0.AbstractC1731f;
import w0.AbstractC1815D;
import w0.C1828m;
import w0.I;
import w0.J;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {

    /* renamed from: Z0, reason: collision with root package name */
    public static final int[] f6236Z0 = {R.attr.nestedScrollingEnabled};

    /* renamed from: a1, reason: collision with root package name */
    public static final int[] f6237a1 = {R.attr.clipToPadding};

    /* renamed from: b1, reason: collision with root package name */
    public static final Class[] f6238b1;

    /* renamed from: c1, reason: collision with root package name */
    public static final n f6239c1;

    /* renamed from: A0, reason: collision with root package name */
    public int f6240A0;
    public VelocityTracker B0;

    /* renamed from: C0, reason: collision with root package name */
    public int f6241C0;

    /* renamed from: D0, reason: collision with root package name */
    public int f6242D0;

    /* renamed from: E0, reason: collision with root package name */
    public int f6243E0;

    /* renamed from: F0, reason: collision with root package name */
    public int f6244F0;

    /* renamed from: G0, reason: collision with root package name */
    public int f6245G0;

    /* renamed from: H0, reason: collision with root package name */
    public final int f6246H0;

    /* renamed from: I0, reason: collision with root package name */
    public final int f6247I0;

    /* renamed from: J0, reason: collision with root package name */
    public final float f6248J0;

    /* renamed from: K0, reason: collision with root package name */
    public final float f6249K0;

    /* renamed from: L0, reason: collision with root package name */
    public boolean f6250L0;

    /* renamed from: M0, reason: collision with root package name */
    public final E f6251M0;

    /* renamed from: N0, reason: collision with root package name */
    public RunnableC0609h f6252N0;

    /* renamed from: O0, reason: collision with root package name */
    public final d f6253O0;

    /* renamed from: P0, reason: collision with root package name */
    public final C f6254P0;

    /* renamed from: Q0, reason: collision with root package name */
    public ArrayList f6255Q0;

    /* renamed from: R0, reason: collision with root package name */
    public final u f6256R0;

    /* renamed from: S, reason: collision with root package name */
    public final z f6257S;

    /* renamed from: S0, reason: collision with root package name */
    public G f6258S0;

    /* renamed from: T, reason: collision with root package name */
    public C0601B f6259T;

    /* renamed from: T0, reason: collision with root package name */
    public C1828m f6260T0;

    /* renamed from: U, reason: collision with root package name */
    public final B0 f6261U;

    /* renamed from: U0, reason: collision with root package name */
    public final int[] f6262U0;

    /* renamed from: V, reason: collision with root package name */
    public final B0 f6263V;
    public final int[] V0;

    /* renamed from: W, reason: collision with root package name */
    public final a f6264W;

    /* renamed from: W0, reason: collision with root package name */
    public final int[] f6265W0;

    /* renamed from: X0, reason: collision with root package name */
    public final ArrayList f6266X0;

    /* renamed from: Y0, reason: collision with root package name */
    public final A3.a f6267Y0;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f6268a0;

    /* renamed from: b0, reason: collision with root package name */
    public final Rect f6269b0;

    /* renamed from: c0, reason: collision with root package name */
    public final Rect f6270c0;

    /* renamed from: d0, reason: collision with root package name */
    public t f6271d0;

    /* renamed from: e0, reason: collision with root package name */
    public final ArrayList f6272e0;

    /* renamed from: f0, reason: collision with root package name */
    public final ArrayList f6273f0;

    /* renamed from: g0, reason: collision with root package name */
    public C0607f f6274g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f6275h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f6276i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f6277j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f6278k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f6279l0;
    public boolean m0;

    /* renamed from: n0, reason: collision with root package name */
    public int f6280n0;

    /* renamed from: o0, reason: collision with root package name */
    public final AccessibilityManager f6281o0;
    public boolean p0;
    public boolean q0;

    /* renamed from: r0, reason: collision with root package name */
    public int f6282r0;

    /* renamed from: s0, reason: collision with root package name */
    public final int f6283s0;

    /* renamed from: t0, reason: collision with root package name */
    public q f6284t0;

    /* renamed from: u0, reason: collision with root package name */
    public EdgeEffect f6285u0;

    /* renamed from: v0, reason: collision with root package name */
    public EdgeEffect f6286v0;

    /* renamed from: w0, reason: collision with root package name */
    public EdgeEffect f6287w0;

    /* renamed from: x0, reason: collision with root package name */
    public EdgeEffect f6288x0;

    /* renamed from: y0, reason: collision with root package name */
    public r f6289y0;

    /* renamed from: z0, reason: collision with root package name */
    public int f6290z0;

    static {
        Class cls = Integer.TYPE;
        f6238b1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f6239c1 = new n();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        float a3;
        int i5;
        char c6;
        Constructor constructor;
        Object[] objArr;
        this.f6257S = new z(this);
        this.f6264W = new a();
        this.f6269b0 = new Rect();
        this.f6270c0 = new Rect();
        new RectF();
        this.f6272e0 = new ArrayList();
        this.f6273f0 = new ArrayList();
        this.f6278k0 = 0;
        this.p0 = false;
        this.q0 = false;
        this.f6282r0 = 0;
        this.f6283s0 = 0;
        this.f6284t0 = new q();
        C0603b c0603b = new C0603b();
        c0603b.f5219a = null;
        c0603b.f5220b = new ArrayList();
        c0603b.f5221c = 250L;
        c0603b.f5222d = 250L;
        c0603b.f5158e = new ArrayList();
        c0603b.f5159f = new ArrayList();
        c0603b.f5160g = new ArrayList();
        c0603b.f5161h = new ArrayList();
        c0603b.f5162i = new ArrayList();
        c0603b.j = new ArrayList();
        c0603b.f5163k = new ArrayList();
        c0603b.f5164l = new ArrayList();
        c0603b.f5165m = new ArrayList();
        c0603b.f5166n = new ArrayList();
        c0603b.f5167o = new ArrayList();
        this.f6289y0 = c0603b;
        this.f6290z0 = 0;
        this.f6240A0 = -1;
        this.f6248J0 = Float.MIN_VALUE;
        this.f6249K0 = Float.MIN_VALUE;
        boolean z2 = true;
        this.f6250L0 = true;
        this.f6251M0 = new E(this);
        this.f6253O0 = new d();
        C c7 = new C();
        c7.f5119a = 0;
        c7.f5120b = false;
        c7.f5121c = false;
        c7.f5122d = false;
        c7.f5123e = false;
        this.f6254P0 = c7;
        u uVar = new u(15);
        this.f6256R0 = uVar;
        this.f6262U0 = new int[2];
        this.V0 = new int[2];
        this.f6265W0 = new int[2];
        this.f6266X0 = new ArrayList();
        this.f6267Y0 = new A3.a(12, this);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6237a1, 0, 0);
            this.f6268a0 = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        } else {
            this.f6268a0 = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f6245G0 = viewConfiguration.getScaledTouchSlop();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            Method method = J.f12294a;
            a3 = AbstractC0038a.e(viewConfiguration);
        } else {
            a3 = J.a(viewConfiguration, context);
        }
        this.f6248J0 = a3;
        this.f6249K0 = i6 >= 26 ? AbstractC0038a.f(viewConfiguration) : J.a(viewConfiguration, context);
        this.f6246H0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6247I0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f6289y0.f5219a = uVar;
        this.f6261U = new B0(new L3.a(this));
        this.f6263V = new B0(new C0184d(11, this));
        Field field = I.f12291a;
        if ((i6 >= 26 ? AbstractC1815D.a(this) : 0) == 0 && i6 >= 26) {
            AbstractC1815D.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f6281o0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new G(this));
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, Z0.a.f5061a, 0, 0);
            String string = obtainStyledAttributes2.getString(7);
            if (obtainStyledAttributes2.getInt(1, -1) == -1) {
                setDescendantFocusability(262144);
            }
            if (obtainStyledAttributes2.getBoolean(2, false)) {
                StateListDrawable stateListDrawable = (StateListDrawable) obtainStyledAttributes2.getDrawable(5);
                Drawable drawable = obtainStyledAttributes2.getDrawable(6);
                StateListDrawable stateListDrawable2 = (StateListDrawable) obtainStyledAttributes2.getDrawable(3);
                Drawable drawable2 = obtainStyledAttributes2.getDrawable(4);
                if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                    throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + h());
                }
                Resources resources = getContext().getResources();
                i5 = 4;
                c6 = 3;
                new C0607f(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(mx.kelder.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(mx.kelder.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(mx.kelder.R.dimen.fastscroll_margin));
            } else {
                i5 = 4;
                c6 = 3;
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
                        Class<? extends U> asSubclass = (isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).loadClass(str).asSubclass(t.class);
                        try {
                            constructor = asSubclass.getConstructor(f6238b1);
                            Object[] objArr2 = new Object[i5];
                            objArr2[0] = context;
                            objArr2[1] = attributeSet;
                            objArr2[2] = 0;
                            objArr2[c6] = 0;
                            objArr = objArr2;
                        } catch (NoSuchMethodException e6) {
                            try {
                                constructor = asSubclass.getConstructor(new Class[0]);
                                objArr = null;
                            } catch (NoSuchMethodException e7) {
                                e7.initCause(e6);
                                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e7);
                            }
                        }
                        constructor.setAccessible(true);
                        setLayoutManager((t) constructor.newInstance(objArr));
                    } catch (ClassCastException e8) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e8);
                    } catch (ClassNotFoundException e9) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e9);
                    } catch (IllegalAccessException e10) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e10);
                    } catch (InstantiationException e11) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e11);
                    } catch (InvocationTargetException e12) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e12);
                    }
                }
            }
            TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f6236Z0, 0, 0);
            z2 = obtainStyledAttributes3.getBoolean(0, true);
            obtainStyledAttributes3.recycle();
        } else {
            setDescendantFocusability(262144);
        }
        setNestedScrollingEnabled(z2);
    }

    private C1828m getScrollingChildHelper() {
        if (this.f6260T0 == null) {
            this.f6260T0 = new C1828m(this);
        }
        return this.f6260T0;
    }

    public static void j(View view) {
        if (view == null) {
            return;
        }
        ((a1.u) view.getLayoutParams()).getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i5, int i6) {
        t tVar = this.f6271d0;
        if (tVar != null) {
            tVar.getClass();
        }
        super.addFocusables(arrayList, i5, i6);
    }

    public final void b(String str) {
        if (this.f6282r0 > 0) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + h());
        }
        if (this.f6283s0 > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING + h()));
        }
    }

    public final void c(int i5, int i6) {
        boolean z2;
        EdgeEffect edgeEffect = this.f6285u0;
        if (edgeEffect == null || edgeEffect.isFinished() || i5 <= 0) {
            z2 = false;
        } else {
            this.f6285u0.onRelease();
            z2 = this.f6285u0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f6287w0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i5 < 0) {
            this.f6287w0.onRelease();
            z2 |= this.f6287w0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f6286v0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i6 > 0) {
            this.f6286v0.onRelease();
            z2 |= this.f6286v0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f6288x0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i6 < 0) {
            this.f6288x0.onRelease();
            z2 |= this.f6288x0.isFinished();
        }
        if (z2) {
            Field field = I.f12291a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof a1.u) && this.f6271d0.d((a1.u) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        t tVar = this.f6271d0;
        if (tVar != null && tVar.b()) {
            return this.f6271d0.f(this.f6254P0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        t tVar = this.f6271d0;
        if (tVar != null && tVar.b()) {
            this.f6271d0.g(this.f6254P0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        t tVar = this.f6271d0;
        if (tVar != null && tVar.b()) {
            return this.f6271d0.h(this.f6254P0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        t tVar = this.f6271d0;
        if (tVar != null && tVar.c()) {
            return this.f6271d0.i(this.f6254P0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        t tVar = this.f6271d0;
        if (tVar != null && tVar.c()) {
            this.f6271d0.j(this.f6254P0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        t tVar = this.f6271d0;
        if (tVar != null && tVar.c()) {
            return this.f6271d0.k(this.f6254P0);
        }
        return 0;
    }

    public final void d() {
        B0 b02 = this.f6261U;
        if (!this.f6277j0 || this.p0) {
            int i5 = AbstractC1731f.f11714a;
            Trace.beginSection("RV FullInvalidate");
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            Trace.endSection();
            return;
        }
        if (((ArrayList) b02.f64U).size() > 0) {
            b02.getClass();
            if (((ArrayList) b02.f64U).size() > 0) {
                int i6 = AbstractC1731f.f11714a;
                Trace.beginSection("RV FullInvalidate");
                Log.e("RecyclerView", "No adapter attached; skipping layout");
                Trace.endSection();
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f6, float f7, boolean z2) {
        return getScrollingChildHelper().a(f6, f7, z2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f6, float f7) {
        return getScrollingChildHelper().b(f6, f7);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i5, int i6, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i5, i6, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i5, int i6, int i7, int i8, int[] iArr) {
        return getScrollingChildHelper().d(i5, i6, i7, i8, iArr, 0, null);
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
        boolean z2;
        super.draw(canvas);
        ArrayList arrayList = this.f6272e0;
        int size = arrayList.size();
        boolean z6 = false;
        for (int i5 = 0; i5 < size; i5++) {
            C0607f c0607f = (C0607f) arrayList.get(i5);
            if (c0607f.f5184l != c0607f.f5186n.getWidth() || c0607f.f5185m != c0607f.f5186n.getHeight()) {
                c0607f.f5184l = c0607f.f5186n.getWidth();
                c0607f.f5185m = c0607f.f5186n.getHeight();
                c0607f.e(0);
            } else if (c0607f.f5194v != 0) {
                if (c0607f.f5187o) {
                    int i6 = c0607f.f5184l;
                    int i7 = c0607f.f5177d;
                    int i8 = i6 - i7;
                    int i9 = 0 - (0 / 2);
                    StateListDrawable stateListDrawable = c0607f.f5175b;
                    stateListDrawable.setBounds(0, 0, i7, 0);
                    int i10 = c0607f.f5185m;
                    Drawable drawable = c0607f.f5176c;
                    drawable.setBounds(0, 0, c0607f.f5178e, i10);
                    RecyclerView recyclerView = c0607f.f5186n;
                    Field field = I.f12291a;
                    if (recyclerView.getLayoutDirection() == 1) {
                        drawable.draw(canvas);
                        canvas.translate(i7, i9);
                        canvas.scale(-1.0f, 1.0f);
                        stateListDrawable.draw(canvas);
                        canvas.scale(1.0f, 1.0f);
                        canvas.translate(-i7, -i9);
                    } else {
                        canvas.translate(i8, 0.0f);
                        drawable.draw(canvas);
                        canvas.translate(0.0f, i9);
                        stateListDrawable.draw(canvas);
                        canvas.translate(-i8, -i9);
                    }
                }
                if (c0607f.f5188p) {
                    int i11 = c0607f.f5185m;
                    int i12 = c0607f.f5181h;
                    int i13 = i11 - i12;
                    StateListDrawable stateListDrawable2 = c0607f.f5179f;
                    stateListDrawable2.setBounds(0, 0, 0, i12);
                    int i14 = c0607f.f5184l;
                    Drawable drawable2 = c0607f.f5180g;
                    drawable2.setBounds(0, 0, i14, c0607f.f5182i);
                    canvas.translate(0.0f, i13);
                    drawable2.draw(canvas);
                    canvas.translate(0 - (0 / 2), 0.0f);
                    stateListDrawable2.draw(canvas);
                    canvas.translate(-r9, -i13);
                }
            }
        }
        EdgeEffect edgeEffect = this.f6285u0;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z2 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f6268a0 ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f6285u0;
            z2 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f6286v0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f6268a0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f6286v0;
            z2 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f6287w0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f6268a0 ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f6287w0;
            z2 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f6288x0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f6268a0) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f6288x0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z6 = true;
            }
            z2 |= z6;
            canvas.restoreToCount(save4);
        }
        if ((z2 || this.f6289y0 == null || arrayList.size() <= 0 || !this.f6289y0.b()) ? z2 : true) {
            Field field2 = I.f12291a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(int i5, int i6) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        Field field = I.f12291a;
        setMeasuredDimension(t.e(i5, paddingRight, getMinimumWidth()), t.e(i6, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final boolean f(int i5, int i6, int i7, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i5, i6, i7, iArr, iArr2);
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View focusSearch(android.view.View r13, int r14) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final boolean g(int[] iArr, int i5) {
        return getScrollingChildHelper().d(0, 0, 0, 0, iArr, i5, null);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        t tVar = this.f6271d0;
        if (tVar != null) {
            return tVar.l();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        t tVar = this.f6271d0;
        if (tVar != null) {
            return tVar.m(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    public o getAdapter() {
        return null;
    }

    @Override // android.view.View
    public int getBaseline() {
        t tVar = this.f6271d0;
        if (tVar == null) {
            return super.getBaseline();
        }
        tVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i5, int i6) {
        return super.getChildDrawingOrder(i5, i6);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f6268a0;
    }

    public G getCompatAccessibilityDelegate() {
        return this.f6258S0;
    }

    public q getEdgeEffectFactory() {
        return this.f6284t0;
    }

    public r getItemAnimator() {
        return this.f6289y0;
    }

    public int getItemDecorationCount() {
        return this.f6272e0.size();
    }

    public t getLayoutManager() {
        return this.f6271d0;
    }

    public int getMaxFlingVelocity() {
        return this.f6247I0;
    }

    public int getMinFlingVelocity() {
        return this.f6246H0;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public v getOnFlingListener() {
        return null;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f6250L0;
    }

    public y getRecycledViewPool() {
        z zVar = this.f6257S;
        if (zVar.f5240e == null) {
            y yVar = new y();
            yVar.f5234a = new SparseArray();
            yVar.f5235b = 0;
            zVar.f5240e = yVar;
        }
        return zVar.f5240e;
    }

    public int getScrollState() {
        return this.f6290z0;
    }

    public final String h() {
        return " " + super.toString() + ", adapter:null, layout:" + this.f6271d0 + ", context:" + getContext();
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View i(android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
        L4:
            if (r0 == 0) goto L14
            if (r0 == r2) goto L14
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L14
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
            goto L4
        L14:
            if (r0 != r2) goto L17
            return r3
        L17:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.i(android.view.View):android.view.View");
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f6275h0;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f12361d;
    }

    public final boolean k() {
        return getScrollingChildHelper().f(1);
    }

    public final boolean l() {
        return !this.f6277j0 || this.p0 || ((ArrayList) this.f6261U.f64U).size() > 0;
    }

    public final void m() {
        int y6 = this.f6263V.y();
        for (int i5 = 0; i5 < y6; i5++) {
            ((a1.u) this.f6263V.x(i5).getLayoutParams()).f5233b = true;
        }
        ArrayList arrayList = this.f6257S.f5237b;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public final void n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6240A0) {
            int i5 = actionIndex == 0 ? 1 : 0;
            this.f6240A0 = motionEvent.getPointerId(i5);
            int x6 = (int) (motionEvent.getX(i5) + 0.5f);
            this.f6243E0 = x6;
            this.f6241C0 = x6;
            int y6 = (int) (motionEvent.getY(i5) + 0.5f);
            this.f6244F0 = y6;
            this.f6242D0 = y6;
        }
    }

    public final void o(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f6269b0;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof a1.u) {
            a1.u uVar = (a1.u) layoutParams;
            if (!uVar.f5233b) {
                int i5 = rect.left;
                Rect rect2 = uVar.f5232a;
                rect.left = i5 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f6271d0.G(this, view, this.f6269b0, !this.f6277j0, view2 == null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        if (r1 >= 30.0f) goto L19;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f6282r0 = r0
            r1 = 1
            r5.f6275h0 = r1
            boolean r2 = r5.f6277j0
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            r0 = r1
        L14:
            r5.f6277j0 = r0
            a1.t r0 = r5.f6271d0
            if (r0 == 0) goto L1c
            r0.f5229e = r1
        L1c:
            java.lang.ThreadLocal r0 = a1.RunnableC0609h.f5201W
            java.lang.Object r1 = r0.get()
            a1.h r1 = (a1.RunnableC0609h) r1
            r5.f6252N0 = r1
            if (r1 != 0) goto L64
            a1.h r1 = new a1.h
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f5203S = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f5206V = r2
            r5.f6252N0 = r1
            java.lang.reflect.Field r1 = w0.I.f12291a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L56
            if (r1 == 0) goto L56
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L56
            goto L58
        L56:
            r1 = 1114636288(0x42700000, float:60.0)
        L58:
            a1.h r2 = r5.f6252N0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f5205U = r3
            r0.set(r2)
        L64:
            a1.h r0 = r5.f6252N0
            java.util.ArrayList r0 = r0.f5203S
            r0.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Object obj;
        super.onDetachedFromWindow();
        r rVar = this.f6289y0;
        if (rVar != null) {
            rVar.a();
        }
        setScrollState(0);
        E e6 = this.f6251M0;
        e6.f5130Y.removeCallbacks(e6);
        e6.f5126U.abortAnimation();
        this.f6275h0 = false;
        t tVar = this.f6271d0;
        if (tVar != null) {
            tVar.f5229e = false;
            tVar.z(this);
        }
        this.f6266X0.clear();
        removeCallbacks(this.f6267Y0);
        this.f6264W.getClass();
        do {
            c4.a aVar = M.f5157a;
            int i5 = aVar.f6550T;
            obj = null;
            if (i5 > 0) {
                int i6 = i5 - 1;
                Object[] objArr = (Object[]) aVar.f6551U;
                Object obj2 = objArr[i6];
                l.d(obj2, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
                objArr[i6] = null;
                aVar.f6550T--;
                obj = obj2;
            }
        } while (obj != null);
        RunnableC0609h runnableC0609h = this.f6252N0;
        if (runnableC0609h != null) {
            runnableC0609h.f5203S.remove(this);
            this.f6252N0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f6272e0;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((C0607f) arrayList.get(i5)).getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            a1.t r0 = r5.f6271d0
            r1 = 0
            if (r0 != 0) goto L7
            goto L79
        L7:
            boolean r0 = r5.f6279l0
            if (r0 == 0) goto Ld
            goto L79
        Ld:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L79
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L40
            a1.t r0 = r5.f6271d0
            boolean r0 = r0.c()
            if (r0 == 0) goto L2e
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2f
        L2e:
            r0 = r2
        L2f:
            a1.t r3 = r5.f6271d0
            boolean r3 = r3.b()
            if (r3 == 0) goto L3e
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L66
        L3e:
            r3 = r2
            goto L66
        L40:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L64
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            a1.t r3 = r5.f6271d0
            boolean r3 = r3.c()
            if (r3 == 0) goto L59
            float r0 = -r0
            goto L3e
        L59:
            a1.t r3 = r5.f6271d0
            boolean r3 = r3.b()
            if (r3 == 0) goto L64
            r3 = r0
            r0 = r2
            goto L66
        L64:
            r0 = r2
            r3 = r0
        L66:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6e
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L79
        L6e:
            float r2 = r5.f6248J0
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f6249K0
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.q(r2, r0, r6)
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        if (!this.f6279l0) {
            int action = motionEvent.getAction();
            if (action == 3 || action == 0) {
                this.f6274g0 = null;
            }
            ArrayList arrayList = this.f6273f0;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                C0607f c0607f = (C0607f) arrayList.get(i5);
                if (c0607f.c(motionEvent) && action != 3) {
                    this.f6274g0 = c0607f;
                    p();
                    setScrollState(0);
                    return true;
                }
            }
            t tVar = this.f6271d0;
            if (tVar != null) {
                boolean b2 = tVar.b();
                boolean c6 = this.f6271d0.c();
                if (this.B0 == null) {
                    this.B0 = VelocityTracker.obtain();
                }
                this.B0.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.m0) {
                        this.m0 = false;
                    }
                    this.f6240A0 = motionEvent.getPointerId(0);
                    int x6 = (int) (motionEvent.getX() + 0.5f);
                    this.f6243E0 = x6;
                    this.f6241C0 = x6;
                    int y6 = (int) (motionEvent.getY() + 0.5f);
                    this.f6244F0 = y6;
                    this.f6242D0 = y6;
                    if (this.f6290z0 == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                    }
                    int[] iArr = this.f6265W0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i6 = b2;
                    if (c6) {
                        i6 = (b2 ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i6, 0);
                } else if (actionMasked == 1) {
                    this.B0.clear();
                    s(0);
                } else if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f6240A0);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f6240A0 + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x7 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y7 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.f6290z0 != 1) {
                        int i7 = x7 - this.f6241C0;
                        int i8 = y7 - this.f6242D0;
                        if (b2 == 0 || Math.abs(i7) <= this.f6245G0) {
                            z2 = false;
                        } else {
                            this.f6243E0 = x7;
                            z2 = true;
                        }
                        if (c6 && Math.abs(i8) > this.f6245G0) {
                            this.f6244F0 = y7;
                            z2 = true;
                        }
                        if (z2) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    p();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f6240A0 = motionEvent.getPointerId(actionIndex);
                    int x8 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.f6243E0 = x8;
                    this.f6241C0 = x8;
                    int y8 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f6244F0 = y8;
                    this.f6242D0 = y8;
                } else if (actionMasked == 6) {
                    n(motionEvent);
                }
                if (this.f6290z0 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i5, int i6, int i7, int i8) {
        int i9 = AbstractC1731f.f11714a;
        Trace.beginSection("RV OnLayout");
        Log.e("RecyclerView", "No adapter attached; skipping layout");
        Trace.endSection();
        this.f6277j0 = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        t tVar = this.f6271d0;
        if (tVar == null) {
            e(i5, i6);
            return;
        }
        if (tVar.y()) {
            View.MeasureSpec.getMode(i5);
            View.MeasureSpec.getMode(i6);
            this.f6271d0.f5226b.e(i5, i6);
        } else {
            if (this.f6276i0) {
                this.f6271d0.f5226b.e(i5, i6);
                return;
            }
            C c6 = this.f6254P0;
            if (c6.f5123e) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            c6.getClass();
            this.f6278k0++;
            this.f6271d0.f5226b.e(i5, i6);
            if (this.f6278k0 < 1) {
                this.f6278k0 = 1;
            }
            this.f6278k0--;
            c6.f5121c = false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i5, Rect rect) {
        if (this.f6282r0 > 0) {
            return false;
        }
        return super.onRequestFocusInDescendants(i5, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0601B)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0601B c0601b = (C0601B) parcelable;
        this.f6259T = c0601b;
        super.onRestoreInstanceState(c0601b.f24S);
        t tVar = this.f6271d0;
        if (tVar == null || (parcelable2 = this.f6259T.f5118U) == null) {
            return;
        }
        tVar.B(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0601B c0601b = new C0601B(super.onSaveInstanceState());
        C0601B c0601b2 = this.f6259T;
        if (c0601b2 != null) {
            c0601b.f5118U = c0601b2.f5118U;
            return c0601b;
        }
        t tVar = this.f6271d0;
        if (tVar != null) {
            c0601b.f5118U = tVar.C();
            return c0601b;
        }
        c0601b.f5118U = null;
        return c0601b;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        if (i5 == i7 && i6 == i8) {
            return;
        }
        this.f6288x0 = null;
        this.f6286v0 = null;
        this.f6287w0 = null;
        this.f6285u0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0241  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        VelocityTracker velocityTracker = this.B0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z2 = false;
        s(0);
        EdgeEffect edgeEffect = this.f6285u0;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z2 = this.f6285u0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f6286v0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z2 |= this.f6286v0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f6287w0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z2 |= this.f6287w0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f6288x0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z2 |= this.f6288x0.isFinished();
        }
        if (z2) {
            Field field = I.f12291a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(int r11, int r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.q(int, int, android.view.MotionEvent):void");
    }

    public final void r(int i5, int i6) {
        int i7;
        t tVar = this.f6271d0;
        if (tVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f6279l0) {
            return;
        }
        int i8 = !tVar.b() ? 0 : i5;
        int i9 = !this.f6271d0.c() ? 0 : i6;
        if (i8 == 0 && i9 == 0) {
            return;
        }
        E e6 = this.f6251M0;
        e6.getClass();
        int abs = Math.abs(i8);
        int abs2 = Math.abs(i9);
        boolean z2 = abs > abs2;
        int sqrt = (int) Math.sqrt(0);
        int sqrt2 = (int) Math.sqrt((i9 * i9) + (i8 * i8));
        RecyclerView recyclerView = e6.f5130Y;
        int width = z2 ? recyclerView.getWidth() : recyclerView.getHeight();
        int i10 = width / 2;
        float f6 = width;
        float f7 = i10;
        float sin = (((float) Math.sin((Math.min(1.0f, (sqrt2 * 1.0f) / f6) - 0.5f) * 0.47123894f)) * f7) + f7;
        if (sqrt > 0) {
            i7 = Math.round(Math.abs(sin / sqrt) * 1000.0f) * 4;
        } else {
            if (!z2) {
                abs = abs2;
            }
            i7 = (int) (((abs / f6) + 1.0f) * 300.0f);
        }
        int min = Math.min(i7, Constants.MAX_URL_LENGTH);
        n nVar = f6239c1;
        if (e6.f5127V != nVar) {
            e6.f5127V = nVar;
            e6.f5126U = new OverScroller(recyclerView.getContext(), nVar);
        }
        recyclerView.setScrollState(2);
        e6.f5125T = 0;
        e6.f5124S = 0;
        e6.f5126U.startScroll(0, 0, i8, i9, min);
        e6.a();
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z2) {
        j(view);
        view.clearAnimation();
        j(view);
        super.removeDetachedView(view, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        this.f6271d0.getClass();
        if (this.f6282r0 <= 0 && view2 != null) {
            o(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        return this.f6271d0.G(this, view, rect, z2, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        ArrayList arrayList = this.f6273f0;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((C0607f) arrayList.get(i5)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f6278k0 != 0 || this.f6279l0) {
            return;
        }
        super.requestLayout();
    }

    public final void s(int i5) {
        getScrollingChildHelper().h(i5);
    }

    @Override // android.view.View
    public final void scrollBy(int i5, int i6) {
        t tVar = this.f6271d0;
        if (tVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f6279l0) {
            return;
        }
        boolean b2 = tVar.b();
        boolean c6 = this.f6271d0.c();
        if (b2 || c6) {
            if (!b2) {
                i5 = 0;
            }
            if (!c6) {
                i6 = 0;
            }
            q(i5, i6, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i5, int i6) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (this.f6282r0 <= 0) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f6280n0 |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(G g2) {
        this.f6258S0 = g2;
        I.e(this, g2);
    }

    public void setAdapter(o oVar) {
        setLayoutFrozen(false);
        r rVar = this.f6289y0;
        if (rVar != null) {
            rVar.a();
        }
        t tVar = this.f6271d0;
        z zVar = this.f6257S;
        if (tVar != null) {
            tVar.E();
            this.f6271d0.F(zVar);
        }
        zVar.f5236a.clear();
        ArrayList arrayList = zVar.f5237b;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            arrayList.get(size).getClass();
            throw new ClassCastException();
        }
        arrayList.clear();
        d dVar = zVar.f5241f.f6253O0;
        dVar.getClass();
        dVar.f2857c = 0;
        B0 b02 = this.f6261U;
        b02.C((ArrayList) b02.f64U);
        b02.C((ArrayList) b02.f65V);
        zVar.f5236a.clear();
        ArrayList arrayList2 = zVar.f5237b;
        int size2 = arrayList2.size() - 1;
        if (size2 >= 0) {
            arrayList2.get(size2).getClass();
            throw new ClassCastException();
        }
        arrayList2.clear();
        RecyclerView recyclerView = zVar.f5241f;
        d dVar2 = recyclerView.f6253O0;
        dVar2.getClass();
        dVar2.f2857c = 0;
        if (zVar.f5240e == null) {
            y yVar = new y();
            yVar.f5234a = new SparseArray();
            yVar.f5235b = 0;
            zVar.f5240e = yVar;
        }
        y yVar2 = zVar.f5240e;
        if (yVar2.f5235b == 0) {
            SparseArray sparseArray = yVar2.f5234a;
            if (sparseArray.size() > 0) {
                ((x) sparseArray.valueAt(0)).getClass();
                throw null;
            }
        }
        this.f6254P0.f5120b = true;
        this.q0 = this.q0;
        this.p0 = true;
        int y6 = this.f6263V.y();
        for (int i5 = 0; i5 < y6; i5++) {
            j(this.f6263V.x(i5));
        }
        m();
        int size3 = arrayList2.size();
        for (int i6 = 0; i6 < size3; i6++) {
            if (arrayList2.get(i6) != null) {
                throw new ClassCastException();
            }
        }
        int size4 = arrayList2.size() - 1;
        if (size4 >= 0) {
            arrayList2.get(size4).getClass();
            throw new ClassCastException();
        }
        arrayList2.clear();
        d dVar3 = recyclerView.f6253O0;
        dVar3.getClass();
        dVar3.f2857c = 0;
        requestLayout();
    }

    public void setChildDrawingOrderCallback(p pVar) {
        if (pVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z2) {
        if (z2 != this.f6268a0) {
            this.f6288x0 = null;
            this.f6286v0 = null;
            this.f6287w0 = null;
            this.f6285u0 = null;
        }
        this.f6268a0 = z2;
        super.setClipToPadding(z2);
        if (this.f6277j0) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(q qVar) {
        qVar.getClass();
        this.f6284t0 = qVar;
        this.f6288x0 = null;
        this.f6286v0 = null;
        this.f6287w0 = null;
        this.f6285u0 = null;
    }

    public void setHasFixedSize(boolean z2) {
        this.f6276i0 = z2;
    }

    public void setItemAnimator(r rVar) {
        r rVar2 = this.f6289y0;
        if (rVar2 != null) {
            rVar2.a();
            this.f6289y0.f5219a = null;
        }
        this.f6289y0 = rVar;
        if (rVar != null) {
            rVar.f5219a = this.f6256R0;
        }
    }

    public void setItemViewCacheSize(int i5) {
        z zVar = this.f6257S;
        zVar.f5238c = i5;
        zVar.b();
    }

    public void setLayoutFrozen(boolean z2) {
        if (z2 != this.f6279l0) {
            b("Do not setLayoutFrozen in layout or scroll");
            if (!z2) {
                this.f6279l0 = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f6279l0 = true;
            this.m0 = true;
            setScrollState(0);
            E e6 = this.f6251M0;
            e6.f5130Y.removeCallbacks(e6);
            e6.f5126U.abortAnimation();
        }
    }

    public void setLayoutManager(t tVar) {
        C0184d c0184d;
        if (tVar == this.f6271d0) {
            return;
        }
        setScrollState(0);
        E e6 = this.f6251M0;
        e6.f5130Y.removeCallbacks(e6);
        e6.f5126U.abortAnimation();
        t tVar2 = this.f6271d0;
        z zVar = this.f6257S;
        if (tVar2 != null) {
            r rVar = this.f6289y0;
            if (rVar != null) {
                rVar.a();
            }
            this.f6271d0.E();
            this.f6271d0.F(zVar);
            zVar.f5236a.clear();
            ArrayList arrayList = zVar.f5237b;
            int size = arrayList.size() - 1;
            if (size >= 0) {
                arrayList.get(size).getClass();
                throw new ClassCastException();
            }
            arrayList.clear();
            d dVar = zVar.f5241f.f6253O0;
            dVar.getClass();
            dVar.f2857c = 0;
            if (this.f6275h0) {
                t tVar3 = this.f6271d0;
                tVar3.f5229e = false;
                tVar3.z(this);
            }
            this.f6271d0.I(null);
            this.f6271d0 = null;
        } else {
            zVar.f5236a.clear();
            ArrayList arrayList2 = zVar.f5237b;
            int size2 = arrayList2.size() - 1;
            if (size2 >= 0) {
                arrayList2.get(size2).getClass();
                throw new ClassCastException();
            }
            arrayList2.clear();
            d dVar2 = zVar.f5241f.f6253O0;
            dVar2.getClass();
            dVar2.f2857c = 0;
        }
        B0 b02 = this.f6263V;
        ((U7) b02.f64U).c();
        ArrayList arrayList3 = (ArrayList) b02.f65V;
        int size3 = arrayList3.size() - 1;
        while (true) {
            c0184d = (C0184d) b02.f63T;
            if (size3 < 0) {
                break;
            }
            j((View) arrayList3.get(size3));
            arrayList3.remove(size3);
            size3--;
        }
        RecyclerView recyclerView = (RecyclerView) c0184d.f3142T;
        int childCount = recyclerView.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = recyclerView.getChildAt(i5);
            j(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f6271d0 = tVar;
        if (tVar != null) {
            if (tVar.f5226b != null) {
                throw new IllegalArgumentException("LayoutManager " + tVar + " is already attached to a RecyclerView:" + tVar.f5226b.h());
            }
            tVar.I(this);
            if (this.f6275h0) {
                this.f6271d0.f5229e = true;
            }
        }
        zVar.b();
        requestLayout();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        C1828m scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f12361d) {
            Field field = I.f12291a;
            scrollingChildHelper.f12360c.stopNestedScroll();
        }
        scrollingChildHelper.f12361d = z2;
    }

    public void setPreserveFocusAfterLayout(boolean z2) {
        this.f6250L0 = z2;
    }

    public void setRecycledViewPool(y yVar) {
        z zVar = this.f6257S;
        if (zVar.f5240e != null) {
            r1.f5235b--;
        }
        zVar.f5240e = yVar;
        if (yVar != null) {
            zVar.f5241f.getAdapter();
        }
    }

    public void setScrollState(int i5) {
        if (i5 == this.f6290z0) {
            return;
        }
        this.f6290z0 = i5;
        if (i5 != 2) {
            E e6 = this.f6251M0;
            e6.f5130Y.removeCallbacks(e6);
            e6.f5126U.abortAnimation();
        }
        t tVar = this.f6271d0;
        if (tVar != null) {
            tVar.D(i5);
        }
        ArrayList arrayList = this.f6255Q0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((w) this.f6255Q0.get(size)).getClass();
            }
        }
    }

    public void setScrollingTouchSlop(int i5) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i5 != 0) {
            if (i5 == 1) {
                this.f6245G0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i5 + "; using default value");
        }
        this.f6245G0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(D d4) {
        this.f6257S.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i5) {
        return getScrollingChildHelper().g(i5, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        t tVar = this.f6271d0;
        if (tVar != null) {
            return tVar.n(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    public void setOnFlingListener(v vVar) {
    }

    @Deprecated
    public void setOnScrollListener(w wVar) {
    }

    public void setRecyclerListener(InterfaceC0600A interfaceC0600A) {
    }
}
