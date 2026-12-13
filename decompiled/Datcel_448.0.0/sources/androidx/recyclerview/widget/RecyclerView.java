package androidx.recyclerview.widget;

import A0.l;
import C4.k;
import C6.c;
import D0.j;
import E0.x;
import M.a;
import N1.A;
import N1.AbstractC0161w;
import N1.B;
import N1.C0140a;
import N1.C0147h;
import N1.C0151l;
import N1.C0152m;
import N1.C0159u;
import N1.C0162x;
import N1.C0163y;
import N1.D;
import N1.E;
import N1.F;
import N1.G;
import N1.I;
import N1.InterpolatorC0164z;
import N1.J;
import N1.K;
import N1.L;
import N1.M;
import N1.N;
import N1.O;
import N1.P;
import N1.Q;
import N1.RunnableC0154o;
import N1.T;
import N1.U;
import N1.V;
import N1.W;
import N1.X;
import N1.Z;
import N1.i0;
import U.C0286k;
import U.InterfaceC0285j;
import X.b;
import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PointF;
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
import com.google.android.gms.common.api.f;
import i4.e;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import x.C1429g;
import x.C1432j;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC0285j {

    /* renamed from: F0, reason: collision with root package name */
    public static final int[] f9200F0 = {R.attr.nestedScrollingEnabled};

    /* renamed from: G0, reason: collision with root package name */
    public static final Class[] f9201G0;

    /* renamed from: H0, reason: collision with root package name */
    public static final InterpolatorC0164z f9202H0;

    /* renamed from: A, reason: collision with root package name */
    public final ArrayList f9203A;

    /* renamed from: A0, reason: collision with root package name */
    public final int[] f9204A0;

    /* renamed from: B, reason: collision with root package name */
    public C0151l f9205B;

    /* renamed from: B0, reason: collision with root package name */
    public final int[] f9206B0;

    /* renamed from: C, reason: collision with root package name */
    public boolean f9207C;

    /* renamed from: C0, reason: collision with root package name */
    public final ArrayList f9208C0;

    /* renamed from: D, reason: collision with root package name */
    public boolean f9209D;

    /* renamed from: D0, reason: collision with root package name */
    public final c f9210D0;

    /* renamed from: E, reason: collision with root package name */
    public boolean f9211E;

    /* renamed from: E0, reason: collision with root package name */
    public final A f9212E0;

    /* renamed from: F, reason: collision with root package name */
    public int f9213F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f9214G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f9215H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f9216I;

    /* renamed from: J, reason: collision with root package name */
    public int f9217J;

    /* renamed from: K, reason: collision with root package name */
    public final AccessibilityManager f9218K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f9219L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f9220M;

    /* renamed from: N, reason: collision with root package name */
    public int f9221N;

    /* renamed from: O, reason: collision with root package name */
    public int f9222O;
    public E P;

    /* renamed from: Q, reason: collision with root package name */
    public EdgeEffect f9223Q;

    /* renamed from: R, reason: collision with root package name */
    public EdgeEffect f9224R;

    /* renamed from: S, reason: collision with root package name */
    public EdgeEffect f9225S;

    /* renamed from: T, reason: collision with root package name */
    public EdgeEffect f9226T;

    /* renamed from: U, reason: collision with root package name */
    public F f9227U;

    /* renamed from: V, reason: collision with root package name */
    public int f9228V;

    /* renamed from: W, reason: collision with root package name */
    public int f9229W;

    /* renamed from: a, reason: collision with root package name */
    public final e f9230a;

    /* renamed from: a0, reason: collision with root package name */
    public VelocityTracker f9231a0;

    /* renamed from: b, reason: collision with root package name */
    public final O f9232b;

    /* renamed from: b0, reason: collision with root package name */
    public int f9233b0;

    /* renamed from: c, reason: collision with root package name */
    public Q f9234c;

    /* renamed from: c0, reason: collision with root package name */
    public int f9235c0;

    /* renamed from: d, reason: collision with root package name */
    public final k f9236d;
    public int d0;

    /* renamed from: e, reason: collision with root package name */
    public final s3.k f9237e;

    /* renamed from: e0, reason: collision with root package name */
    public int f9238e0;

    /* renamed from: f, reason: collision with root package name */
    public final l f9239f;

    /* renamed from: f0, reason: collision with root package name */
    public int f9240f0;

    /* renamed from: g0, reason: collision with root package name */
    public K f9241g0;

    /* renamed from: h0, reason: collision with root package name */
    public final int f9242h0;

    /* renamed from: i0, reason: collision with root package name */
    public final int f9243i0;

    /* renamed from: j0, reason: collision with root package name */
    public final float f9244j0;

    /* renamed from: k0, reason: collision with root package name */
    public final float f9245k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f9246l0;

    /* renamed from: m0, reason: collision with root package name */
    public final W f9247m0;

    /* renamed from: n0, reason: collision with root package name */
    public RunnableC0154o f9248n0;

    /* renamed from: o0, reason: collision with root package name */
    public final C0152m f9249o0;

    /* renamed from: p0, reason: collision with root package name */
    public final U f9250p0;

    /* renamed from: q0, reason: collision with root package name */
    public L f9251q0;

    /* renamed from: r0, reason: collision with root package name */
    public ArrayList f9252r0;

    /* renamed from: s0, reason: collision with root package name */
    public boolean f9253s0;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9254t;

    /* renamed from: t0, reason: collision with root package name */
    public boolean f9255t0;

    /* renamed from: u, reason: collision with root package name */
    public final Rect f9256u;

    /* renamed from: u0, reason: collision with root package name */
    public final A f9257u0;

    /* renamed from: v, reason: collision with root package name */
    public final Rect f9258v;

    /* renamed from: v0, reason: collision with root package name */
    public boolean f9259v0;

    /* renamed from: w, reason: collision with root package name */
    public final RectF f9260w;

    /* renamed from: w0, reason: collision with root package name */
    public Z f9261w0;

    /* renamed from: x, reason: collision with root package name */
    public B f9262x;

    /* renamed from: x0, reason: collision with root package name */
    public final int[] f9263x0;

    /* renamed from: y, reason: collision with root package name */
    public I f9264y;

    /* renamed from: y0, reason: collision with root package name */
    public C0286k f9265y0;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f9266z;

    /* renamed from: z0, reason: collision with root package name */
    public final int[] f9267z0;

    static {
        Class cls = Integer.TYPE;
        f9201G0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f9202H0 = new InterpolatorC0164z(0);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.linn.datcel.R.attr.recyclerViewStyle);
    }

    public static RecyclerView D(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            RecyclerView D8 = D(viewGroup.getChildAt(i9));
            if (D8 != null) {
                return D8;
            }
        }
        return null;
    }

    public static X I(View view) {
        if (view == null) {
            return null;
        }
        return ((J) view.getLayoutParams()).f4446a;
    }

    private C0286k getScrollingChildHelper() {
        if (this.f9265y0 == null) {
            this.f9265y0 = new C0286k(this);
        }
        return this.f9265y0;
    }

    public static void j(X x8) {
        WeakReference weakReference = x8.f4493b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == x8.f4492a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            x8.f4493b = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View A(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f9203A;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C0151l c0151l = (C0151l) arrayList.get(i9);
            int i10 = c0151l.f4625v;
            if (i10 == 1) {
                boolean d4 = c0151l.d(motionEvent.getX(), motionEvent.getY());
                boolean c3 = c0151l.c(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (d4 || c3)) {
                    if (c3) {
                        c0151l.f4626w = 1;
                        c0151l.f4619p = (int) motionEvent.getX();
                    } else if (d4) {
                        c0151l.f4626w = 2;
                        c0151l.m = (int) motionEvent.getY();
                    }
                    c0151l.f(2);
                    if (action == 3) {
                        this.f9205B = c0151l;
                        return true;
                    }
                }
            } else {
                if (i10 != 2) {
                    continue;
                }
                if (action == 3) {
                }
            }
        }
        return false;
    }

    public final void C(int[] iArr) {
        int C8 = this.f9237e.C();
        if (C8 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i9 = f.API_PRIORITY_OTHER;
        int i10 = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < C8; i11++) {
            X I8 = I(this.f9237e.B(i11));
            if (!I8.o()) {
                int b9 = I8.b();
                if (b9 < i9) {
                    i9 = b9;
                }
                if (b9 > i10) {
                    i10 = b9;
                }
            }
        }
        iArr[0] = i9;
        iArr[1] = i10;
    }

    public final X E(int i9) {
        X x8 = null;
        if (this.f9219L) {
            return null;
        }
        int H8 = this.f9237e.H();
        for (int i10 = 0; i10 < H8; i10++) {
            X I8 = I(this.f9237e.G(i10));
            if (I8 != null && !I8.h() && F(I8) == i9) {
                if (!((ArrayList) this.f9237e.f16023d).contains(I8.f4492a)) {
                    return I8;
                }
                x8 = I8;
            }
        }
        return x8;
    }

    public final int F(X x8) {
        if (((x8.f4501j & 524) != 0) || !x8.e()) {
            return -1;
        }
        k kVar = this.f9236d;
        int i9 = x8.f4494c;
        ArrayList arrayList = (ArrayList) kVar.f1098c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0140a c0140a = (C0140a) arrayList.get(i10);
            int i11 = c0140a.f4512a;
            if (i11 != 1) {
                if (i11 == 2) {
                    int i12 = c0140a.f4513b;
                    if (i12 <= i9) {
                        int i13 = c0140a.f4514c;
                        if (i12 + i13 > i9) {
                            return -1;
                        }
                        i9 -= i13;
                    } else {
                        continue;
                    }
                } else if (i11 == 8) {
                    int i14 = c0140a.f4513b;
                    if (i14 == i9) {
                        i9 = c0140a.f4514c;
                    } else {
                        if (i14 < i9) {
                            i9--;
                        }
                        if (c0140a.f4514c <= i9) {
                            i9++;
                        }
                    }
                }
            } else if (c0140a.f4513b <= i9) {
                i9 += c0140a.f4514c;
            }
        }
        return i9;
    }

    public final long G(X x8) {
        return this.f9262x.f4422b ? x8.f4496e : x8.f4494c;
    }

    public final X H(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return I(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect J(View view) {
        J j9 = (J) view.getLayoutParams();
        boolean z8 = j9.f4448c;
        Rect rect = j9.f4447b;
        if (!z8 || (this.f9250p0.f4478g && (j9.f4446a.k() || j9.f4446a.f()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.f9266z;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            Rect rect2 = this.f9256u;
            rect2.set(0, 0, 0, 0);
            ((G) arrayList.get(i9)).getClass();
            ((J) view.getLayoutParams()).f4446a.getClass();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        j9.f4448c = false;
        return rect;
    }

    public final boolean K() {
        return !this.f9211E || this.f9219L || this.f9236d.q();
    }

    public final boolean L() {
        return this.f9221N > 0;
    }

    public final void M(int i9) {
        if (this.f9264y == null) {
            return;
        }
        setScrollState(2);
        this.f9264y.l0(i9);
        awakenScrollBars();
    }

    public final void N() {
        int H8 = this.f9237e.H();
        for (int i9 = 0; i9 < H8; i9++) {
            ((J) this.f9237e.G(i9).getLayoutParams()).f4448c = true;
        }
        ArrayList arrayList = this.f9232b.f4458c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            J j9 = (J) ((X) arrayList.get(i10)).f4492a.getLayoutParams();
            if (j9 != null) {
                j9.f4448c = true;
            }
        }
    }

    public final void O(int i9, int i10, boolean z8) {
        int i11 = i9 + i10;
        int H8 = this.f9237e.H();
        for (int i12 = 0; i12 < H8; i12++) {
            X I8 = I(this.f9237e.G(i12));
            if (I8 != null && !I8.o()) {
                int i13 = I8.f4494c;
                U u6 = this.f9250p0;
                if (i13 >= i11) {
                    I8.l(-i10, z8);
                    u6.f4477f = true;
                } else if (i13 >= i9) {
                    I8.a(8);
                    I8.l(-i10, z8);
                    I8.f4494c = i9 - 1;
                    u6.f4477f = true;
                }
            }
        }
        O o8 = this.f9232b;
        ArrayList arrayList = o8.f4458c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            X x8 = (X) arrayList.get(size);
            if (x8 != null) {
                int i14 = x8.f4494c;
                if (i14 >= i11) {
                    x8.l(-i10, z8);
                } else if (i14 >= i9) {
                    x8.a(8);
                    o8.e(size);
                }
            }
        }
        requestLayout();
    }

    public final void P() {
        this.f9221N++;
    }

    public final void Q(boolean z8) {
        int i9;
        AccessibilityManager accessibilityManager;
        int i10 = this.f9221N - 1;
        this.f9221N = i10;
        if (i10 < 1) {
            this.f9221N = 0;
            if (z8) {
                int i11 = this.f9217J;
                this.f9217J = 0;
                if (i11 != 0 && (accessibilityManager = this.f9218K) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    obtain.setContentChangeTypes(i11);
                    sendAccessibilityEventUnchecked(obtain);
                }
                ArrayList arrayList = this.f9208C0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    X x8 = (X) arrayList.get(size);
                    if (x8.f4492a.getParent() == this && !x8.o() && (i9 = x8.f4506q) != -1) {
                        WeakHashMap weakHashMap = U.L.f6624a;
                        x8.f4492a.setImportantForAccessibility(i9);
                        x8.f4506q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void R(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f9229W) {
            int i9 = actionIndex == 0 ? 1 : 0;
            this.f9229W = motionEvent.getPointerId(i9);
            int x8 = (int) (motionEvent.getX(i9) + 0.5f);
            this.d0 = x8;
            this.f9233b0 = x8;
            int y8 = (int) (motionEvent.getY(i9) + 0.5f);
            this.f9238e0 = y8;
            this.f9235c0 = y8;
        }
    }

    public final void S() {
        if (this.f9259v0 || !this.f9207C) {
            return;
        }
        WeakHashMap weakHashMap = U.L.f6624a;
        postOnAnimation(this.f9210D0);
        this.f9259v0 = true;
    }

    public final void T(X x8, j jVar) {
        x8.f4501j &= -8193;
        boolean z8 = this.f9250p0.f4479h;
        l lVar = this.f9239f;
        if (z8 && x8.k() && !x8.h() && !x8.o()) {
            ((C1429g) lVar.f51c).d(x8, G(x8));
        }
        C1432j c1432j = (C1432j) lVar.f50b;
        i0 i0Var = (i0) c1432j.get(x8);
        if (i0Var == null) {
            i0Var = i0.a();
            c1432j.put(x8, i0Var);
        }
        i0Var.f4595b = jVar;
        i0Var.f4594a |= 4;
    }

    public final void U(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f9256u;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof J) {
            J j9 = (J) layoutParams;
            if (!j9.f4448c) {
                int i9 = rect.left;
                Rect rect2 = j9.f4447b;
                rect.left = i9 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f9264y.i0(this, view, this.f9256u, !this.f9211E, view2 == null);
    }

    public final void V() {
        VelocityTracker velocityTracker = this.f9231a0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z8 = false;
        c0(0);
        EdgeEffect edgeEffect = this.f9223Q;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z8 = this.f9223Q.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f9224R;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z8 |= this.f9224R.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f9225S;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z8 |= this.f9225S.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f9226T;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z8 |= this.f9226T.isFinished();
        }
        if (z8) {
            WeakHashMap weakHashMap = U.L.f6624a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean W(int i9, int i10, MotionEvent motionEvent) {
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z8;
        boolean z9;
        m();
        B b9 = this.f9262x;
        int[] iArr = this.f9206B0;
        if (b9 != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            X(i9, i10, iArr);
            i11 = iArr[0];
            i12 = iArr[1];
            i13 = i9 - i11;
            i14 = i10 - i12;
        } else {
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if (!this.f9266z.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        s(i11, i12, i13, i14, this.f9267z0, 0, iArr);
        int i15 = iArr[0];
        int i16 = i13 - i15;
        int i17 = iArr[1];
        int i18 = i14 - i17;
        boolean z10 = (i15 == 0 && i17 == 0) ? false : true;
        int i19 = this.d0;
        int[] iArr2 = this.f9267z0;
        int i20 = iArr2[0];
        this.d0 = i19 - i20;
        int i21 = this.f9238e0;
        int i22 = iArr2[1];
        this.f9238e0 = i21 - i22;
        int[] iArr3 = this.f9204A0;
        iArr3[0] = iArr3[0] + i20;
        iArr3[1] = iArr3[1] + i22;
        if (getOverScrollMode() != 2) {
            if (motionEvent == null || (motionEvent.getSource() & 8194) == 8194) {
                z8 = true;
            } else {
                float x8 = motionEvent.getX();
                float f9 = i16;
                float y8 = motionEvent.getY();
                float f10 = i18;
                if (f9 < 0.0f) {
                    v();
                    z8 = true;
                    b.a(this.f9223Q, (-f9) / getWidth(), 1.0f - (y8 / getHeight()));
                } else {
                    z8 = true;
                    if (f9 > 0.0f) {
                        w();
                        b.a(this.f9225S, f9 / getWidth(), y8 / getHeight());
                    } else {
                        z9 = false;
                        if (f10 >= 0.0f) {
                            x();
                            b.a(this.f9224R, (-f10) / getHeight(), x8 / getWidth());
                        } else {
                            if (f10 > 0.0f) {
                                u();
                                b.a(this.f9226T, f10 / getHeight(), 1.0f - (x8 / getWidth()));
                            }
                            if (!z9 || f9 != 0.0f || f10 != 0.0f) {
                                WeakHashMap weakHashMap = U.L.f6624a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z9 = z8;
                        if (!z9) {
                        }
                        WeakHashMap weakHashMap2 = U.L.f6624a;
                        postInvalidateOnAnimation();
                    }
                }
                z9 = z8;
                if (f10 >= 0.0f) {
                }
                z9 = z8;
                if (!z9) {
                }
                WeakHashMap weakHashMap22 = U.L.f6624a;
                postInvalidateOnAnimation();
            }
            l(i9, i10);
        } else {
            z8 = true;
        }
        if (i11 != 0 || i12 != 0) {
            t(i11, i12);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (!z10 && i11 == 0 && i12 == 0) {
            return false;
        }
        return z8;
    }

    public final void X(int i9, int i10, int[] iArr) {
        X x8;
        s3.k kVar = this.f9237e;
        a0();
        P();
        int i11 = Q.f.f5375a;
        Trace.beginSection("RV Scroll");
        U u6 = this.f9250p0;
        z(u6);
        O o8 = this.f9232b;
        int k02 = i9 != 0 ? this.f9264y.k0(i9, o8, u6) : 0;
        int m02 = i10 != 0 ? this.f9264y.m0(i10, o8, u6) : 0;
        Trace.endSection();
        int C8 = kVar.C();
        for (int i12 = 0; i12 < C8; i12++) {
            View B8 = kVar.B(i12);
            X H8 = H(B8);
            if (H8 != null && (x8 = H8.f4500i) != null) {
                int left = B8.getLeft();
                int top = B8.getTop();
                View view = x8.f4492a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        Q(true);
        b0(false);
        if (iArr != null) {
            iArr[0] = k02;
            iArr[1] = m02;
        }
    }

    public final void Y(int i9) {
        C0159u c0159u;
        if (this.f9215H) {
            return;
        }
        setScrollState(0);
        W w9 = this.f9247m0;
        w9.f4490t.removeCallbacks(w9);
        w9.f4486c.abortAnimation();
        I i10 = this.f9264y;
        if (i10 != null && (c0159u = i10.f4437e) != null) {
            c0159u.i();
        }
        I i11 = this.f9264y;
        if (i11 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            i11.l0(i9);
            awakenScrollBars();
        }
    }

    public final void Z(int i9, int i10, boolean z8) {
        I i11 = this.f9264y;
        if (i11 == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f9215H) {
            return;
        }
        if (!i11.d()) {
            i9 = 0;
        }
        if (!this.f9264y.e()) {
            i10 = 0;
        }
        if (i9 == 0 && i10 == 0) {
            return;
        }
        if (z8) {
            int i12 = i9 != 0 ? 1 : 0;
            if (i10 != 0) {
                i12 |= 2;
            }
            getScrollingChildHelper().g(i12, 1);
        }
        this.f9247m0.b(i9, i10, Integer.MIN_VALUE, null);
    }

    public final void a0() {
        int i9 = this.f9213F + 1;
        this.f9213F = i9;
        if (i9 != 1 || this.f9215H) {
            return;
        }
        this.f9214G = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i9, int i10) {
        I i11 = this.f9264y;
        if (i11 != null) {
            i11.getClass();
        }
        super.addFocusables(arrayList, i9, i10);
    }

    public final void b0(boolean z8) {
        if (this.f9213F < 1) {
            this.f9213F = 1;
        }
        if (!z8 && !this.f9215H) {
            this.f9214G = false;
        }
        if (this.f9213F == 1) {
            if (z8 && this.f9214G && !this.f9215H && this.f9264y != null && this.f9262x != null) {
                o();
            }
            if (!this.f9215H) {
                this.f9214G = false;
            }
        }
        this.f9213F--;
    }

    public final void c0(int i9) {
        getScrollingChildHelper().h(i9);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof J) && this.f9264y.f((J) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        I i9 = this.f9264y;
        if (i9 != null && i9.d()) {
            return this.f9264y.j(this.f9250p0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        I i9 = this.f9264y;
        if (i9 != null && i9.d()) {
            return this.f9264y.k(this.f9250p0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        I i9 = this.f9264y;
        if (i9 != null && i9.d()) {
            return this.f9264y.l(this.f9250p0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        I i9 = this.f9264y;
        if (i9 != null && i9.e()) {
            return this.f9264y.m(this.f9250p0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        I i9 = this.f9264y;
        if (i9 != null && i9.e()) {
            return this.f9264y.n(this.f9250p0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        I i9 = this.f9264y;
        if (i9 != null && i9.e()) {
            return this.f9264y.o(this.f9250p0);
        }
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f9, float f10, boolean z8) {
        return getScrollingChildHelper().a(f9, f10, z8);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f9, float f10) {
        return getScrollingChildHelper().b(f9, f10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i9, int i10, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i9, i10, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i9, int i10, int i11, int i12, int[] iArr) {
        return getScrollingChildHelper().d(i9, i10, i11, i12, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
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
        boolean z8;
        super.draw(canvas);
        ArrayList arrayList = this.f9266z;
        int size = arrayList.size();
        boolean z9 = false;
        for (int i9 = 0; i9 < size; i9++) {
            ((G) arrayList.get(i9)).b(canvas, this);
        }
        EdgeEffect edgeEffect = this.f9223Q;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z8 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f9254t ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f9223Q;
            z8 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f9224R;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f9254t) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f9224R;
            z8 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f9225S;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f9254t ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f9225S;
            z8 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f9226T;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f9254t) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f9226T;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z9 = true;
            }
            z8 |= z9;
            canvas.restoreToCount(save4);
        }
        if ((z8 || this.f9227U == null || arrayList.size() <= 0 || !this.f9227U.f()) ? z8 : true) {
            WeakHashMap weakHashMap = U.L.f6624a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j9) {
        return super.drawChild(canvas, view, j9);
    }

    public final void f(X x8) {
        View view = x8.f4492a;
        boolean z8 = view.getParent() == this;
        this.f9232b.j(H(view));
        if (x8.j()) {
            this.f9237e.m(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z8) {
            this.f9237e.l(view, -1, true);
            return;
        }
        s3.k kVar = this.f9237e;
        int indexOfChild = ((RecyclerView) ((x) kVar.f16021b).f2012b).indexOfChild(view);
        if (indexOfChild >= 0) {
            ((F0.l) kVar.f16022c).M(indexOfChild);
            kVar.L(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x018c, code lost:
    
        if ((r5 * r6) < 0) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0194, code lost:
    
        if ((r5 * r6) > 0) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x015e, code lost:
    
        if (r7 > 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x017e, code lost:
    
        if (r5 > 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0181, code lost:
    
        if (r7 < 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0184, code lost:
    
        if (r5 < 0) goto L135;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0198 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d9  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i9) {
        View view2;
        int i10;
        char c3;
        boolean z8;
        this.f9264y.getClass();
        boolean z9 = true;
        boolean z10 = (this.f9262x == null || this.f9264y == null || L() || this.f9215H) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        U u6 = this.f9250p0;
        O o8 = this.f9232b;
        if (z10 && (i9 == 2 || i9 == 1)) {
            if (this.f9264y.e()) {
                if (focusFinder.findNextFocus(this, view, i9 == 2 ? 130 : 33) == null) {
                    z8 = true;
                    if (!z8 && this.f9264y.d()) {
                        z8 = focusFinder.findNextFocus(this, view, !((this.f9264y.A() != 1) ^ (i9 != 2)) ? 66 : 17) != null;
                    }
                    if (z8) {
                        m();
                        if (A(view) != null) {
                            a0();
                            this.f9264y.Q(view, i9, o8, u6);
                            b0(false);
                        }
                        return null;
                    }
                    view2 = focusFinder.findNextFocus(this, view, i9);
                    if (view2 == null) {
                    }
                    if (view2 != null) {
                        if (A(view2) != null) {
                        }
                        if (z9) {
                        }
                    }
                    z9 = false;
                    if (z9) {
                    }
                }
            }
            z8 = false;
            if (!z8) {
                if (focusFinder.findNextFocus(this, view, !((this.f9264y.A() != 1) ^ (i9 != 2)) ? 66 : 17) != null) {
                }
            }
            if (z8) {
            }
            view2 = focusFinder.findNextFocus(this, view, i9);
            if (view2 == null) {
            }
            if (view2 != null) {
            }
            z9 = false;
            if (z9) {
            }
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i9);
            if (findNextFocus == null && z10) {
                m();
                if (A(view) != null) {
                    a0();
                    view2 = this.f9264y.Q(view, i9, o8, u6);
                    b0(false);
                }
                return null;
            }
            view2 = findNextFocus;
            if (view2 == null && !view2.hasFocusable()) {
                if (getFocusedChild() == null) {
                    return super.focusSearch(view, i9);
                }
                U(view2, null);
                return view;
            }
            if (view2 != null && view2 != this) {
                if (A(view2) != null) {
                    z9 = false;
                } else if (view != null && A(view) != null) {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    Rect rect = this.f9256u;
                    rect.set(0, 0, width, height);
                    int width2 = view2.getWidth();
                    int height2 = view2.getHeight();
                    Rect rect2 = this.f9258v;
                    rect2.set(0, 0, width2, height2);
                    offsetDescendantRectToMyCoords(view, rect);
                    offsetDescendantRectToMyCoords(view2, rect2);
                    int i11 = this.f9264y.A() == 1 ? -1 : 1;
                    int i12 = rect.left;
                    int i13 = rect2.left;
                    if ((i12 < i13 || rect.right <= i13) && rect.right < rect2.right) {
                        i10 = 1;
                    } else {
                        int i14 = rect.right;
                        int i15 = rect2.right;
                        i10 = ((i14 > i15 || i12 >= i15) && i12 > i13) ? -1 : 0;
                    }
                    int i16 = rect.top;
                    int i17 = rect2.top;
                    if ((i16 < i17 || rect.bottom <= i17) && rect.bottom < rect2.bottom) {
                        c3 = 1;
                    } else {
                        int i18 = rect.bottom;
                        int i19 = rect2.bottom;
                        c3 = ((i18 > i19 || i16 >= i19) && i16 > i17) ? (char) 65535 : (char) 0;
                    }
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 17) {
                                if (i9 != 33) {
                                    if (i9 != 66) {
                                        if (i9 != 130) {
                                            throw new IllegalArgumentException("Invalid direction: " + i9 + y());
                                        }
                                    }
                                }
                            }
                        } else if (c3 <= 0) {
                            if (c3 == 0) {
                            }
                        }
                    } else if (c3 >= 0) {
                        if (c3 == 0) {
                        }
                    }
                }
                return z9 ? view2 : super.focusSearch(view, i9);
            }
            z9 = false;
            if (z9) {
            }
        }
    }

    public final void g(G g2) {
        I i9 = this.f9264y;
        if (i9 != null) {
            i9.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f9266z;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(g2);
        N();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        I i9 = this.f9264y;
        if (i9 != null) {
            return i9.r();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        I i9 = this.f9264y;
        if (i9 != null) {
            return i9.s(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public B getAdapter() {
        return this.f9262x;
    }

    @Override // android.view.View
    public int getBaseline() {
        I i9 = this.f9264y;
        if (i9 == null) {
            return super.getBaseline();
        }
        i9.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i9, int i10) {
        return super.getChildDrawingOrder(i9, i10);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f9254t;
    }

    public Z getCompatAccessibilityDelegate() {
        return this.f9261w0;
    }

    public E getEdgeEffectFactory() {
        return this.P;
    }

    public F getItemAnimator() {
        return this.f9227U;
    }

    public int getItemDecorationCount() {
        return this.f9266z.size();
    }

    public I getLayoutManager() {
        return this.f9264y;
    }

    public int getMaxFlingVelocity() {
        return this.f9243i0;
    }

    public int getMinFlingVelocity() {
        return this.f9242h0;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public K getOnFlingListener() {
        return this.f9241g0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f9246l0;
    }

    public N getRecycledViewPool() {
        return this.f9232b.c();
    }

    public int getScrollState() {
        return this.f9228V;
    }

    public final void h(L l) {
        if (this.f9252r0 == null) {
            this.f9252r0 = new ArrayList();
        }
        this.f9252r0.add(l);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(String str) {
        if (L()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + y());
        }
        if (this.f9222O > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(StringUtils.EMPTY + y()));
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f9207C;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f9215H;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f6702d;
    }

    public final void k() {
        int H8 = this.f9237e.H();
        for (int i9 = 0; i9 < H8; i9++) {
            X I8 = I(this.f9237e.G(i9));
            if (!I8.o()) {
                I8.f4495d = -1;
                I8.f4498g = -1;
            }
        }
        O o8 = this.f9232b;
        ArrayList arrayList = o8.f4458c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            X x8 = (X) arrayList.get(i10);
            x8.f4495d = -1;
            x8.f4498g = -1;
        }
        ArrayList arrayList2 = o8.f4456a;
        int size2 = arrayList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            X x9 = (X) arrayList2.get(i11);
            x9.f4495d = -1;
            x9.f4498g = -1;
        }
        ArrayList arrayList3 = o8.f4457b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i12 = 0; i12 < size3; i12++) {
                X x10 = (X) o8.f4457b.get(i12);
                x10.f4495d = -1;
                x10.f4498g = -1;
            }
        }
    }

    public final void l(int i9, int i10) {
        boolean z8;
        EdgeEffect edgeEffect = this.f9223Q;
        if (edgeEffect == null || edgeEffect.isFinished() || i9 <= 0) {
            z8 = false;
        } else {
            this.f9223Q.onRelease();
            z8 = this.f9223Q.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f9225S;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i9 < 0) {
            this.f9225S.onRelease();
            z8 |= this.f9225S.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f9224R;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i10 > 0) {
            this.f9224R.onRelease();
            z8 |= this.f9224R.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f9226T;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i10 < 0) {
            this.f9226T.onRelease();
            z8 |= this.f9226T.isFinished();
        }
        if (z8) {
            WeakHashMap weakHashMap = U.L.f6624a;
            postInvalidateOnAnimation();
        }
    }

    public final void m() {
        k kVar = this.f9236d;
        if (!this.f9211E || this.f9219L) {
            int i9 = Q.f.f5375a;
            Trace.beginSection("RV FullInvalidate");
            o();
            Trace.endSection();
            return;
        }
        if (kVar.q()) {
            kVar.getClass();
            if (kVar.q()) {
                int i10 = Q.f.f5375a;
                Trace.beginSection("RV FullInvalidate");
                o();
                Trace.endSection();
            }
        }
    }

    public final void n(int i9, int i10) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = U.L.f6624a;
        setMeasuredDimension(I.g(i9, paddingRight, getMinimumWidth()), I.g(i10, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:151:0x0338, code lost:
    
        if (((java.util.ArrayList) r21.f9237e.f16023d).contains(getFocusedChild()) == false) goto L216;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03e4  */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [int] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        boolean z8;
        X x8;
        View findViewById;
        boolean z9;
        j jVar;
        ?? r32;
        RecyclerView recyclerView;
        boolean g2;
        boolean z10;
        if (this.f9262x == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f9264y == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        U u6 = this.f9250p0;
        boolean z11 = false;
        u6.f4480i = false;
        boolean z12 = true;
        if (u6.f4475d == 1) {
            p();
            this.f9264y.n0(this);
            q();
        } else {
            k kVar = this.f9236d;
            if ((((ArrayList) kVar.f1097b).isEmpty() || ((ArrayList) kVar.f1098c).isEmpty()) && this.f9264y.f4444n == getWidth() && this.f9264y.f4445o == getHeight()) {
                this.f9264y.n0(this);
            } else {
                this.f9264y.n0(this);
                q();
            }
        }
        u6.a(4);
        a0();
        P();
        u6.f4475d = 1;
        boolean z13 = u6.f4481j;
        O o8 = this.f9232b;
        l lVar = this.f9239f;
        if (z13) {
            int C8 = this.f9237e.C() - 1;
            while (C8 >= 0) {
                X I8 = I(this.f9237e.B(C8));
                if (I8.o()) {
                    z10 = z12;
                } else {
                    long G8 = G(I8);
                    this.f9227U.getClass();
                    j jVar2 = new j(2);
                    jVar2.b(I8);
                    X x9 = (X) ((C1429g) lVar.f51c).b(G8);
                    if (x9 == null || x9.o()) {
                        z10 = z12;
                        lVar.H(I8, jVar2);
                    } else {
                        C1432j c1432j = (C1432j) lVar.f50b;
                        z10 = z12;
                        i0 i0Var = (i0) c1432j.get(x9);
                        boolean z14 = (i0Var == null || (i0Var.f4594a & 1) == 0) ? false : z10;
                        i0 i0Var2 = (i0) c1432j.get(I8);
                        boolean z15 = (i0Var2 == null || (i0Var2.f4594a & 1) == 0) ? false : z10;
                        if (z14 && x9 == I8) {
                            lVar.H(I8, jVar2);
                        } else {
                            j Z8 = lVar.Z(x9, 4);
                            lVar.H(I8, jVar2);
                            j Z9 = lVar.Z(I8, 8);
                            if (Z8 == null) {
                                int C9 = this.f9237e.C();
                                for (int i9 = 0; i9 < C9; i9++) {
                                    X I9 = I(this.f9237e.B(i9));
                                    if (I9 != I8 && G(I9) == G8) {
                                        B b9 = this.f9262x;
                                        if (b9 == null || !b9.f4422b) {
                                            throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + I9 + " \n View Holder 2:" + I8 + y());
                                        }
                                        throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + I9 + " \n View Holder 2:" + I8 + y());
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + x9 + " cannot be found but it is necessary for " + I8 + y());
                            } else {
                                x9.n(false);
                                if (z14) {
                                    f(x9);
                                }
                                if (x9 != I8) {
                                    if (z15) {
                                        f(I8);
                                    }
                                    x9.f4499h = I8;
                                    f(x9);
                                    o8.j(x9);
                                    I8.n(false);
                                    I8.f4500i = x9;
                                }
                                if (this.f9227U.a(x9, I8, Z8, Z9)) {
                                    S();
                                }
                            }
                        }
                    }
                }
                C8--;
                z12 = z10;
            }
            z8 = z12;
            C1432j c1432j2 = (C1432j) lVar.f50b;
            int i10 = c1432j2.f17364c - 1;
            while (i10 >= 0) {
                X x10 = (X) c1432j2.f(i10);
                i0 i0Var3 = (i0) c1432j2.g(i10);
                int i11 = i0Var3.f4594a;
                int i12 = i11 & 3;
                A a2 = this.f9212E0;
                if (i12 == 3) {
                    RecyclerView recyclerView2 = a2.f4420a;
                    recyclerView2.f9264y.g0(x10.f4492a, recyclerView2.f9232b);
                    r32 = z11;
                } else if ((i11 & 1) != 0) {
                    j jVar3 = i0Var3.f4595b;
                    if (jVar3 == null) {
                        RecyclerView recyclerView3 = a2.f4420a;
                        recyclerView3.f9264y.g0(x10.f4492a, recyclerView3.f9232b);
                        r32 = z11;
                    } else {
                        a2.b(x10, jVar3, i0Var3.f4596c);
                        r32 = z11;
                    }
                } else if ((i11 & 14) == 14) {
                    a2.a(x10, i0Var3.f4595b, i0Var3.f4596c);
                    r32 = z11;
                } else if ((i11 & 12) == 12) {
                    j jVar4 = i0Var3.f4595b;
                    j jVar5 = i0Var3.f4596c;
                    a2.getClass();
                    x10.n(z11);
                    RecyclerView recyclerView4 = a2.f4420a;
                    if (!recyclerView4.f9219L) {
                        C0147h c0147h = (C0147h) recyclerView4.f9227U;
                        c0147h.getClass();
                        int i13 = jVar4.f1282b;
                        int i14 = jVar5.f1282b;
                        if (i13 == i14 && jVar4.f1283c == jVar5.f1283c) {
                            c0147h.c(x10);
                            recyclerView = recyclerView4;
                            g2 = false;
                        } else {
                            recyclerView = recyclerView4;
                            g2 = c0147h.g(x10, i13, jVar4.f1283c, i14, jVar5.f1283c);
                        }
                        if (g2) {
                            recyclerView.S();
                        }
                    } else if (recyclerView4.f9227U.a(x10, x10, jVar4, jVar5)) {
                        recyclerView4.S();
                    }
                    r32 = 0;
                } else {
                    if ((i11 & 4) != 0) {
                        jVar = null;
                        a2.b(x10, i0Var3.f4595b, null);
                    } else {
                        jVar = null;
                        if ((i11 & 8) != 0) {
                            a2.a(x10, i0Var3.f4595b, i0Var3.f4596c);
                        }
                    }
                    r32 = 0;
                    i0Var3.f4594a = r32;
                    i0Var3.f4595b = jVar;
                    i0Var3.f4596c = jVar;
                    i0.f4593d.c(i0Var3);
                    i10--;
                    z11 = false;
                }
                jVar = null;
                i0Var3.f4594a = r32;
                i0Var3.f4595b = jVar;
                i0Var3.f4596c = jVar;
                i0.f4593d.c(i0Var3);
                i10--;
                z11 = false;
            }
        } else {
            z8 = true;
        }
        View view = null;
        this.f9264y.f0(o8);
        u6.f4473b = u6.f4476e;
        this.f9219L = false;
        this.f9220M = false;
        u6.f4481j = false;
        u6.f4482k = false;
        this.f9264y.f4438f = false;
        ArrayList arrayList = o8.f4457b;
        if (arrayList != null) {
            arrayList.clear();
        }
        I i15 = this.f9264y;
        if (i15.f4443k) {
            i15.f4442j = 0;
            i15.f4443k = false;
            o8.k();
        }
        this.f9264y.a0(u6);
        Q(z8);
        b0(false);
        ((C1432j) lVar.f50b).clear();
        ((C1429g) lVar.f51c).a();
        int[] iArr = this.f9263x0;
        int i16 = iArr[0];
        int i17 = iArr[1];
        C(iArr);
        if ((iArr[0] == i16 && iArr[1] == i17) ? false : true) {
            t(0, 0);
        }
        if (this.f9246l0 && this.f9262x != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (!isFocused()) {
            }
            long j9 = u6.m;
            if (j9 != -1 && (z9 = this.f9262x.f4422b) && z9) {
                int H8 = this.f9237e.H();
                int i18 = 0;
                x8 = null;
                while (true) {
                    if (i18 >= H8) {
                        break;
                    }
                    X I10 = I(this.f9237e.G(i18));
                    if (I10 != null && !I10.h() && I10.f4496e == j9) {
                        if (!((ArrayList) this.f9237e.f16023d).contains(I10.f4492a)) {
                            x8 = I10;
                            break;
                        }
                        x8 = I10;
                    }
                    i18++;
                }
            } else {
                x8 = null;
            }
            if (x8 != null) {
                ArrayList arrayList2 = (ArrayList) this.f9237e.f16023d;
                View view2 = x8.f4492a;
                if (!arrayList2.contains(view2) && view2.hasFocusable()) {
                    view = view2;
                    if (view != null) {
                        int i19 = u6.f4483n;
                        if (i19 != -1 && (findViewById = view.findViewById(i19)) != null && findViewById.isFocusable()) {
                            view = findViewById;
                        }
                        view.requestFocus();
                    }
                }
            }
            if (this.f9237e.C() > 0) {
                int i20 = u6.l;
                int i21 = i20 != -1 ? i20 : 0;
                int b10 = u6.b();
                for (int i22 = i21; i22 < b10; i22++) {
                    X E8 = E(i22);
                    if (E8 == null) {
                        break;
                    }
                    View view3 = E8.f4492a;
                    if (view3.hasFocusable()) {
                        view = view3;
                        break;
                    }
                }
                int min = Math.min(b10, i21) - 1;
                while (true) {
                    if (min < 0) {
                        break;
                    }
                    X E9 = E(min);
                    if (E9 == null) {
                        break;
                    }
                    View view4 = E9.f4492a;
                    if (view4.hasFocusable()) {
                        view = view4;
                        break;
                    }
                    min--;
                }
            }
            if (view != null) {
            }
        }
        u6.m = -1L;
        u6.l = -1;
        u6.f4483n = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
    
        if (r1 >= 30.0f) goto L20;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAttachedToWindow() {
        float f9;
        super.onAttachedToWindow();
        this.f9221N = 0;
        this.f9207C = true;
        this.f9211E = this.f9211E && !isLayoutRequested();
        I i9 = this.f9264y;
        if (i9 != null) {
            i9.f4439g = true;
            i9.O(this);
        }
        this.f9259v0 = false;
        ThreadLocal threadLocal = RunnableC0154o.f4639e;
        RunnableC0154o runnableC0154o = (RunnableC0154o) threadLocal.get();
        this.f9248n0 = runnableC0154o;
        if (runnableC0154o == null) {
            RunnableC0154o runnableC0154o2 = new RunnableC0154o();
            runnableC0154o2.f4641a = new ArrayList();
            runnableC0154o2.f4644d = new ArrayList();
            this.f9248n0 = runnableC0154o2;
            WeakHashMap weakHashMap = U.L.f6624a;
            Display display = getDisplay();
            if (!isInEditMode() && display != null) {
                f9 = display.getRefreshRate();
            }
            f9 = 60.0f;
            RunnableC0154o runnableC0154o3 = this.f9248n0;
            runnableC0154o3.f4643c = (long) (1.0E9f / f9);
            threadLocal.set(runnableC0154o3);
        }
        this.f9248n0.f4641a.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0159u c0159u;
        super.onDetachedFromWindow();
        F f9 = this.f9227U;
        if (f9 != null) {
            f9.e();
        }
        setScrollState(0);
        W w9 = this.f9247m0;
        w9.f4490t.removeCallbacks(w9);
        w9.f4486c.abortAnimation();
        I i9 = this.f9264y;
        if (i9 != null && (c0159u = i9.f4437e) != null) {
            c0159u.i();
        }
        this.f9207C = false;
        I i10 = this.f9264y;
        if (i10 != null) {
            i10.f4439g = false;
            i10.P(this);
        }
        this.f9208C0.clear();
        removeCallbacks(this.f9210D0);
        this.f9239f.getClass();
        while (i0.f4593d.a() != null) {
        }
        RunnableC0154o runnableC0154o = this.f9248n0;
        if (runnableC0154o != null) {
            runnableC0154o.f4641a.remove(this);
            this.f9248n0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f9266z;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((G) arrayList.get(i9)).a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f9;
        float f10;
        if (this.f9264y != null && !this.f9215H && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f9 = this.f9264y.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.f9264y.d()) {
                    f10 = motionEvent.getAxisValue(10);
                    if (f9 == 0.0f || f10 != 0.0f) {
                        W((int) (f10 * this.f9244j0), (int) (f9 * this.f9245k0), motionEvent);
                    }
                }
                f10 = 0.0f;
                if (f9 == 0.0f) {
                }
                W((int) (f10 * this.f9244j0), (int) (f9 * this.f9245k0), motionEvent);
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.f9264y.e()) {
                        f9 = -axisValue;
                        f10 = 0.0f;
                        if (f9 == 0.0f) {
                        }
                        W((int) (f10 * this.f9244j0), (int) (f9 * this.f9245k0), motionEvent);
                    } else if (this.f9264y.d()) {
                        f10 = axisValue;
                        f9 = 0.0f;
                        if (f9 == 0.0f) {
                        }
                        W((int) (f10 * this.f9244j0), (int) (f9 * this.f9245k0), motionEvent);
                    }
                }
                f9 = 0.0f;
                f10 = 0.0f;
                if (f9 == 0.0f) {
                }
                W((int) (f10 * this.f9244j0), (int) (f9 * this.f9245k0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z8;
        if (!this.f9215H) {
            this.f9205B = null;
            if (B(motionEvent)) {
                V();
                setScrollState(0);
                return true;
            }
            I i9 = this.f9264y;
            if (i9 != null) {
                boolean d4 = i9.d();
                boolean e9 = this.f9264y.e();
                if (this.f9231a0 == null) {
                    this.f9231a0 = VelocityTracker.obtain();
                }
                this.f9231a0.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.f9216I) {
                        this.f9216I = false;
                    }
                    this.f9229W = motionEvent.getPointerId(0);
                    int x8 = (int) (motionEvent.getX() + 0.5f);
                    this.d0 = x8;
                    this.f9233b0 = x8;
                    int y8 = (int) (motionEvent.getY() + 0.5f);
                    this.f9238e0 = y8;
                    this.f9235c0 = y8;
                    if (this.f9228V == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        c0(1);
                    }
                    int[] iArr = this.f9204A0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i10 = d4;
                    if (e9) {
                        i10 = (d4 ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i10, 0);
                } else if (actionMasked == 1) {
                    this.f9231a0.clear();
                    c0(0);
                } else if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f9229W);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f9229W + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x9 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y9 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.f9228V != 1) {
                        int i11 = x9 - this.f9233b0;
                        int i12 = y9 - this.f9235c0;
                        if (d4 == 0 || Math.abs(i11) <= this.f9240f0) {
                            z8 = false;
                        } else {
                            this.d0 = x9;
                            z8 = true;
                        }
                        if (e9 && Math.abs(i12) > this.f9240f0) {
                            this.f9238e0 = y9;
                            z8 = true;
                        }
                        if (z8) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    V();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f9229W = motionEvent.getPointerId(actionIndex);
                    int x10 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.d0 = x10;
                    this.f9233b0 = x10;
                    int y10 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f9238e0 = y10;
                    this.f9235c0 = y10;
                } else if (actionMasked == 6) {
                    R(motionEvent);
                }
                if (this.f9228V == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        int i13 = Q.f.f5375a;
        Trace.beginSection("RV OnLayout");
        o();
        Trace.endSection();
        this.f9211E = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        I i11 = this.f9264y;
        if (i11 == null) {
            n(i9, i10);
            return;
        }
        boolean J8 = i11.J();
        U u6 = this.f9250p0;
        if (!J8) {
            if (this.f9209D) {
                this.f9264y.f4434b.n(i9, i10);
                return;
            }
            if (u6.f4482k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            B b9 = this.f9262x;
            if (b9 != null) {
                u6.f4476e = b9.a();
            } else {
                u6.f4476e = 0;
            }
            a0();
            this.f9264y.f4434b.n(i9, i10);
            b0(false);
            u6.f4478g = false;
            return;
        }
        int mode = View.MeasureSpec.getMode(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        this.f9264y.f4434b.n(i9, i10);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.f9262x == null) {
            return;
        }
        if (u6.f4475d == 1) {
            p();
        }
        this.f9264y.o0(i9, i10);
        u6.f4480i = true;
        q();
        this.f9264y.q0(i9, i10);
        if (this.f9264y.t0()) {
            this.f9264y.o0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            u6.f4480i = true;
            q();
            this.f9264y.q0(i9, i10);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i9, Rect rect) {
        if (L()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i9, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof Q)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Q q4 = (Q) parcelable;
        this.f9234c = q4;
        super.onRestoreInstanceState(q4.f8251a);
        I i9 = this.f9264y;
        if (i9 == null || (parcelable2 = this.f9234c.f4464c) == null) {
            return;
        }
        i9.b0(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Q q4 = new Q(super.onSaveInstanceState());
        Q q5 = this.f9234c;
        if (q5 != null) {
            q4.f4464c = q5.f4464c;
            return q4;
        }
        I i9 = this.f9264y;
        if (i9 != null) {
            q4.f4464c = i9.c0();
            return q4;
        }
        q4.f4464c = null;
        return q4;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        if (i9 == i11 && i10 == i12) {
            return;
        }
        this.f9226T = null;
        this.f9224R = null;
        this.f9225S = null;
        this.f9223Q = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:194:0x0405, code lost:
    
        if (r2 < r5) goto L193;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0211  */
    /* JADX WARN: Type inference failed for: r9v43, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v45 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z8;
        int i9;
        int minFlingVelocity;
        boolean z9;
        C0162x c0162x;
        float f9;
        int F5;
        PointF a2;
        int i10;
        int i11;
        boolean z10;
        if (!this.f9215H && !this.f9216I) {
            C0151l c0151l = this.f9205B;
            if (c0151l == null) {
                z8 = motionEvent.getAction() == 0 ? false : B(motionEvent);
            } else {
                if (c0151l.f4625v != 0) {
                    if (motionEvent.getAction() == 0) {
                        boolean d4 = c0151l.d(motionEvent.getX(), motionEvent.getY());
                        boolean c3 = c0151l.c(motionEvent.getX(), motionEvent.getY());
                        if (d4 || c3) {
                            if (c3) {
                                c0151l.f4626w = 1;
                                c0151l.f4619p = (int) motionEvent.getX();
                            } else if (d4) {
                                c0151l.f4626w = 2;
                                c0151l.m = (int) motionEvent.getY();
                            }
                            c0151l.f(2);
                        }
                    } else if (motionEvent.getAction() == 1 && c0151l.f4625v == 2) {
                        c0151l.m = 0.0f;
                        c0151l.f4619p = 0.0f;
                        c0151l.f(1);
                        c0151l.f4626w = 0;
                    } else if (motionEvent.getAction() == 2 && c0151l.f4625v == 2) {
                        c0151l.g();
                        int i12 = c0151l.f4626w;
                        int i13 = c0151l.f4607b;
                        if (i12 == 1) {
                            float x8 = motionEvent.getX();
                            int[] iArr = c0151l.f4628y;
                            iArr[0] = i13;
                            int i14 = c0151l.f4620q - i13;
                            iArr[1] = i14;
                            float max = Math.max(i13, Math.min(i14, x8));
                            if (Math.abs(c0151l.f4618o - max) >= 2.0f) {
                                int e9 = C0151l.e(c0151l.f4619p, max, iArr, c0151l.f4622s.computeHorizontalScrollRange(), c0151l.f4622s.computeHorizontalScrollOffset(), c0151l.f4620q);
                                if (e9 != 0) {
                                    c0151l.f4622s.scrollBy(e9, 0);
                                }
                                c0151l.f4619p = max;
                            }
                        }
                        if (c0151l.f4626w == 2) {
                            float y8 = motionEvent.getY();
                            int[] iArr2 = c0151l.f4627x;
                            iArr2[0] = i13;
                            int i15 = c0151l.f4621r - i13;
                            iArr2[1] = i15;
                            float max2 = Math.max(i13, Math.min(i15, y8));
                            if (Math.abs(c0151l.l - max2) >= 2.0f) {
                                int e10 = C0151l.e(c0151l.m, max2, iArr2, c0151l.f4622s.computeVerticalScrollRange(), c0151l.f4622s.computeVerticalScrollOffset(), c0151l.f4621r);
                                if (e10 != 0) {
                                    c0151l.f4622s.scrollBy(0, e10);
                                }
                                c0151l.m = max2;
                            }
                        }
                    }
                }
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.f9205B = null;
                }
                z8 = true;
            }
            if (z8) {
                V();
                setScrollState(0);
                return true;
            }
            I i16 = this.f9264y;
            if (i16 != null) {
                boolean d7 = i16.d();
                boolean e11 = this.f9264y.e();
                if (this.f9231a0 == null) {
                    this.f9231a0 = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr3 = this.f9204A0;
                if (actionMasked == 0) {
                    iArr3[1] = 0;
                    iArr3[0] = 0;
                }
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.offsetLocation(iArr3[0], iArr3[1]);
                if (actionMasked == 0) {
                    this.f9229W = motionEvent.getPointerId(0);
                    int x9 = (int) (motionEvent.getX() + 0.5f);
                    this.d0 = x9;
                    this.f9233b0 = x9;
                    int y9 = (int) (motionEvent.getY() + 0.5f);
                    this.f9238e0 = y9;
                    this.f9235c0 = y9;
                    int i17 = d7;
                    if (e11) {
                        i17 = (d7 ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i17, 0);
                } else {
                    if (actionMasked == 1) {
                        this.f9231a0.addMovement(obtain);
                        VelocityTracker velocityTracker = this.f9231a0;
                        int i18 = this.f9243i0;
                        velocityTracker.computeCurrentVelocity(PipesIterator.DEFAULT_QUEUE_SIZE, i18);
                        float f10 = d7 != 0 ? -this.f9231a0.getXVelocity(this.f9229W) : 0.0f;
                        float f11 = e11 ? -this.f9231a0.getYVelocity(this.f9229W) : 0.0f;
                        if (f10 == 0.0f && f11 == 0.0f) {
                            i11 = 0;
                        } else {
                            int i19 = (int) f10;
                            int i20 = (int) f11;
                            I i21 = this.f9264y;
                            if (i21 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.f9215H) {
                                int d9 = i21.d();
                                boolean e12 = this.f9264y.e();
                                int i22 = this.f9242h0;
                                if (d9 == 0 || Math.abs(i19) < i22) {
                                    i19 = 0;
                                }
                                if (!e12 || Math.abs(i20) < i22) {
                                    i20 = 0;
                                }
                                if (i19 != 0 || i20 != 0) {
                                    float f12 = i19;
                                    float f13 = i20;
                                    if (!dispatchNestedPreFling(f12, f13)) {
                                        boolean z11 = d9 != 0 || e12;
                                        dispatchNestedFling(f12, f13, z11);
                                        K k2 = this.f9241g0;
                                        if (k2 != null) {
                                            C0163y c0163y = (C0163y) k2;
                                            I layoutManager = c0163y.f4694a.getLayoutManager();
                                            if (layoutManager != 0 && c0163y.f4694a.getAdapter() != null && ((Math.abs(i20) > (minFlingVelocity = c0163y.f4694a.getMinFlingVelocity()) || Math.abs(i19) > minFlingVelocity) && ((z9 = layoutManager instanceof T)))) {
                                                if (z9) {
                                                    f9 = 0.0f;
                                                    c0162x = new C0162x(c0163y, c0163y.f4694a.getContext(), 0);
                                                } else {
                                                    f9 = 0.0f;
                                                    c0162x = null;
                                                }
                                                if (c0162x != null) {
                                                    int z12 = layoutManager.z();
                                                    if (z12 != 0) {
                                                        AbstractC0161w e13 = layoutManager.e() ? c0163y.e(layoutManager) : layoutManager.d() ? c0163y.d(layoutManager) : null;
                                                        if (e13 != null) {
                                                            int v9 = layoutManager.v();
                                                            int i23 = Integer.MIN_VALUE;
                                                            int i24 = Integer.MAX_VALUE;
                                                            View view = null;
                                                            View view2 = null;
                                                            i9 = 1;
                                                            int i25 = 0;
                                                            while (i25 < v9) {
                                                                int i26 = v9;
                                                                View u6 = layoutManager.u(i25);
                                                                if (u6 == null) {
                                                                    i10 = i25;
                                                                } else {
                                                                    i10 = i25;
                                                                    int b9 = C0163y.b(u6, e13);
                                                                    if (b9 <= 0 && b9 > i23) {
                                                                        view2 = u6;
                                                                        i23 = b9;
                                                                    }
                                                                    if (b9 >= 0 && b9 < i24) {
                                                                        view = u6;
                                                                        i24 = b9;
                                                                    }
                                                                }
                                                                i25 = i10 + 1;
                                                                v9 = i26;
                                                            }
                                                            boolean z13 = !layoutManager.d() ? i20 <= 0 : i19 <= 0;
                                                            if (z13 && view != null) {
                                                                F5 = I.F(view);
                                                            } else if (z13 || view2 == null) {
                                                                if (z13) {
                                                                    view = view2;
                                                                }
                                                                if (view != null) {
                                                                    F5 = ((z9 && (a2 = ((T) layoutManager).a(layoutManager.z() + (-1))) != null && ((a2.x > f9 ? 1 : (a2.x == f9 ? 0 : -1)) < 0 || (a2.y > f9 ? 1 : (a2.y == f9 ? 0 : -1)) < 0)) == z13 ? -1 : 1) + I.F(view);
                                                                    if (F5 >= 0) {
                                                                    }
                                                                }
                                                                F5 = -1;
                                                            } else {
                                                                F5 = I.F(view2);
                                                            }
                                                            if (F5 != -1) {
                                                                c0162x.f4674a = F5;
                                                                layoutManager.w0(c0162x);
                                                                V();
                                                                obtain.recycle();
                                                                return true;
                                                            }
                                                            if (z11) {
                                                                if (e12) {
                                                                    d9 = (d9 == true ? 1 : 0) | 2;
                                                                }
                                                                getScrollingChildHelper().g(d9, i9);
                                                                int i27 = -i18;
                                                                int max3 = Math.max(i27, Math.min(i19, i18));
                                                                int max4 = Math.max(i27, Math.min(i20, i18));
                                                                W w9 = this.f9247m0;
                                                                RecyclerView recyclerView = w9.f4490t;
                                                                recyclerView.setScrollState(2);
                                                                w9.f4485b = 0;
                                                                w9.f4484a = 0;
                                                                Interpolator interpolator = w9.f4487d;
                                                                InterpolatorC0164z interpolatorC0164z = f9202H0;
                                                                if (interpolator != interpolatorC0164z) {
                                                                    w9.f4487d = interpolatorC0164z;
                                                                    w9.f4486c = new OverScroller(recyclerView.getContext(), interpolatorC0164z);
                                                                }
                                                                w9.f4486c.fling(0, 0, max3, max4, Integer.MIN_VALUE, f.API_PRIORITY_OTHER, Integer.MIN_VALUE, f.API_PRIORITY_OTHER);
                                                                w9.a();
                                                                V();
                                                                obtain.recycle();
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                    i9 = 1;
                                                    F5 = -1;
                                                    if (F5 != -1) {
                                                    }
                                                    if (z11) {
                                                    }
                                                }
                                            }
                                        }
                                        i9 = 1;
                                        if (z11) {
                                        }
                                    }
                                }
                            }
                            i11 = 0;
                        }
                        setScrollState(i11);
                        V();
                        obtain.recycle();
                        return true;
                    }
                    if (actionMasked == 2) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f9229W);
                        if (findPointerIndex < 0) {
                            Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f9229W + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        int x10 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                        int y10 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                        int i28 = this.d0 - x10;
                        int i29 = this.f9238e0 - y10;
                        if (this.f9228V != 1) {
                            if (d7 != 0) {
                                i28 = i28 > 0 ? Math.max(0, i28 - this.f9240f0) : Math.min(0, i28 + this.f9240f0);
                                if (i28 != 0) {
                                    z10 = true;
                                    if (e11) {
                                        i29 = i29 > 0 ? Math.max(0, i29 - this.f9240f0) : Math.min(0, i29 + this.f9240f0);
                                        if (i29 != 0) {
                                            z10 = true;
                                        }
                                    }
                                    if (z10) {
                                        setScrollState(1);
                                    }
                                }
                            }
                            z10 = false;
                            if (e11) {
                            }
                            if (z10) {
                            }
                        }
                        int i30 = i28;
                        int i31 = i29;
                        if (this.f9228V == 1) {
                            int[] iArr4 = this.f9206B0;
                            iArr4[0] = 0;
                            iArr4[1] = 0;
                            boolean r9 = r(d7 != 0 ? i30 : 0, e11 ? i31 : 0, 0, iArr4, this.f9267z0);
                            int[] iArr5 = this.f9267z0;
                            if (r9) {
                                i30 -= iArr4[0];
                                i31 -= iArr4[1];
                                iArr3[0] = iArr3[0] + iArr5[0];
                                iArr3[1] = iArr3[1] + iArr5[1];
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            int i32 = i31;
                            this.d0 = x10 - iArr5[0];
                            this.f9238e0 = y10 - iArr5[1];
                            if (W(d7 != 0 ? i30 : 0, e11 ? i32 : 0, motionEvent)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            RunnableC0154o runnableC0154o = this.f9248n0;
                            if (runnableC0154o != null && (i30 != 0 || i32 != 0)) {
                                runnableC0154o.a(this, i30, i32);
                            }
                        }
                    } else if (actionMasked == 3) {
                        V();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.f9229W = motionEvent.getPointerId(actionIndex);
                        int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.d0 = x11;
                        this.f9233b0 = x11;
                        int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.f9238e0 = y11;
                        this.f9235c0 = y11;
                    } else if (actionMasked == 6) {
                        R(motionEvent);
                    }
                }
                this.f9231a0.addMovement(obtain);
                obtain.recycle();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x03ef A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x03d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p() {
        int F5;
        View view;
        i0 i0Var;
        View A8;
        boolean z8;
        int i9;
        int i10;
        boolean z9;
        boolean z10;
        char c3;
        int i11;
        boolean z11;
        boolean z12;
        C0140a s5;
        int i12;
        int i13;
        C0140a c0140a;
        U u6 = this.f9250p0;
        u6.a(1);
        z(u6);
        u6.f4480i = false;
        a0();
        l lVar = this.f9239f;
        ((C1432j) lVar.f50b).clear();
        C1429g c1429g = (C1429g) lVar.f51c;
        c1429g.a();
        P();
        if (this.f9219L) {
            k kVar = this.f9236d;
            kVar.u((ArrayList) kVar.f1098c);
            kVar.u((ArrayList) kVar.f1097b);
            if (this.f9220M) {
                this.f9264y.V();
            }
        }
        if (this.f9227U == null || !this.f9264y.x0()) {
            this.f9236d.h();
        } else {
            k kVar2 = this.f9236d;
            ArrayList arrayList = (ArrayList) kVar2.f1098c;
            L5.c cVar = (L5.c) kVar2.f1100e;
            cVar.getClass();
            while (true) {
                int size = arrayList.size() - 1;
                boolean z13 = false;
                while (true) {
                    i9 = 8;
                    if (size < 0) {
                        size = -1;
                        break;
                    }
                    if (((C0140a) arrayList.get(size)).f4512a == 8) {
                        if (z13) {
                            break;
                        }
                    } else {
                        z13 = true;
                    }
                    size--;
                }
                if (size == -1) {
                    break;
                }
                int i14 = size + 1;
                C0140a c0140a2 = (C0140a) arrayList.get(size);
                C0140a c0140a3 = (C0140a) arrayList.get(i14);
                int i15 = c0140a3.f4512a;
                if (i15 != 1) {
                    C0140a c0140a4 = null;
                    k kVar3 = (k) cVar.f4340a;
                    if (i15 == 2) {
                        int i16 = c0140a2.f4513b;
                        int i17 = c0140a2.f4514c;
                        if (i16 < i17) {
                            if (c0140a3.f4513b == i16 && c0140a3.f4514c == i17 - i16) {
                                z11 = false;
                                z12 = true;
                            } else {
                                z11 = false;
                                z12 = false;
                            }
                        } else if (c0140a3.f4513b == i17 + 1 && c0140a3.f4514c == i16 - i17) {
                            z11 = true;
                            z12 = true;
                        } else {
                            z11 = true;
                            z12 = false;
                        }
                        int i18 = c0140a3.f4513b;
                        if (i17 < i18) {
                            c0140a3.f4513b = i18 - 1;
                        } else {
                            int i19 = c0140a3.f4514c;
                            if (i17 < i18 + i19) {
                                c0140a3.f4514c = i19 - 1;
                                c0140a2.f4512a = 2;
                                c0140a2.f4514c = 1;
                                if (c0140a3.f4514c == 0) {
                                    arrayList.remove(i14);
                                    kVar3.getClass();
                                    ((B.f) kVar3.f1096a).c(c0140a3);
                                }
                            }
                        }
                        int i20 = c0140a2.f4513b;
                        int i21 = c0140a3.f4513b;
                        if (i20 <= i21) {
                            c0140a3.f4513b = i21 + 1;
                        } else {
                            int i22 = i21 + c0140a3.f4514c;
                            if (i20 < i22) {
                                c0140a4 = kVar3.s(2, i20 + 1, i22 - i20);
                                c0140a3.f4514c = c0140a2.f4513b - c0140a3.f4513b;
                            }
                        }
                        C0140a c0140a5 = c0140a4;
                        if (z12) {
                            arrayList.set(size, c0140a3);
                            arrayList.remove(i14);
                            kVar3.getClass();
                            ((B.f) kVar3.f1096a).c(c0140a2);
                        } else {
                            if (z11) {
                                if (c0140a5 != null) {
                                    int i23 = c0140a2.f4513b;
                                    if (i23 > c0140a5.f4513b) {
                                        c0140a2.f4513b = i23 - c0140a5.f4514c;
                                    }
                                    int i24 = c0140a2.f4514c;
                                    if (i24 > c0140a5.f4513b) {
                                        c0140a2.f4514c = i24 - c0140a5.f4514c;
                                    }
                                }
                                int i25 = c0140a2.f4513b;
                                if (i25 > c0140a3.f4513b) {
                                    c0140a2.f4513b = i25 - c0140a3.f4514c;
                                }
                                int i26 = c0140a2.f4514c;
                                if (i26 > c0140a3.f4513b) {
                                    c0140a2.f4514c = i26 - c0140a3.f4514c;
                                }
                            } else {
                                if (c0140a5 != null) {
                                    int i27 = c0140a2.f4513b;
                                    if (i27 >= c0140a5.f4513b) {
                                        c0140a2.f4513b = i27 - c0140a5.f4514c;
                                    }
                                    int i28 = c0140a2.f4514c;
                                    if (i28 >= c0140a5.f4513b) {
                                        c0140a2.f4514c = i28 - c0140a5.f4514c;
                                    }
                                }
                                int i29 = c0140a2.f4513b;
                                if (i29 >= c0140a3.f4513b) {
                                    c0140a2.f4513b = i29 - c0140a3.f4514c;
                                }
                                int i30 = c0140a2.f4514c;
                                if (i30 >= c0140a3.f4513b) {
                                    c0140a2.f4514c = i30 - c0140a3.f4514c;
                                }
                            }
                            arrayList.set(size, c0140a3);
                            if (c0140a2.f4513b != c0140a2.f4514c) {
                                arrayList.set(i14, c0140a2);
                            } else {
                                arrayList.remove(i14);
                            }
                            if (c0140a5 != null) {
                                arrayList.add(size, c0140a5);
                            }
                        }
                    } else if (i15 == 4) {
                        int i31 = c0140a2.f4514c;
                        int i32 = c0140a3.f4513b;
                        if (i31 < i32) {
                            c0140a3.f4513b = i32 - 1;
                        } else {
                            int i33 = c0140a3.f4514c;
                            if (i31 < i32 + i33) {
                                c0140a3.f4514c = i33 - 1;
                                s5 = kVar3.s(4, c0140a2.f4513b, 1);
                                i12 = c0140a2.f4513b;
                                i13 = c0140a3.f4513b;
                                if (i12 > i13) {
                                    c0140a3.f4513b = i13 + 1;
                                } else {
                                    int i34 = i13 + c0140a3.f4514c;
                                    if (i12 < i34) {
                                        int i35 = i34 - i12;
                                        c0140a4 = kVar3.s(4, i12 + 1, i35);
                                        c0140a3.f4514c -= i35;
                                    }
                                }
                                c0140a = c0140a4;
                                arrayList.set(i14, c0140a2);
                                if (c0140a3.f4514c <= 0) {
                                    arrayList.set(size, c0140a3);
                                } else {
                                    arrayList.remove(size);
                                    kVar3.getClass();
                                    ((B.f) kVar3.f1096a).c(c0140a3);
                                }
                                if (s5 != null) {
                                    arrayList.add(size, s5);
                                }
                                if (c0140a == null) {
                                    arrayList.add(size, c0140a);
                                }
                            }
                        }
                        s5 = null;
                        i12 = c0140a2.f4513b;
                        i13 = c0140a3.f4513b;
                        if (i12 > i13) {
                        }
                        c0140a = c0140a4;
                        arrayList.set(i14, c0140a2);
                        if (c0140a3.f4514c <= 0) {
                        }
                        if (s5 != null) {
                        }
                        if (c0140a == null) {
                        }
                    }
                } else {
                    int i36 = c0140a2.f4514c;
                    int i37 = c0140a3.f4513b;
                    int i38 = i36 < i37 ? -1 : 0;
                    int i39 = c0140a2.f4513b;
                    if (i39 < i37) {
                        i38++;
                    }
                    if (i37 <= i39) {
                        c0140a2.f4513b = i39 + c0140a3.f4514c;
                    }
                    int i40 = c0140a3.f4513b;
                    if (i40 <= i36) {
                        c0140a2.f4514c = i36 + c0140a3.f4514c;
                    }
                    c0140a3.f4513b = i40 + i38;
                    arrayList.set(size, c0140a3);
                    arrayList.set(i14, c0140a2);
                }
            }
            int size2 = arrayList.size();
            int i41 = 0;
            while (i41 < size2) {
                C0140a c0140a6 = (C0140a) arrayList.get(i41);
                int i42 = c0140a6.f4512a;
                if (i42 != 1) {
                    B.f fVar = (B.f) kVar2.f1096a;
                    L5.c cVar2 = (L5.c) kVar2.f1099d;
                    if (i42 == 2) {
                        i10 = size2;
                        int i43 = c0140a6.f4513b;
                        int i44 = c0140a6.f4514c + i43;
                        int i45 = i43;
                        int i46 = 0;
                        char c9 = 65535;
                        while (i45 < i44) {
                            if (cVar2.H(i45) != null || kVar2.g(i45)) {
                                if (c9 == 0) {
                                    kVar2.k(kVar2.s(2, i43, i46));
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                z10 = z9;
                                c3 = 1;
                            } else {
                                if (c9 == 1) {
                                    kVar2.t(kVar2.s(2, i43, i46));
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                c3 = 0;
                            }
                            if (z10) {
                                i45 -= i46;
                                i44 -= i46;
                                i46 = 1;
                            } else {
                                i46++;
                            }
                            i45++;
                            c9 = c3;
                        }
                        if (i46 != c0140a6.f4514c) {
                            fVar.c(c0140a6);
                            c0140a6 = kVar2.s(2, i43, i46);
                        }
                        if (c9 == 0) {
                            kVar2.k(c0140a6);
                        } else {
                            kVar2.t(c0140a6);
                        }
                    } else if (i42 != 4) {
                        if (i42 == i9) {
                            kVar2.t(c0140a6);
                        }
                        i10 = size2;
                    } else {
                        int i47 = c0140a6.f4513b;
                        int i48 = c0140a6.f4514c + i47;
                        int i49 = i47;
                        char c10 = 65535;
                        int i50 = 0;
                        while (i47 < i48) {
                            if (cVar2.H(i47) != null || kVar2.g(i47)) {
                                i11 = size2;
                                if (c10 == 0) {
                                    kVar2.k(kVar2.s(4, i49, i50));
                                    i49 = i47;
                                    i50 = 0;
                                }
                                c10 = 1;
                            } else {
                                i11 = size2;
                                if (c10 == 1) {
                                    kVar2.t(kVar2.s(4, i49, i50));
                                    i49 = i47;
                                    i50 = 0;
                                }
                                c10 = 0;
                            }
                            i50++;
                            i47++;
                            size2 = i11;
                        }
                        i10 = size2;
                        if (i50 != c0140a6.f4514c) {
                            fVar.c(c0140a6);
                            c0140a6 = kVar2.s(4, i49, i50);
                        }
                        if (c10 == 0) {
                            kVar2.k(c0140a6);
                        } else {
                            kVar2.t(c0140a6);
                        }
                    }
                } else {
                    i10 = size2;
                    kVar2.t(c0140a6);
                }
                i41++;
                size2 = i10;
                i9 = 8;
            }
            arrayList.clear();
        }
        boolean z14 = this.f9253s0 || this.f9255t0;
        boolean z15 = this.f9211E && this.f9227U != null && ((z8 = this.f9219L) || z14 || this.f9264y.f4438f) && (!z8 || this.f9262x.f4422b);
        U u9 = this.f9250p0;
        u9.f4481j = z15;
        u9.f4482k = z15 && z14 && !this.f9219L && this.f9227U != null && this.f9264y.x0();
        X x8 = null;
        View focusedChild = (this.f9246l0 && hasFocus() && this.f9262x != null) ? getFocusedChild() : null;
        if (focusedChild != null && (A8 = A(focusedChild)) != null) {
            x8 = H(A8);
        }
        if (x8 == null) {
            u6.m = -1L;
            u6.l = -1;
            u6.f4483n = -1;
        } else {
            u6.m = this.f9262x.f4422b ? x8.f4496e : -1L;
            if (!this.f9219L) {
                if (x8.h()) {
                    F5 = x8.f4495d;
                } else {
                    RecyclerView recyclerView = x8.f4507r;
                    if (recyclerView != null) {
                        F5 = recyclerView.F(x8);
                    }
                }
                u6.l = F5;
                view = x8.f4492a;
                int id = view.getId();
                while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                    view = ((ViewGroup) view).getFocusedChild();
                    if (view.getId() == -1) {
                        id = view.getId();
                    }
                }
                u6.f4483n = id;
            }
            F5 = -1;
            u6.l = F5;
            view = x8.f4492a;
            int id2 = view.getId();
            while (!view.isFocused()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() == -1) {
                }
            }
            u6.f4483n = id2;
        }
        u6.f4479h = u6.f4481j && this.f9255t0;
        this.f9255t0 = false;
        this.f9253s0 = false;
        u6.f4478g = u6.f4482k;
        u6.f4476e = this.f9262x.a();
        C(this.f9263x0);
        boolean z16 = u6.f4481j;
        C1432j c1432j = (C1432j) lVar.f50b;
        if (z16) {
            int C8 = this.f9237e.C();
            for (int i51 = 0; i51 < C8; i51++) {
                X I8 = I(this.f9237e.B(i51));
                if (!I8.o() && (!I8.f() || this.f9262x.f4422b)) {
                    F f9 = this.f9227U;
                    F.b(I8);
                    I8.c();
                    f9.getClass();
                    j jVar = new j(2);
                    jVar.b(I8);
                    i0 i0Var2 = (i0) c1432j.get(I8);
                    if (i0Var2 == null) {
                        i0Var2 = i0.a();
                        c1432j.put(I8, i0Var2);
                    }
                    i0Var2.f4595b = jVar;
                    i0Var2.f4594a |= 4;
                    if (u6.f4479h && I8.k() && !I8.h() && !I8.o() && !I8.f()) {
                        c1429g.d(I8, G(I8));
                    }
                }
            }
        }
        if (u6.f4482k) {
            int H8 = this.f9237e.H();
            for (int i52 = 0; i52 < H8; i52++) {
                X I9 = I(this.f9237e.G(i52));
                if (!I9.o() && I9.f4495d == -1) {
                    I9.f4495d = I9.f4494c;
                }
            }
            boolean z17 = u6.f4477f;
            u6.f4477f = false;
            this.f9264y.Z(this.f9232b, u6);
            u6.f4477f = z17;
            for (int i53 = 0; i53 < this.f9237e.C(); i53++) {
                X I10 = I(this.f9237e.B(i53));
                if (!I10.o() && ((i0Var = (i0) c1432j.get(I10)) == null || (i0Var.f4594a & 4) == 0)) {
                    F.b(I10);
                    boolean z18 = (I10.f4501j & 8192) != 0;
                    F f10 = this.f9227U;
                    I10.c();
                    f10.getClass();
                    j jVar2 = new j(2);
                    jVar2.b(I10);
                    if (z18) {
                        T(I10, jVar2);
                    } else {
                        i0 i0Var3 = (i0) c1432j.get(I10);
                        if (i0Var3 == null) {
                            i0Var3 = i0.a();
                            c1432j.put(I10, i0Var3);
                        }
                        i0Var3.f4594a |= 2;
                        i0Var3.f4595b = jVar2;
                    }
                }
            }
            k();
        } else {
            k();
        }
        Q(true);
        b0(false);
        u6.f4475d = 2;
    }

    public final void q() {
        a0();
        P();
        U u6 = this.f9250p0;
        u6.a(6);
        this.f9236d.h();
        u6.f4476e = this.f9262x.a();
        u6.f4474c = 0;
        u6.f4478g = false;
        this.f9264y.Z(this.f9232b, u6);
        u6.f4477f = false;
        this.f9234c = null;
        u6.f4481j = u6.f4481j && this.f9227U != null;
        u6.f4475d = 4;
        Q(true);
        b0(false);
    }

    public final boolean r(int i9, int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i9, i10, i11, iArr, iArr2);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z8) {
        X I8 = I(view);
        if (I8 != null) {
            if (I8.j()) {
                I8.f4501j &= -257;
            } else if (!I8.o()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + I8 + y());
            }
        }
        view.clearAnimation();
        I(view);
        super.removeDetachedView(view, z8);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        C0159u c0159u = this.f9264y.f4437e;
        if ((c0159u == null || !c0159u.f4678e) && !L() && view2 != null) {
            U(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z8) {
        return this.f9264y.i0(this, view, rect, z8, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z8) {
        ArrayList arrayList = this.f9203A;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((C0151l) arrayList.get(i9)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z8);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f9213F != 0 || this.f9215H) {
            this.f9214G = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s(int i9, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        getScrollingChildHelper().d(i9, i10, i11, i12, iArr, i13, iArr2);
    }

    @Override // android.view.View
    public final void scrollBy(int i9, int i10) {
        I i11 = this.f9264y;
        if (i11 == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f9215H) {
            return;
        }
        boolean d4 = i11.d();
        boolean e9 = this.f9264y.e();
        if (d4 || e9) {
            if (!d4) {
                i9 = 0;
            }
            if (!e9) {
                i10 = 0;
            }
            W(i9, i10, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i9, int i10) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!L()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f9217J |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(Z z8) {
        this.f9261w0 = z8;
        U.L.m(this, z8);
    }

    public void setAdapter(B b9) {
        setLayoutFrozen(false);
        B b10 = this.f9262x;
        e eVar = this.f9230a;
        if (b10 != null) {
            b10.f4421a.unregisterObserver(eVar);
            this.f9262x.getClass();
        }
        F f9 = this.f9227U;
        if (f9 != null) {
            f9.e();
        }
        I i9 = this.f9264y;
        O o8 = this.f9232b;
        if (i9 != null) {
            i9.e0(o8);
            this.f9264y.f0(o8);
        }
        o8.f4456a.clear();
        o8.d();
        k kVar = this.f9236d;
        kVar.u((ArrayList) kVar.f1098c);
        kVar.u((ArrayList) kVar.f1097b);
        B b11 = this.f9262x;
        this.f9262x = b9;
        if (b9 != null) {
            b9.f4421a.registerObserver(eVar);
        }
        B b12 = this.f9262x;
        o8.f4456a.clear();
        o8.d();
        N c3 = o8.c();
        if (b11 != null) {
            c3.f4455b--;
        }
        if (c3.f4455b == 0) {
            int i10 = 0;
            while (true) {
                SparseArray sparseArray = c3.f4454a;
                if (i10 >= sparseArray.size()) {
                    break;
                }
                ((M) sparseArray.valueAt(i10)).f4450a.clear();
                i10++;
            }
        }
        if (b12 != null) {
            c3.f4455b++;
        }
        this.f9250p0.f4477f = true;
        this.f9220M |= false;
        this.f9219L = true;
        int H8 = this.f9237e.H();
        for (int i11 = 0; i11 < H8; i11++) {
            X I8 = I(this.f9237e.G(i11));
            if (I8 != null && !I8.o()) {
                I8.a(6);
            }
        }
        N();
        O o9 = this.f9232b;
        ArrayList arrayList = o9.f4458c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            X x8 = (X) arrayList.get(i12);
            if (x8 != null) {
                x8.a(6);
                x8.a(1024);
            }
        }
        B b13 = o9.f4463h.f9262x;
        if (b13 == null || !b13.f4422b) {
            o9.d();
        }
        requestLayout();
    }

    public void setChildDrawingOrderCallback(D d4) {
        if (d4 == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z8) {
        if (z8 != this.f9254t) {
            this.f9226T = null;
            this.f9224R = null;
            this.f9225S = null;
            this.f9223Q = null;
        }
        this.f9254t = z8;
        super.setClipToPadding(z8);
        if (this.f9211E) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(E e9) {
        e9.getClass();
        this.P = e9;
        this.f9226T = null;
        this.f9224R = null;
        this.f9225S = null;
        this.f9223Q = null;
    }

    public void setHasFixedSize(boolean z8) {
        this.f9209D = z8;
    }

    public void setItemAnimator(F f9) {
        F f10 = this.f9227U;
        if (f10 != null) {
            f10.e();
            this.f9227U.f4423a = null;
        }
        this.f9227U = f9;
        if (f9 != null) {
            f9.f4423a = this.f9257u0;
        }
    }

    public void setItemViewCacheSize(int i9) {
        O o8 = this.f9232b;
        o8.f4460e = i9;
        o8.k();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z8) {
        suppressLayout(z8);
    }

    public void setLayoutManager(I i9) {
        RecyclerView recyclerView;
        C0159u c0159u;
        if (i9 == this.f9264y) {
            return;
        }
        setScrollState(0);
        W w9 = this.f9247m0;
        w9.f4490t.removeCallbacks(w9);
        w9.f4486c.abortAnimation();
        I i10 = this.f9264y;
        if (i10 != null && (c0159u = i10.f4437e) != null) {
            c0159u.i();
        }
        I i11 = this.f9264y;
        O o8 = this.f9232b;
        if (i11 != null) {
            F f9 = this.f9227U;
            if (f9 != null) {
                f9.e();
            }
            this.f9264y.e0(o8);
            this.f9264y.f0(o8);
            o8.f4456a.clear();
            o8.d();
            if (this.f9207C) {
                I i12 = this.f9264y;
                i12.f4439g = false;
                i12.P(this);
            }
            this.f9264y.r0(null);
            this.f9264y = null;
        } else {
            o8.f4456a.clear();
            o8.d();
        }
        s3.k kVar = this.f9237e;
        ((F0.l) kVar.f16022c).L();
        ArrayList arrayList = (ArrayList) kVar.f16023d;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = (RecyclerView) ((x) kVar.f16021b).f2012b;
            if (size < 0) {
                break;
            }
            X I8 = I((View) arrayList.get(size));
            if (I8 != null) {
                int i13 = I8.f4505p;
                if (recyclerView.L()) {
                    I8.f4506q = i13;
                    recyclerView.f9208C0.add(I8);
                } else {
                    WeakHashMap weakHashMap = U.L.f6624a;
                    I8.f4492a.setImportantForAccessibility(i13);
                }
                I8.f4505p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = recyclerView.getChildAt(i14);
            I(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f9264y = i9;
        if (i9 != null) {
            if (i9.f4434b != null) {
                throw new IllegalArgumentException("LayoutManager " + i9 + " is already attached to a RecyclerView:" + i9.f4434b.y());
            }
            i9.r0(this);
            if (this.f9207C) {
                I i15 = this.f9264y;
                i15.f4439g = true;
                i15.O(this);
            }
        }
        o8.k();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z8) {
        C0286k scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f6702d) {
            WeakHashMap weakHashMap = U.L.f6624a;
            U.D.m(scrollingChildHelper.f6701c);
        }
        scrollingChildHelper.f6702d = z8;
    }

    public void setOnFlingListener(K k2) {
        this.f9241g0 = k2;
    }

    @Deprecated
    public void setOnScrollListener(L l) {
        this.f9251q0 = l;
    }

    public void setPreserveFocusAfterLayout(boolean z8) {
        this.f9246l0 = z8;
    }

    public void setRecycledViewPool(N n2) {
        O o8 = this.f9232b;
        if (o8.f4462g != null) {
            r1.f4455b--;
        }
        o8.f4462g = n2;
        if (n2 == null || o8.f4463h.getAdapter() == null) {
            return;
        }
        o8.f4462g.f4455b++;
    }

    public void setScrollState(int i9) {
        C0159u c0159u;
        if (i9 == this.f9228V) {
            return;
        }
        this.f9228V = i9;
        if (i9 != 2) {
            W w9 = this.f9247m0;
            w9.f4490t.removeCallbacks(w9);
            w9.f4486c.abortAnimation();
            I i10 = this.f9264y;
            if (i10 != null && (c0159u = i10.f4437e) != null) {
                c0159u.i();
            }
        }
        I i11 = this.f9264y;
        if (i11 != null) {
            i11.d0(i9);
        }
        L l = this.f9251q0;
        if (l != null) {
            l.a(this, i9);
        }
        ArrayList arrayList = this.f9252r0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((L) this.f9252r0.get(size)).a(this, i9);
            }
        }
    }

    public void setScrollingTouchSlop(int i9) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i9 != 0) {
            if (i9 == 1) {
                this.f9240f0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i9 + "; using default value");
        }
        this.f9240f0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(V v9) {
        this.f9232b.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i9) {
        return getScrollingChildHelper().g(i9, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z8) {
        C0159u c0159u;
        if (z8 != this.f9215H) {
            i("Do not suppressLayout in layout or scroll");
            if (!z8) {
                this.f9215H = false;
                if (this.f9214G && this.f9264y != null && this.f9262x != null) {
                    requestLayout();
                }
                this.f9214G = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f9215H = true;
            this.f9216I = true;
            setScrollState(0);
            W w9 = this.f9247m0;
            w9.f4490t.removeCallbacks(w9);
            w9.f4486c.abortAnimation();
            I i9 = this.f9264y;
            if (i9 == null || (c0159u = i9.f4437e) == null) {
                return;
            }
            c0159u.i();
        }
    }

    public final void t(int i9, int i10) {
        this.f9222O++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i9, scrollY - i10);
        L l = this.f9251q0;
        if (l != null) {
            l.b(this, i9, i10);
        }
        ArrayList arrayList = this.f9252r0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((L) this.f9252r0.get(size)).b(this, i9, i10);
            }
        }
        this.f9222O--;
    }

    public final void u() {
        if (this.f9226T != null) {
            return;
        }
        this.P.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f9226T = edgeEffect;
        if (this.f9254t) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void v() {
        if (this.f9223Q != null) {
            return;
        }
        this.P.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f9223Q = edgeEffect;
        if (this.f9254t) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void w() {
        if (this.f9225S != null) {
            return;
        }
        this.P.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f9225S = edgeEffect;
        if (this.f9254t) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void x() {
        if (this.f9224R != null) {
            return;
        }
        this.P.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f9224R = edgeEffect;
        if (this.f9254t) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String y() {
        return StringUtils.SPACE + super.toString() + ", adapter:" + this.f9262x + ", layout:" + this.f9264y + ", context:" + getContext();
    }

    public final void z(U u6) {
        if (getScrollState() != 2) {
            u6.getClass();
            return;
        }
        OverScroller overScroller = this.f9247m0.f4486c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        u6.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        float a2;
        char c3;
        TypedArray typedArray;
        int i10;
        char c9;
        int i11;
        Constructor constructor;
        Object[] objArr;
        int i12 = 8;
        this.f9230a = new e(this, 12);
        this.f9232b = new O(this);
        this.f9239f = new l(22);
        this.f9256u = new Rect();
        this.f9258v = new Rect();
        this.f9260w = new RectF();
        this.f9266z = new ArrayList();
        this.f9203A = new ArrayList();
        this.f9213F = 0;
        this.f9219L = false;
        this.f9220M = false;
        this.f9221N = 0;
        this.f9222O = 0;
        this.P = new E();
        C0147h c0147h = new C0147h();
        c0147h.f4423a = null;
        c0147h.f4424b = new ArrayList();
        c0147h.f4425c = 120L;
        c0147h.f4426d = 120L;
        c0147h.f4427e = 250L;
        c0147h.f4428f = 250L;
        c0147h.f4582g = true;
        c0147h.f4583h = new ArrayList();
        c0147h.f4584i = new ArrayList();
        c0147h.f4585j = new ArrayList();
        c0147h.f4586k = new ArrayList();
        c0147h.l = new ArrayList();
        c0147h.m = new ArrayList();
        c0147h.f4587n = new ArrayList();
        c0147h.f4588o = new ArrayList();
        c0147h.f4589p = new ArrayList();
        c0147h.f4590q = new ArrayList();
        c0147h.f4591r = new ArrayList();
        this.f9227U = c0147h;
        this.f9228V = 0;
        this.f9229W = -1;
        this.f9244j0 = Float.MIN_VALUE;
        this.f9245k0 = Float.MIN_VALUE;
        this.f9246l0 = true;
        this.f9247m0 = new W(this);
        this.f9249o0 = new C0152m();
        U u6 = new U();
        u6.f4472a = -1;
        u6.f4473b = 0;
        u6.f4474c = 0;
        u6.f4475d = 1;
        u6.f4476e = 0;
        u6.f4477f = false;
        u6.f4478g = false;
        u6.f4479h = false;
        u6.f4480i = false;
        u6.f4481j = false;
        u6.f4482k = false;
        this.f9250p0 = u6;
        this.f9253s0 = false;
        this.f9255t0 = false;
        A a4 = new A(this);
        this.f9257u0 = a4;
        this.f9259v0 = false;
        this.f9263x0 = new int[2];
        this.f9267z0 = new int[2];
        this.f9204A0 = new int[2];
        this.f9206B0 = new int[2];
        this.f9208C0 = new ArrayList();
        this.f9210D0 = new c(this, 2);
        this.f9212E0 = new A(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f9240f0 = viewConfiguration.getScaledTouchSlop();
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 26) {
            Method method = U.M.f6630a;
            a2 = a.b(viewConfiguration);
        } else {
            a2 = U.M.a(viewConfiguration, context);
        }
        this.f9244j0 = a2;
        this.f9245k0 = i13 >= 26 ? a.c(viewConfiguration) : U.M.a(viewConfiguration, context);
        this.f9242h0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f9243i0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f9227U.f4423a = a4;
        L5.c cVar = new L5.c(this);
        k kVar = new k();
        kVar.f1096a = new B.f(30);
        kVar.f1098c = new ArrayList();
        kVar.f1097b = new ArrayList();
        kVar.f1099d = cVar;
        kVar.f1100e = new L5.c(kVar);
        this.f9236d = kVar;
        this.f9237e = new s3.k(new x(this, i12));
        WeakHashMap weakHashMap = U.L.f6624a;
        if ((i13 >= 26 ? U.F.a(this) : 0) == 0 && i13 >= 26) {
            U.F.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f9218K = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new Z(this));
        int[] iArr = M1.a.f4359a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i9, 0);
        if (i13 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, i9, 0);
        }
        String string = obtainStyledAttributes.getString(8);
        if (obtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f9254t = obtainStyledAttributes.getBoolean(1, true);
        if (obtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) obtainStyledAttributes.getDrawable(6);
            Drawable drawable = obtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) obtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = obtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + y());
            }
            Resources resources = getContext().getResources();
            c3 = 3;
            c9 = 2;
            typedArray = obtainStyledAttributes;
            i10 = 4;
            i11 = i9;
            new C0151l(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.linn.datcel.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.linn.datcel.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.linn.datcel.R.dimen.fastscroll_margin));
        } else {
            c3 = 3;
            typedArray = obtainStyledAttributes;
            i10 = 4;
            c9 = 2;
            i11 = i9;
        }
        typedArray.recycle();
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
                    Class<? extends U> asSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(I.class);
                    try {
                        constructor = asSubclass.getConstructor(f9201G0);
                        Object[] objArr2 = new Object[i10];
                        objArr2[0] = context;
                        objArr2[1] = attributeSet;
                        objArr2[c9] = Integer.valueOf(i11);
                        objArr2[c3] = 0;
                        objArr = objArr2;
                    } catch (NoSuchMethodException e9) {
                        try {
                            constructor = asSubclass.getConstructor(new Class[0]);
                            objArr = null;
                        } catch (NoSuchMethodException e10) {
                            e10.initCause(e9);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e10);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((I) constructor.newInstance(objArr));
                } catch (ClassCastException e11) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e11);
                } catch (ClassNotFoundException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e12);
                } catch (IllegalAccessException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e13);
                } catch (InstantiationException e14) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e14);
                } catch (InvocationTargetException e15) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e15);
                }
            }
        }
        int i14 = Build.VERSION.SDK_INT;
        int[] iArr2 = f9200F0;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i11, 0);
        if (i14 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes2, i11, 0);
        }
        boolean z8 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        I i9 = this.f9264y;
        if (i9 != null) {
            return i9.t(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    public void setRecyclerListener(P p9) {
    }
}
