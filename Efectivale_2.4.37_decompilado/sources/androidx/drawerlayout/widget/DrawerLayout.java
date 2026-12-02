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
import android.os.Build;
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
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.accessibility.p;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.Openable;
import java.util.ArrayList;
import java.util.List;
import r.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup implements Openable {
    private static final int[] O = {R.attr.colorPrimaryDark};
    static final int[] P = {R.attr.layout_gravity};
    static final boolean Q;
    private static final boolean R;
    private static boolean S;
    private Drawable A;
    private Drawable B;
    private CharSequence C;
    private CharSequence D;
    private Object E;
    private boolean F;
    private Drawable G;
    private Drawable H;
    private Drawable I;
    private Drawable J;
    private final ArrayList K;
    private Rect L;
    private Matrix M;
    private final AccessibilityViewCommand N;

    /* renamed from: b, reason: collision with root package name */
    private final d f3156b;

    /* renamed from: e, reason: collision with root package name */
    private float f3157e;

    /* renamed from: f, reason: collision with root package name */
    private int f3158f;

    /* renamed from: g, reason: collision with root package name */
    private int f3159g;

    /* renamed from: h, reason: collision with root package name */
    private float f3160h;

    /* renamed from: i, reason: collision with root package name */
    private Paint f3161i;

    /* renamed from: j, reason: collision with root package name */
    private final r.a f3162j;

    /* renamed from: k, reason: collision with root package name */
    private final r.a f3163k;

    /* renamed from: l, reason: collision with root package name */
    private final g f3164l;

    /* renamed from: m, reason: collision with root package name */
    private final g f3165m;

    /* renamed from: n, reason: collision with root package name */
    private int f3166n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f3167o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f3168p;

    /* renamed from: q, reason: collision with root package name */
    private int f3169q;

    /* renamed from: r, reason: collision with root package name */
    private int f3170r;

    /* renamed from: s, reason: collision with root package name */
    private int f3171s;

    /* renamed from: t, reason: collision with root package name */
    private int f3172t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f3173u;

    /* renamed from: v, reason: collision with root package name */
    private DrawerListener f3174v;

    /* renamed from: w, reason: collision with root package name */
    private List f3175w;

    /* renamed from: x, reason: collision with root package name */
    private float f3176x;

    /* renamed from: y, reason: collision with root package name */
    private float f3177y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f3178z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface DrawerListener {
        void onDrawerClosed(View view);

        void onDrawerOpened(View view);

        void onDrawerSlide(View view, float f6);

        void onDrawerStateChanged(int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements AccessibilityViewCommand {
        a() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public boolean a(View view, AccessibilityViewCommand.a aVar) {
            if (DrawerLayout.this.D(view) && DrawerLayout.this.r(view) != 2) {
                DrawerLayout.this.f(view);
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements View.OnApplyWindowInsetsListener {
        b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            boolean z6;
            DrawerLayout drawerLayout = (DrawerLayout) view;
            if (windowInsets.getSystemWindowInsetTop() > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            drawerLayout.R(windowInsets, z6);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c extends androidx.core.view.a {

        /* renamed from: d, reason: collision with root package name */
        private final Rect f3186d = new Rect();

        c() {
        }

        private void n(p pVar, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (DrawerLayout.A(childAt)) {
                    pVar.c(childAt);
                }
            }
        }

        private void o(p pVar, p pVar2) {
            Rect rect = this.f3186d;
            pVar2.n(rect);
            pVar.Y(rect);
            pVar.B0(pVar2.N());
            pVar.o0(pVar2.u());
            pVar.b0(pVar2.p());
            pVar.f0(pVar2.r());
            pVar.g0(pVar2.F());
            pVar.j0(pVar2.H());
            pVar.V(pVar2.B());
            pVar.u0(pVar2.L());
            pVar.a(pVar2.k());
        }

        @Override // androidx.core.view.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 32) {
                List<CharSequence> text = accessibilityEvent.getText();
                View p6 = DrawerLayout.this.p();
                if (p6 != null) {
                    CharSequence s6 = DrawerLayout.this.s(DrawerLayout.this.t(p6));
                    if (s6 != null) {
                        text.add(s6);
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return super.a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.a
        public void g(View view, p pVar) {
            if (DrawerLayout.Q) {
                super.g(view, pVar);
            } else {
                p Q = p.Q(pVar);
                super.g(view, Q);
                pVar.w0(view);
                Object H = ViewCompat.H(view);
                if (H instanceof View) {
                    pVar.q0((View) H);
                }
                o(pVar, Q);
                Q.S();
                n(pVar, (ViewGroup) view);
            }
            pVar.b0("androidx.drawerlayout.widget.DrawerLayout");
            pVar.i0(false);
            pVar.j0(false);
            pVar.T(p.a.f2990e);
            pVar.T(p.a.f2991f);
        }

        @Override // androidx.core.view.a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (!DrawerLayout.Q && !DrawerLayout.A(view)) {
                return false;
            }
            return super.i(viewGroup, view, accessibilityEvent);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class d extends androidx.core.view.a {
        d() {
        }

        @Override // androidx.core.view.a
        public void g(View view, p pVar) {
            super.g(view, pVar);
            if (!DrawerLayout.A(view)) {
                pVar.q0(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class g extends a.c {

        /* renamed from: a, reason: collision with root package name */
        private final int f3192a;

        /* renamed from: b, reason: collision with root package name */
        private r.a f3193b;

        /* renamed from: c, reason: collision with root package name */
        private final Runnable f3194c = new a();

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.b();
            }
        }

        g(int i6) {
            this.f3192a = i6;
        }

        private void a() {
            int i6 = 3;
            if (this.f3192a == 3) {
                i6 = 5;
            }
            View n6 = DrawerLayout.this.n(i6);
            if (n6 != null) {
                DrawerLayout.this.f(n6);
            }
        }

        void b() {
            boolean z6;
            View n6;
            int width;
            int x6 = this.f3193b.x();
            int i6 = 0;
            if (this.f3192a == 3) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                n6 = DrawerLayout.this.n(3);
                if (n6 != null) {
                    i6 = -n6.getWidth();
                }
                width = i6 + x6;
            } else {
                n6 = DrawerLayout.this.n(5);
                width = DrawerLayout.this.getWidth() - x6;
            }
            if (n6 != null) {
                if (((z6 && n6.getLeft() < width) || (!z6 && n6.getLeft() > width)) && DrawerLayout.this.r(n6) == 0) {
                    e eVar = (e) n6.getLayoutParams();
                    this.f3193b.Q(n6, width, n6.getTop());
                    eVar.f3190c = true;
                    DrawerLayout.this.invalidate();
                    a();
                    DrawerLayout.this.b();
                }
            }
        }

        public void c() {
            DrawerLayout.this.removeCallbacks(this.f3194c);
        }

        @Override // r.a.c
        public int clampViewPositionHorizontal(View view, int i6, int i7) {
            if (DrawerLayout.this.c(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i6, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i6, width));
        }

        @Override // r.a.c
        public int clampViewPositionVertical(View view, int i6, int i7) {
            return view.getTop();
        }

        public void d(r.a aVar) {
            this.f3193b = aVar;
        }

        @Override // r.a.c
        public int getViewHorizontalDragRange(View view) {
            if (DrawerLayout.this.E(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // r.a.c
        public void onEdgeDragStarted(int i6, int i7) {
            View n6;
            if ((i6 & 1) == 1) {
                n6 = DrawerLayout.this.n(3);
            } else {
                n6 = DrawerLayout.this.n(5);
            }
            if (n6 != null && DrawerLayout.this.r(n6) == 0) {
                this.f3193b.b(n6, i7);
            }
        }

        @Override // r.a.c
        public boolean onEdgeLock(int i6) {
            return false;
        }

        @Override // r.a.c
        public void onEdgeTouched(int i6, int i7) {
            DrawerLayout.this.postDelayed(this.f3194c, 160L);
        }

        @Override // r.a.c
        public void onViewCaptured(View view, int i6) {
            ((e) view.getLayoutParams()).f3190c = false;
            a();
        }

        @Override // r.a.c
        public void onViewDragStateChanged(int i6) {
            DrawerLayout.this.W(i6, this.f3193b.v());
        }

        @Override // r.a.c
        public void onViewPositionChanged(View view, int i6, int i7, int i8, int i9) {
            float width;
            int i10;
            int width2 = view.getWidth();
            if (DrawerLayout.this.c(view, 3)) {
                width = i6 + width2;
            } else {
                width = DrawerLayout.this.getWidth() - i6;
            }
            float f6 = width / width2;
            DrawerLayout.this.T(view, f6);
            if (f6 == 0.0f) {
                i10 = 4;
            } else {
                i10 = 0;
            }
            view.setVisibility(i10);
            DrawerLayout.this.invalidate();
        }

        @Override // r.a.c
        public void onViewReleased(View view, float f6, float f7) {
            int i6;
            float u6 = DrawerLayout.this.u(view);
            int width = view.getWidth();
            if (DrawerLayout.this.c(view, 3)) {
                if (f6 <= 0.0f && (f6 != 0.0f || u6 <= 0.5f)) {
                    i6 = -width;
                } else {
                    i6 = 0;
                }
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f6 < 0.0f || (f6 == 0.0f && u6 > 0.5f)) {
                    width2 -= width;
                }
                i6 = width2;
            }
            this.f3193b.O(i6, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // r.a.c
        public boolean tryCaptureView(View view, int i6) {
            if (DrawerLayout.this.E(view) && DrawerLayout.this.c(view, this.f3192a) && DrawerLayout.this.r(view) == 0) {
                return true;
            }
            return false;
        }
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        boolean z6 = true;
        Q = true;
        R = true;
        if (i6 < 29) {
            z6 = false;
        }
        S = z6;
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, s.a.f14543a);
    }

    static boolean A(View view) {
        if (ViewCompat.z(view) != 4 && ViewCompat.z(view) != 2) {
            return true;
        }
        return false;
    }

    private boolean G(float f6, float f7, View view) {
        if (this.L == null) {
            this.L = new Rect();
        }
        view.getHitRect(this.L);
        return this.L.contains((int) f6, (int) f7);
    }

    private void H(Drawable drawable, int i6) {
        if (drawable != null && androidx.core.graphics.drawable.a.h(drawable)) {
            androidx.core.graphics.drawable.a.m(drawable, i6);
        }
    }

    private Drawable O() {
        int B = ViewCompat.B(this);
        if (B == 0) {
            Drawable drawable = this.G;
            if (drawable != null) {
                H(drawable, B);
                return this.G;
            }
        } else {
            Drawable drawable2 = this.H;
            if (drawable2 != null) {
                H(drawable2, B);
                return this.H;
            }
        }
        return this.I;
    }

    private Drawable P() {
        int B = ViewCompat.B(this);
        if (B == 0) {
            Drawable drawable = this.H;
            if (drawable != null) {
                H(drawable, B);
                return this.H;
            }
        } else {
            Drawable drawable2 = this.G;
            if (drawable2 != null) {
                H(drawable2, B);
                return this.G;
            }
        }
        return this.J;
    }

    private void Q() {
        if (R) {
            return;
        }
        this.A = O();
        this.B = P();
    }

    private void U(View view) {
        p.a aVar = p.a.f3010y;
        ViewCompat.j0(view, aVar.b());
        if (D(view) && r(view) != 2) {
            ViewCompat.l0(view, aVar, null, this.N);
        }
    }

    private void V(View view, boolean z6) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((!z6 && !E(childAt)) || (z6 && childAt == view)) {
                ViewCompat.z0(childAt, 1);
            } else {
                ViewCompat.z0(childAt, 4);
            }
        }
    }

    private boolean m(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent v6 = v(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(v6);
            v6.recycle();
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
            if (this.M == null) {
                this.M = new Matrix();
            }
            matrix.invert(this.M);
            obtain.transform(this.M);
        }
        return obtain;
    }

    static String w(int i6) {
        if ((i6 & 3) == 3) {
            return "LEFT";
        }
        if ((i6 & 5) == 5) {
            return "RIGHT";
        }
        return Integer.toHexString(i6);
    }

    private static boolean x(View view) {
        Drawable background = view.getBackground();
        if (background == null || background.getOpacity() != -1) {
            return false;
        }
        return true;
    }

    private boolean y() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (((e) getChildAt(i6).getLayoutParams()).f3190c) {
                return true;
            }
        }
        return false;
    }

    private boolean z() {
        if (p() != null) {
            return true;
        }
        return false;
    }

    boolean B(View view) {
        if (((e) view.getLayoutParams()).f3188a == 0) {
            return true;
        }
        return false;
    }

    public boolean C(int i6) {
        View n6 = n(i6);
        if (n6 != null) {
            return D(n6);
        }
        return false;
    }

    public boolean D(View view) {
        if (E(view)) {
            if ((((e) view.getLayoutParams()).f3191d & 1) == 1) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    boolean E(View view) {
        int b7 = androidx.core.view.e.b(((e) view.getLayoutParams()).f3188a, ViewCompat.B(view));
        if ((b7 & 3) != 0 || (b7 & 5) != 0) {
            return true;
        }
        return false;
    }

    public boolean F(View view) {
        if (E(view)) {
            if (((e) view.getLayoutParams()).f3189b > 0.0f) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    void I(View view, float f6) {
        float u6 = u(view);
        float width = view.getWidth();
        int i6 = ((int) (width * f6)) - ((int) (u6 * width));
        if (!c(view, 3)) {
            i6 = -i6;
        }
        view.offsetLeftAndRight(i6);
        T(view, f6);
    }

    public void J(int i6) {
        K(i6, true);
    }

    public void K(int i6, boolean z6) {
        View n6 = n(i6);
        if (n6 != null) {
            M(n6, z6);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + w(i6));
    }

    public void L(View view) {
        M(view, true);
    }

    public void M(View view, boolean z6) {
        if (E(view)) {
            e eVar = (e) view.getLayoutParams();
            if (this.f3168p) {
                eVar.f3189b = 1.0f;
                eVar.f3191d = 1;
                V(view, true);
                U(view);
            } else if (z6) {
                eVar.f3191d |= 2;
                if (c(view, 3)) {
                    this.f3162j.Q(view, 0, view.getTop());
                } else {
                    this.f3163k.Q(view, getWidth() - view.getWidth(), view.getTop());
                }
            } else {
                I(view, 1.0f);
                W(0, view);
                view.setVisibility(0);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    public void N(DrawerListener drawerListener) {
        List list;
        if (drawerListener == null || (list = this.f3175w) == null) {
            return;
        }
        list.remove(drawerListener);
    }

    public void R(Object obj, boolean z6) {
        boolean z7;
        this.E = obj;
        this.F = z6;
        if (!z6 && getBackground() == null) {
            z7 = true;
        } else {
            z7 = false;
        }
        setWillNotDraw(z7);
        requestLayout();
    }

    public void S(int i6, int i7) {
        View n6;
        r.a aVar;
        int b7 = androidx.core.view.e.b(i7, ViewCompat.B(this));
        if (i7 != 3) {
            if (i7 != 5) {
                if (i7 != 8388611) {
                    if (i7 == 8388613) {
                        this.f3172t = i6;
                    }
                } else {
                    this.f3171s = i6;
                }
            } else {
                this.f3170r = i6;
            }
        } else {
            this.f3169q = i6;
        }
        if (i6 != 0) {
            if (b7 == 3) {
                aVar = this.f3162j;
            } else {
                aVar = this.f3163k;
            }
            aVar.a();
        }
        if (i6 != 1) {
            if (i6 == 2 && (n6 = n(b7)) != null) {
                L(n6);
                return;
            }
            return;
        }
        View n7 = n(b7);
        if (n7 != null) {
            f(n7);
        }
    }

    void T(View view, float f6) {
        e eVar = (e) view.getLayoutParams();
        if (f6 == eVar.f3189b) {
            return;
        }
        eVar.f3189b = f6;
        l(view, f6);
    }

    void W(int i6, View view) {
        int i7;
        int A = this.f3162j.A();
        int A2 = this.f3163k.A();
        if (A != 1 && A2 != 1) {
            i7 = 2;
            if (A != 2 && A2 != 2) {
                i7 = 0;
            }
        } else {
            i7 = 1;
        }
        if (view != null && i6 == 0) {
            float f6 = ((e) view.getLayoutParams()).f3189b;
            if (f6 == 0.0f) {
                j(view);
            } else if (f6 == 1.0f) {
                k(view);
            }
        }
        if (i7 != this.f3166n) {
            this.f3166n = i7;
            List list = this.f3175w;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((DrawerListener) this.f3175w.get(size)).onDrawerStateChanged(i7);
                }
            }
        }
    }

    public void a(DrawerListener drawerListener) {
        if (drawerListener == null) {
            return;
        }
        if (this.f3175w == null) {
            this.f3175w = new ArrayList();
        }
        this.f3175w.add(drawerListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i6, int i7) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z6 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (E(childAt)) {
                if (D(childAt)) {
                    childAt.addFocusables(arrayList, i6, i7);
                    z6 = true;
                }
            } else {
                this.K.add(childAt);
            }
        }
        if (!z6) {
            int size = this.K.size();
            for (int i9 = 0; i9 < size; i9++) {
                View view = (View) this.K.get(i9);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i6, i7);
                }
            }
        }
        this.K.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        if (o() == null && !E(view)) {
            ViewCompat.z0(view, 1);
        } else {
            ViewCompat.z0(view, 4);
        }
        if (!Q) {
            ViewCompat.p0(view, this.f3156b);
        }
    }

    void b() {
        if (!this.f3173u) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                getChildAt(i6).dispatchTouchEvent(obtain);
            }
            obtain.recycle();
            this.f3173u = true;
        }
    }

    boolean c(View view, int i6) {
        if ((t(view) & i6) == i6) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof e) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f6 = 0.0f;
        for (int i6 = 0; i6 < childCount; i6++) {
            f6 = Math.max(f6, ((e) getChildAt(i6).getLayoutParams()).f3189b);
        }
        this.f3160h = f6;
        boolean m6 = this.f3162j.m(true);
        boolean m7 = this.f3163k.m(true);
        if (!m6 && !m7) {
            return;
        }
        ViewCompat.g0(this);
    }

    public void d(int i6) {
        e(i6, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() != 10 && this.f3160h > 0.0f) {
            int childCount = getChildCount();
            if (childCount != 0) {
                float x6 = motionEvent.getX();
                float y6 = motionEvent.getY();
                for (int i6 = childCount - 1; i6 >= 0; i6--) {
                    View childAt = getChildAt(i6);
                    if (G(x6, y6, childAt) && !B(childAt) && m(motionEvent, childAt)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j6) {
        int height = getHeight();
        boolean B = B(view);
        int width = getWidth();
        int save = canvas.save();
        int i6 = 0;
        if (B) {
            int childCount = getChildCount();
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                if (childAt != view && childAt.getVisibility() == 0 && x(childAt) && E(childAt) && childAt.getHeight() >= height) {
                    if (c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i7) {
                            i7 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i7, 0, width, getHeight());
            i6 = i7;
        }
        boolean drawChild = super.drawChild(canvas, view, j6);
        canvas.restoreToCount(save);
        float f6 = this.f3160h;
        if (f6 > 0.0f && B) {
            this.f3161i.setColor((this.f3159g & 16777215) | (((int) ((((-16777216) & r14) >>> 24) * f6)) << 24));
            canvas.drawRect(i6, 0.0f, width, getHeight(), this.f3161i);
            return drawChild;
        }
        if (this.A != null && c(view, 3)) {
            int intrinsicWidth = this.A.getIntrinsicWidth();
            int right2 = view.getRight();
            float max = Math.max(0.0f, Math.min(right2 / this.f3162j.x(), 1.0f));
            this.A.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.A.setAlpha((int) (max * 255.0f));
            this.A.draw(canvas);
            return drawChild;
        }
        if (this.B != null && c(view, 5)) {
            int intrinsicWidth2 = this.B.getIntrinsicWidth();
            int left2 = view.getLeft();
            float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f3163k.x(), 1.0f));
            this.B.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.B.setAlpha((int) (max2 * 255.0f));
            this.B.draw(canvas);
        }
        return drawChild;
    }

    public void e(int i6, boolean z6) {
        View n6 = n(i6);
        if (n6 != null) {
            g(n6, z6);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + w(i6));
    }

    public void f(View view) {
        g(view, true);
    }

    public void g(View view, boolean z6) {
        if (E(view)) {
            e eVar = (e) view.getLayoutParams();
            if (this.f3168p) {
                eVar.f3189b = 0.0f;
                eVar.f3191d = 0;
            } else if (z6) {
                eVar.f3191d |= 4;
                if (c(view, 3)) {
                    this.f3162j.Q(view, -view.getWidth(), view.getTop());
                } else {
                    this.f3163k.Q(view, getWidth(), view.getTop());
                }
            } else {
                I(view, 0.0f);
                W(0, view);
                view.setVisibility(4);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            return new e((e) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new e((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new e(layoutParams);
    }

    public float getDrawerElevation() {
        if (R) {
            return this.f3157e;
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getStatusBarBackgroundDrawable() {
        return this.f3178z;
    }

    public void h() {
        i(false);
    }

    void i(boolean z6) {
        boolean Q2;
        int childCount = getChildCount();
        boolean z7 = false;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            e eVar = (e) childAt.getLayoutParams();
            if (E(childAt) && (!z6 || eVar.f3190c)) {
                int width = childAt.getWidth();
                if (c(childAt, 3)) {
                    Q2 = this.f3162j.Q(childAt, -width, childAt.getTop());
                } else {
                    Q2 = this.f3163k.Q(childAt, getWidth(), childAt.getTop());
                }
                z7 |= Q2;
                eVar.f3190c = false;
            }
        }
        this.f3164l.c();
        this.f3165m.c();
        if (z7) {
            invalidate();
        }
    }

    void j(View view) {
        View rootView;
        e eVar = (e) view.getLayoutParams();
        if ((eVar.f3191d & 1) == 1) {
            eVar.f3191d = 0;
            List list = this.f3175w;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((DrawerListener) this.f3175w.get(size)).onDrawerClosed(view);
                }
            }
            V(view, false);
            U(view);
            if (hasWindowFocus() && (rootView = getRootView()) != null) {
                rootView.sendAccessibilityEvent(32);
            }
        }
    }

    void k(View view) {
        e eVar = (e) view.getLayoutParams();
        if ((eVar.f3191d & 1) == 0) {
            eVar.f3191d = 1;
            List list = this.f3175w;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((DrawerListener) this.f3175w.get(size)).onDrawerOpened(view);
                }
            }
            V(view, true);
            U(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    void l(View view, float f6) {
        List list = this.f3175w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((DrawerListener) this.f3175w.get(size)).onDrawerSlide(view, f6);
            }
        }
    }

    View n(int i6) {
        int b7 = androidx.core.view.e.b(i6, ViewCompat.B(this)) & 7;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if ((t(childAt) & 7) == b7) {
                return childAt;
            }
        }
        return null;
    }

    View o() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((((e) childAt.getLayoutParams()).f3191d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3168p = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3168p = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i6;
        super.onDraw(canvas);
        if (this.F && this.f3178z != null) {
            Object obj = this.E;
            if (obj != null) {
                i6 = ((WindowInsets) obj).getSystemWindowInsetTop();
            } else {
                i6 = 0;
            }
            if (i6 > 0) {
                this.f3178z.setBounds(0, 0, getWidth(), i6);
                this.f3178z.draw(canvas);
            }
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
        boolean z6;
        View t6;
        int actionMasked = motionEvent.getActionMasked();
        boolean P2 = this.f3162j.P(motionEvent) | this.f3163k.P(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f3162j.d(3)) {
                        this.f3164l.c();
                        this.f3165m.c();
                    }
                }
                z6 = false;
            }
            i(true);
            this.f3173u = false;
            z6 = false;
        } else {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            this.f3176x = x6;
            this.f3177y = y6;
            if (this.f3160h > 0.0f && (t6 = this.f3162j.t((int) x6, (int) y6)) != null && B(t6)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f3173u = false;
        }
        if (P2 || z6 || y() || this.f3173u) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (i6 == 4 && z()) {
            keyEvent.startTracking();
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        if (i6 == 4) {
            View p6 = p();
            if (p6 != null && r(p6) == 0) {
                h();
            }
            if (p6 != null) {
                return true;
            }
            return false;
        }
        return super.onKeyUp(i6, keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        WindowInsets rootWindowInsets;
        float f6;
        int i10;
        boolean z7;
        int i11;
        boolean z8 = true;
        this.f3167o = true;
        int i12 = i8 - i6;
        int childCount = getChildCount();
        int i13 = 0;
        while (i13 < childCount) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (B(childAt)) {
                    int i14 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
                    childAt.layout(i14, ((ViewGroup.MarginLayoutParams) eVar).topMargin, childAt.getMeasuredWidth() + i14, ((ViewGroup.MarginLayoutParams) eVar).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (c(childAt, 3)) {
                        float f7 = measuredWidth;
                        i10 = (-measuredWidth) + ((int) (eVar.f3189b * f7));
                        f6 = (measuredWidth + i10) / f7;
                    } else {
                        float f8 = measuredWidth;
                        f6 = (i12 - r11) / f8;
                        i10 = i12 - ((int) (eVar.f3189b * f8));
                    }
                    if (f6 != eVar.f3189b) {
                        z7 = z8;
                    } else {
                        z7 = false;
                    }
                    int i15 = eVar.f3188a & 112;
                    if (i15 != 16) {
                        if (i15 != 80) {
                            int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                            childAt.layout(i10, i16, measuredWidth + i10, measuredHeight + i16);
                        } else {
                            int i17 = i9 - i7;
                            childAt.layout(i10, (i17 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i10, i17 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                        }
                    } else {
                        int i18 = i9 - i7;
                        int i19 = (i18 - measuredHeight) / 2;
                        int i20 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                        if (i19 < i20) {
                            i19 = i20;
                        } else {
                            int i21 = i19 + measuredHeight;
                            int i22 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                            if (i21 > i18 - i22) {
                                i19 = (i18 - i22) - measuredHeight;
                            }
                        }
                        childAt.layout(i10, i19, measuredWidth + i10, measuredHeight + i19);
                    }
                    if (z7) {
                        T(childAt, f6);
                    }
                    if (eVar.f3189b > 0.0f) {
                        i11 = 0;
                    } else {
                        i11 = 4;
                    }
                    if (childAt.getVisibility() != i11) {
                        childAt.setVisibility(i11);
                    }
                }
            }
            i13++;
            z8 = true;
        }
        if (S && (rootWindowInsets = getRootWindowInsets()) != null) {
            androidx.core.graphics.f i23 = WindowInsetsCompat.x(rootWindowInsets).i();
            r.a aVar = this.f3162j;
            aVar.L(Math.max(aVar.w(), i23.f2749a));
            r.a aVar2 = this.f3163k;
            aVar2.L(Math.max(aVar2.w(), i23.f2751c));
        }
        this.f3167o = false;
        this.f3168p = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        boolean z6;
        boolean z7;
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (isInEditMode()) {
                if (mode == 0) {
                    size = 300;
                }
                if (mode2 == 0) {
                    size2 = 300;
                }
            } else {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
        }
        setMeasuredDimension(size, size2);
        if (this.E != null && ViewCompat.y(this)) {
            z6 = true;
        } else {
            z6 = false;
        }
        int B = ViewCompat.B(this);
        int childCount = getChildCount();
        boolean z8 = false;
        boolean z9 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (z6) {
                    int b7 = androidx.core.view.e.b(eVar.f3188a, B);
                    if (ViewCompat.y(childAt)) {
                        WindowInsets windowInsets = (WindowInsets) this.E;
                        if (b7 == 3) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
                        } else if (b7 == 5) {
                            windowInsets = windowInsets.replaceSystemWindowInsets(0, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsets);
                    } else {
                        WindowInsets windowInsets2 = (WindowInsets) this.E;
                        if (b7 == 3) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), 0, windowInsets2.getSystemWindowInsetBottom());
                        } else if (b7 == 5) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(0, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) eVar).leftMargin = windowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) eVar).topMargin = windowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) eVar).rightMargin = windowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (B(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) eVar).leftMargin) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) eVar).topMargin) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, 1073741824));
                } else if (E(childAt)) {
                    if (R) {
                        float w6 = ViewCompat.w(childAt);
                        float f6 = this.f3157e;
                        if (w6 != f6) {
                            ViewCompat.x0(childAt, f6);
                        }
                    }
                    int t6 = t(childAt) & 7;
                    if (t6 == 3) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if ((z7 && z8) || (!z7 && z9)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + w(t6) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z7) {
                        z8 = true;
                    } else {
                        z9 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i6, this.f3158f + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin, ((ViewGroup.MarginLayoutParams) eVar).width), ViewGroup.getChildMeasureSpec(i7, ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, ((ViewGroup.MarginLayoutParams) eVar).height));
                } else {
                    throw new IllegalStateException("Child " + childAt + " at index " + i8 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View n6;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        int i6 = savedState.f3179f;
        if (i6 != 0 && (n6 = n(i6)) != null) {
            L(n6);
        }
        int i7 = savedState.f3180g;
        if (i7 != 3) {
            S(i7, 3);
        }
        int i8 = savedState.f3181h;
        if (i8 != 3) {
            S(i8, 5);
        }
        int i9 = savedState.f3182i;
        if (i9 != 3) {
            S(i9, 8388611);
        }
        int i10 = savedState.f3183j;
        if (i10 != 3) {
            S(i10, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        Q();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        boolean z6;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            e eVar = (e) getChildAt(i6).getLayoutParams();
            int i7 = eVar.f3191d;
            boolean z7 = true;
            if (i7 == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (i7 != 2) {
                z7 = false;
            }
            if (z6 || z7) {
                savedState.f3179f = eVar.f3188a;
                break;
            }
        }
        savedState.f3180g = this.f3169q;
        savedState.f3181h = this.f3170r;
        savedState.f3182i = this.f3171s;
        savedState.f3183j = this.f3172t;
        return savedState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        if (r(r7) != 2) goto L20;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f3162j.F(motionEvent);
        this.f3163k.F(motionEvent);
        int action = motionEvent.getAction() & 255;
        boolean z6 = false;
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    i(true);
                    this.f3173u = false;
                }
            } else {
                float x6 = motionEvent.getX();
                float y6 = motionEvent.getY();
                View t6 = this.f3162j.t((int) x6, (int) y6);
                if (t6 != null && B(t6)) {
                    float f6 = x6 - this.f3176x;
                    float f7 = y6 - this.f3177y;
                    int z7 = this.f3162j.z();
                    if ((f6 * f6) + (f7 * f7) < z7 * z7) {
                        View o6 = o();
                        if (o6 != null) {
                        }
                    }
                }
                z6 = true;
                i(z6);
            }
        } else {
            float x7 = motionEvent.getX();
            float y7 = motionEvent.getY();
            this.f3176x = x7;
            this.f3177y = y7;
            this.f3173u = false;
        }
        return true;
    }

    View p() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (E(childAt) && F(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public int q(int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int B = ViewCompat.B(this);
        if (i6 != 3) {
            if (i6 != 5) {
                if (i6 != 8388611) {
                    if (i6 == 8388613) {
                        int i11 = this.f3172t;
                        if (i11 != 3) {
                            return i11;
                        }
                        if (B == 0) {
                            i10 = this.f3170r;
                        } else {
                            i10 = this.f3169q;
                        }
                        if (i10 != 3) {
                            return i10;
                        }
                        return 0;
                    }
                    return 0;
                }
                int i12 = this.f3171s;
                if (i12 != 3) {
                    return i12;
                }
                if (B == 0) {
                    i9 = this.f3169q;
                } else {
                    i9 = this.f3170r;
                }
                if (i9 != 3) {
                    return i9;
                }
                return 0;
            }
            int i13 = this.f3170r;
            if (i13 != 3) {
                return i13;
            }
            if (B == 0) {
                i8 = this.f3172t;
            } else {
                i8 = this.f3171s;
            }
            if (i8 != 3) {
                return i8;
            }
            return 0;
        }
        int i14 = this.f3169q;
        if (i14 != 3) {
            return i14;
        }
        if (B == 0) {
            i7 = this.f3171s;
        } else {
            i7 = this.f3172t;
        }
        if (i7 != 3) {
            return i7;
        }
        return 0;
    }

    public int r(View view) {
        if (E(view)) {
            return q(((e) view.getLayoutParams()).f3188a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z6) {
        super.requestDisallowInterceptTouchEvent(z6);
        if (z6) {
            i(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f3167o) {
            super.requestLayout();
        }
    }

    public CharSequence s(int i6) {
        int b7 = androidx.core.view.e.b(i6, ViewCompat.B(this));
        if (b7 == 3) {
            return this.C;
        }
        if (b7 == 5) {
            return this.D;
        }
        return null;
    }

    public void setDrawerElevation(float f6) {
        this.f3157e = f6;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (E(childAt)) {
                ViewCompat.x0(childAt, this.f3157e);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(DrawerListener drawerListener) {
        DrawerListener drawerListener2 = this.f3174v;
        if (drawerListener2 != null) {
            N(drawerListener2);
        }
        if (drawerListener != null) {
            a(drawerListener);
        }
        this.f3174v = drawerListener;
    }

    public void setDrawerLockMode(int i6) {
        S(i6, 3);
        S(i6, 5);
    }

    public void setScrimColor(@ColorInt int i6) {
        this.f3159g = i6;
        invalidate();
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        this.f3178z = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@ColorInt int i6) {
        this.f3178z = new ColorDrawable(i6);
        invalidate();
    }

    int t(View view) {
        return androidx.core.view.e.b(((e) view.getLayoutParams()).f3188a, ViewCompat.B(this));
    }

    float u(View view) {
        return ((e) view.getLayoutParams()).f3189b;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f3156b = new d();
        this.f3159g = -1728053248;
        this.f3161i = new Paint();
        this.f3168p = true;
        this.f3169q = 3;
        this.f3170r = 3;
        this.f3171s = 3;
        this.f3172t = 3;
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.N = new a();
        setDescendantFocusability(262144);
        float f6 = getResources().getDisplayMetrics().density;
        this.f3158f = (int) ((64.0f * f6) + 0.5f);
        float f7 = f6 * 400.0f;
        g gVar = new g(3);
        this.f3164l = gVar;
        g gVar2 = new g(5);
        this.f3165m = gVar2;
        r.a n6 = r.a.n(this, 1.0f, gVar);
        this.f3162j = n6;
        n6.M(1);
        n6.N(f7);
        gVar.d(n6);
        r.a n7 = r.a.n(this, 1.0f, gVar2);
        this.f3163k = n7;
        n7.M(2);
        n7.N(f7);
        gVar2.d(n7);
        setFocusableInTouchMode(true);
        ViewCompat.z0(this, 1);
        ViewCompat.p0(this, new c());
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.y(this)) {
            setOnApplyWindowInsetsListener(new b());
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(O);
            try {
                this.f3178z = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, s.c.f14546b, i6, 0);
        try {
            int i7 = s.c.f14547c;
            if (obtainStyledAttributes2.hasValue(i7)) {
                this.f3157e = obtainStyledAttributes2.getDimension(i7, 0.0f);
            } else {
                this.f3157e = getResources().getDimension(s.b.f14544a);
            }
            obtainStyledAttributes2.recycle();
            this.K = new ArrayList();
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public void setStatusBarBackground(int i6) {
        this.f3178z = i6 != 0 ? ContextCompat.e(getContext(), i6) : null;
        invalidate();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f3188a;

        /* renamed from: b, reason: collision with root package name */
        float f3189b;

        /* renamed from: c, reason: collision with root package name */
        boolean f3190c;

        /* renamed from: d, reason: collision with root package name */
        int f3191d;

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3188a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.P);
            this.f3188a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public e(int i6, int i7) {
            super(i6, i7);
            this.f3188a = 0;
        }

        public e(e eVar) {
            super((ViewGroup.MarginLayoutParams) eVar);
            this.f3188a = 0;
            this.f3188a = eVar.f3188a;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3188a = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3188a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        int f3179f;

        /* renamed from: g, reason: collision with root package name */
        int f3180g;

        /* renamed from: h, reason: collision with root package name */
        int f3181h;

        /* renamed from: i, reason: collision with root package name */
        int f3182i;

        /* renamed from: j, reason: collision with root package name */
        int f3183j;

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
            this.f3179f = 0;
            this.f3179f = parcel.readInt();
            this.f3180g = parcel.readInt();
            this.f3181h = parcel.readInt();
            this.f3182i = parcel.readInt();
            this.f3183j = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f3179f);
            parcel.writeInt(this.f3180g);
            parcel.writeInt(this.f3181h);
            parcel.writeInt(this.f3182i);
            parcel.writeInt(this.f3183j);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f3179f = 0;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class f implements DrawerListener {
        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerClosed(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerOpened(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerStateChanged(int i6) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerSlide(View view, float f6) {
        }
    }
}
