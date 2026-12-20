package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.g0;
import androidx.core.view.k0;
import androidx.core.view.o;
import androidx.customview.widget.c;
import com.google.api.client.http.HttpStatusCodes;
import com.google.common.primitives.Ints;
import com.medallia.digital.mobilesdk.j3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    private static final int[] L = {R.attr.colorPrimaryDark};
    static final int[] M = {R.attr.layout_gravity};
    static final boolean N = true;
    private static final boolean O = true;
    private CharSequence A;
    private CharSequence B;
    private Object C;
    private boolean D;
    private Drawable E;
    private Drawable F;
    private Drawable G;
    private Drawable H;
    private final ArrayList I;
    private Rect J;
    private Matrix K;

    /* renamed from: a, reason: collision with root package name */
    private final c f3252a;

    /* renamed from: b, reason: collision with root package name */
    private float f3253b;

    /* renamed from: c, reason: collision with root package name */
    private int f3254c;

    /* renamed from: d, reason: collision with root package name */
    private int f3255d;

    /* renamed from: e, reason: collision with root package name */
    private float f3256e;

    /* renamed from: f, reason: collision with root package name */
    private Paint f3257f;

    /* renamed from: g, reason: collision with root package name */
    private final androidx.customview.widget.c f3258g;

    /* renamed from: h, reason: collision with root package name */
    private final androidx.customview.widget.c f3259h;

    /* renamed from: i, reason: collision with root package name */
    private final g f3260i;

    /* renamed from: j, reason: collision with root package name */
    private final g f3261j;

    /* renamed from: k, reason: collision with root package name */
    private int f3262k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f3263l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f3264m;

    /* renamed from: n, reason: collision with root package name */
    private int f3265n;

    /* renamed from: o, reason: collision with root package name */
    private int f3266o;

    /* renamed from: p, reason: collision with root package name */
    private int f3267p;

    /* renamed from: q, reason: collision with root package name */
    private int f3268q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f3269r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f3270s;

    /* renamed from: t, reason: collision with root package name */
    private d f3271t;

    /* renamed from: u, reason: collision with root package name */
    private List f3272u;

    /* renamed from: v, reason: collision with root package name */
    private float f3273v;

    /* renamed from: w, reason: collision with root package name */
    private float f3274w;

    /* renamed from: x, reason: collision with root package name */
    private Drawable f3275x;

    /* renamed from: y, reason: collision with root package name */
    private Drawable f3276y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f3277z;

    class a implements View.OnApplyWindowInsetsListener {
        a() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).S(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    class b extends androidx.core.view.a {

        /* renamed from: a, reason: collision with root package name */
        private final Rect f3279a = new Rect();

        b() {
        }

        private void c(g0 g0Var, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (DrawerLayout.A(childAt)) {
                    g0Var.c(childAt);
                }
            }
        }

        private void d(g0 g0Var, g0 g0Var2) {
            Rect rect = this.f3279a;
            g0Var2.m(rect);
            g0Var.X(rect);
            g0Var2.n(rect);
            g0Var.Y(rect);
            g0Var.F0(g0Var2.N());
            g0Var.q0(g0Var2.u());
            g0Var.c0(g0Var2.p());
            g0Var.g0(g0Var2.r());
            g0Var.i0(g0Var2.F());
            g0Var.d0(g0Var2.E());
            g0Var.k0(g0Var2.G());
            g0Var.l0(g0Var2.H());
            g0Var.V(g0Var2.B());
            g0Var.y0(g0Var2.L());
            g0Var.o0(g0Var2.I());
            g0Var.a(g0Var2.k());
        }

        @Override // androidx.core.view.a
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View p10 = DrawerLayout.this.p();
            if (p10 == null) {
                return true;
            }
            CharSequence s10 = DrawerLayout.this.s(DrawerLayout.this.t(p10));
            if (s10 == null) {
                return true;
            }
            text.add(s10);
            return true;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, g0 g0Var) {
            if (DrawerLayout.N) {
                super.onInitializeAccessibilityNodeInfo(view, g0Var);
            } else {
                g0 Q = g0.Q(g0Var);
                super.onInitializeAccessibilityNodeInfo(view, Q);
                g0Var.A0(view);
                Object K = k0.K(view);
                if (K instanceof View) {
                    g0Var.s0((View) K);
                }
                d(g0Var, Q);
                Q.S();
                c(g0Var, (ViewGroup) view);
            }
            g0Var.c0(DrawerLayout.class.getName());
            g0Var.k0(false);
            g0Var.l0(false);
            g0Var.T(g0.a.f3012e);
            g0Var.T(g0.a.f3013f);
        }

        @Override // androidx.core.view.a
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.N || DrawerLayout.A(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    static final class c extends androidx.core.view.a {
        c() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, g0 g0Var) {
            super.onInitializeAccessibilityNodeInfo(view, g0Var);
            if (DrawerLayout.A(view)) {
                return;
            }
            g0Var.s0(null);
        }
    }

    public interface d {
        void a(View view);

        void b(View view);

        void c(int i10);

        void d(View view, float f10);
    }

    public static class e extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f3281a;

        /* renamed from: b, reason: collision with root package name */
        float f3282b;

        /* renamed from: c, reason: collision with root package name */
        boolean f3283c;

        /* renamed from: d, reason: collision with root package name */
        int f3284d;

        public e(int i10, int i11) {
            super(i10, i11);
            this.f3281a = 0;
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3281a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.M);
            this.f3281a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3281a = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3281a = 0;
        }

        public e(e eVar) {
            super((ViewGroup.MarginLayoutParams) eVar);
            this.f3281a = 0;
            this.f3281a = eVar.f3281a;
        }
    }

    protected static class f extends b0.a {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        int f3285a;

        /* renamed from: b, reason: collision with root package name */
        int f3286b;

        /* renamed from: c, reason: collision with root package name */
        int f3287c;

        /* renamed from: d, reason: collision with root package name */
        int f3288d;

        /* renamed from: e, reason: collision with root package name */
        int f3289e;

        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel parcel) {
                return new f(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new f(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public f[] newArray(int i10) {
                return new f[i10];
            }
        }

        public f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3285a = 0;
            this.f3285a = parcel.readInt();
            this.f3286b = parcel.readInt();
            this.f3287c = parcel.readInt();
            this.f3288d = parcel.readInt();
            this.f3289e = parcel.readInt();
        }

        @Override // b0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f3285a);
            parcel.writeInt(this.f3286b);
            parcel.writeInt(this.f3287c);
            parcel.writeInt(this.f3288d);
            parcel.writeInt(this.f3289e);
        }

        public f(Parcelable parcelable) {
            super(parcelable);
            this.f3285a = 0;
        }
    }

    private class g extends c.AbstractC0046c {

        /* renamed from: a, reason: collision with root package name */
        private final int f3290a;

        /* renamed from: b, reason: collision with root package name */
        private androidx.customview.widget.c f3291b;

        /* renamed from: c, reason: collision with root package name */
        private final Runnable f3292c = new a();

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.b();
            }
        }

        g(int i10) {
            this.f3290a = i10;
        }

        private void a() {
            View n10 = DrawerLayout.this.n(this.f3290a == 3 ? 5 : 3);
            if (n10 != null) {
                DrawerLayout.this.f(n10);
            }
        }

        void b() {
            View n10;
            int width;
            int w10 = this.f3291b.w();
            boolean z10 = this.f3290a == 3;
            if (z10) {
                n10 = DrawerLayout.this.n(3);
                width = (n10 != null ? -n10.getWidth() : 0) + w10;
            } else {
                n10 = DrawerLayout.this.n(5);
                width = DrawerLayout.this.getWidth() - w10;
            }
            if (n10 != null) {
                if (((!z10 || n10.getLeft() >= width) && (z10 || n10.getLeft() <= width)) || DrawerLayout.this.r(n10) != 0) {
                    return;
                }
                e eVar = (e) n10.getLayoutParams();
                this.f3291b.O(n10, width, n10.getTop());
                eVar.f3283c = true;
                DrawerLayout.this.invalidate();
                a();
                DrawerLayout.this.b();
            }
        }

        public void c() {
            DrawerLayout.this.removeCallbacks(this.f3292c);
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public int clampViewPositionHorizontal(View view, int i10, int i11) {
            int width;
            int width2;
            if (DrawerLayout.this.c(view, 3)) {
                width2 = -view.getWidth();
                width = 0;
            } else {
                width = DrawerLayout.this.getWidth();
                width2 = width - view.getWidth();
            }
            return Math.max(width2, Math.min(i10, width));
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public int clampViewPositionVertical(View view, int i10, int i11) {
            return view.getTop();
        }

        public void d(androidx.customview.widget.c cVar) {
            this.f3291b = cVar;
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public int getViewHorizontalDragRange(View view) {
            if (DrawerLayout.this.E(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public void onEdgeDragStarted(int i10, int i11) {
            DrawerLayout drawerLayout;
            int i12;
            if ((i10 & 1) == 1) {
                drawerLayout = DrawerLayout.this;
                i12 = 3;
            } else {
                drawerLayout = DrawerLayout.this;
                i12 = 5;
            }
            View n10 = drawerLayout.n(i12);
            if (n10 == null || DrawerLayout.this.r(n10) != 0) {
                return;
            }
            this.f3291b.b(n10, i11);
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public boolean onEdgeLock(int i10) {
            return false;
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public void onEdgeTouched(int i10, int i11) {
            DrawerLayout.this.postDelayed(this.f3292c, 160L);
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public void onViewCaptured(View view, int i10) {
            ((e) view.getLayoutParams()).f3283c = false;
            a();
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public void onViewDragStateChanged(int i10) {
            DrawerLayout.this.Y(this.f3290a, i10, this.f3291b.v());
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public void onViewPositionChanged(View view, int i10, int i11, int i12, int i13) {
            float width = (DrawerLayout.this.c(view, 3) ? i10 + r3 : DrawerLayout.this.getWidth() - i10) / view.getWidth();
            DrawerLayout.this.W(view, width);
            view.setVisibility(width == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public void onViewReleased(View view, float f10, float f11) {
            int i10;
            float u10 = DrawerLayout.this.u(view);
            int width = view.getWidth();
            if (DrawerLayout.this.c(view, 3)) {
                i10 = (f10 > 0.0f || (f10 == 0.0f && u10 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && u10 > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f3291b.M(i10, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.c.AbstractC0046c
        public boolean tryCaptureView(View view, int i10) {
            return DrawerLayout.this.E(view) && DrawerLayout.this.c(view, this.f3290a) && DrawerLayout.this.r(view) == 0;
        }
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    static boolean A(View view) {
        return (k0.C(view) == 4 || k0.C(view) == 2) ? false : true;
    }

    private boolean H(float f10, float f11, View view) {
        if (this.J == null) {
            this.J = new Rect();
        }
        view.getHitRect(this.J);
        return this.J.contains((int) f10, (int) f11);
    }

    private boolean I(Drawable drawable, int i10) {
        if (drawable == null || !androidx.core.graphics.drawable.a.h(drawable)) {
            return false;
        }
        androidx.core.graphics.drawable.a.m(drawable, i10);
        return true;
    }

    private Drawable P() {
        int E = k0.E(this);
        if (E == 0) {
            Drawable drawable = this.E;
            if (drawable != null) {
                I(drawable, E);
                return this.E;
            }
        } else {
            Drawable drawable2 = this.F;
            if (drawable2 != null) {
                I(drawable2, E);
                return this.F;
            }
        }
        return this.G;
    }

    private Drawable Q() {
        int E = k0.E(this);
        if (E == 0) {
            Drawable drawable = this.F;
            if (drawable != null) {
                I(drawable, E);
                return this.F;
            }
        } else {
            Drawable drawable2 = this.E;
            if (drawable2 != null) {
                I(drawable2, E);
                return this.E;
            }
        }
        return this.H;
    }

    private void R() {
        if (O) {
            return;
        }
        this.f3276y = P();
        this.f3277z = Q();
    }

    private void X(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            k0.D0(childAt, ((z10 || E(childAt)) && !(z10 && childAt == view)) ? 4 : 1);
        }
    }

    private boolean m(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent v10 = v(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(v10);
            v10.recycle();
            return dispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean dispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return dispatchGenericMotionEvent2;
    }

    private MotionEvent v(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.K == null) {
                this.K = new Matrix();
            }
            matrix.invert(this.K);
            obtain.transform(this.K);
        }
        return obtain;
    }

    static String w(int i10) {
        return (i10 & 3) == 3 ? "LEFT" : (i10 & 5) == 5 ? "RIGHT" : Integer.toHexString(i10);
    }

    private static boolean x(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    private boolean y() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((e) getChildAt(i10).getLayoutParams()).f3283c) {
                return true;
            }
        }
        return false;
    }

    private boolean z() {
        return p() != null;
    }

    boolean B(View view) {
        return ((e) view.getLayoutParams()).f3281a == 0;
    }

    public boolean C(int i10) {
        View n10 = n(i10);
        if (n10 != null) {
            return D(n10);
        }
        return false;
    }

    public boolean D(View view) {
        if (E(view)) {
            return (((e) view.getLayoutParams()).f3284d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    boolean E(View view) {
        int b10 = o.b(((e) view.getLayoutParams()).f3281a, k0.E(view));
        return ((b10 & 3) == 0 && (b10 & 5) == 0) ? false : true;
    }

    public boolean F(int i10) {
        View n10 = n(i10);
        if (n10 != null) {
            return G(n10);
        }
        return false;
    }

    public boolean G(View view) {
        if (E(view)) {
            return ((e) view.getLayoutParams()).f3282b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    void J(View view, float f10) {
        float u10 = u(view);
        float width = view.getWidth();
        int i10 = ((int) (width * f10)) - ((int) (u10 * width));
        if (!c(view, 3)) {
            i10 = -i10;
        }
        view.offsetLeftAndRight(i10);
        W(view, f10);
    }

    public void K(int i10) {
        L(i10, true);
    }

    public void L(int i10, boolean z10) {
        View n10 = n(i10);
        if (n10 != null) {
            N(n10, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + w(i10));
    }

    public void M(View view) {
        N(view, true);
    }

    public void N(View view, boolean z10) {
        if (!E(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        e eVar = (e) view.getLayoutParams();
        if (this.f3264m) {
            eVar.f3282b = 1.0f;
            eVar.f3284d = 1;
            X(view, true);
        } else if (z10) {
            eVar.f3284d |= 2;
            if (c(view, 3)) {
                this.f3258g.O(view, 0, view.getTop());
            } else {
                this.f3259h.O(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            J(view, 1.0f);
            Y(eVar.f3281a, 0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void O(d dVar) {
        List list;
        if (dVar == null || (list = this.f3272u) == null) {
            return;
        }
        list.remove(dVar);
    }

    public void S(Object obj, boolean z10) {
        this.C = obj;
        this.D = z10;
        setWillNotDraw(!z10 && getBackground() == null);
        requestLayout();
    }

    public void T(int i10, int i11) {
        View n10;
        int b10 = o.b(i11, k0.E(this));
        if (i11 == 3) {
            this.f3265n = i10;
        } else if (i11 == 5) {
            this.f3266o = i10;
        } else if (i11 == 8388611) {
            this.f3267p = i10;
        } else if (i11 == 8388613) {
            this.f3268q = i10;
        }
        if (i10 != 0) {
            (b10 == 3 ? this.f3258g : this.f3259h).a();
        }
        if (i10 != 1) {
            if (i10 == 2 && (n10 = n(b10)) != null) {
                M(n10);
                return;
            }
            return;
        }
        View n11 = n(b10);
        if (n11 != null) {
            f(n11);
        }
    }

    public void U(int i10, int i11) {
        V(androidx.core.content.a.getDrawable(getContext(), i10), i11);
    }

    public void V(Drawable drawable, int i10) {
        if (O) {
            return;
        }
        if ((i10 & 8388611) == 8388611) {
            this.E = drawable;
        } else if ((i10 & 8388613) == 8388613) {
            this.F = drawable;
        } else if ((i10 & 3) == 3) {
            this.G = drawable;
        } else if ((i10 & 5) != 5) {
            return;
        } else {
            this.H = drawable;
        }
        R();
        invalidate();
    }

    void W(View view, float f10) {
        e eVar = (e) view.getLayoutParams();
        if (f10 == eVar.f3282b) {
            return;
        }
        eVar.f3282b = f10;
        l(view, f10);
    }

    void Y(int i10, int i11, View view) {
        int i12;
        int z10 = this.f3258g.z();
        int z11 = this.f3259h.z();
        if (z10 == 1 || z11 == 1) {
            i12 = 1;
        } else {
            i12 = 2;
            if (z10 != 2 && z11 != 2) {
                i12 = 0;
            }
        }
        if (view != null && i11 == 0) {
            float f10 = ((e) view.getLayoutParams()).f3282b;
            if (f10 == 0.0f) {
                j(view);
            } else if (f10 == 1.0f) {
                k(view);
            }
        }
        if (i12 != this.f3262k) {
            this.f3262k = i12;
            List list = this.f3272u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((d) this.f3272u.get(size)).c(i12);
                }
            }
        }
    }

    public void a(d dVar) {
        if (dVar == null) {
            return;
        }
        if (this.f3272u == null) {
            this.f3272u = new ArrayList();
        }
        this.f3272u.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i10, int i11) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (!E(childAt)) {
                this.I.add(childAt);
            } else if (D(childAt)) {
                childAt.addFocusables(arrayList, i10, i11);
                z10 = true;
            }
        }
        if (!z10) {
            int size = this.I.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view = (View) this.I.get(i13);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i10, i11);
                }
            }
        }
        this.I.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        k0.D0(view, (o() != null || E(view)) ? 4 : 1);
        if (N) {
            return;
        }
        k0.s0(view, this.f3252a);
    }

    void b() {
        if (this.f3270s) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).dispatchTouchEvent(obtain);
        }
        obtain.recycle();
        this.f3270s = true;
    }

    boolean c(View view, int i10) {
        return (t(view) & i10) == i10;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f10 = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            f10 = Math.max(f10, ((e) getChildAt(i10).getLayoutParams()).f3282b);
        }
        this.f3256e = f10;
        boolean m10 = this.f3258g.m(true);
        boolean m11 = this.f3259h.m(true);
        if (m10 || m11) {
            k0.j0(this);
        }
    }

    public void d(int i10) {
        e(i10, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f3256e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt = getChildAt(i10);
            if (H(x10, y10, childAt) && !B(childAt) && m(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        Drawable drawable;
        int height = getHeight();
        boolean B = B(view);
        int width = getWidth();
        int save = canvas.save();
        int i10 = 0;
        if (B) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view && childAt.getVisibility() == 0 && x(childAt) && E(childAt) && childAt.getHeight() >= height) {
                    if (c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i11) {
                            i11 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i11, 0, width, getHeight());
            i10 = i11;
        }
        boolean drawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(save);
        float f10 = this.f3256e;
        if (f10 <= 0.0f || !B) {
            if (this.f3276y != null && c(view, 3)) {
                int intrinsicWidth = this.f3276y.getIntrinsicWidth();
                int right2 = view.getRight();
                float max = Math.max(0.0f, Math.min(right2 / this.f3258g.w(), 1.0f));
                this.f3276y.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
                this.f3276y.setAlpha((int) (max * 255.0f));
                drawable = this.f3276y;
            } else if (this.f3277z != null && c(view, 5)) {
                int intrinsicWidth2 = this.f3277z.getIntrinsicWidth();
                int left2 = view.getLeft();
                float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f3259h.w(), 1.0f));
                this.f3277z.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
                this.f3277z.setAlpha((int) (max2 * 255.0f));
                drawable = this.f3277z;
            }
            drawable.draw(canvas);
        } else {
            this.f3257f.setColor((this.f3255d & 16777215) | (((int) ((((-16777216) & r2) >>> 24) * f10)) << 24));
            canvas.drawRect(i10, 0.0f, width, getHeight(), this.f3257f);
        }
        return drawChild;
    }

    public void e(int i10, boolean z10) {
        View n10 = n(i10);
        if (n10 != null) {
            g(n10, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + w(i10));
    }

    public void f(View view) {
        g(view, true);
    }

    public void g(View view, boolean z10) {
        androidx.customview.widget.c cVar;
        int width;
        if (!E(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        e eVar = (e) view.getLayoutParams();
        if (this.f3264m) {
            eVar.f3282b = 0.0f;
            eVar.f3284d = 0;
        } else if (z10) {
            eVar.f3284d |= 4;
            if (c(view, 3)) {
                cVar = this.f3258g;
                width = -view.getWidth();
            } else {
                cVar = this.f3259h;
                width = getWidth();
            }
            cVar.O(view, width, view.getTop());
        } else {
            J(view, 0.0f);
            Y(eVar.f3281a, 0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public float getDrawerElevation() {
        if (O) {
            return this.f3253b;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f3275x;
    }

    public void h() {
        i(false);
    }

    void i(boolean z10) {
        int childCount = getChildCount();
        boolean z11 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            e eVar = (e) childAt.getLayoutParams();
            if (E(childAt) && (!z10 || eVar.f3283c)) {
                z11 |= c(childAt, 3) ? this.f3258g.O(childAt, -childAt.getWidth(), childAt.getTop()) : this.f3259h.O(childAt, getWidth(), childAt.getTop());
                eVar.f3283c = false;
            }
        }
        this.f3260i.c();
        this.f3261j.c();
        if (z11) {
            invalidate();
        }
    }

    void j(View view) {
        View rootView;
        e eVar = (e) view.getLayoutParams();
        if ((eVar.f3284d & 1) == 1) {
            eVar.f3284d = 0;
            List list = this.f3272u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((d) this.f3272u.get(size)).b(view);
                }
            }
            X(view, false);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    void k(View view) {
        e eVar = (e) view.getLayoutParams();
        if ((eVar.f3284d & 1) == 0) {
            eVar.f3284d = 1;
            List list = this.f3272u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((d) this.f3272u.get(size)).a(view);
                }
            }
            X(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    void l(View view, float f10) {
        List list = this.f3272u;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((d) this.f3272u.get(size)).d(view, f10);
            }
        }
    }

    View n(int i10) {
        int b10 = o.b(i10, k0.E(this)) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((t(childAt) & 7) == b10) {
                return childAt;
            }
        }
        return null;
    }

    View o() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((e) childAt.getLayoutParams()).f3284d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3264m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3264m = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.D || this.f3275x == null) {
            return;
        }
        Object obj = this.C;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f3275x.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f3275x.draw(canvas);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        if (r0 != 3) goto L13;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View t10;
        int actionMasked = motionEvent.getActionMasked();
        boolean N2 = this.f3258g.N(motionEvent) | this.f3259h.N(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f3258g.d(3)) {
                        this.f3260i.c();
                        this.f3261j.c();
                    }
                }
                z10 = false;
            }
            i(true);
            this.f3269r = false;
            this.f3270s = false;
            z10 = false;
        } else {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f3273v = x10;
            this.f3274w = y10;
            z10 = this.f3256e > 0.0f && (t10 = this.f3258g.t((int) x10, (int) y10)) != null && B(t10);
            this.f3269r = false;
            this.f3270s = false;
        }
        return N2 || z10 || y() || this.f3270s;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !z()) {
            return super.onKeyDown(i10, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        View p10 = p();
        if (p10 != null && r(p10) == 0) {
            h();
        }
        return p10 != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        float f10;
        int i14;
        int measuredHeight;
        int i15;
        int i16;
        this.f3263l = true;
        int i17 = i12 - i10;
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (B(childAt)) {
                    int i19 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
                    childAt.layout(i19, ((ViewGroup.MarginLayoutParams) eVar).topMargin, childAt.getMeasuredWidth() + i19, ((ViewGroup.MarginLayoutParams) eVar).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    if (c(childAt, 3)) {
                        float f11 = measuredWidth;
                        i14 = (-measuredWidth) + ((int) (eVar.f3282b * f11));
                        f10 = (measuredWidth + i14) / f11;
                    } else {
                        float f12 = measuredWidth;
                        f10 = (i17 - r11) / f12;
                        i14 = i17 - ((int) (eVar.f3282b * f12));
                    }
                    boolean z11 = f10 != eVar.f3282b;
                    int i20 = eVar.f3281a & 112;
                    if (i20 != 16) {
                        if (i20 != 80) {
                            measuredHeight = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                            i15 = measuredWidth + i14;
                            i16 = measuredHeight2 + measuredHeight;
                        } else {
                            int i21 = i13 - i11;
                            measuredHeight = (i21 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - childAt.getMeasuredHeight();
                            i15 = measuredWidth + i14;
                            i16 = i21 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                        }
                        childAt.layout(i14, measuredHeight, i15, i16);
                    } else {
                        int i22 = i13 - i11;
                        int i23 = (i22 - measuredHeight2) / 2;
                        int i24 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                        if (i23 < i24) {
                            i23 = i24;
                        } else {
                            int i25 = i23 + measuredHeight2;
                            int i26 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                            if (i25 > i22 - i26) {
                                i23 = (i22 - i26) - measuredHeight2;
                            }
                        }
                        childAt.layout(i14, i23, measuredWidth + i14, measuredHeight2 + i23);
                    }
                    if (z11) {
                        W(childAt, f10);
                    }
                    int i27 = eVar.f3282b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i27) {
                        childAt.setVisibility(i27);
                    }
                }
            }
        }
        this.f3263l = false;
        this.f3264m = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = HttpStatusCodes.STATUS_CODE_MULTIPLE_CHOICES;
            }
            if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                size2 = HttpStatusCodes.STATUS_CODE_MULTIPLE_CHOICES;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z10 = this.C != null && k0.B(this);
        int E = k0.E(this);
        int childCount = getChildCount();
        boolean z11 = false;
        boolean z12 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (z10) {
                    int b10 = o.b(eVar.f3281a, E);
                    boolean B = k0.B(childAt);
                    WindowInsets windowInsets = (WindowInsets) this.C;
                    if (B) {
                        if (b10 == 3) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
                        } else if (b10 == 5) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsets);
                    } else {
                        if (b10 == 3) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
                        } else if (b10 == 5) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) eVar).leftMargin = windowInsets.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) eVar).topMargin = windowInsets.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) eVar).rightMargin = windowInsets.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = windowInsets.getSystemWindowInsetBottom();
                    }
                }
                if (B(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) eVar).leftMargin) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) eVar).topMargin) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, Ints.MAX_POWER_OF_TWO));
                } else {
                    if (!E(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i12 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (O) {
                        float y10 = k0.y(childAt);
                        float f10 = this.f3253b;
                        if (y10 != f10) {
                            k0.A0(childAt, f10);
                        }
                    }
                    int t10 = t(childAt) & 7;
                    boolean z13 = t10 == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + w(t10) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f3254c + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin, ((ViewGroup.MarginLayoutParams) eVar).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, ((ViewGroup.MarginLayoutParams) eVar).height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View n10;
        if (!(parcelable instanceof f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.getSuperState());
        int i10 = fVar.f3285a;
        if (i10 != 0 && (n10 = n(i10)) != null) {
            M(n10);
        }
        int i11 = fVar.f3286b;
        if (i11 != 3) {
            T(i11, 3);
        }
        int i12 = fVar.f3287c;
        if (i12 != 3) {
            T(i12, 5);
        }
        int i13 = fVar.f3288d;
        if (i13 != 3) {
            T(i13, 8388611);
        }
        int i14 = fVar.f3289e;
        if (i14 != 3) {
            T(i14, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        R();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            e eVar = (e) getChildAt(i10).getLayoutParams();
            int i11 = eVar.f3284d;
            boolean z10 = i11 == 1;
            boolean z11 = i11 == 2;
            if (z10 || z11) {
                fVar.f3285a = eVar.f3281a;
                break;
            }
        }
        fVar.f3286b = this.f3265n;
        fVar.f3287c = this.f3266o;
        fVar.f3288d = this.f3267p;
        fVar.f3289e = this.f3268q;
        return fVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View o10;
        this.f3258g.E(motionEvent);
        this.f3259h.E(motionEvent);
        int action = motionEvent.getAction() & j3.f23711c;
        if (action != 0) {
            if (action == 1) {
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                View t10 = this.f3258g.t((int) x10, (int) y10);
                if (t10 != null && B(t10)) {
                    float f10 = x10 - this.f3273v;
                    float f11 = y10 - this.f3274w;
                    int y11 = this.f3258g.y();
                    if ((f10 * f10) + (f11 * f11) < y11 * y11 && (o10 = o()) != null && r(o10) != 2) {
                        z10 = false;
                        i(z10);
                        this.f3269r = false;
                    }
                }
                z10 = true;
                i(z10);
                this.f3269r = false;
            } else if (action == 3) {
                i(true);
            }
            return true;
        }
        float x11 = motionEvent.getX();
        float y12 = motionEvent.getY();
        this.f3273v = x11;
        this.f3274w = y12;
        this.f3269r = false;
        this.f3270s = false;
        return true;
    }

    View p() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (E(childAt) && G(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public int q(int i10) {
        int E = k0.E(this);
        if (i10 == 3) {
            int i11 = this.f3265n;
            if (i11 != 3) {
                return i11;
            }
            int i12 = E == 0 ? this.f3267p : this.f3268q;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i10 == 5) {
            int i13 = this.f3266o;
            if (i13 != 3) {
                return i13;
            }
            int i14 = E == 0 ? this.f3268q : this.f3267p;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        }
        if (i10 == 8388611) {
            int i15 = this.f3267p;
            if (i15 != 3) {
                return i15;
            }
            int i16 = E == 0 ? this.f3265n : this.f3266o;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i10 != 8388613) {
            return 0;
        }
        int i17 = this.f3268q;
        if (i17 != 3) {
            return i17;
        }
        int i18 = E == 0 ? this.f3266o : this.f3265n;
        if (i18 != 3) {
            return i18;
        }
        return 0;
    }

    public int r(View view) {
        if (E(view)) {
            return q(((e) view.getLayoutParams()).f3281a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        this.f3269r = z10;
        if (z10) {
            i(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f3263l) {
            return;
        }
        super.requestLayout();
    }

    public CharSequence s(int i10) {
        int b10 = o.b(i10, k0.E(this));
        if (b10 == 3) {
            return this.A;
        }
        if (b10 == 5) {
            return this.B;
        }
        return null;
    }

    public void setDrawerElevation(float f10) {
        this.f3253b = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (E(childAt)) {
                k0.A0(childAt, this.f3253b);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(d dVar) {
        d dVar2 = this.f3271t;
        if (dVar2 != null) {
            O(dVar2);
        }
        if (dVar != null) {
            a(dVar);
        }
        this.f3271t = dVar;
    }

    public void setDrawerLockMode(int i10) {
        T(i10, 3);
        T(i10, 5);
    }

    public void setScrimColor(int i10) {
        this.f3255d = i10;
        invalidate();
    }

    public void setStatusBarBackground(int i10) {
        this.f3275x = i10 != 0 ? androidx.core.content.a.getDrawable(getContext(), i10) : null;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i10) {
        this.f3275x = new ColorDrawable(i10);
        invalidate();
    }

    int t(View view) {
        return o.b(((e) view.getLayoutParams()).f3281a, k0.E(this));
    }

    float u(View view) {
        return ((e) view.getLayoutParams()).f3282b;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3252a = new c();
        this.f3255d = -1728053248;
        this.f3257f = new Paint();
        this.f3264m = true;
        this.f3265n = 3;
        this.f3266o = 3;
        this.f3267p = 3;
        this.f3268q = 3;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.f3254c = (int) ((64.0f * f10) + 0.5f);
        float f11 = 400.0f * f10;
        g gVar = new g(3);
        this.f3260i = gVar;
        g gVar2 = new g(5);
        this.f3261j = gVar2;
        androidx.customview.widget.c n10 = androidx.customview.widget.c.n(this, 1.0f, gVar);
        this.f3258g = n10;
        n10.K(1);
        n10.L(f11);
        gVar.d(n10);
        androidx.customview.widget.c n11 = androidx.customview.widget.c.n(this, 1.0f, gVar2);
        this.f3259h = n11;
        n11.K(2);
        n11.L(f11);
        gVar2.d(n11);
        setFocusableInTouchMode(true);
        k0.D0(this, 1);
        k0.s0(this, new b());
        setMotionEventSplittingEnabled(false);
        if (k0.B(this)) {
            setOnApplyWindowInsetsListener(new a());
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(L);
            try {
                this.f3275x = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f3253b = f10 * 10.0f;
        this.I = new ArrayList();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e ? new e((e) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f3275x = drawable;
        invalidate();
    }
}
