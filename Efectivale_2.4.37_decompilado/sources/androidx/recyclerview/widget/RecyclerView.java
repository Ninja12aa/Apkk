package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.p;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.AdapterHelper;
import androidx.recyclerview.widget.ChildHelper;
import androidx.recyclerview.widget.ViewBoundsCheck;
import androidx.recyclerview.widget.ViewInfoStore;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import j$.util.DesugarCollections;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, NestedScrollingChild2, NestedScrollingChild3 {
    private static final int[] B0 = {R.attr.nestedScrollingEnabled};
    static final boolean C0 = false;
    static final boolean D0 = true;
    static final boolean E0 = true;
    static final boolean F0 = true;
    private static final boolean G0 = false;
    private static final boolean H0 = false;
    private static final Class[] I0;
    static final Interpolator J0;
    boolean A;
    private final ViewInfoStore.ProcessCallback A0;
    private boolean B;
    private int C;
    boolean D;
    private final AccessibilityManager E;
    private List F;
    boolean G;
    boolean H;
    private int I;
    private int J;
    private EdgeEffectFactory K;
    private EdgeEffect L;
    private EdgeEffect M;
    private EdgeEffect N;
    private EdgeEffect O;
    ItemAnimator P;
    private int Q;
    private int R;
    private VelocityTracker S;
    private int T;
    private int U;
    private int V;
    private int W;

    /* renamed from: a0, reason: collision with root package name */
    private int f3986a0;

    /* renamed from: b, reason: collision with root package name */
    private final q f3987b;

    /* renamed from: b0, reason: collision with root package name */
    private m f3988b0;

    /* renamed from: c0, reason: collision with root package name */
    private final int f3989c0;

    /* renamed from: d0, reason: collision with root package name */
    private final int f3990d0;

    /* renamed from: e, reason: collision with root package name */
    final p f3991e;

    /* renamed from: e0, reason: collision with root package name */
    private float f3992e0;

    /* renamed from: f, reason: collision with root package name */
    private SavedState f3993f;

    /* renamed from: f0, reason: collision with root package name */
    private float f3994f0;

    /* renamed from: g, reason: collision with root package name */
    AdapterHelper f3995g;

    /* renamed from: g0, reason: collision with root package name */
    private boolean f3996g0;

    /* renamed from: h, reason: collision with root package name */
    ChildHelper f3997h;

    /* renamed from: h0, reason: collision with root package name */
    final t f3998h0;

    /* renamed from: i, reason: collision with root package name */
    final ViewInfoStore f3999i;

    /* renamed from: i0, reason: collision with root package name */
    androidx.recyclerview.widget.c f4000i0;

    /* renamed from: j, reason: collision with root package name */
    boolean f4001j;

    /* renamed from: j0, reason: collision with root package name */
    c.b f4002j0;

    /* renamed from: k, reason: collision with root package name */
    final Runnable f4003k;

    /* renamed from: k0, reason: collision with root package name */
    final r f4004k0;

    /* renamed from: l, reason: collision with root package name */
    final Rect f4005l;

    /* renamed from: l0, reason: collision with root package name */
    private n f4006l0;

    /* renamed from: m, reason: collision with root package name */
    private final Rect f4007m;

    /* renamed from: m0, reason: collision with root package name */
    private List f4008m0;

    /* renamed from: n, reason: collision with root package name */
    final RectF f4009n;

    /* renamed from: n0, reason: collision with root package name */
    boolean f4010n0;

    /* renamed from: o, reason: collision with root package name */
    g f4011o;

    /* renamed from: o0, reason: collision with root package name */
    boolean f4012o0;

    /* renamed from: p, reason: collision with root package name */
    LayoutManager f4013p;

    /* renamed from: p0, reason: collision with root package name */
    private ItemAnimator.ItemAnimatorListener f4014p0;

    /* renamed from: q, reason: collision with root package name */
    RecyclerListener f4015q;

    /* renamed from: q0, reason: collision with root package name */
    boolean f4016q0;

    /* renamed from: r, reason: collision with root package name */
    final ArrayList f4017r;

    /* renamed from: r0, reason: collision with root package name */
    androidx.recyclerview.widget.h f4018r0;

    /* renamed from: s, reason: collision with root package name */
    private final ArrayList f4019s;

    /* renamed from: s0, reason: collision with root package name */
    private ChildDrawingOrderCallback f4020s0;

    /* renamed from: t, reason: collision with root package name */
    private OnItemTouchListener f4021t;

    /* renamed from: t0, reason: collision with root package name */
    private final int[] f4022t0;

    /* renamed from: u, reason: collision with root package name */
    boolean f4023u;

    /* renamed from: u0, reason: collision with root package name */
    private androidx.core.view.l f4024u0;

    /* renamed from: v, reason: collision with root package name */
    boolean f4025v;

    /* renamed from: v0, reason: collision with root package name */
    private final int[] f4026v0;

    /* renamed from: w, reason: collision with root package name */
    boolean f4027w;

    /* renamed from: w0, reason: collision with root package name */
    private final int[] f4028w0;

    /* renamed from: x, reason: collision with root package name */
    boolean f4029x;

    /* renamed from: x0, reason: collision with root package name */
    final int[] f4030x0;

    /* renamed from: y, reason: collision with root package name */
    private int f4031y;

    /* renamed from: y0, reason: collision with root package name */
    final List f4032y0;

    /* renamed from: z, reason: collision with root package name */
    boolean f4033z;

    /* renamed from: z0, reason: collision with root package name */
    private Runnable f4034z0;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface ChildDrawingOrderCallback {
        int a(int i6, int i7);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class EdgeEffectFactory {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface EdgeDirection {
        }

        protected EdgeEffect a(RecyclerView recyclerView, int i6) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnChildAttachStateChangeListener {
        void a(View view);

        void b(View view);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnItemTouchListener {
        void a(RecyclerView recyclerView, MotionEvent motionEvent);

        boolean b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface Orientation {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface RecyclerListener {
        void a(u uVar);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class SmoothScroller {

        /* renamed from: b, reason: collision with root package name */
        private RecyclerView f4071b;

        /* renamed from: c, reason: collision with root package name */
        private LayoutManager f4072c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f4073d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f4074e;

        /* renamed from: f, reason: collision with root package name */
        private View f4075f;

        /* renamed from: h, reason: collision with root package name */
        private boolean f4077h;

        /* renamed from: a, reason: collision with root package name */
        private int f4070a = -1;

        /* renamed from: g, reason: collision with root package name */
        private final a f4076g = new a(0, 0);

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public interface ScrollVectorProvider {
            PointF a(int i6);
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private int f4078a;

            /* renamed from: b, reason: collision with root package name */
            private int f4079b;

            /* renamed from: c, reason: collision with root package name */
            private int f4080c;

            /* renamed from: d, reason: collision with root package name */
            private int f4081d;

            /* renamed from: e, reason: collision with root package name */
            private Interpolator f4082e;

            /* renamed from: f, reason: collision with root package name */
            private boolean f4083f;

            /* renamed from: g, reason: collision with root package name */
            private int f4084g;

            public a(int i6, int i7) {
                this(i6, i7, Integer.MIN_VALUE, null);
            }

            private void e() {
                if (this.f4082e != null && this.f4080c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f4080c >= 1) {
                } else {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                if (this.f4081d >= 0) {
                    return true;
                }
                return false;
            }

            public void b(int i6) {
                this.f4081d = i6;
            }

            void c(RecyclerView recyclerView) {
                int i6 = this.f4081d;
                if (i6 >= 0) {
                    this.f4081d = -1;
                    recyclerView.w0(i6);
                    this.f4083f = false;
                } else {
                    if (this.f4083f) {
                        e();
                        recyclerView.f3998h0.f(this.f4078a, this.f4079b, this.f4080c, this.f4082e);
                        int i7 = this.f4084g + 1;
                        this.f4084g = i7;
                        if (i7 > 10) {
                            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                        }
                        this.f4083f = false;
                        return;
                    }
                    this.f4084g = 0;
                }
            }

            public void d(int i6, int i7, int i8, Interpolator interpolator) {
                this.f4078a = i6;
                this.f4079b = i7;
                this.f4080c = i8;
                this.f4082e = interpolator;
                this.f4083f = true;
            }

            public a(int i6, int i7, int i8, Interpolator interpolator) {
                this.f4081d = -1;
                this.f4083f = false;
                this.f4084g = 0;
                this.f4078a = i6;
                this.f4079b = i7;
                this.f4080c = i8;
                this.f4082e = interpolator;
            }
        }

        public PointF a(int i6) {
            Object e6 = e();
            if (e6 instanceof ScrollVectorProvider) {
                return ((ScrollVectorProvider) e6).a(i6);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + ScrollVectorProvider.class.getCanonicalName());
            return null;
        }

        public View b(int i6) {
            return this.f4071b.f4013p.C(i6);
        }

        public int c() {
            return this.f4071b.f4013p.J();
        }

        public int d(View view) {
            return this.f4071b.e0(view);
        }

        public LayoutManager e() {
            return this.f4072c;
        }

        public int f() {
            return this.f4070a;
        }

        public boolean g() {
            return this.f4073d;
        }

        public boolean h() {
            return this.f4074e;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void i(PointF pointF) {
            float f6 = pointF.x;
            float f7 = pointF.y;
            float sqrt = (float) Math.sqrt((f6 * f6) + (f7 * f7));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        void j(int i6, int i7) {
            PointF a7;
            RecyclerView recyclerView = this.f4071b;
            if (this.f4070a == -1 || recyclerView == null) {
                r();
            }
            if (this.f4073d && this.f4075f == null && this.f4072c != null && (a7 = a(this.f4070a)) != null) {
                float f6 = a7.x;
                if (f6 != 0.0f || a7.y != 0.0f) {
                    recyclerView.g1((int) Math.signum(f6), (int) Math.signum(a7.y), null);
                }
            }
            this.f4073d = false;
            View view = this.f4075f;
            if (view != null) {
                if (d(view) == this.f4070a) {
                    o(this.f4075f, recyclerView.f4004k0, this.f4076g);
                    this.f4076g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f4075f = null;
                }
            }
            if (this.f4074e) {
                l(i6, i7, recyclerView.f4004k0, this.f4076g);
                boolean a8 = this.f4076g.a();
                this.f4076g.c(recyclerView);
                if (a8 && this.f4074e) {
                    this.f4073d = true;
                    recyclerView.f3998h0.e();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f4075f = view;
            }
        }

        protected abstract void l(int i6, int i7, r rVar, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, r rVar, a aVar);

        public void p(int i6) {
            this.f4070a = i6;
        }

        void q(RecyclerView recyclerView, LayoutManager layoutManager) {
            recyclerView.f3998h0.g();
            if (this.f4077h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f4071b = recyclerView;
            this.f4072c = layoutManager;
            int i6 = this.f4070a;
            if (i6 != -1) {
                recyclerView.f4004k0.f4110a = i6;
                this.f4074e = true;
                this.f4073d = true;
                this.f4075f = b(f());
                m();
                this.f4071b.f3998h0.e();
                this.f4077h = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void r() {
            if (!this.f4074e) {
                return;
            }
            this.f4074e = false;
            n();
            this.f4071b.f4004k0.f4110a = -1;
            this.f4075f = null;
            this.f4070a = -1;
            this.f4073d = false;
            this.f4072c.f1(this);
            this.f4072c = null;
            this.f4071b = null;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f4029x && !recyclerView.isLayoutRequested()) {
                RecyclerView recyclerView2 = RecyclerView.this;
                if (!recyclerView2.f4023u) {
                    recyclerView2.requestLayout();
                } else if (recyclerView2.A) {
                    recyclerView2.f4033z = true;
                } else {
                    recyclerView2.v();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ItemAnimator itemAnimator = RecyclerView.this.P;
            if (itemAnimator != null) {
                itemAnimator.u();
            }
            RecyclerView.this.f4016q0 = false;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7 = f6 - 1.0f;
            return (f7 * f7 * f7 * f7 * f7) + 1.0f;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d implements ViewInfoStore.ProcessCallback {
        d() {
        }

        @Override // androidx.recyclerview.widget.ViewInfoStore.ProcessCallback
        public void a(u uVar) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f4013p.m1(uVar.itemView, recyclerView.f3991e);
        }

        @Override // androidx.recyclerview.widget.ViewInfoStore.ProcessCallback
        public void b(u uVar, ItemAnimator.a aVar, ItemAnimator.a aVar2) {
            RecyclerView.this.m(uVar, aVar, aVar2);
        }

        @Override // androidx.recyclerview.widget.ViewInfoStore.ProcessCallback
        public void c(u uVar, ItemAnimator.a aVar, ItemAnimator.a aVar2) {
            RecyclerView.this.f3991e.J(uVar);
            RecyclerView.this.o(uVar, aVar, aVar2);
        }

        @Override // androidx.recyclerview.widget.ViewInfoStore.ProcessCallback
        public void d(u uVar, ItemAnimator.a aVar, ItemAnimator.a aVar2) {
            uVar.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.G) {
                if (recyclerView.P.b(uVar, uVar, aVar, aVar2)) {
                    RecyclerView.this.M0();
                }
            } else if (recyclerView.P.d(uVar, aVar, aVar2)) {
                RecyclerView.this.M0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e implements ChildHelper.Callback {
        e() {
        }

        @Override // androidx.recyclerview.widget.ChildHelper.Callback
        public View a(int i6) {
            return RecyclerView.this.getChildAt(i6);
        }

        @Override // androidx.recyclerview.widget.ChildHelper.Callback
        public void b(View view) {
            u g02 = RecyclerView.g0(view);
            if (g02 != null) {
                g02.onEnteredHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.ChildHelper.Callback
        public int c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.ChildHelper.Callback
        public void d() {
            int c7 = c();
            for (int i6 = 0; i6 < c7; i6++) {
                View a7 = a(i6);
                RecyclerView.this.A(a7);
                a7.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.ChildHelper.Callback
        public int e(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.ChildHelper.Callback
        public u f(View view) {
            return RecyclerView.g0(view);
        }

        @Override // androidx.recyclerview.widget.ChildHelper.Callback
        public void g(int i6) {
            u g02;
            View a7 = a(i6);
            if (a7 != null && (g02 = RecyclerView.g0(a7)) != null) {
                if (g02.isTmpDetached() && !g02.shouldIgnore()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + g02 + RecyclerView.this.Q());
                }
                g02.addFlags(256);
            }
            RecyclerView.this.detachViewFromParent(i6);
        }

        @Override // androidx.recyclerview.widget.ChildHelper.Callback
        public void h(View view) {
            u g02 = RecyclerView.g0(view);
            if (g02 != null) {
                g02.onLeftHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.ChildHelper.Callback
        public void i(View view, int i6) {
            RecyclerView.this.addView(view, i6);
            RecyclerView.this.z(view);
        }

        @Override // androidx.recyclerview.widget.ChildHelper.Callback
        public void j(int i6) {
            View childAt = RecyclerView.this.getChildAt(i6);
            if (childAt != null) {
                RecyclerView.this.A(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i6);
        }

        @Override // androidx.recyclerview.widget.ChildHelper.Callback
        public void k(View view, int i6, ViewGroup.LayoutParams layoutParams) {
            u g02 = RecyclerView.g0(view);
            if (g02 != null) {
                if (!g02.isTmpDetached() && !g02.shouldIgnore()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + g02 + RecyclerView.this.Q());
                }
                g02.clearTmpDetachFlag();
            }
            RecyclerView.this.attachViewToParent(view, i6, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class f implements AdapterHelper.Callback {
        f() {
        }

        @Override // androidx.recyclerview.widget.AdapterHelper.Callback
        public void a(int i6, int i7) {
            RecyclerView.this.C0(i6, i7);
            RecyclerView.this.f4010n0 = true;
        }

        @Override // androidx.recyclerview.widget.AdapterHelper.Callback
        public void b(AdapterHelper.a aVar) {
            i(aVar);
        }

        @Override // androidx.recyclerview.widget.AdapterHelper.Callback
        public void c(int i6, int i7, Object obj) {
            RecyclerView.this.w1(i6, i7, obj);
            RecyclerView.this.f4012o0 = true;
        }

        @Override // androidx.recyclerview.widget.AdapterHelper.Callback
        public void d(AdapterHelper.a aVar) {
            i(aVar);
        }

        @Override // androidx.recyclerview.widget.AdapterHelper.Callback
        public u e(int i6) {
            u a02 = RecyclerView.this.a0(i6, true);
            if (a02 == null || RecyclerView.this.f3997h.n(a02.itemView)) {
                return null;
            }
            return a02;
        }

        @Override // androidx.recyclerview.widget.AdapterHelper.Callback
        public void f(int i6, int i7) {
            RecyclerView.this.D0(i6, i7, false);
            RecyclerView.this.f4010n0 = true;
        }

        @Override // androidx.recyclerview.widget.AdapterHelper.Callback
        public void g(int i6, int i7) {
            RecyclerView.this.B0(i6, i7);
            RecyclerView.this.f4010n0 = true;
        }

        @Override // androidx.recyclerview.widget.AdapterHelper.Callback
        public void h(int i6, int i7) {
            RecyclerView.this.D0(i6, i7, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f4010n0 = true;
            recyclerView.f4004k0.f4113d += i7;
        }

        void i(AdapterHelper.a aVar) {
            int i6 = aVar.f3937a;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 4) {
                        if (i6 != 8) {
                            return;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        recyclerView.f4013p.T0(recyclerView, aVar.f3938b, aVar.f3940d, 1);
                        return;
                    }
                    RecyclerView recyclerView2 = RecyclerView.this;
                    recyclerView2.f4013p.W0(recyclerView2, aVar.f3938b, aVar.f3940d, aVar.f3939c);
                    return;
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f4013p.U0(recyclerView3, aVar.f3938b, aVar.f3940d);
                return;
            }
            RecyclerView recyclerView4 = RecyclerView.this;
            recyclerView4.f4013p.R0(recyclerView4, aVar.f3938b, aVar.f3940d);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class g {
        private final h mObservable = new h();
        private boolean mHasStableIds = false;

        public final void bindViewHolder(@NonNull u uVar, int i6) {
            uVar.mPosition = i6;
            if (hasStableIds()) {
                uVar.mItemId = getItemId(i6);
            }
            uVar.setFlags(1, 519);
            androidx.core.os.k.a("RV OnBindView");
            onBindViewHolder(uVar, i6, uVar.getUnmodifiedPayloads());
            uVar.clearPayload();
            ViewGroup.LayoutParams layoutParams = uVar.itemView.getLayoutParams();
            if (layoutParams instanceof l) {
                ((l) layoutParams).f4093c = true;
            }
            androidx.core.os.k.b();
        }

        @NonNull
        public final u createViewHolder(@NonNull ViewGroup viewGroup, int i6) {
            try {
                androidx.core.os.k.a("RV CreateView");
                u onCreateViewHolder = onCreateViewHolder(viewGroup, i6);
                if (onCreateViewHolder.itemView.getParent() == null) {
                    onCreateViewHolder.mItemViewType = i6;
                    return onCreateViewHolder;
                }
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            } finally {
                androidx.core.os.k.b();
            }
        }

        public abstract int getItemCount();

        public long getItemId(int i6) {
            return -1L;
        }

        public int getItemViewType(int i6) {
            return 0;
        }

        public final boolean hasObservers() {
            return this.mObservable.a();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.b();
        }

        public final void notifyItemChanged(int i6) {
            this.mObservable.d(i6, 1);
        }

        public final void notifyItemInserted(int i6) {
            this.mObservable.f(i6, 1);
        }

        public final void notifyItemMoved(int i6, int i7) {
            this.mObservable.c(i6, i7);
        }

        public final void notifyItemRangeChanged(int i6, int i7) {
            this.mObservable.d(i6, i7);
        }

        public final void notifyItemRangeInserted(int i6, int i7) {
            this.mObservable.f(i6, i7);
        }

        public final void notifyItemRangeRemoved(int i6, int i7) {
            this.mObservable.g(i6, i7);
        }

        public final void notifyItemRemoved(int i6) {
            this.mObservable.g(i6, 1);
        }

        public abstract void onBindViewHolder(u uVar, int i6);

        public void onBindViewHolder(@NonNull u uVar, int i6, @NonNull List<Object> list) {
            onBindViewHolder(uVar, i6);
        }

        public abstract u onCreateViewHolder(ViewGroup viewGroup, int i6);

        public boolean onFailedToRecycleView(@NonNull u uVar) {
            return false;
        }

        public void registerAdapterDataObserver(@NonNull i iVar) {
            this.mObservable.registerObserver(iVar);
        }

        public void setHasStableIds(boolean z6) {
            if (!hasObservers()) {
                this.mHasStableIds = z6;
                return;
            }
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }

        public void unregisterAdapterDataObserver(@NonNull i iVar) {
            this.mObservable.unregisterObserver(iVar);
        }

        public final void notifyItemChanged(int i6, @Nullable Object obj) {
            this.mObservable.e(i6, 1, obj);
        }

        public final void notifyItemRangeChanged(int i6, int i7, @Nullable Object obj) {
            this.mObservable.e(i6, i7, obj);
        }

        public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        }

        public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        }

        public void onViewAttachedToWindow(@NonNull u uVar) {
        }

        public void onViewDetachedFromWindow(@NonNull u uVar) {
        }

        public void onViewRecycled(@NonNull u uVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class h extends Observable {
        h() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public void c(int i6, int i7) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).e(i6, i7, 1);
            }
        }

        public void d(int i6, int i7) {
            e(i6, i7, null);
        }

        public void e(int i6, int i7, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).c(i6, i7, obj);
            }
        }

        public void f(int i6, int i7) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).d(i6, i7);
            }
        }

        public void g(int i6, int i7) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).f(i6, i7);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class j implements ItemAnimator.ItemAnimatorListener {
        j() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorListener
        public void a(u uVar) {
            uVar.setIsRecyclable(true);
            if (uVar.mShadowedHolder != null && uVar.mShadowingHolder == null) {
                uVar.mShadowedHolder = null;
            }
            uVar.mShadowingHolder = null;
            if (!uVar.shouldBeKeptAsChild() && !RecyclerView.this.V0(uVar.itemView) && uVar.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(uVar.itemView, false);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class m {
        public abstract boolean a(int i6, int i7);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class o {

        /* renamed from: a, reason: collision with root package name */
        SparseArray f4095a = new SparseArray();

        /* renamed from: b, reason: collision with root package name */
        private int f4096b = 0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            final ArrayList f4097a = new ArrayList();

            /* renamed from: b, reason: collision with root package name */
            int f4098b = 5;

            /* renamed from: c, reason: collision with root package name */
            long f4099c = 0;

            /* renamed from: d, reason: collision with root package name */
            long f4100d = 0;

            a() {
            }
        }

        private a g(int i6) {
            a aVar = (a) this.f4095a.get(i6);
            if (aVar == null) {
                a aVar2 = new a();
                this.f4095a.put(i6, aVar2);
                return aVar2;
            }
            return aVar;
        }

        void a() {
            this.f4096b++;
        }

        public void b() {
            for (int i6 = 0; i6 < this.f4095a.size(); i6++) {
                ((a) this.f4095a.valueAt(i6)).f4097a.clear();
            }
        }

        void c() {
            this.f4096b--;
        }

        void d(int i6, long j6) {
            a g6 = g(i6);
            g6.f4100d = j(g6.f4100d, j6);
        }

        void e(int i6, long j6) {
            a g6 = g(i6);
            g6.f4099c = j(g6.f4099c, j6);
        }

        public u f(int i6) {
            a aVar = (a) this.f4095a.get(i6);
            if (aVar != null && !aVar.f4097a.isEmpty()) {
                ArrayList arrayList = aVar.f4097a;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (!((u) arrayList.get(size)).isAttachedToTransitionOverlay()) {
                        return (u) arrayList.remove(size);
                    }
                }
                return null;
            }
            return null;
        }

        void h(g gVar, g gVar2, boolean z6) {
            if (gVar != null) {
                c();
            }
            if (!z6 && this.f4096b == 0) {
                b();
            }
            if (gVar2 != null) {
                a();
            }
        }

        public void i(u uVar) {
            int itemViewType = uVar.getItemViewType();
            ArrayList arrayList = g(itemViewType).f4097a;
            if (((a) this.f4095a.get(itemViewType)).f4098b <= arrayList.size()) {
                return;
            }
            uVar.resetInternal();
            arrayList.add(uVar);
        }

        long j(long j6, long j7) {
            if (j6 == 0) {
                return j7;
            }
            return ((j6 / 4) * 3) + (j7 / 4);
        }

        boolean k(int i6, long j6, long j7) {
            long j8 = g(i6).f4100d;
            if (j8 != 0 && j6 + j8 >= j7) {
                return false;
            }
            return true;
        }

        boolean l(int i6, long j6, long j7) {
            long j8 = g(i6).f4099c;
            if (j8 != 0 && j6 + j8 >= j7) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class q extends i {
        q() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            RecyclerView.this.p(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f4004k0.f4116g = true;
            recyclerView.P0(true);
            if (!RecyclerView.this.f3995g.p()) {
                RecyclerView.this.requestLayout();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void c(int i6, int i7, Object obj) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.f3995g.r(i6, i7, obj)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i6, int i7) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.f3995g.s(i6, i7)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void e(int i6, int i7, int i8) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.f3995g.t(i6, i7, i8)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i6, int i7) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.f3995g.u(i6, i7)) {
                g();
            }
        }

        void g() {
            if (RecyclerView.E0) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f4025v && recyclerView.f4023u) {
                    ViewCompat.h0(recyclerView, recyclerView.f4003k);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.D = true;
            recyclerView2.requestLayout();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class r {

        /* renamed from: b, reason: collision with root package name */
        private SparseArray f4111b;

        /* renamed from: m, reason: collision with root package name */
        int f4122m;

        /* renamed from: n, reason: collision with root package name */
        long f4123n;

        /* renamed from: o, reason: collision with root package name */
        int f4124o;

        /* renamed from: p, reason: collision with root package name */
        int f4125p;

        /* renamed from: q, reason: collision with root package name */
        int f4126q;

        /* renamed from: a, reason: collision with root package name */
        int f4110a = -1;

        /* renamed from: c, reason: collision with root package name */
        int f4112c = 0;

        /* renamed from: d, reason: collision with root package name */
        int f4113d = 0;

        /* renamed from: e, reason: collision with root package name */
        int f4114e = 1;

        /* renamed from: f, reason: collision with root package name */
        int f4115f = 0;

        /* renamed from: g, reason: collision with root package name */
        boolean f4116g = false;

        /* renamed from: h, reason: collision with root package name */
        boolean f4117h = false;

        /* renamed from: i, reason: collision with root package name */
        boolean f4118i = false;

        /* renamed from: j, reason: collision with root package name */
        boolean f4119j = false;

        /* renamed from: k, reason: collision with root package name */
        boolean f4120k = false;

        /* renamed from: l, reason: collision with root package name */
        boolean f4121l = false;

        void a(int i6) {
            if ((this.f4114e & i6) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i6) + " but it is " + Integer.toBinaryString(this.f4114e));
        }

        public int b() {
            if (this.f4117h) {
                return this.f4112c - this.f4113d;
            }
            return this.f4115f;
        }

        public int c() {
            return this.f4110a;
        }

        public boolean d() {
            if (this.f4110a != -1) {
                return true;
            }
            return false;
        }

        public boolean e() {
            return this.f4117h;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void f(g gVar) {
            this.f4114e = 1;
            this.f4115f = gVar.getItemCount();
            this.f4117h = false;
            this.f4118i = false;
            this.f4119j = false;
        }

        public boolean g() {
            return this.f4121l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f4110a + ", mData=" + this.f4111b + ", mItemCount=" + this.f4115f + ", mIsMeasuring=" + this.f4119j + ", mPreviousLayoutItemCount=" + this.f4112c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f4113d + ", mStructureChanged=" + this.f4116g + ", mInPreLayout=" + this.f4117h + ", mRunSimpleAnimations=" + this.f4120k + ", mRunPredictiveAnimations=" + this.f4121l + '}';
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class s {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class t implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private int f4127b;

        /* renamed from: e, reason: collision with root package name */
        private int f4128e;

        /* renamed from: f, reason: collision with root package name */
        OverScroller f4129f;

        /* renamed from: g, reason: collision with root package name */
        Interpolator f4130g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f4131h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f4132i;

        t() {
            Interpolator interpolator = RecyclerView.J0;
            this.f4130g = interpolator;
            this.f4131h = false;
            this.f4132i = false;
            this.f4129f = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i6, int i7, int i8, int i9) {
            boolean z6;
            int height;
            int i10;
            int abs = Math.abs(i6);
            int abs2 = Math.abs(i7);
            if (abs > abs2) {
                z6 = true;
            } else {
                z6 = false;
            }
            int sqrt = (int) Math.sqrt((i8 * i8) + (i9 * i9));
            int sqrt2 = (int) Math.sqrt((i6 * i6) + (i7 * i7));
            RecyclerView recyclerView = RecyclerView.this;
            if (z6) {
                height = recyclerView.getWidth();
            } else {
                height = recyclerView.getHeight();
            }
            int i11 = height / 2;
            float f6 = height;
            float f7 = i11;
            float b7 = f7 + (b(Math.min(1.0f, (sqrt2 * 1.0f) / f6)) * f7);
            if (sqrt > 0) {
                i10 = Math.round(Math.abs(b7 / sqrt) * 1000.0f) * 4;
            } else {
                if (!z6) {
                    abs = abs2;
                }
                i10 = (int) (((abs / f6) + 1.0f) * 300.0f);
            }
            return Math.min(i10, 2000);
        }

        private float b(float f6) {
            return (float) Math.sin((f6 - 0.5f) * 0.47123894f);
        }

        private void d() {
            RecyclerView.this.removeCallbacks(this);
            ViewCompat.h0(RecyclerView.this, this);
        }

        public void c(int i6, int i7) {
            RecyclerView.this.setScrollState(2);
            this.f4128e = 0;
            this.f4127b = 0;
            Interpolator interpolator = this.f4130g;
            Interpolator interpolator2 = RecyclerView.J0;
            if (interpolator != interpolator2) {
                this.f4130g = interpolator2;
                this.f4129f = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f4129f.fling(0, 0, i6, i7, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            e();
        }

        void e() {
            if (this.f4131h) {
                this.f4132i = true;
            } else {
                d();
            }
        }

        public void f(int i6, int i7, int i8, Interpolator interpolator) {
            if (i8 == Integer.MIN_VALUE) {
                i8 = a(i6, i7, 0, 0);
            }
            int i9 = i8;
            if (interpolator == null) {
                interpolator = RecyclerView.J0;
            }
            if (this.f4130g != interpolator) {
                this.f4130g = interpolator;
                this.f4129f = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f4128e = 0;
            this.f4127b = 0;
            RecyclerView.this.setScrollState(2);
            this.f4129f.startScroll(0, 0, i6, i7, i9);
            e();
        }

        public void g() {
            RecyclerView.this.removeCallbacks(this);
            this.f4129f.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i6;
            int i7;
            boolean z6;
            boolean z7;
            boolean z8;
            int i8;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f4013p == null) {
                g();
                return;
            }
            this.f4132i = false;
            this.f4131h = true;
            recyclerView.v();
            OverScroller overScroller = this.f4129f;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i9 = currX - this.f4127b;
                int i10 = currY - this.f4128e;
                this.f4127b = currX;
                this.f4128e = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f4030x0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.G(i9, i10, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f4030x0;
                    i9 -= iArr2[0];
                    i10 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.u(i9, i10);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f4011o != null) {
                    int[] iArr3 = recyclerView3.f4030x0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.g1(i9, i10, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f4030x0;
                    int i11 = iArr4[0];
                    int i12 = iArr4[1];
                    i9 -= i11;
                    i10 -= i12;
                    SmoothScroller smoothScroller = recyclerView4.f4013p.f4051g;
                    if (smoothScroller != null && !smoothScroller.g() && smoothScroller.h()) {
                        int b7 = RecyclerView.this.f4004k0.b();
                        if (b7 == 0) {
                            smoothScroller.r();
                        } else if (smoothScroller.f() >= b7) {
                            smoothScroller.p(b7 - 1);
                            smoothScroller.j(i11, i12);
                        } else {
                            smoothScroller.j(i11, i12);
                        }
                    }
                    i7 = i12;
                    i6 = i11;
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                int i13 = i9;
                int i14 = i10;
                if (!RecyclerView.this.f4017r.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f4030x0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.H(i6, i7, i13, i14, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f4030x0;
                int i15 = i13 - iArr6[0];
                int i16 = i14 - iArr6[1];
                if (i6 != 0 || i7 != 0) {
                    recyclerView6.J(i6, i7);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                if (overScroller.getCurrX() == overScroller.getFinalX()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (overScroller.getCurrY() == overScroller.getFinalY()) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (!overScroller.isFinished() && ((!z6 && i15 == 0) || (!z7 && i16 == 0))) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                SmoothScroller smoothScroller2 = RecyclerView.this.f4013p.f4051g;
                if ((smoothScroller2 == null || !smoothScroller2.g()) && z8) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i15 < 0) {
                            i8 = -currVelocity;
                        } else if (i15 > 0) {
                            i8 = currVelocity;
                        } else {
                            i8 = 0;
                        }
                        if (i16 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i16 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.a(i8, currVelocity);
                    }
                    if (RecyclerView.F0) {
                        RecyclerView.this.f4002j0.b();
                    }
                } else {
                    e();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.c cVar = recyclerView7.f4000i0;
                    if (cVar != null) {
                        cVar.f(recyclerView7, i6, i7);
                    }
                }
            }
            SmoothScroller smoothScroller3 = RecyclerView.this.f4013p.f4051g;
            if (smoothScroller3 != null && smoothScroller3.g()) {
                smoothScroller3.j(0, 0);
            }
            this.f4131h = false;
            if (this.f4132i) {
                d();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.t1(1);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class u {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.EMPTY_LIST;
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;

        @NonNull
        public final View itemView;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        u mShadowedHolder = null;
        u mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        p mScrapContainer = null;
        boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;

        @VisibleForTesting
        int mPendingAccessibilityState = -1;

        public u(View view) {
            if (view != null) {
                this.itemView = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        private void a() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = DesugarCollections.unmodifiableList(arrayList);
            }
        }

        void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(FLAG_ADAPTER_FULLUPDATE);
            } else if ((FLAG_ADAPTER_FULLUPDATE & this.mFlags) == 0) {
                a();
                this.mPayloads.add(obj);
            }
        }

        void addFlags(int i6) {
            this.mFlags = i6 | this.mFlags;
        }

        void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        boolean doesTransientStatePreventRecycling() {
            if ((this.mFlags & 16) == 0 && ViewCompat.R(this.itemView)) {
                return true;
            }
            return false;
        }

        void flagRemovedAndOffsetPosition(int i6, int i7, boolean z6) {
            addFlags(8);
            offsetPosition(i7, z6);
            this.mPosition = i6;
        }

        public final int getAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.c0(this);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i6 = this.mPreLayoutPosition;
            if (i6 == -1) {
                return this.mPosition;
            }
            return i6;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int i6 = this.mPreLayoutPosition;
            if (i6 == -1) {
                return this.mPosition;
            }
            return i6;
        }

        List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & FLAG_ADAPTER_FULLUPDATE) == 0) {
                List<Object> list = this.mPayloads;
                if (list != null && list.size() != 0) {
                    return this.mUnmodifiedPayloads;
                }
                return FULLUPDATE_PAYLOADS;
            }
            return FULLUPDATE_PAYLOADS;
        }

        boolean hasAnyOfTheFlags(int i6) {
            if ((i6 & this.mFlags) != 0) {
                return true;
            }
            return false;
        }

        boolean isAdapterPositionUnknown() {
            if ((this.mFlags & FLAG_ADAPTER_POSITION_UNKNOWN) == 0 && !isInvalid()) {
                return false;
            }
            return true;
        }

        boolean isAttachedToTransitionOverlay() {
            if (this.itemView.getParent() != null && this.itemView.getParent() != this.mOwnerRecyclerView) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isBound() {
            if ((this.mFlags & 1) != 0) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isInvalid() {
            if ((this.mFlags & 4) != 0) {
                return true;
            }
            return false;
        }

        public final boolean isRecyclable() {
            if ((this.mFlags & 16) == 0 && !ViewCompat.R(this.itemView)) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isRemoved() {
            if ((this.mFlags & 8) != 0) {
                return true;
            }
            return false;
        }

        boolean isScrap() {
            if (this.mScrapContainer != null) {
                return true;
            }
            return false;
        }

        boolean isTmpDetached() {
            if ((this.mFlags & FLAG_TMP_DETACHED) != 0) {
                return true;
            }
            return false;
        }

        boolean isUpdated() {
            if ((this.mFlags & 2) != 0) {
                return true;
            }
            return false;
        }

        boolean needsUpdate() {
            if ((this.mFlags & 2) != 0) {
                return true;
            }
            return false;
        }

        void offsetPosition(int i6, boolean z6) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z6) {
                this.mPreLayoutPosition += i6;
            }
            this.mPosition += i6;
            if (this.itemView.getLayoutParams() != null) {
                ((l) this.itemView.getLayoutParams()).f4093c = true;
            }
        }

        void onEnteredHiddenState(RecyclerView recyclerView) {
            int i6 = this.mPendingAccessibilityState;
            if (i6 != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i6;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = ViewCompat.z(this.itemView);
            }
            recyclerView.j1(this, 4);
        }

        void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.j1(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.s(this);
        }

        void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        void setFlags(int i6, int i7) {
            this.mFlags = (i6 & i7) | (this.mFlags & (~i7));
        }

        public final void setIsRecyclable(boolean z6) {
            int i6;
            int i7 = this.mIsRecyclableCount;
            if (z6) {
                i6 = i7 - 1;
            } else {
                i6 = i7 + 1;
            }
            this.mIsRecyclableCount = i6;
            if (i6 < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z6 && i6 == 1) {
                this.mFlags |= 16;
            } else if (z6 && i6 == 0) {
                this.mFlags &= -17;
            }
        }

        void setScrapContainer(p pVar, boolean z6) {
            this.mScrapContainer = pVar;
            this.mInChangeScrap = z6;
        }

        boolean shouldBeKeptAsChild() {
            if ((this.mFlags & 16) != 0) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean shouldIgnore() {
            if ((this.mFlags & 128) != 0) {
                return true;
            }
            return false;
        }

        void stopIgnoring() {
            this.mFlags &= -129;
        }

        public String toString() {
            String simpleName;
            String str;
            if (getClass().isAnonymousClass()) {
                simpleName = "ViewHolder";
            } else {
                simpleName = getClass().getSimpleName();
            }
            StringBuilder sb = new StringBuilder(simpleName + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb.append(" scrap ");
                if (this.mInChangeScrap) {
                    str = "[changeScrap]";
                } else {
                    str = "[attachedScrap]";
                }
                sb.append(str);
            }
            if (isInvalid()) {
                sb.append(" invalid");
            }
            if (!isBound()) {
                sb.append(" unbound");
            }
            if (needsUpdate()) {
                sb.append(" update");
            }
            if (isRemoved()) {
                sb.append(" removed");
            }
            if (shouldIgnore()) {
                sb.append(" ignored");
            }
            if (isTmpDetached()) {
                sb.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        void unScrap() {
            this.mScrapContainer.J(this);
        }

        boolean wasReturnedFromScrap() {
            if ((this.mFlags & 32) != 0) {
                return true;
            }
            return false;
        }
    }

    static {
        Class cls = Integer.TYPE;
        I0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        J0 = new c();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    private void B() {
        int i6 = this.C;
        this.C = 0;
        if (i6 != 0 && t0()) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain();
            obtain.setEventType(2048);
            AccessibilityEventCompat.b(obtain, i6);
            sendAccessibilityEventUnchecked(obtain);
        }
    }

    private void D() {
        boolean z6 = true;
        this.f4004k0.a(1);
        R(this.f4004k0);
        this.f4004k0.f4119j = false;
        q1();
        this.f3999i.f();
        G0();
        O0();
        d1();
        r rVar = this.f4004k0;
        if (!rVar.f4120k || !this.f4012o0) {
            z6 = false;
        }
        rVar.f4118i = z6;
        this.f4012o0 = false;
        this.f4010n0 = false;
        rVar.f4117h = rVar.f4121l;
        rVar.f4115f = this.f4011o.getItemCount();
        V(this.f4022t0);
        if (this.f4004k0.f4120k) {
            int g6 = this.f3997h.g();
            for (int i6 = 0; i6 < g6; i6++) {
                u g02 = g0(this.f3997h.f(i6));
                if (!g02.shouldIgnore() && (!g02.isInvalid() || this.f4011o.hasStableIds())) {
                    this.f3999i.e(g02, this.P.t(this.f4004k0, g02, ItemAnimator.e(g02), g02.getUnmodifiedPayloads()));
                    if (this.f4004k0.f4118i && g02.isUpdated() && !g02.isRemoved() && !g02.shouldIgnore() && !g02.isInvalid()) {
                        this.f3999i.c(d0(g02), g02);
                    }
                }
            }
        }
        if (this.f4004k0.f4121l) {
            e1();
            r rVar2 = this.f4004k0;
            boolean z7 = rVar2.f4116g;
            rVar2.f4116g = false;
            this.f4013p.X0(this.f3991e, rVar2);
            this.f4004k0.f4116g = z7;
            for (int i7 = 0; i7 < this.f3997h.g(); i7++) {
                u g03 = g0(this.f3997h.f(i7));
                if (!g03.shouldIgnore() && !this.f3999i.i(g03)) {
                    int e6 = ItemAnimator.e(g03);
                    boolean hasAnyOfTheFlags = g03.hasAnyOfTheFlags(8192);
                    if (!hasAnyOfTheFlags) {
                        e6 |= 4096;
                    }
                    ItemAnimator.a t6 = this.P.t(this.f4004k0, g03, e6, g03.getUnmodifiedPayloads());
                    if (hasAnyOfTheFlags) {
                        R0(g03, t6);
                    } else {
                        this.f3999i.a(g03, t6);
                    }
                }
            }
            t();
        } else {
            t();
        }
        H0();
        s1(false);
        this.f4004k0.f4114e = 2;
    }

    private void E() {
        boolean z6;
        q1();
        G0();
        this.f4004k0.a(6);
        this.f3995g.j();
        this.f4004k0.f4115f = this.f4011o.getItemCount();
        r rVar = this.f4004k0;
        rVar.f4113d = 0;
        rVar.f4117h = false;
        this.f4013p.X0(this.f3991e, rVar);
        r rVar2 = this.f4004k0;
        rVar2.f4116g = false;
        this.f3993f = null;
        if (rVar2.f4120k && this.P != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        rVar2.f4120k = z6;
        rVar2.f4114e = 4;
        H0();
        s1(false);
    }

    private void F() {
        RecyclerView recyclerView;
        this.f4004k0.a(4);
        q1();
        G0();
        r rVar = this.f4004k0;
        rVar.f4114e = 1;
        if (rVar.f4120k) {
            for (int g6 = this.f3997h.g() - 1; g6 >= 0; g6--) {
                u g02 = g0(this.f3997h.f(g6));
                if (!g02.shouldIgnore()) {
                    long d02 = d0(g02);
                    ItemAnimator.a s6 = this.P.s(this.f4004k0, g02);
                    u g7 = this.f3999i.g(d02);
                    if (g7 != null && !g7.shouldIgnore()) {
                        boolean h6 = this.f3999i.h(g7);
                        boolean h7 = this.f3999i.h(g02);
                        if (h6 && g7 == g02) {
                            this.f3999i.d(g02, s6);
                        } else {
                            ItemAnimator.a n6 = this.f3999i.n(g7);
                            this.f3999i.d(g02, s6);
                            ItemAnimator.a m6 = this.f3999i.m(g02);
                            if (n6 == null) {
                                l0(d02, g02, g7);
                            } else {
                                n(g7, g02, n6, m6, h6, h7);
                            }
                        }
                    } else {
                        this.f3999i.d(g02, s6);
                    }
                }
            }
            recyclerView = this;
            recyclerView.f3999i.o(recyclerView.A0);
        } else {
            recyclerView = this;
        }
        recyclerView.f4013p.l1(recyclerView.f3991e);
        r rVar2 = recyclerView.f4004k0;
        rVar2.f4112c = rVar2.f4115f;
        recyclerView.G = false;
        recyclerView.H = false;
        rVar2.f4120k = false;
        rVar2.f4121l = false;
        recyclerView.f4013p.f4052h = false;
        ArrayList arrayList = recyclerView.f3991e.f4102b;
        if (arrayList != null) {
            arrayList.clear();
        }
        LayoutManager layoutManager = recyclerView.f4013p;
        if (layoutManager.f4058n) {
            layoutManager.f4057m = 0;
            layoutManager.f4058n = false;
            recyclerView.f3991e.K();
        }
        recyclerView.f4013p.Y0(recyclerView.f4004k0);
        H0();
        s1(false);
        recyclerView.f3999i.f();
        int[] iArr = recyclerView.f4022t0;
        if (y(iArr[0], iArr[1])) {
            J(0, 0);
        }
        S0();
        b1();
    }

    private void J0(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.R) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.R = motionEvent.getPointerId(i6);
            int x6 = (int) (motionEvent.getX(i6) + 0.5f);
            this.V = x6;
            this.T = x6;
            int y6 = (int) (motionEvent.getY(i6) + 0.5f);
            this.W = y6;
            this.U = y6;
        }
    }

    private boolean L(MotionEvent motionEvent) {
        OnItemTouchListener onItemTouchListener = this.f4021t;
        if (onItemTouchListener == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return U(motionEvent);
        }
        onItemTouchListener.a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f4021t = null;
        }
        return true;
    }

    private boolean N0() {
        if (this.P != null && this.f4013p.L1()) {
            return true;
        }
        return false;
    }

    private void O0() {
        boolean z6;
        boolean z7;
        boolean z8;
        if (this.G) {
            this.f3995g.y();
            if (this.H) {
                this.f4013p.S0(this);
            }
        }
        if (N0()) {
            this.f3995g.w();
        } else {
            this.f3995g.j();
        }
        boolean z9 = true;
        if (!this.f4010n0 && !this.f4012o0) {
            z6 = false;
        } else {
            z6 = true;
        }
        r rVar = this.f4004k0;
        if (this.f4029x && this.P != null && (((z8 = this.G) || z6 || this.f4013p.f4052h) && (!z8 || this.f4011o.hasStableIds()))) {
            z7 = true;
        } else {
            z7 = false;
        }
        rVar.f4120k = z7;
        r rVar2 = this.f4004k0;
        if (!rVar2.f4120k || !z6 || this.G || !N0()) {
            z9 = false;
        }
        rVar2.f4121l = z9;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void Q0(float f6, float f7, float f8, float f9) {
        boolean z6;
        boolean z7 = true;
        if (f7 < 0.0f) {
            N();
            androidx.core.widget.d.c(this.L, (-f7) / getWidth(), 1.0f - (f8 / getHeight()));
        } else if (f7 > 0.0f) {
            O();
            androidx.core.widget.d.c(this.N, f7 / getWidth(), f8 / getHeight());
        } else {
            z6 = false;
            if (f9 >= 0.0f) {
                P();
                androidx.core.widget.d.c(this.M, (-f9) / getHeight(), f6 / getWidth());
            } else if (f9 > 0.0f) {
                M();
                androidx.core.widget.d.c(this.O, f9 / getHeight(), 1.0f - (f6 / getWidth()));
            } else {
                z7 = z6;
            }
            if (z7 && f7 == 0.0f && f9 == 0.0f) {
                return;
            }
            ViewCompat.g0(this);
        }
        z6 = true;
        if (f9 >= 0.0f) {
        }
        if (z7) {
        }
        ViewCompat.g0(this);
    }

    private void S0() {
        u uVar;
        View findViewById;
        if (this.f3996g0 && this.f4011o != null && hasFocus() && getDescendantFocusability() != 393216) {
            if (getDescendantFocusability() != 131072 || !isFocused()) {
                if (!isFocused()) {
                    View focusedChild = getFocusedChild();
                    if (H0 && (focusedChild.getParent() == null || !focusedChild.hasFocus())) {
                        if (this.f3997h.g() == 0) {
                            requestFocus();
                            return;
                        }
                    } else if (!this.f3997h.n(focusedChild)) {
                        return;
                    }
                }
                View view = null;
                if (this.f4004k0.f4123n != -1 && this.f4011o.hasStableIds()) {
                    uVar = Z(this.f4004k0.f4123n);
                } else {
                    uVar = null;
                }
                if (uVar != null && !this.f3997h.n(uVar.itemView) && uVar.itemView.hasFocusable()) {
                    view = uVar.itemView;
                } else if (this.f3997h.g() > 0) {
                    view = X();
                }
                if (view != null) {
                    int i6 = this.f4004k0.f4124o;
                    if (i6 != -1 && (findViewById = view.findViewById(i6)) != null && findViewById.isFocusable()) {
                        view = findViewById;
                    }
                    view.requestFocus();
                }
            }
        }
    }

    private void T0() {
        boolean z6;
        EdgeEffect edgeEffect = this.L;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z6 = this.L.isFinished();
        } else {
            z6 = false;
        }
        EdgeEffect edgeEffect2 = this.M;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z6 |= this.M.isFinished();
        }
        EdgeEffect edgeEffect3 = this.N;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z6 |= this.N.isFinished();
        }
        EdgeEffect edgeEffect4 = this.O;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z6 |= this.O.isFinished();
        }
        if (z6) {
            ViewCompat.g0(this);
        }
    }

    private boolean U(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f4019s.size();
        for (int i6 = 0; i6 < size; i6++) {
            OnItemTouchListener onItemTouchListener = (OnItemTouchListener) this.f4019s.get(i6);
            if (onItemTouchListener.b(this, motionEvent) && action != 3) {
                this.f4021t = onItemTouchListener;
                return true;
            }
        }
        return false;
    }

    private void V(int[] iArr) {
        int g6 = this.f3997h.g();
        if (g6 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i6 = Integer.MAX_VALUE;
        int i7 = Integer.MIN_VALUE;
        for (int i8 = 0; i8 < g6; i8++) {
            u g02 = g0(this.f3997h.f(i8));
            if (!g02.shouldIgnore()) {
                int layoutPosition = g02.getLayoutPosition();
                if (layoutPosition < i6) {
                    i6 = layoutPosition;
                }
                if (layoutPosition > i7) {
                    i7 = layoutPosition;
                }
            }
        }
        iArr[0] = i6;
        iArr[1] = i7;
    }

    static RecyclerView W(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            RecyclerView W = W(viewGroup.getChildAt(i6));
            if (W != null) {
                return W;
            }
        }
        return null;
    }

    private View X() {
        u Y;
        r rVar = this.f4004k0;
        int i6 = rVar.f4122m;
        if (i6 == -1) {
            i6 = 0;
        }
        int b7 = rVar.b();
        for (int i7 = i6; i7 < b7; i7++) {
            u Y2 = Y(i7);
            if (Y2 == null) {
                break;
            }
            if (Y2.itemView.hasFocusable()) {
                return Y2.itemView;
            }
        }
        int min = Math.min(b7, i6);
        do {
            min--;
            if (min < 0 || (Y = Y(min)) == null) {
                return null;
            }
        } while (!Y.itemView.hasFocusable());
        return Y.itemView;
    }

    private void a1(View view, View view2) {
        View view3;
        boolean z6;
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view;
        }
        this.f4005l.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof l) {
            l lVar = (l) layoutParams;
            if (!lVar.f4093c) {
                Rect rect = lVar.f4092b;
                Rect rect2 = this.f4005l;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f4005l);
            offsetRectIntoDescendantCoords(view, this.f4005l);
        }
        LayoutManager layoutManager = this.f4013p;
        Rect rect3 = this.f4005l;
        boolean z7 = !this.f4029x;
        if (view2 == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        layoutManager.s1(this, view, rect3, z7, z6);
    }

    private void b1() {
        r rVar = this.f4004k0;
        rVar.f4123n = -1L;
        rVar.f4122m = -1;
        rVar.f4124o = -1;
    }

    private void c1() {
        VelocityTracker velocityTracker = this.S;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        t1(0);
        T0();
    }

    private void d1() {
        View view;
        long j6;
        int adapterPosition;
        u uVar = null;
        if (this.f3996g0 && hasFocus() && this.f4011o != null) {
            view = getFocusedChild();
        } else {
            view = null;
        }
        if (view != null) {
            uVar = T(view);
        }
        if (uVar == null) {
            b1();
            return;
        }
        r rVar = this.f4004k0;
        if (this.f4011o.hasStableIds()) {
            j6 = uVar.getItemId();
        } else {
            j6 = -1;
        }
        rVar.f4123n = j6;
        r rVar2 = this.f4004k0;
        if (this.G) {
            adapterPosition = -1;
        } else if (uVar.isRemoved()) {
            adapterPosition = uVar.mOldPosition;
        } else {
            adapterPosition = uVar.getAdapterPosition();
        }
        rVar2.f4122m = adapterPosition;
        this.f4004k0.f4124o = i0(uVar.itemView);
    }

    private void g(u uVar) {
        boolean z6;
        View view = uVar.itemView;
        if (view.getParent() == this) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f3991e.J(f0(view));
        if (uVar.isTmpDetached()) {
            this.f3997h.c(view, -1, view.getLayoutParams(), true);
        } else if (!z6) {
            this.f3997h.b(view, true);
        } else {
            this.f3997h.k(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static u g0(View view) {
        if (view == null) {
            return null;
        }
        return ((l) view.getLayoutParams()).f4091a;
    }

    private androidx.core.view.l getScrollingChildHelper() {
        if (this.f4024u0 == null) {
            this.f4024u0 = new androidx.core.view.l(this);
        }
        return this.f4024u0;
    }

    static void h0(View view, Rect rect) {
        l lVar = (l) view.getLayoutParams();
        Rect rect2 = lVar.f4092b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) lVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) lVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) lVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) lVar).bottomMargin);
    }

    private int i0(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private void i1(g gVar, boolean z6, boolean z7) {
        g gVar2 = this.f4011o;
        if (gVar2 != null) {
            gVar2.unregisterAdapterDataObserver(this.f3987b);
            this.f4011o.onDetachedFromRecyclerView(this);
        }
        if (!z6 || z7) {
            U0();
        }
        this.f3995g.y();
        g gVar3 = this.f4011o;
        this.f4011o = gVar;
        if (gVar != null) {
            gVar.registerAdapterDataObserver(this.f3987b);
            gVar.onAttachedToRecyclerView(this);
        }
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            layoutManager.E0(gVar3, this.f4011o);
        }
        this.f3991e.x(gVar3, this.f4011o, z6);
        this.f4004k0.f4116g = true;
    }

    private String j0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void l0(long j6, u uVar, u uVar2) {
        int g6 = this.f3997h.g();
        for (int i6 = 0; i6 < g6; i6++) {
            u g02 = g0(this.f3997h.f(i6));
            if (g02 != uVar && d0(g02) == j6) {
                g gVar = this.f4011o;
                if (gVar != null && gVar.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + g02 + " \n View Holder 2:" + uVar + Q());
                }
                throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + g02 + " \n View Holder 2:" + uVar + Q());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + uVar2 + " cannot be found but it is necessary for " + uVar + Q());
    }

    private void n(u uVar, u uVar2, ItemAnimator.a aVar, ItemAnimator.a aVar2, boolean z6, boolean z7) {
        uVar.setIsRecyclable(false);
        if (z6) {
            g(uVar);
        }
        if (uVar != uVar2) {
            if (z7) {
                g(uVar2);
            }
            uVar.mShadowedHolder = uVar2;
            g(uVar);
            this.f3991e.J(uVar);
            uVar2.setIsRecyclable(false);
            uVar2.mShadowingHolder = uVar;
        }
        if (this.P.b(uVar, uVar2, aVar, aVar2)) {
            M0();
        }
    }

    private boolean n0() {
        int g6 = this.f3997h.g();
        for (int i6 = 0; i6 < g6; i6++) {
            u g02 = g0(this.f3997h.f(i6));
            if (g02 != null && !g02.shouldIgnore() && g02.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    private void p0() {
        if (ViewCompat.A(this) == 0) {
            ViewCompat.A0(this, 8);
        }
    }

    private void q0() {
        this.f3997h = new ChildHelper(new e());
    }

    private void r() {
        c1();
        setScrollState(0);
    }

    static void s(u uVar) {
        WeakReference<RecyclerView> weakReference = uVar.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView != uVar.itemView) {
                    Object parent = recyclerView.getParent();
                    if (parent instanceof View) {
                        recyclerView = (View) parent;
                    } else {
                        recyclerView = null;
                    }
                } else {
                    return;
                }
            }
            uVar.mNestedRecyclerView = null;
        }
    }

    private boolean v0(View view, View view2, int i6) {
        int i7;
        int i8;
        if (view2 == null || view2 == this || S(view2) == null) {
            return false;
        }
        if (view == null || S(view) == null) {
            return true;
        }
        this.f4005l.set(0, 0, view.getWidth(), view.getHeight());
        this.f4007m.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f4005l);
        offsetDescendantRectToMyCoords(view2, this.f4007m);
        char c7 = 65535;
        if (this.f4013p.Z() == 1) {
            i7 = -1;
        } else {
            i7 = 1;
        }
        Rect rect = this.f4005l;
        int i9 = rect.left;
        Rect rect2 = this.f4007m;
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
            c7 = 1;
        } else {
            int i15 = rect.bottom;
            int i16 = rect2.bottom;
            if ((i15 <= i16 && i13 < i16) || i13 <= i14) {
                c7 = 0;
            }
        }
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 17) {
                    if (i6 != 33) {
                        if (i6 != 66) {
                            if (i6 == 130) {
                                if (c7 <= 0) {
                                    return false;
                                }
                                return true;
                            }
                            throw new IllegalArgumentException("Invalid direction: " + i6 + Q());
                        }
                        if (i8 <= 0) {
                            return false;
                        }
                        return true;
                    }
                    if (c7 >= 0) {
                        return false;
                    }
                    return true;
                }
                if (i8 >= 0) {
                    return false;
                }
                return true;
            }
            if (c7 <= 0 && (c7 != 0 || i8 * i7 < 0)) {
                return false;
            }
            return true;
        }
        if (c7 >= 0 && (c7 != 0 || i8 * i7 > 0)) {
            return false;
        }
        return true;
    }

    private void v1() {
        this.f3998h0.g();
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            layoutManager.K1();
        }
    }

    private void w(Context context, String str, AttributeSet attributeSet, int i6, int i7) {
        ClassLoader classLoader;
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                String j02 = j0(context, trim);
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> asSubclass = Class.forName(j02, false, classLoader).asSubclass(LayoutManager.class);
                    try {
                        constructor = asSubclass.getConstructor(I0);
                        objArr = new Object[]{context, attributeSet, Integer.valueOf(i6), Integer.valueOf(i7)};
                    } catch (NoSuchMethodException e6) {
                        objArr = null;
                        try {
                            constructor = asSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e7) {
                            e7.initCause(e6);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + j02, e7);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((LayoutManager) constructor.newInstance(objArr));
                } catch (ClassCastException e8) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + j02, e8);
                } catch (ClassNotFoundException e9) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + j02, e9);
                } catch (IllegalAccessException e10) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + j02, e10);
                } catch (InstantiationException e11) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + j02, e11);
                } catch (InvocationTargetException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + j02, e12);
                }
            }
        }
    }

    private boolean y(int i6, int i7) {
        V(this.f4022t0);
        int[] iArr = this.f4022t0;
        if (iArr[0] == i6 && iArr[1] == i7) {
            return false;
        }
        return true;
    }

    void A(View view) {
        u g02 = g0(view);
        F0(view);
        g gVar = this.f4011o;
        if (gVar != null && g02 != null) {
            gVar.onViewDetachedFromWindow(g02);
        }
        List list = this.F;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((OnChildAttachStateChangeListener) this.F.get(size)).a(view);
            }
        }
    }

    public void A0(int i6) {
        int g6 = this.f3997h.g();
        for (int i7 = 0; i7 < g6; i7++) {
            this.f3997h.f(i7).offsetTopAndBottom(i6);
        }
    }

    void B0(int i6, int i7) {
        int j6 = this.f3997h.j();
        for (int i8 = 0; i8 < j6; i8++) {
            u g02 = g0(this.f3997h.i(i8));
            if (g02 != null && !g02.shouldIgnore() && g02.mPosition >= i6) {
                g02.offsetPosition(i7, false);
                this.f4004k0.f4116g = true;
            }
        }
        this.f3991e.u(i6, i7);
        requestLayout();
    }

    void C() {
        if (this.f4011o == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f4013p == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        r rVar = this.f4004k0;
        rVar.f4119j = false;
        if (rVar.f4114e == 1) {
            D();
            this.f4013p.z1(this);
            E();
        } else if (!this.f3995g.q() && this.f4013p.o0() == getWidth() && this.f4013p.W() == getHeight()) {
            this.f4013p.z1(this);
        } else {
            this.f4013p.z1(this);
            E();
        }
        F();
    }

    void C0(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int j6 = this.f3997h.j();
        if (i6 < i7) {
            i10 = -1;
            i9 = i6;
            i8 = i7;
        } else {
            i8 = i6;
            i9 = i7;
            i10 = 1;
        }
        for (int i12 = 0; i12 < j6; i12++) {
            u g02 = g0(this.f3997h.i(i12));
            if (g02 != null && (i11 = g02.mPosition) >= i9 && i11 <= i8) {
                if (i11 == i6) {
                    g02.offsetPosition(i7 - i6, false);
                } else {
                    g02.offsetPosition(i10, false);
                }
                this.f4004k0.f4116g = true;
            }
        }
        this.f3991e.v(i6, i7);
        requestLayout();
    }

    void D0(int i6, int i7, boolean z6) {
        int i8 = i6 + i7;
        int j6 = this.f3997h.j();
        for (int i9 = 0; i9 < j6; i9++) {
            u g02 = g0(this.f3997h.i(i9));
            if (g02 != null && !g02.shouldIgnore()) {
                int i10 = g02.mPosition;
                if (i10 >= i8) {
                    g02.offsetPosition(-i7, z6);
                    this.f4004k0.f4116g = true;
                } else if (i10 >= i6) {
                    g02.flagRemovedAndOffsetPosition(i6 - 1, -i7, z6);
                    this.f4004k0.f4116g = true;
                }
            }
        }
        this.f3991e.w(i6, i7, z6);
        requestLayout();
    }

    public boolean G(int i6, int i7, int[] iArr, int[] iArr2, int i8) {
        return getScrollingChildHelper().d(i6, i7, iArr, iArr2, i8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G0() {
        this.I++;
    }

    public final void H(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        getScrollingChildHelper().e(i6, i7, i8, i9, iArr, i10, iArr2);
    }

    void H0() {
        I0(true);
    }

    void I(int i6) {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            layoutManager.e1(i6);
        }
        K0(i6);
        n nVar = this.f4006l0;
        if (nVar != null) {
            nVar.a(this, i6);
        }
        List list = this.f4008m0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((n) this.f4008m0.get(size)).a(this, i6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I0(boolean z6) {
        int i6 = this.I - 1;
        this.I = i6;
        if (i6 < 1) {
            this.I = 0;
            if (z6) {
                B();
                K();
            }
        }
    }

    void J(int i6, int i7) {
        this.J++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i6, scrollY - i7);
        L0(i6, i7);
        n nVar = this.f4006l0;
        if (nVar != null) {
            nVar.b(this, i6, i7);
        }
        List list = this.f4008m0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((n) this.f4008m0.get(size)).b(this, i6, i7);
            }
        }
        this.J--;
    }

    void K() {
        int i6;
        for (int size = this.f4032y0.size() - 1; size >= 0; size--) {
            u uVar = (u) this.f4032y0.get(size);
            if (uVar.itemView.getParent() == this && !uVar.shouldIgnore() && (i6 = uVar.mPendingAccessibilityState) != -1) {
                ViewCompat.z0(uVar.itemView, i6);
                uVar.mPendingAccessibilityState = -1;
            }
        }
        this.f4032y0.clear();
    }

    void M() {
        if (this.O != null) {
            return;
        }
        EdgeEffect a7 = this.K.a(this, 3);
        this.O = a7;
        if (this.f4001j) {
            a7.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a7.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void M0() {
        if (!this.f4016q0 && this.f4023u) {
            ViewCompat.h0(this, this.f4034z0);
            this.f4016q0 = true;
        }
    }

    void N() {
        if (this.L != null) {
            return;
        }
        EdgeEffect a7 = this.K.a(this, 0);
        this.L = a7;
        if (this.f4001j) {
            a7.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a7.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void O() {
        if (this.N != null) {
            return;
        }
        EdgeEffect a7 = this.K.a(this, 2);
        this.N = a7;
        if (this.f4001j) {
            a7.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a7.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void P() {
        if (this.M != null) {
            return;
        }
        EdgeEffect a7 = this.K.a(this, 1);
        this.M = a7;
        if (this.f4001j) {
            a7.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a7.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void P0(boolean z6) {
        this.H = z6 | this.H;
        this.G = true;
        y0();
    }

    String Q() {
        return " " + super.toString() + ", adapter:" + this.f4011o + ", layout:" + this.f4013p + ", context:" + getContext();
    }

    final void R(r rVar) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.f3998h0.f4129f;
            rVar.f4125p = overScroller.getFinalX() - overScroller.getCurrX();
            rVar.f4126q = overScroller.getFinalY() - overScroller.getCurrY();
        } else {
            rVar.f4125p = 0;
            rVar.f4126q = 0;
        }
    }

    void R0(u uVar, ItemAnimator.a aVar) {
        uVar.setFlags(0, 8192);
        if (this.f4004k0.f4118i && uVar.isUpdated() && !uVar.isRemoved() && !uVar.shouldIgnore()) {
            this.f3999i.c(d0(uVar), uVar);
        }
        this.f3999i.e(uVar, aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View S(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return null;
    }

    public u T(View view) {
        View S = S(view);
        if (S == null) {
            return null;
        }
        return f0(S);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U0() {
        ItemAnimator itemAnimator = this.P;
        if (itemAnimator != null) {
            itemAnimator.k();
        }
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            layoutManager.k1(this.f3991e);
            this.f4013p.l1(this.f3991e);
        }
        this.f3991e.c();
    }

    boolean V0(View view) {
        q1();
        boolean r6 = this.f3997h.r(view);
        if (r6) {
            u g02 = g0(view);
            this.f3991e.J(g02);
            this.f3991e.C(g02);
        }
        s1(!r6);
        return r6;
    }

    public void W0(k kVar) {
        boolean z6;
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            layoutManager.g("Cannot remove item decoration during a scroll  or layout");
        }
        this.f4017r.remove(kVar);
        if (this.f4017r.isEmpty()) {
            if (getOverScrollMode() == 2) {
                z6 = true;
            } else {
                z6 = false;
            }
            setWillNotDraw(z6);
        }
        x0();
        requestLayout();
    }

    public void X0(OnItemTouchListener onItemTouchListener) {
        this.f4019s.remove(onItemTouchListener);
        if (this.f4021t == onItemTouchListener) {
            this.f4021t = null;
        }
    }

    public u Y(int i6) {
        u uVar = null;
        if (this.G) {
            return null;
        }
        int j6 = this.f3997h.j();
        for (int i7 = 0; i7 < j6; i7++) {
            u g02 = g0(this.f3997h.i(i7));
            if (g02 != null && !g02.isRemoved() && c0(g02) == i6) {
                if (this.f3997h.n(g02.itemView)) {
                    uVar = g02;
                } else {
                    return g02;
                }
            }
        }
        return uVar;
    }

    public void Y0(n nVar) {
        List list = this.f4008m0;
        if (list != null) {
            list.remove(nVar);
        }
    }

    public u Z(long j6) {
        g gVar = this.f4011o;
        u uVar = null;
        if (gVar != null && gVar.hasStableIds()) {
            int j7 = this.f3997h.j();
            for (int i6 = 0; i6 < j7; i6++) {
                u g02 = g0(this.f3997h.i(i6));
                if (g02 != null && !g02.isRemoved() && g02.getItemId() == j6) {
                    if (this.f3997h.n(g02.itemView)) {
                        uVar = g02;
                    } else {
                        return g02;
                    }
                }
            }
        }
        return uVar;
    }

    void Z0() {
        u uVar;
        int g6 = this.f3997h.g();
        for (int i6 = 0; i6 < g6; i6++) {
            View f6 = this.f3997h.f(i6);
            u f02 = f0(f6);
            if (f02 != null && (uVar = f02.mShadowingHolder) != null) {
                View view = uVar.itemView;
                int left = f6.getLeft();
                int top = f6.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    void a(int i6, int i7) {
        if (i6 < 0) {
            N();
            if (this.L.isFinished()) {
                this.L.onAbsorb(-i6);
            }
        } else if (i6 > 0) {
            O();
            if (this.N.isFinished()) {
                this.N.onAbsorb(i6);
            }
        }
        if (i7 < 0) {
            P();
            if (this.M.isFinished()) {
                this.M.onAbsorb(-i7);
            }
        } else if (i7 > 0) {
            M();
            if (this.O.isFinished()) {
                this.O.onAbsorb(i7);
            }
        }
        if (i6 == 0 && i7 == 0) {
            return;
        }
        ViewCompat.g0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    u a0(int i6, boolean z6) {
        int j6 = this.f3997h.j();
        u uVar = null;
        for (int i7 = 0; i7 < j6; i7++) {
            u g02 = g0(this.f3997h.i(i7));
            if (g02 != null && !g02.isRemoved()) {
                if (z6) {
                    if (g02.mPosition != i6) {
                        continue;
                    }
                    if (!this.f3997h.n(g02.itemView)) {
                        uVar = g02;
                    } else {
                        return g02;
                    }
                } else {
                    if (g02.getLayoutPosition() != i6) {
                        continue;
                    }
                    if (!this.f3997h.n(g02.itemView)) {
                    }
                }
            }
        }
        return uVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i6, int i7) {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null && layoutManager.F0(this, arrayList, i6, i7)) {
            return;
        }
        super.addFocusables(arrayList, i6, i7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean b0(int i6, int i7) {
        boolean z6;
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.A) {
            return false;
        }
        int k6 = layoutManager.k();
        boolean l6 = this.f4013p.l();
        if (k6 == 0 || Math.abs(i6) < this.f3989c0) {
            i6 = 0;
        }
        if (!l6 || Math.abs(i7) < this.f3989c0) {
            i7 = 0;
        }
        if (i6 == 0 && i7 == 0) {
            return false;
        }
        float f6 = i6;
        float f7 = i7;
        if (!dispatchNestedPreFling(f6, f7)) {
            if (k6 == 0 && !l6) {
                z6 = false;
            } else {
                z6 = true;
            }
            dispatchNestedFling(f6, f7, z6);
            m mVar = this.f3988b0;
            if (mVar != null && mVar.a(i6, i7)) {
                return true;
            }
            if (z6) {
                if (l6) {
                    k6 = (k6 == true ? 1 : 0) | 2;
                }
                r1(k6, 1);
                int i8 = this.f3990d0;
                int max = Math.max(-i8, Math.min(i6, i8));
                int i9 = this.f3990d0;
                this.f3998h0.c(max, Math.max(-i9, Math.min(i7, i9)));
                return true;
            }
        }
        return false;
    }

    int c0(u uVar) {
        if (!uVar.hasAnyOfTheFlags(524) && uVar.isBound()) {
            return this.f3995g.e(uVar.mPosition);
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof l) && this.f4013p.m((l) layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null || !layoutManager.k()) {
            return 0;
        }
        return this.f4013p.q(this.f4004k0);
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null || !layoutManager.k()) {
            return 0;
        }
        return this.f4013p.r(this.f4004k0);
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null || !layoutManager.k()) {
            return 0;
        }
        return this.f4013p.s(this.f4004k0);
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null || !layoutManager.l()) {
            return 0;
        }
        return this.f4013p.t(this.f4004k0);
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null || !layoutManager.l()) {
            return 0;
        }
        return this.f4013p.u(this.f4004k0);
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null || !layoutManager.l()) {
            return 0;
        }
        return this.f4013p.v(this.f4004k0);
    }

    long d0(u uVar) {
        if (this.f4011o.hasStableIds()) {
            return uVar.getItemId();
        }
        return uVar.mPosition;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f6, float f7, boolean z6) {
        return getScrollingChildHelper().a(f6, f7, z6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f6, float f7) {
        return getScrollingChildHelper().b(f6, f7);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i6, i7, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return getScrollingChildHelper().f(i6, i7, i8, i9, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z6;
        int i6;
        boolean z7;
        boolean z8;
        int i7;
        super.draw(canvas);
        int size = this.f4017r.size();
        boolean z9 = false;
        for (int i8 = 0; i8 < size; i8++) {
            ((k) this.f4017r.get(i8)).i(canvas, this, this.f4004k0);
        }
        EdgeEffect edgeEffect = this.L;
        boolean z10 = true;
        if (edgeEffect != null && !edgeEffect.isFinished()) {
            int save = canvas.save();
            if (this.f4001j) {
                i7 = getPaddingBottom();
            } else {
                i7 = 0;
            }
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + i7, 0.0f);
            EdgeEffect edgeEffect2 = this.L;
            if (edgeEffect2 != null && edgeEffect2.draw(canvas)) {
                z6 = true;
            } else {
                z6 = false;
            }
            canvas.restoreToCount(save);
        } else {
            z6 = false;
        }
        EdgeEffect edgeEffect3 = this.M;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f4001j) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.M;
            if (edgeEffect4 != null && edgeEffect4.draw(canvas)) {
                z8 = true;
            } else {
                z8 = false;
            }
            z6 |= z8;
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.N;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            if (this.f4001j) {
                i6 = getPaddingTop();
            } else {
                i6 = 0;
            }
            canvas.rotate(90.0f);
            canvas.translate(-i6, -width);
            EdgeEffect edgeEffect6 = this.N;
            if (edgeEffect6 != null && edgeEffect6.draw(canvas)) {
                z7 = true;
            } else {
                z7 = false;
            }
            z6 |= z7;
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.O;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f4001j) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.O;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z9 = true;
            }
            z6 |= z9;
            canvas.restoreToCount(save4);
        }
        if (z6 || this.P == null || this.f4017r.size() <= 0 || !this.P.p()) {
            z10 = z6;
        }
        if (z10) {
            ViewCompat.g0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j6) {
        return super.drawChild(canvas, view, j6);
    }

    public int e0(View view) {
        u g02 = g0(view);
        if (g02 != null) {
            return g02.getLayoutPosition();
        }
        return -1;
    }

    void e1() {
        int j6 = this.f3997h.j();
        for (int i6 = 0; i6 < j6; i6++) {
            u g02 = g0(this.f3997h.i(i6));
            if (!g02.shouldIgnore()) {
                g02.saveOldPosition();
            }
        }
    }

    public u f0(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent != this) {
            throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
        }
        return g0(view);
    }

    boolean f1(int i6, int i7, MotionEvent motionEvent) {
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z6;
        v();
        if (this.f4011o != null) {
            int[] iArr = this.f4030x0;
            iArr[0] = 0;
            iArr[1] = 0;
            g1(i6, i7, iArr);
            int[] iArr2 = this.f4030x0;
            int i12 = iArr2[0];
            int i13 = iArr2[1];
            i10 = i6 - i12;
            i11 = i7 - i13;
            i9 = i13;
            i8 = i12;
        } else {
            i8 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 0;
        }
        if (!this.f4017r.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f4030x0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        H(i8, i9, i10, i11, this.f4026v0, 0, iArr3);
        int[] iArr4 = this.f4030x0;
        int i14 = iArr4[0];
        int i15 = i10 - i14;
        int i16 = iArr4[1];
        int i17 = i11 - i16;
        if (i14 == 0 && i16 == 0) {
            z6 = false;
        } else {
            z6 = true;
        }
        int i18 = this.V;
        int[] iArr5 = this.f4026v0;
        int i19 = iArr5[0];
        this.V = i18 - i19;
        int i20 = this.W;
        int i21 = iArr5[1];
        this.W = i20 - i21;
        int[] iArr6 = this.f4028w0;
        iArr6[0] = iArr6[0] + i19;
        iArr6[1] = iArr6[1] + i21;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !androidx.core.view.k.a(motionEvent, 8194)) {
                Q0(motionEvent.getX(), i15, motionEvent.getY(), i17);
            }
            u(i6, i7);
        }
        if (i8 != 0 || i9 != 0) {
            J(i8, i9);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (z6 || i8 != 0 || i9 != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i6) {
        boolean z6;
        View view2;
        boolean z7;
        boolean z8;
        boolean z9;
        int i7;
        int i8;
        View Q0 = this.f4013p.Q0(view, i6);
        if (Q0 != null) {
            return Q0;
        }
        boolean z10 = true;
        if (this.f4011o != null && this.f4013p != null && !u0() && !this.A) {
            z6 = true;
        } else {
            z6 = false;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z6 && (i6 == 2 || i6 == 1)) {
            if (this.f4013p.l()) {
                if (i6 == 2) {
                    i8 = 130;
                } else {
                    i8 = 33;
                }
                if (focusFinder.findNextFocus(this, view, i8) == null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (G0) {
                    i6 = i8;
                }
            } else {
                z7 = false;
            }
            if (!z7 && this.f4013p.k()) {
                if (this.f4013p.Z() == 1) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (i6 == 2) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z8 ^ z9) {
                    i7 = 66;
                } else {
                    i7 = 17;
                }
                if (focusFinder.findNextFocus(this, view, i7) != null) {
                    z10 = false;
                }
                if (G0) {
                    i6 = i7;
                }
                z7 = z10;
            }
            if (z7) {
                v();
                if (S(view) == null) {
                    return null;
                }
                q1();
                this.f4013p.J0(view, i6, this.f3991e, this.f4004k0);
                s1(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i6);
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i6);
            if (findNextFocus == null && z6) {
                v();
                if (S(view) == null) {
                    return null;
                }
                q1();
                view2 = this.f4013p.J0(view, i6, this.f3991e, this.f4004k0);
                s1(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 != null && !view2.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i6);
            }
            a1(view2, null);
            return view;
        }
        if (v0(view, view2, i6)) {
            return view2;
        }
        return super.focusSearch(view, i6);
    }

    void g1(int i6, int i7, int[] iArr) {
        int i8;
        int i9;
        q1();
        G0();
        androidx.core.os.k.a("RV Scroll");
        R(this.f4004k0);
        if (i6 != 0) {
            i8 = this.f4013p.w1(i6, this.f3991e, this.f4004k0);
        } else {
            i8 = 0;
        }
        if (i7 != 0) {
            i9 = this.f4013p.y1(i7, this.f3991e, this.f4004k0);
        } else {
            i9 = 0;
        }
        androidx.core.os.k.b();
        Z0();
        H0();
        s1(false);
        if (iArr != null) {
            iArr[0] = i8;
            iArr[1] = i9;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            return layoutManager.D();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + Q());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            return layoutManager.E(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + Q());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    @Nullable
    public g getAdapter() {
        return this.f4011o;
    }

    @Override // android.view.View
    public int getBaseline() {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            return layoutManager.G();
        }
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i6, int i7) {
        ChildDrawingOrderCallback childDrawingOrderCallback = this.f4020s0;
        if (childDrawingOrderCallback == null) {
            return super.getChildDrawingOrder(i6, i7);
        }
        return childDrawingOrderCallback.a(i6, i7);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f4001j;
    }

    @Nullable
    public androidx.recyclerview.widget.h getCompatAccessibilityDelegate() {
        return this.f4018r0;
    }

    @NonNull
    public EdgeEffectFactory getEdgeEffectFactory() {
        return this.K;
    }

    @Nullable
    public ItemAnimator getItemAnimator() {
        return this.P;
    }

    public int getItemDecorationCount() {
        return this.f4017r.size();
    }

    @Nullable
    public LayoutManager getLayoutManager() {
        return this.f4013p;
    }

    public int getMaxFlingVelocity() {
        return this.f3990d0;
    }

    public int getMinFlingVelocity() {
        return this.f3989c0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getNanoTime() {
        if (F0) {
            return System.nanoTime();
        }
        return 0L;
    }

    @Nullable
    public m getOnFlingListener() {
        return this.f3988b0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f3996g0;
    }

    @NonNull
    public o getRecycledViewPool() {
        return this.f3991e.i();
    }

    public int getScrollState() {
        return this.Q;
    }

    public void h(k kVar) {
        i(kVar, -1);
    }

    public void h1(int i6) {
        if (this.A) {
            return;
        }
        u1();
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            layoutManager.x1(i6);
            awakenScrollBars();
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public void i(k kVar, int i6) {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            layoutManager.g("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f4017r.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i6 < 0) {
            this.f4017r.add(kVar);
        } else {
            this.f4017r.add(i6, kVar);
        }
        x0();
        requestLayout();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f4023u;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.A;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(OnChildAttachStateChangeListener onChildAttachStateChangeListener) {
        if (this.F == null) {
            this.F = new ArrayList();
        }
        this.F.add(onChildAttachStateChangeListener);
    }

    boolean j1(u uVar, int i6) {
        if (u0()) {
            uVar.mPendingAccessibilityState = i6;
            this.f4032y0.add(uVar);
            return false;
        }
        ViewCompat.z0(uVar.itemView, i6);
        return true;
    }

    public void k(OnItemTouchListener onItemTouchListener) {
        this.f4019s.add(onItemTouchListener);
    }

    Rect k0(View view) {
        l lVar = (l) view.getLayoutParams();
        if (!lVar.f4093c) {
            return lVar.f4092b;
        }
        if (this.f4004k0.e() && (lVar.b() || lVar.d())) {
            return lVar.f4092b;
        }
        Rect rect = lVar.f4092b;
        rect.set(0, 0, 0, 0);
        int size = this.f4017r.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f4005l.set(0, 0, 0, 0);
            ((k) this.f4017r.get(i6)).e(this.f4005l, view, this, this.f4004k0);
            int i7 = rect.left;
            Rect rect2 = this.f4005l;
            rect.left = i7 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        lVar.f4093c = false;
        return rect;
    }

    boolean k1(AccessibilityEvent accessibilityEvent) {
        int i6;
        int i7 = 0;
        if (!u0()) {
            return false;
        }
        if (accessibilityEvent != null) {
            i6 = AccessibilityEventCompat.a(accessibilityEvent);
        } else {
            i6 = 0;
        }
        if (i6 != 0) {
            i7 = i6;
        }
        this.C |= i7;
        return true;
    }

    public void l(n nVar) {
        if (this.f4008m0 == null) {
            this.f4008m0 = new ArrayList();
        }
        this.f4008m0.add(nVar);
    }

    public void l1(int i6, int i7) {
        m1(i6, i7, null);
    }

    void m(u uVar, ItemAnimator.a aVar, ItemAnimator.a aVar2) {
        uVar.setIsRecyclable(false);
        if (this.P.a(uVar, aVar, aVar2)) {
            M0();
        }
    }

    public boolean m0() {
        if (this.f4029x && !this.G && !this.f3995g.p()) {
            return false;
        }
        return true;
    }

    public void m1(int i6, int i7, Interpolator interpolator) {
        n1(i6, i7, interpolator, Integer.MIN_VALUE);
    }

    public void n1(int i6, int i7, Interpolator interpolator, int i8) {
        o1(i6, i7, interpolator, i8, false);
    }

    void o(u uVar, ItemAnimator.a aVar, ItemAnimator.a aVar2) {
        g(uVar);
        uVar.setIsRecyclable(false);
        if (this.P.c(uVar, aVar, aVar2)) {
            M0();
        }
    }

    void o0() {
        this.f3995g = new AdapterHelper(new f());
    }

    void o1(int i6, int i7, Interpolator interpolator, int i8, boolean z6) {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (!this.A) {
            int i9 = 0;
            if (!layoutManager.k()) {
                i6 = 0;
            }
            if (!this.f4013p.l()) {
                i7 = 0;
            }
            if (i6 == 0 && i7 == 0) {
                return;
            }
            if (i8 != Integer.MIN_VALUE && i8 <= 0) {
                scrollBy(i6, i7);
                return;
            }
            if (z6) {
                if (i6 != 0) {
                    i9 = 1;
                }
                if (i7 != 0) {
                    i9 |= 2;
                }
                r1(i9, 1);
            }
            this.f3998h0.f(i6, i7, i8, interpolator);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onAttachedToWindow() {
        float f6;
        super.onAttachedToWindow();
        this.I = 0;
        boolean z6 = true;
        this.f4023u = true;
        if (!this.f4029x || isLayoutRequested()) {
            z6 = false;
        }
        this.f4029x = z6;
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            layoutManager.z(this);
        }
        this.f4016q0 = false;
        if (F0) {
            ThreadLocal threadLocal = androidx.recyclerview.widget.c.f4269h;
            androidx.recyclerview.widget.c cVar = (androidx.recyclerview.widget.c) threadLocal.get();
            this.f4000i0 = cVar;
            if (cVar == null) {
                this.f4000i0 = new androidx.recyclerview.widget.c();
                Display v6 = ViewCompat.v(this);
                if (!isInEditMode() && v6 != null) {
                    f6 = v6.getRefreshRate();
                }
                f6 = 60.0f;
                androidx.recyclerview.widget.c cVar2 = this.f4000i0;
                cVar2.f4273f = 1.0E9f / f6;
                threadLocal.set(cVar2);
            }
            this.f4000i0.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.c cVar;
        super.onDetachedFromWindow();
        ItemAnimator itemAnimator = this.P;
        if (itemAnimator != null) {
            itemAnimator.k();
        }
        u1();
        this.f4023u = false;
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            layoutManager.A(this, this.f3991e);
        }
        this.f4032y0.clear();
        removeCallbacks(this.f4034z0);
        this.f3999i.j();
        if (F0 && (cVar = this.f4000i0) != null) {
            cVar.j(this);
            this.f4000i0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f4017r.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((k) this.f4017r.get(i6)).g(canvas, this, this.f4004k0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f6;
        float f7;
        if (this.f4013p != null && !this.A && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                if (this.f4013p.l()) {
                    f6 = -motionEvent.getAxisValue(9);
                } else {
                    f6 = 0.0f;
                }
                if (this.f4013p.k()) {
                    f7 = motionEvent.getAxisValue(10);
                    if (f6 == 0.0f || f7 != 0.0f) {
                        f1((int) (f7 * this.f3992e0), (int) (f6 * this.f3994f0), motionEvent);
                    }
                }
                f7 = 0.0f;
                if (f6 == 0.0f) {
                }
                f1((int) (f7 * this.f3992e0), (int) (f6 * this.f3994f0), motionEvent);
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.f4013p.l()) {
                        f6 = -axisValue;
                        f7 = 0.0f;
                        if (f6 == 0.0f) {
                        }
                        f1((int) (f7 * this.f3992e0), (int) (f6 * this.f3994f0), motionEvent);
                    } else if (this.f4013p.k()) {
                        f7 = axisValue;
                        f6 = 0.0f;
                        if (f6 == 0.0f) {
                        }
                        f1((int) (f7 * this.f3992e0), (int) (f6 * this.f3994f0), motionEvent);
                    }
                }
                f6 = 0.0f;
                f7 = 0.0f;
                if (f6 == 0.0f) {
                }
                f1((int) (f7 * this.f3992e0), (int) (f6 * this.f3994f0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z6;
        if (this.A) {
            return false;
        }
        this.f4021t = null;
        if (U(motionEvent)) {
            r();
            return true;
        }
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null) {
            return false;
        }
        boolean k6 = layoutManager.k();
        boolean l6 = this.f4013p.l();
        if (this.S == null) {
            this.S = VelocityTracker.obtain();
        }
        this.S.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                J0(motionEvent);
                            }
                        } else {
                            this.R = motionEvent.getPointerId(actionIndex);
                            int x6 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.V = x6;
                            this.T = x6;
                            int y6 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.W = y6;
                            this.U = y6;
                        }
                    } else {
                        r();
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.R);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.R + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x7 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y7 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.Q != 1) {
                        int i6 = x7 - this.T;
                        int i7 = y7 - this.U;
                        if (k6 != 0 && Math.abs(i6) > this.f3986a0) {
                            this.V = x7;
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (l6 && Math.abs(i7) > this.f3986a0) {
                            this.W = y7;
                            z6 = true;
                        }
                        if (z6) {
                            setScrollState(1);
                        }
                    }
                }
            } else {
                this.S.clear();
                t1(0);
            }
        } else {
            if (this.B) {
                this.B = false;
            }
            this.R = motionEvent.getPointerId(0);
            int x8 = (int) (motionEvent.getX() + 0.5f);
            this.V = x8;
            this.T = x8;
            int y8 = (int) (motionEvent.getY() + 0.5f);
            this.W = y8;
            this.U = y8;
            if (this.Q == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                t1(1);
            }
            int[] iArr = this.f4028w0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i8 = k6;
            if (l6) {
                i8 = (k6 ? 1 : 0) | 2;
            }
            r1(i8, 0);
        }
        if (this.Q != 1) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        androidx.core.os.k.a("RV OnLayout");
        C();
        androidx.core.os.k.b();
        this.f4029x = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null) {
            x(i6, i7);
            return;
        }
        if (layoutManager.s0()) {
            int mode = View.MeasureSpec.getMode(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            this.f4013p.Z0(this.f3991e, this.f4004k0, i6, i7);
            if ((mode != 1073741824 || mode2 != 1073741824) && this.f4011o != null) {
                if (this.f4004k0.f4114e == 1) {
                    D();
                }
                this.f4013p.A1(i6, i7);
                this.f4004k0.f4119j = true;
                E();
                this.f4013p.D1(i6, i7);
                if (this.f4013p.G1()) {
                    this.f4013p.A1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    this.f4004k0.f4119j = true;
                    E();
                    this.f4013p.D1(i6, i7);
                    return;
                }
                return;
            }
            return;
        }
        if (this.f4025v) {
            this.f4013p.Z0(this.f3991e, this.f4004k0, i6, i7);
            return;
        }
        if (this.D) {
            q1();
            G0();
            O0();
            H0();
            r rVar = this.f4004k0;
            if (rVar.f4121l) {
                rVar.f4117h = true;
            } else {
                this.f3995g.j();
                this.f4004k0.f4117h = false;
            }
            this.D = false;
            s1(false);
        } else if (this.f4004k0.f4121l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        g gVar = this.f4011o;
        if (gVar != null) {
            this.f4004k0.f4115f = gVar.getItemCount();
        } else {
            this.f4004k0.f4115f = 0;
        }
        q1();
        this.f4013p.Z0(this.f3991e, this.f4004k0, i6, i7);
        s1(false);
        this.f4004k0.f4117h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i6, Rect rect) {
        if (u0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i6, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f3993f = savedState;
        super.onRestoreInstanceState(savedState.a());
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null && (parcelable2 = this.f3993f.f4069f) != null) {
            layoutManager.c1(parcelable2);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f3993f;
        if (savedState2 != null) {
            savedState.d(savedState2);
            return savedState;
        }
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            savedState.f4069f = layoutManager.d1();
            return savedState;
        }
        savedState.f4069f = null;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 == i8 && i7 == i9) {
            return;
        }
        s0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f6;
        float f7;
        int i6;
        int i7;
        int i8;
        boolean z6;
        int i9 = 0;
        if (this.A || this.B) {
            return false;
        }
        if (L(motionEvent)) {
            r();
            return true;
        }
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null) {
            return false;
        }
        boolean k6 = layoutManager.k();
        boolean l6 = this.f4013p.l();
        if (this.S == null) {
            this.S = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f4028w0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f4028w0;
        obtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                J0(motionEvent);
                            }
                        } else {
                            this.R = motionEvent.getPointerId(actionIndex);
                            int x6 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.V = x6;
                            this.T = x6;
                            int y6 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.W = y6;
                            this.U = y6;
                        }
                    } else {
                        r();
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.R);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.R + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x7 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y7 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    int i10 = this.V - x7;
                    int i11 = this.W - y7;
                    if (this.Q != 1) {
                        if (k6 != 0) {
                            if (i10 > 0) {
                                i10 = Math.max(0, i10 - this.f3986a0);
                            } else {
                                i10 = Math.min(0, i10 + this.f3986a0);
                            }
                            if (i10 != 0) {
                                z6 = true;
                                if (l6) {
                                    if (i11 > 0) {
                                        i11 = Math.max(0, i11 - this.f3986a0);
                                    } else {
                                        i11 = Math.min(0, i11 + this.f3986a0);
                                    }
                                    if (i11 != 0) {
                                        z6 = true;
                                    }
                                }
                                if (z6) {
                                    setScrollState(1);
                                }
                            }
                        }
                        z6 = false;
                        if (l6) {
                        }
                        if (z6) {
                        }
                    }
                    int i12 = i10;
                    int i13 = i11;
                    if (this.Q == 1) {
                        int[] iArr3 = this.f4030x0;
                        iArr3[0] = 0;
                        iArr3[1] = 0;
                        if (k6 != 0) {
                            i6 = i12;
                        } else {
                            i6 = 0;
                        }
                        if (l6) {
                            i7 = i13;
                        } else {
                            i7 = 0;
                        }
                        if (G(i6, i7, iArr3, this.f4026v0, 0)) {
                            int[] iArr4 = this.f4030x0;
                            i12 -= iArr4[0];
                            i13 -= iArr4[1];
                            int[] iArr5 = this.f4028w0;
                            int i14 = iArr5[0];
                            int[] iArr6 = this.f4026v0;
                            iArr5[0] = i14 + iArr6[0];
                            iArr5[1] = iArr5[1] + iArr6[1];
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        int[] iArr7 = this.f4026v0;
                        this.V = x7 - iArr7[0];
                        this.W = y7 - iArr7[1];
                        if (k6 != 0) {
                            i8 = i12;
                        } else {
                            i8 = 0;
                        }
                        if (l6) {
                            i9 = i13;
                        }
                        if (f1(i8, i9, motionEvent)) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        androidx.recyclerview.widget.c cVar = this.f4000i0;
                        if (cVar != null && (i12 != 0 || i13 != 0)) {
                            cVar.f(this, i12, i13);
                        }
                    }
                }
            } else {
                this.S.addMovement(obtain);
                this.S.computeCurrentVelocity(1000, this.f3990d0);
                if (k6 != 0) {
                    f6 = -this.S.getXVelocity(this.R);
                } else {
                    f6 = 0.0f;
                }
                if (l6) {
                    f7 = -this.S.getYVelocity(this.R);
                } else {
                    f7 = 0.0f;
                }
                if ((f6 == 0.0f && f7 == 0.0f) || !b0((int) f6, (int) f7)) {
                    setScrollState(0);
                }
                c1();
                obtain.recycle();
                return true;
            }
        } else {
            this.R = motionEvent.getPointerId(0);
            int x8 = (int) (motionEvent.getX() + 0.5f);
            this.V = x8;
            this.T = x8;
            int y8 = (int) (motionEvent.getY() + 0.5f);
            this.W = y8;
            this.U = y8;
            int i15 = k6;
            if (l6) {
                i15 = (k6 ? 1 : 0) | 2;
            }
            r1(i15, 0);
        }
        this.S.addMovement(obtain);
        obtain.recycle();
        return true;
    }

    void p(String str) {
        if (u0()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + Q());
            }
            throw new IllegalStateException(str);
        }
        if (this.J > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + Q()));
        }
    }

    public void p1(int i6) {
        if (this.A) {
            return;
        }
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            layoutManager.I1(this, this.f4004k0, i6);
        }
    }

    boolean q(u uVar) {
        ItemAnimator itemAnimator = this.P;
        if (itemAnimator != null && !itemAnimator.g(uVar, uVar.getUnmodifiedPayloads())) {
            return false;
        }
        return true;
    }

    void q1() {
        int i6 = this.f4031y + 1;
        this.f4031y = i6;
        if (i6 == 1 && !this.A) {
            this.f4033z = false;
        }
    }

    void r0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.b(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(a0.b.f3a), resources.getDimensionPixelSize(a0.b.f5c), resources.getDimensionPixelOffset(a0.b.f4b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + Q());
        }
    }

    public boolean r1(int i6, int i7) {
        return getScrollingChildHelper().p(i6, i7);
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z6) {
        u g02 = g0(view);
        if (g02 != null) {
            if (g02.isTmpDetached()) {
                g02.clearTmpDetachFlag();
            } else if (!g02.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + g02 + Q());
            }
        }
        view.clearAnimation();
        A(view);
        super.removeDetachedView(view, z6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f4013p.b1(this, this.f4004k0, view, view2) && view2 != null) {
            a1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z6) {
        return this.f4013p.r1(this, view, rect, z6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z6) {
        int size = this.f4019s.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((OnItemTouchListener) this.f4019s.get(i6)).c(z6);
        }
        super.requestDisallowInterceptTouchEvent(z6);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f4031y == 0 && !this.A) {
            super.requestLayout();
        } else {
            this.f4033z = true;
        }
    }

    void s0() {
        this.O = null;
        this.M = null;
        this.N = null;
        this.L = null;
    }

    void s1(boolean z6) {
        if (this.f4031y < 1) {
            this.f4031y = 1;
        }
        if (!z6 && !this.A) {
            this.f4033z = false;
        }
        if (this.f4031y == 1) {
            if (z6 && this.f4033z && !this.A && this.f4013p != null && this.f4011o != null) {
                C();
            }
            if (!this.A) {
                this.f4033z = false;
            }
        }
        this.f4031y--;
    }

    @Override // android.view.View
    public void scrollBy(int i6, int i7) {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (!this.A) {
            boolean k6 = layoutManager.k();
            boolean l6 = this.f4013p.l();
            if (!k6 && !l6) {
                return;
            }
            if (!k6) {
                i6 = 0;
            }
            if (!l6) {
                i7 = 0;
            }
            f1(i6, i7, null);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i6, int i7) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (k1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(@Nullable androidx.recyclerview.widget.h hVar) {
        this.f4018r0 = hVar;
        ViewCompat.p0(this, hVar);
    }

    public void setAdapter(@Nullable g gVar) {
        setLayoutFrozen(false);
        i1(gVar, false, true);
        P0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(@Nullable ChildDrawingOrderCallback childDrawingOrderCallback) {
        boolean z6;
        if (childDrawingOrderCallback == this.f4020s0) {
            return;
        }
        this.f4020s0 = childDrawingOrderCallback;
        if (childDrawingOrderCallback != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        setChildrenDrawingOrderEnabled(z6);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z6) {
        if (z6 != this.f4001j) {
            s0();
        }
        this.f4001j = z6;
        super.setClipToPadding(z6);
        if (this.f4029x) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@NonNull EdgeEffectFactory edgeEffectFactory) {
        androidx.core.util.f.f(edgeEffectFactory);
        this.K = edgeEffectFactory;
        s0();
    }

    public void setHasFixedSize(boolean z6) {
        this.f4025v = z6;
    }

    public void setItemAnimator(@Nullable ItemAnimator itemAnimator) {
        ItemAnimator itemAnimator2 = this.P;
        if (itemAnimator2 != null) {
            itemAnimator2.k();
            this.P.v(null);
        }
        this.P = itemAnimator;
        if (itemAnimator != null) {
            itemAnimator.v(this.f4014p0);
        }
    }

    public void setItemViewCacheSize(int i6) {
        this.f3991e.G(i6);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z6) {
        suppressLayout(z6);
    }

    public void setLayoutManager(@Nullable LayoutManager layoutManager) {
        if (layoutManager == this.f4013p) {
            return;
        }
        u1();
        if (this.f4013p != null) {
            ItemAnimator itemAnimator = this.P;
            if (itemAnimator != null) {
                itemAnimator.k();
            }
            this.f4013p.k1(this.f3991e);
            this.f4013p.l1(this.f3991e);
            this.f3991e.c();
            if (this.f4023u) {
                this.f4013p.A(this, this.f3991e);
            }
            this.f4013p.E1(null);
            this.f4013p = null;
        } else {
            this.f3991e.c();
        }
        this.f3997h.o();
        this.f4013p = layoutManager;
        if (layoutManager != null) {
            if (layoutManager.f4046b == null) {
                layoutManager.E1(this);
                if (this.f4023u) {
                    this.f4013p.z(this);
                }
            } else {
                throw new IllegalArgumentException("LayoutManager " + layoutManager + " is already attached to a RecyclerView:" + layoutManager.f4046b.Q());
            }
        }
        this.f3991e.K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z6) {
        getScrollingChildHelper().m(z6);
    }

    public void setOnFlingListener(@Nullable m mVar) {
        this.f3988b0 = mVar;
    }

    @Deprecated
    public void setOnScrollListener(@Nullable n nVar) {
        this.f4006l0 = nVar;
    }

    public void setPreserveFocusAfterLayout(boolean z6) {
        this.f3996g0 = z6;
    }

    public void setRecycledViewPool(@Nullable o oVar) {
        this.f3991e.E(oVar);
    }

    public void setRecyclerListener(@Nullable RecyclerListener recyclerListener) {
        this.f4015q = recyclerListener;
    }

    void setScrollState(int i6) {
        if (i6 == this.Q) {
            return;
        }
        this.Q = i6;
        if (i6 != 2) {
            v1();
        }
        I(i6);
    }

    public void setScrollingTouchSlop(int i6) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i6 != 0) {
            if (i6 != 1) {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i6 + "; using default value");
            } else {
                this.f3986a0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
        }
        this.f3986a0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(@Nullable s sVar) {
        this.f3991e.F(sVar);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i6) {
        return getScrollingChildHelper().o(i6);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z6) {
        if (z6 != this.A) {
            p("Do not suppressLayout in layout or scroll");
            if (!z6) {
                this.A = false;
                if (this.f4033z && this.f4013p != null && this.f4011o != null) {
                    requestLayout();
                }
                this.f4033z = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.A = true;
            this.B = true;
            u1();
        }
    }

    void t() {
        int j6 = this.f3997h.j();
        for (int i6 = 0; i6 < j6; i6++) {
            u g02 = g0(this.f3997h.i(i6));
            if (!g02.shouldIgnore()) {
                g02.clearOldPosition();
            }
        }
        this.f3991e.d();
    }

    boolean t0() {
        AccessibilityManager accessibilityManager = this.E;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            return true;
        }
        return false;
    }

    public void t1(int i6) {
        getScrollingChildHelper().r(i6);
    }

    void u(int i6, int i7) {
        boolean z6;
        EdgeEffect edgeEffect = this.L;
        if (edgeEffect != null && !edgeEffect.isFinished() && i6 > 0) {
            this.L.onRelease();
            z6 = this.L.isFinished();
        } else {
            z6 = false;
        }
        EdgeEffect edgeEffect2 = this.N;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i6 < 0) {
            this.N.onRelease();
            z6 |= this.N.isFinished();
        }
        EdgeEffect edgeEffect3 = this.M;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i7 > 0) {
            this.M.onRelease();
            z6 |= this.M.isFinished();
        }
        EdgeEffect edgeEffect4 = this.O;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i7 < 0) {
            this.O.onRelease();
            z6 |= this.O.isFinished();
        }
        if (z6) {
            ViewCompat.g0(this);
        }
    }

    public boolean u0() {
        if (this.I > 0) {
            return true;
        }
        return false;
    }

    public void u1() {
        setScrollState(0);
        v1();
    }

    void v() {
        if (this.f4029x && !this.G) {
            if (this.f3995g.p()) {
                if (this.f3995g.o(4) && !this.f3995g.o(11)) {
                    androidx.core.os.k.a("RV PartialInvalidate");
                    q1();
                    G0();
                    this.f3995g.w();
                    if (!this.f4033z) {
                        if (n0()) {
                            C();
                        } else {
                            this.f3995g.i();
                        }
                    }
                    s1(true);
                    H0();
                    androidx.core.os.k.b();
                    return;
                }
                if (this.f3995g.p()) {
                    androidx.core.os.k.a("RV FullInvalidate");
                    C();
                    androidx.core.os.k.b();
                    return;
                }
                return;
            }
            return;
        }
        androidx.core.os.k.a("RV FullInvalidate");
        C();
        androidx.core.os.k.b();
    }

    void w0(int i6) {
        if (this.f4013p == null) {
            return;
        }
        setScrollState(2);
        this.f4013p.x1(i6);
        awakenScrollBars();
    }

    void w1(int i6, int i7, Object obj) {
        int i8;
        int j6 = this.f3997h.j();
        int i9 = i6 + i7;
        for (int i10 = 0; i10 < j6; i10++) {
            View i11 = this.f3997h.i(i10);
            u g02 = g0(i11);
            if (g02 != null && !g02.shouldIgnore() && (i8 = g02.mPosition) >= i6 && i8 < i9) {
                g02.addFlags(2);
                g02.addChangePayload(obj);
                ((l) i11.getLayoutParams()).f4093c = true;
            }
        }
        this.f3991e.M(i6, i7);
    }

    void x(int i6, int i7) {
        setMeasuredDimension(LayoutManager.n(i6, getPaddingLeft() + getPaddingRight(), ViewCompat.D(this)), LayoutManager.n(i7, getPaddingTop() + getPaddingBottom(), ViewCompat.C(this)));
    }

    void x0() {
        int j6 = this.f3997h.j();
        for (int i6 = 0; i6 < j6; i6++) {
            ((l) this.f3997h.i(i6).getLayoutParams()).f4093c = true;
        }
        this.f3991e.s();
    }

    void y0() {
        int j6 = this.f3997h.j();
        for (int i6 = 0; i6 < j6; i6++) {
            u g02 = g0(this.f3997h.i(i6));
            if (g02 != null && !g02.shouldIgnore()) {
                g02.addFlags(6);
            }
        }
        x0();
        this.f3991e.t();
    }

    void z(View view) {
        u g02 = g0(view);
        E0(view);
        g gVar = this.f4011o;
        if (gVar != null && g02 != null) {
            gVar.onViewAttachedToWindow(g02);
        }
        List list = this.F;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((OnChildAttachStateChangeListener) this.F.get(size)).b(view);
            }
        }
    }

    public void z0(int i6) {
        int g6 = this.f3997h.g();
        for (int i7 = 0; i7 < g6; i7++) {
            this.f3997h.f(i7).offsetLeftAndRight(i6);
        }
    }

    public RecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a0.a.f2a);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f3987b = new q();
        this.f3991e = new p();
        this.f3999i = new ViewInfoStore();
        this.f4003k = new a();
        this.f4005l = new Rect();
        this.f4007m = new Rect();
        this.f4009n = new RectF();
        this.f4017r = new ArrayList();
        this.f4019s = new ArrayList();
        this.f4031y = 0;
        this.G = false;
        this.H = false;
        this.I = 0;
        this.J = 0;
        this.K = new EdgeEffectFactory();
        this.P = new androidx.recyclerview.widget.a();
        this.Q = 0;
        this.R = -1;
        this.f3992e0 = Float.MIN_VALUE;
        this.f3994f0 = Float.MIN_VALUE;
        this.f3996g0 = true;
        this.f3998h0 = new t();
        this.f4002j0 = F0 ? new c.b() : null;
        this.f4004k0 = new r();
        this.f4010n0 = false;
        this.f4012o0 = false;
        this.f4014p0 = new j();
        this.f4016q0 = false;
        this.f4022t0 = new int[2];
        this.f4026v0 = new int[2];
        this.f4028w0 = new int[2];
        this.f4030x0 = new int[2];
        this.f4032y0 = new ArrayList();
        this.f4034z0 = new b();
        this.A0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3986a0 = viewConfiguration.getScaledTouchSlop();
        this.f3992e0 = androidx.core.view.q.b(viewConfiguration, context);
        this.f3994f0 = androidx.core.view.q.d(viewConfiguration, context);
        this.f3989c0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3990d0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.P.v(this.f4014p0);
        o0();
        q0();
        p0();
        if (ViewCompat.z(this) == 0) {
            ViewCompat.z0(this, 1);
        }
        this.E = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.h(this));
        int[] iArr = a0.c.f11f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i6, 0);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, i6, 0);
        }
        String string = obtainStyledAttributes.getString(a0.c.f20o);
        if (obtainStyledAttributes.getInt(a0.c.f14i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f4001j = obtainStyledAttributes.getBoolean(a0.c.f13h, true);
        boolean z6 = obtainStyledAttributes.getBoolean(a0.c.f15j, false);
        this.f4027w = z6;
        if (z6) {
            r0((StateListDrawable) obtainStyledAttributes.getDrawable(a0.c.f18m), obtainStyledAttributes.getDrawable(a0.c.f19n), (StateListDrawable) obtainStyledAttributes.getDrawable(a0.c.f16k), obtainStyledAttributes.getDrawable(a0.c.f17l));
        }
        obtainStyledAttributes.recycle();
        w(context, string, attributeSet, i6, 0);
        int[] iArr2 = B0;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i6, 0);
        if (i7 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes2, i6, 0);
        }
        boolean z7 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z7);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RestrictTo
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        Parcelable f4069f;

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

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4069f = parcel.readParcelable(classLoader == null ? LayoutManager.class.getClassLoader() : classLoader);
        }

        void d(SavedState savedState) {
            this.f4069f = savedState.f4069f;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeParcelable(this.f4069f, 0);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class l extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        u f4091a;

        /* renamed from: b, reason: collision with root package name */
        final Rect f4092b;

        /* renamed from: c, reason: collision with root package name */
        boolean f4093c;

        /* renamed from: d, reason: collision with root package name */
        boolean f4094d;

        public l(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4092b = new Rect();
            this.f4093c = true;
            this.f4094d = false;
        }

        public int a() {
            return this.f4091a.getLayoutPosition();
        }

        public boolean b() {
            return this.f4091a.isUpdated();
        }

        public boolean c() {
            return this.f4091a.isRemoved();
        }

        public boolean d() {
            return this.f4091a.isInvalid();
        }

        public l(int i6, int i7) {
            super(i6, i7);
            this.f4092b = new Rect();
            this.f4093c = true;
            this.f4094d = false;
        }

        public l(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4092b = new Rect();
            this.f4093c = true;
            this.f4094d = false;
        }

        public l(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4092b = new Rect();
            this.f4093c = true;
            this.f4094d = false;
        }

        public l(l lVar) {
            super((ViewGroup.LayoutParams) lVar);
            this.f4092b = new Rect();
            this.f4093c = true;
            this.f4094d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutManager layoutManager = this.f4013p;
        if (layoutManager != null) {
            return layoutManager.F(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + Q());
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class i {
        public void c(int i6, int i7, Object obj) {
            b(i6, i7);
        }

        public void a() {
        }

        public void b(int i6, int i7) {
        }

        public void d(int i6, int i7) {
        }

        public void f(int i6, int i7) {
        }

        public void e(int i6, int i7, int i8) {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class ItemAnimator {

        /* renamed from: a, reason: collision with root package name */
        private ItemAnimatorListener f4035a = null;

        /* renamed from: b, reason: collision with root package name */
        private ArrayList f4036b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private long f4037c = 120;

        /* renamed from: d, reason: collision with root package name */
        private long f4038d = 120;

        /* renamed from: e, reason: collision with root package name */
        private long f4039e = 250;

        /* renamed from: f, reason: collision with root package name */
        private long f4040f = 250;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface AdapterChanges {
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public interface ItemAnimatorFinishedListener {
            void a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public interface ItemAnimatorListener {
            void a(u uVar);
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            public int f4041a;

            /* renamed from: b, reason: collision with root package name */
            public int f4042b;

            /* renamed from: c, reason: collision with root package name */
            public int f4043c;

            /* renamed from: d, reason: collision with root package name */
            public int f4044d;

            public a a(u uVar) {
                return b(uVar, 0);
            }

            public a b(u uVar, int i6) {
                View view = uVar.itemView;
                this.f4041a = view.getLeft();
                this.f4042b = view.getTop();
                this.f4043c = view.getRight();
                this.f4044d = view.getBottom();
                return this;
            }
        }

        static int e(u uVar) {
            int i6 = uVar.mFlags;
            int i7 = i6 & 14;
            if (uVar.isInvalid()) {
                return 4;
            }
            if ((i6 & 4) == 0) {
                int oldPosition = uVar.getOldPosition();
                int adapterPosition = uVar.getAdapterPosition();
                if (oldPosition != -1 && adapterPosition != -1 && oldPosition != adapterPosition) {
                    return i7 | 2048;
                }
            }
            return i7;
        }

        public abstract boolean a(u uVar, a aVar, a aVar2);

        public abstract boolean b(u uVar, u uVar2, a aVar, a aVar2);

        public abstract boolean c(u uVar, a aVar, a aVar2);

        public abstract boolean d(u uVar, a aVar, a aVar2);

        public abstract boolean f(u uVar);

        public boolean g(u uVar, List list) {
            return f(uVar);
        }

        public final void h(u uVar) {
            r(uVar);
            ItemAnimatorListener itemAnimatorListener = this.f4035a;
            if (itemAnimatorListener != null) {
                itemAnimatorListener.a(uVar);
            }
        }

        public final void i() {
            int size = this.f4036b.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((ItemAnimatorFinishedListener) this.f4036b.get(i6)).a();
            }
            this.f4036b.clear();
        }

        public abstract void j(u uVar);

        public abstract void k();

        public long l() {
            return this.f4037c;
        }

        public long m() {
            return this.f4040f;
        }

        public long n() {
            return this.f4039e;
        }

        public long o() {
            return this.f4038d;
        }

        public abstract boolean p();

        public a q() {
            return new a();
        }

        public a s(r rVar, u uVar) {
            return q().a(uVar);
        }

        public a t(r rVar, u uVar, int i6, List list) {
            return q().a(uVar);
        }

        public abstract void u();

        void v(ItemAnimatorListener itemAnimatorListener) {
            this.f4035a = itemAnimatorListener;
        }

        public void r(u uVar) {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class LayoutManager {

        /* renamed from: a, reason: collision with root package name */
        ChildHelper f4045a;

        /* renamed from: b, reason: collision with root package name */
        RecyclerView f4046b;

        /* renamed from: c, reason: collision with root package name */
        private final ViewBoundsCheck.Callback f4047c;

        /* renamed from: d, reason: collision with root package name */
        private final ViewBoundsCheck.Callback f4048d;

        /* renamed from: e, reason: collision with root package name */
        ViewBoundsCheck f4049e;

        /* renamed from: f, reason: collision with root package name */
        ViewBoundsCheck f4050f;

        /* renamed from: g, reason: collision with root package name */
        SmoothScroller f4051g;

        /* renamed from: h, reason: collision with root package name */
        boolean f4052h;

        /* renamed from: i, reason: collision with root package name */
        boolean f4053i;

        /* renamed from: j, reason: collision with root package name */
        boolean f4054j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f4055k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f4056l;

        /* renamed from: m, reason: collision with root package name */
        int f4057m;

        /* renamed from: n, reason: collision with root package name */
        boolean f4058n;

        /* renamed from: o, reason: collision with root package name */
        private int f4059o;

        /* renamed from: p, reason: collision with root package name */
        private int f4060p;

        /* renamed from: q, reason: collision with root package name */
        private int f4061q;

        /* renamed from: r, reason: collision with root package name */
        private int f4062r;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public interface LayoutPrefetchRegistry {
            void a(int i6, int i7);
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements ViewBoundsCheck.Callback {
            a() {
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            public View a(int i6) {
                return LayoutManager.this.I(i6);
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            public int b(View view) {
                return LayoutManager.this.Q(view) - ((ViewGroup.MarginLayoutParams) ((l) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            public int c() {
                return LayoutManager.this.e0();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            public int d() {
                return LayoutManager.this.o0() - LayoutManager.this.f0();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            public int e(View view) {
                return LayoutManager.this.T(view) + ((ViewGroup.MarginLayoutParams) ((l) view.getLayoutParams())).rightMargin;
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class b implements ViewBoundsCheck.Callback {
            b() {
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            public View a(int i6) {
                return LayoutManager.this.I(i6);
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            public int b(View view) {
                return LayoutManager.this.U(view) - ((ViewGroup.MarginLayoutParams) ((l) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            public int c() {
                return LayoutManager.this.g0();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            public int d() {
                return LayoutManager.this.W() - LayoutManager.this.d0();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            public int e(View view) {
                return LayoutManager.this.O(view) + ((ViewGroup.MarginLayoutParams) ((l) view.getLayoutParams())).bottomMargin;
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static class c {

            /* renamed from: a, reason: collision with root package name */
            public int f4065a;

            /* renamed from: b, reason: collision with root package name */
            public int f4066b;

            /* renamed from: c, reason: collision with root package name */
            public boolean f4067c;

            /* renamed from: d, reason: collision with root package name */
            public boolean f4068d;
        }

        public LayoutManager() {
            a aVar = new a();
            this.f4047c = aVar;
            b bVar = new b();
            this.f4048d = bVar;
            this.f4049e = new ViewBoundsCheck(aVar);
            this.f4050f = new ViewBoundsCheck(bVar);
            this.f4052h = false;
            this.f4053i = false;
            this.f4054j = false;
            this.f4055k = true;
            this.f4056l = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
        
            if (r5 == 1073741824) goto L14;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int K(int i6, int i7, int i8, int i9, boolean z6) {
            int max = Math.max(0, i6 - i8);
            if (z6) {
                if (i9 < 0) {
                    if (i9 == -1) {
                        if (i7 != Integer.MIN_VALUE) {
                            if (i7 != 0) {
                            }
                        }
                        i9 = max;
                    }
                    i7 = 0;
                    i9 = 0;
                }
                i7 = 1073741824;
            } else {
                if (i9 < 0) {
                    if (i9 != -1) {
                        if (i9 == -2) {
                            if (i7 != Integer.MIN_VALUE && i7 != 1073741824) {
                                i9 = max;
                                i7 = 0;
                            } else {
                                i9 = max;
                                i7 = Integer.MIN_VALUE;
                            }
                        }
                        i7 = 0;
                        i9 = 0;
                    }
                    i9 = max;
                }
                i7 = 1073741824;
            }
            return View.MeasureSpec.makeMeasureSpec(i9, i7);
        }

        private int[] L(View view, Rect rect) {
            int e02 = e0();
            int g02 = g0();
            int o02 = o0() - f0();
            int W = W() - d0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i6 = left - e02;
            int min = Math.min(0, i6);
            int i7 = top - g02;
            int min2 = Math.min(0, i7);
            int i8 = width - o02;
            int max = Math.max(0, i8);
            int max2 = Math.max(0, height - W);
            if (Z() == 1) {
                if (max == 0) {
                    max = Math.max(min, i8);
                }
            } else {
                if (min == 0) {
                    min = Math.min(i6, max);
                }
                max = min;
            }
            if (min2 == 0) {
                min2 = Math.min(i7, max2);
            }
            return new int[]{max, min2};
        }

        private void f(View view, int i6, boolean z6) {
            u g02 = RecyclerView.g0(view);
            if (!z6 && !g02.isRemoved()) {
                this.f4046b.f3999i.p(g02);
            } else {
                this.f4046b.f3999i.b(g02);
            }
            l lVar = (l) view.getLayoutParams();
            if (!g02.wasReturnedFromScrap() && !g02.isScrap()) {
                if (view.getParent() == this.f4046b) {
                    int m6 = this.f4045a.m(view);
                    if (i6 == -1) {
                        i6 = this.f4045a.g();
                    }
                    if (m6 != -1) {
                        if (m6 != i6) {
                            this.f4046b.f4013p.B0(m6, i6);
                        }
                    } else {
                        throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f4046b.indexOfChild(view) + this.f4046b.Q());
                    }
                } else {
                    this.f4045a.a(view, i6, false);
                    lVar.f4093c = true;
                    SmoothScroller smoothScroller = this.f4051g;
                    if (smoothScroller != null && smoothScroller.h()) {
                        this.f4051g.k(view);
                    }
                }
            } else {
                if (g02.isScrap()) {
                    g02.unScrap();
                } else {
                    g02.clearReturnedFromScrapFlag();
                }
                this.f4045a.c(view, i6, view.getLayoutParams(), false);
            }
            if (lVar.f4094d) {
                g02.itemView.invalidate();
                lVar.f4094d = false;
            }
        }

        public static c i0(Context context, AttributeSet attributeSet, int i6, int i7) {
            c cVar = new c();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.c.f11f, i6, i7);
            cVar.f4065a = obtainStyledAttributes.getInt(a0.c.f12g, 1);
            cVar.f4066b = obtainStyledAttributes.getInt(a0.c.f22q, 1);
            cVar.f4067c = obtainStyledAttributes.getBoolean(a0.c.f21p, false);
            cVar.f4068d = obtainStyledAttributes.getBoolean(a0.c.f23r, false);
            obtainStyledAttributes.recycle();
            return cVar;
        }

        public static int n(int i6, int i7, int i8) {
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            if (mode != Integer.MIN_VALUE) {
                if (mode != 1073741824) {
                    return Math.max(i7, i8);
                }
                return size;
            }
            return Math.min(size, Math.max(i7, i8));
        }

        private boolean t0(RecyclerView recyclerView, int i6, int i7) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int e02 = e0();
            int g02 = g0();
            int o02 = o0() - f0();
            int W = W() - d0();
            Rect rect = this.f4046b.f4005l;
            P(focusedChild, rect);
            if (rect.left - i6 >= o02 || rect.right - i6 <= e02 || rect.top - i7 >= W || rect.bottom - i7 <= g02) {
                return false;
            }
            return true;
        }

        private void v1(p pVar, int i6, View view) {
            u g02 = RecyclerView.g0(view);
            if (g02.shouldIgnore()) {
                return;
            }
            if (g02.isInvalid() && !g02.isRemoved() && !this.f4046b.f4011o.hasStableIds()) {
                q1(i6);
                pVar.C(g02);
            } else {
                x(i6);
                pVar.D(view);
                this.f4046b.f3999i.k(g02);
            }
        }

        private static boolean w0(int i6, int i7, int i8) {
            int mode = View.MeasureSpec.getMode(i7);
            int size = View.MeasureSpec.getSize(i7);
            if (i8 > 0 && i6 != i8) {
                return false;
            }
            if (mode != Integer.MIN_VALUE) {
                if (mode == 0) {
                    return true;
                }
                if (mode != 1073741824 || size != i6) {
                    return false;
                }
                return true;
            }
            if (size < i6) {
                return false;
            }
            return true;
        }

        private void y(int i6, View view) {
            this.f4045a.d(i6);
        }

        void A(RecyclerView recyclerView, p pVar) {
            this.f4053i = false;
            I0(recyclerView, pVar);
        }

        public void A0(View view, int i6, int i7) {
            l lVar = (l) view.getLayoutParams();
            Rect k02 = this.f4046b.k0(view);
            int i8 = i6 + k02.left + k02.right;
            int i9 = i7 + k02.top + k02.bottom;
            int K = K(o0(), p0(), e0() + f0() + ((ViewGroup.MarginLayoutParams) lVar).leftMargin + ((ViewGroup.MarginLayoutParams) lVar).rightMargin + i8, ((ViewGroup.MarginLayoutParams) lVar).width, k());
            int K2 = K(W(), X(), g0() + d0() + ((ViewGroup.MarginLayoutParams) lVar).topMargin + ((ViewGroup.MarginLayoutParams) lVar).bottomMargin + i9, ((ViewGroup.MarginLayoutParams) lVar).height, l());
            if (F1(view, K, K2, lVar)) {
                view.measure(K, K2);
            }
        }

        void A1(int i6, int i7) {
            this.f4061q = View.MeasureSpec.getSize(i6);
            int mode = View.MeasureSpec.getMode(i6);
            this.f4059o = mode;
            if (mode == 0 && !RecyclerView.D0) {
                this.f4061q = 0;
            }
            this.f4062r = View.MeasureSpec.getSize(i7);
            int mode2 = View.MeasureSpec.getMode(i7);
            this.f4060p = mode2;
            if (mode2 == 0 && !RecyclerView.D0) {
                this.f4062r = 0;
            }
        }

        public View B(View view) {
            View S;
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView == null || (S = recyclerView.S(view)) == null || this.f4045a.n(S)) {
                return null;
            }
            return S;
        }

        public void B0(int i6, int i7) {
            View I = I(i6);
            if (I != null) {
                x(i6);
                h(I, i7);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i6 + this.f4046b.toString());
            }
        }

        public void B1(int i6, int i7) {
            this.f4046b.setMeasuredDimension(i6, i7);
        }

        public View C(int i6) {
            int J = J();
            for (int i7 = 0; i7 < J; i7++) {
                View I = I(i7);
                u g02 = RecyclerView.g0(I);
                if (g02 != null && g02.getLayoutPosition() == i6 && !g02.shouldIgnore() && (this.f4046b.f4004k0.e() || !g02.isRemoved())) {
                    return I;
                }
            }
            return null;
        }

        public void C0(int i6) {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView != null) {
                recyclerView.z0(i6);
            }
        }

        public void C1(Rect rect, int i6, int i7) {
            B1(n(i6, rect.width() + e0() + f0(), c0()), n(i7, rect.height() + g0() + d0(), b0()));
        }

        public abstract l D();

        public void D0(int i6) {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView != null) {
                recyclerView.A0(i6);
            }
        }

        void D1(int i6, int i7) {
            int J = J();
            if (J == 0) {
                this.f4046b.x(i6, i7);
                return;
            }
            int i8 = Integer.MIN_VALUE;
            int i9 = Integer.MAX_VALUE;
            int i10 = Integer.MIN_VALUE;
            int i11 = Integer.MAX_VALUE;
            for (int i12 = 0; i12 < J; i12++) {
                View I = I(i12);
                Rect rect = this.f4046b.f4005l;
                P(I, rect);
                int i13 = rect.left;
                if (i13 < i11) {
                    i11 = i13;
                }
                int i14 = rect.right;
                if (i14 > i8) {
                    i8 = i14;
                }
                int i15 = rect.top;
                if (i15 < i9) {
                    i9 = i15;
                }
                int i16 = rect.bottom;
                if (i16 > i10) {
                    i10 = i16;
                }
            }
            this.f4046b.f4005l.set(i11, i9, i8, i10);
            C1(this.f4046b.f4005l, i6, i7);
        }

        public l E(Context context, AttributeSet attributeSet) {
            return new l(context, attributeSet);
        }

        void E1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f4046b = null;
                this.f4045a = null;
                this.f4061q = 0;
                this.f4062r = 0;
            } else {
                this.f4046b = recyclerView;
                this.f4045a = recyclerView.f3997h;
                this.f4061q = recyclerView.getWidth();
                this.f4062r = recyclerView.getHeight();
            }
            this.f4059o = 1073741824;
            this.f4060p = 1073741824;
        }

        public l F(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof l) {
                return new l((l) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new l((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new l(layoutParams);
        }

        public boolean F0(RecyclerView recyclerView, ArrayList arrayList, int i6, int i7) {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean F1(View view, int i6, int i7, l lVar) {
            if (!view.isLayoutRequested() && this.f4055k && w0(view.getWidth(), i6, ((ViewGroup.MarginLayoutParams) lVar).width) && w0(view.getHeight(), i7, ((ViewGroup.MarginLayoutParams) lVar).height)) {
                return false;
            }
            return true;
        }

        public int G() {
            return -1;
        }

        boolean G1() {
            return false;
        }

        public int H(View view) {
            return ((l) view.getLayoutParams()).f4092b.bottom;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean H1(View view, int i6, int i7, l lVar) {
            if (this.f4055k && w0(view.getMeasuredWidth(), i6, ((ViewGroup.MarginLayoutParams) lVar).width) && w0(view.getMeasuredHeight(), i7, ((ViewGroup.MarginLayoutParams) lVar).height)) {
                return false;
            }
            return true;
        }

        public View I(int i6) {
            ChildHelper childHelper = this.f4045a;
            if (childHelper != null) {
                return childHelper.f(i6);
            }
            return null;
        }

        public void I0(RecyclerView recyclerView, p pVar) {
            H0(recyclerView);
        }

        public abstract void I1(RecyclerView recyclerView, r rVar, int i6);

        public int J() {
            ChildHelper childHelper = this.f4045a;
            if (childHelper != null) {
                return childHelper.g();
            }
            return 0;
        }

        public abstract View J0(View view, int i6, p pVar, r rVar);

        public void J1(SmoothScroller smoothScroller) {
            SmoothScroller smoothScroller2 = this.f4051g;
            if (smoothScroller2 != null && smoothScroller != smoothScroller2 && smoothScroller2.h()) {
                this.f4051g.r();
            }
            this.f4051g = smoothScroller;
            smoothScroller.q(this.f4046b, this);
        }

        public void K0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f4046b;
            L0(recyclerView.f3991e, recyclerView.f4004k0, accessibilityEvent);
        }

        void K1() {
            SmoothScroller smoothScroller = this.f4051g;
            if (smoothScroller != null) {
                smoothScroller.r();
            }
        }

        public void L0(p pVar, r rVar, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView != null && accessibilityEvent != null) {
                boolean z6 = true;
                if (!recyclerView.canScrollVertically(1) && !this.f4046b.canScrollVertically(-1) && !this.f4046b.canScrollHorizontally(-1) && !this.f4046b.canScrollHorizontally(1)) {
                    z6 = false;
                }
                accessibilityEvent.setScrollable(z6);
                g gVar = this.f4046b.f4011o;
                if (gVar != null) {
                    accessibilityEvent.setItemCount(gVar.getItemCount());
                }
            }
        }

        public abstract boolean L1();

        public boolean M() {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView != null && recyclerView.f4001j) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void M0(androidx.core.view.accessibility.p pVar) {
            RecyclerView recyclerView = this.f4046b;
            N0(recyclerView.f3991e, recyclerView.f4004k0, pVar);
        }

        public int N(p pVar, r rVar) {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView == null || recyclerView.f4011o == null || !k()) {
                return 1;
            }
            return this.f4046b.f4011o.getItemCount();
        }

        public void N0(p pVar, r rVar, androidx.core.view.accessibility.p pVar2) {
            if (this.f4046b.canScrollVertically(-1) || this.f4046b.canScrollHorizontally(-1)) {
                pVar2.a(8192);
                pVar2.t0(true);
            }
            if (this.f4046b.canScrollVertically(1) || this.f4046b.canScrollHorizontally(1)) {
                pVar2.a(4096);
                pVar2.t0(true);
            }
            pVar2.d0(p.b.b(k0(pVar, rVar), N(pVar, rVar), v0(pVar, rVar), l0(pVar, rVar)));
        }

        public int O(View view) {
            return view.getBottom() + H(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void O0(View view, androidx.core.view.accessibility.p pVar) {
            u g02 = RecyclerView.g0(view);
            if (g02 != null && !g02.isRemoved() && !this.f4045a.n(g02.itemView)) {
                RecyclerView recyclerView = this.f4046b;
                P0(recyclerView.f3991e, recyclerView.f4004k0, view, pVar);
            }
        }

        public void P(View view, Rect rect) {
            RecyclerView.h0(view, rect);
        }

        public void P0(p pVar, r rVar, View view, androidx.core.view.accessibility.p pVar2) {
            int i6;
            int i7 = 0;
            if (l()) {
                i6 = h0(view);
            } else {
                i6 = 0;
            }
            if (k()) {
                i7 = h0(view);
            }
            pVar2.e0(p.c.a(i6, 1, i7, 1, false, false));
        }

        public int Q(View view) {
            return view.getLeft() - a0(view);
        }

        public View Q0(View view, int i6) {
            return null;
        }

        public int R(View view) {
            Rect rect = ((l) view.getLayoutParams()).f4092b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int S(View view) {
            Rect rect = ((l) view.getLayoutParams()).f4092b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int T(View view) {
            return view.getRight() + j0(view);
        }

        public int U(View view) {
            return view.getTop() - m0(view);
        }

        public View V() {
            View focusedChild;
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f4045a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int W() {
            return this.f4062r;
        }

        public void W0(RecyclerView recyclerView, int i6, int i7, Object obj) {
            V0(recyclerView, i6, i7);
        }

        public int X() {
            return this.f4060p;
        }

        public abstract void X0(p pVar, r rVar);

        public int Y() {
            g gVar;
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView != null) {
                gVar = recyclerView.getAdapter();
            } else {
                gVar = null;
            }
            if (gVar != null) {
                return gVar.getItemCount();
            }
            return 0;
        }

        public int Z() {
            return ViewCompat.B(this.f4046b);
        }

        public void Z0(p pVar, r rVar, int i6, int i7) {
            this.f4046b.x(i6, i7);
        }

        public int a0(View view) {
            return ((l) view.getLayoutParams()).f4092b.left;
        }

        public boolean a1(RecyclerView recyclerView, View view, View view2) {
            if (!x0() && !recyclerView.u0()) {
                return false;
            }
            return true;
        }

        public void b(View view) {
            c(view, -1);
        }

        public int b0() {
            return ViewCompat.C(this.f4046b);
        }

        public boolean b1(RecyclerView recyclerView, r rVar, View view, View view2) {
            return a1(recyclerView, view, view2);
        }

        public void c(View view, int i6) {
            f(view, i6, true);
        }

        public int c0() {
            return ViewCompat.D(this.f4046b);
        }

        public abstract void c1(Parcelable parcelable);

        public void d(View view) {
            e(view, -1);
        }

        public int d0() {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public abstract Parcelable d1();

        public void e(View view, int i6) {
            f(view, i6, false);
        }

        public int e0() {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int f0() {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        void f1(SmoothScroller smoothScroller) {
            if (this.f4051g == smoothScroller) {
                this.f4051g = null;
            }
        }

        public void g(String str) {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView != null) {
                recyclerView.p(str);
            }
        }

        public int g0() {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean g1(int i6, Bundle bundle) {
            RecyclerView recyclerView = this.f4046b;
            return h1(recyclerView.f3991e, recyclerView.f4004k0, i6, bundle);
        }

        public void h(View view, int i6) {
            i(view, i6, (l) view.getLayoutParams());
        }

        public int h0(View view) {
            return ((l) view.getLayoutParams()).a();
        }

        public boolean h1(p pVar, r rVar, int i6, Bundle bundle) {
            int i7;
            int o02;
            int i8;
            int i9;
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView == null) {
                return false;
            }
            if (i6 != 4096) {
                if (i6 != 8192) {
                    i9 = 0;
                    i8 = 0;
                } else {
                    if (recyclerView.canScrollVertically(-1)) {
                        i7 = -((W() - g0()) - d0());
                    } else {
                        i7 = 0;
                    }
                    if (this.f4046b.canScrollHorizontally(-1)) {
                        o02 = -((o0() - e0()) - f0());
                        i8 = i7;
                        i9 = o02;
                    }
                    i8 = i7;
                    i9 = 0;
                }
            } else {
                if (recyclerView.canScrollVertically(1)) {
                    i7 = (W() - g0()) - d0();
                } else {
                    i7 = 0;
                }
                if (this.f4046b.canScrollHorizontally(1)) {
                    o02 = (o0() - e0()) - f0();
                    i8 = i7;
                    i9 = o02;
                }
                i8 = i7;
                i9 = 0;
            }
            if (i8 == 0 && i9 == 0) {
                return false;
            }
            this.f4046b.o1(i9, i8, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void i(View view, int i6, l lVar) {
            u g02 = RecyclerView.g0(view);
            if (g02.isRemoved()) {
                this.f4046b.f3999i.b(g02);
            } else {
                this.f4046b.f3999i.p(g02);
            }
            this.f4045a.c(view, i6, lVar, g02.isRemoved());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean i1(View view, int i6, Bundle bundle) {
            RecyclerView recyclerView = this.f4046b;
            return j1(recyclerView.f3991e, recyclerView.f4004k0, view, i6, bundle);
        }

        public void j(View view, Rect rect) {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.k0(view));
            }
        }

        public int j0(View view) {
            return ((l) view.getLayoutParams()).f4092b.right;
        }

        public boolean j1(p pVar, r rVar, View view, int i6, Bundle bundle) {
            return false;
        }

        public abstract boolean k();

        public int k0(p pVar, r rVar) {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView == null || recyclerView.f4011o == null || !l()) {
                return 1;
            }
            return this.f4046b.f4011o.getItemCount();
        }

        public void k1(p pVar) {
            for (int J = J() - 1; J >= 0; J--) {
                if (!RecyclerView.g0(I(J)).shouldIgnore()) {
                    n1(J, pVar);
                }
            }
        }

        public abstract boolean l();

        public int l0(p pVar, r rVar) {
            return 0;
        }

        void l1(p pVar) {
            int j6 = pVar.j();
            for (int i6 = j6 - 1; i6 >= 0; i6--) {
                View n6 = pVar.n(i6);
                u g02 = RecyclerView.g0(n6);
                if (!g02.shouldIgnore()) {
                    g02.setIsRecyclable(false);
                    if (g02.isTmpDetached()) {
                        this.f4046b.removeDetachedView(n6, false);
                    }
                    ItemAnimator itemAnimator = this.f4046b.P;
                    if (itemAnimator != null) {
                        itemAnimator.j(g02);
                    }
                    g02.setIsRecyclable(true);
                    pVar.y(n6);
                }
            }
            pVar.e();
            if (j6 > 0) {
                this.f4046b.invalidate();
            }
        }

        public boolean m(l lVar) {
            if (lVar != null) {
                return true;
            }
            return false;
        }

        public int m0(View view) {
            return ((l) view.getLayoutParams()).f4092b.top;
        }

        public void m1(View view, p pVar) {
            p1(view);
            pVar.B(view);
        }

        public void n0(View view, boolean z6, Rect rect) {
            Matrix matrix;
            if (z6) {
                Rect rect2 = ((l) view.getLayoutParams()).f4092b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f4046b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f4046b.f4009n;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void n1(int i6, p pVar) {
            View I = I(i6);
            q1(i6);
            pVar.B(I);
        }

        public abstract void o(int i6, int i7, r rVar, LayoutPrefetchRegistry layoutPrefetchRegistry);

        public int o0() {
            return this.f4061q;
        }

        public boolean o1(Runnable runnable) {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public int p0() {
            return this.f4059o;
        }

        public void p1(View view) {
            this.f4045a.p(view);
        }

        public abstract int q(r rVar);

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean q0() {
            int J = J();
            for (int i6 = 0; i6 < J; i6++) {
                ViewGroup.LayoutParams layoutParams = I(i6).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void q1(int i6) {
            if (I(i6) != null) {
                this.f4045a.q(i6);
            }
        }

        public abstract int r(r rVar);

        public boolean r0() {
            return this.f4053i;
        }

        public boolean r1(RecyclerView recyclerView, View view, Rect rect, boolean z6) {
            return s1(recyclerView, view, rect, z6, false);
        }

        public abstract int s(r rVar);

        public abstract boolean s0();

        public boolean s1(RecyclerView recyclerView, View view, Rect rect, boolean z6, boolean z7) {
            int[] L = L(view, rect);
            int i6 = L[0];
            int i7 = L[1];
            if ((z7 && !t0(recyclerView, i6, i7)) || (i6 == 0 && i7 == 0)) {
                return false;
            }
            if (z6) {
                recyclerView.scrollBy(i6, i7);
            } else {
                recyclerView.l1(i6, i7);
            }
            return true;
        }

        public abstract int t(r rVar);

        public void t1() {
            RecyclerView recyclerView = this.f4046b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public abstract int u(r rVar);

        public final boolean u0() {
            return this.f4056l;
        }

        public void u1() {
            this.f4052h = true;
        }

        public abstract int v(r rVar);

        public boolean v0(p pVar, r rVar) {
            return false;
        }

        public void w(p pVar) {
            for (int J = J() - 1; J >= 0; J--) {
                v1(pVar, J, I(J));
            }
        }

        public abstract int w1(int i6, p pVar, r rVar);

        public void x(int i6) {
            y(i6, I(i6));
        }

        public boolean x0() {
            SmoothScroller smoothScroller = this.f4051g;
            if (smoothScroller != null && smoothScroller.h()) {
                return true;
            }
            return false;
        }

        public abstract void x1(int i6);

        public boolean y0(View view, boolean z6, boolean z7) {
            boolean z8;
            if (this.f4049e.b(view, 24579) && this.f4050f.b(view, 24579)) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z6) {
                return z8;
            }
            return !z8;
        }

        public abstract int y1(int i6, p pVar, r rVar);

        void z(RecyclerView recyclerView) {
            this.f4053i = true;
            G0(recyclerView);
        }

        public void z0(View view, int i6, int i7, int i8, int i9) {
            l lVar = (l) view.getLayoutParams();
            Rect rect = lVar.f4092b;
            view.layout(i6 + rect.left + ((ViewGroup.MarginLayoutParams) lVar).leftMargin, i7 + rect.top + ((ViewGroup.MarginLayoutParams) lVar).topMargin, (i8 - rect.right) - ((ViewGroup.MarginLayoutParams) lVar).rightMargin, (i9 - rect.bottom) - ((ViewGroup.MarginLayoutParams) lVar).bottomMargin);
        }

        void z1(RecyclerView recyclerView) {
            A1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public void G0(RecyclerView recyclerView) {
        }

        public void H0(RecyclerView recyclerView) {
        }

        public void S0(RecyclerView recyclerView) {
        }

        public void Y0(r rVar) {
        }

        public void e1(int i6) {
        }

        public void E0(g gVar, g gVar2) {
        }

        public void p(int i6, LayoutPrefetchRegistry layoutPrefetchRegistry) {
        }

        public void R0(RecyclerView recyclerView, int i6, int i7) {
        }

        public void U0(RecyclerView recyclerView, int i6, int i7) {
        }

        public void V0(RecyclerView recyclerView, int i6, int i7) {
        }

        public void T0(RecyclerView recyclerView, int i6, int i7, int i8) {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class p {

        /* renamed from: a, reason: collision with root package name */
        final ArrayList f4101a;

        /* renamed from: b, reason: collision with root package name */
        ArrayList f4102b;

        /* renamed from: c, reason: collision with root package name */
        final ArrayList f4103c;

        /* renamed from: d, reason: collision with root package name */
        private final List f4104d;

        /* renamed from: e, reason: collision with root package name */
        private int f4105e;

        /* renamed from: f, reason: collision with root package name */
        int f4106f;

        /* renamed from: g, reason: collision with root package name */
        o f4107g;

        public p() {
            ArrayList arrayList = new ArrayList();
            this.f4101a = arrayList;
            this.f4102b = null;
            this.f4103c = new ArrayList();
            this.f4104d = DesugarCollections.unmodifiableList(arrayList);
            this.f4105e = 2;
            this.f4106f = 2;
        }

        private boolean H(u uVar, int i6, int i7, long j6) {
            uVar.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = uVar.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j6 != Long.MAX_VALUE && !this.f4107g.k(itemViewType, nanoTime, j6)) {
                return false;
            }
            RecyclerView.this.f4011o.bindViewHolder(uVar, i6);
            this.f4107g.d(uVar.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            b(uVar);
            if (RecyclerView.this.f4004k0.e()) {
                uVar.mPreLayoutPosition = i7;
                return true;
            }
            return true;
        }

        private void b(u uVar) {
            if (RecyclerView.this.t0()) {
                View view = uVar.itemView;
                if (ViewCompat.z(view) == 0) {
                    ViewCompat.z0(view, 1);
                }
                androidx.recyclerview.widget.h hVar = RecyclerView.this.f4018r0;
                if (hVar != null) {
                    androidx.core.view.a n6 = hVar.n();
                    if (n6 instanceof h.a) {
                        ((h.a) n6).o(view);
                    }
                    ViewCompat.p0(view, n6);
                }
            }
        }

        private void q(ViewGroup viewGroup, boolean z6) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (!z6) {
                return;
            }
            if (viewGroup.getVisibility() == 4) {
                viewGroup.setVisibility(0);
                viewGroup.setVisibility(4);
            } else {
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }

        private void r(u uVar) {
            View view = uVar.itemView;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        void A(int i6) {
            a((u) this.f4103c.get(i6), true);
            this.f4103c.remove(i6);
        }

        public void B(View view) {
            u g02 = RecyclerView.g0(view);
            if (g02.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (g02.isScrap()) {
                g02.unScrap();
            } else if (g02.wasReturnedFromScrap()) {
                g02.clearReturnedFromScrapFlag();
            }
            C(g02);
            if (RecyclerView.this.P != null && !g02.isRecyclable()) {
                RecyclerView.this.P.j(g02);
            }
        }

        void C(u uVar) {
            boolean z6;
            boolean z7;
            boolean z8 = false;
            boolean z9 = true;
            if (!uVar.isScrap() && uVar.itemView.getParent() == null) {
                if (!uVar.isTmpDetached()) {
                    if (!uVar.shouldIgnore()) {
                        boolean doesTransientStatePreventRecycling = uVar.doesTransientStatePreventRecycling();
                        g gVar = RecyclerView.this.f4011o;
                        if (gVar != null && doesTransientStatePreventRecycling && gVar.onFailedToRecycleView(uVar)) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (!z6 && !uVar.isRecyclable()) {
                            z9 = false;
                        } else {
                            if (this.f4106f > 0 && !uVar.hasAnyOfTheFlags(526)) {
                                int size = this.f4103c.size();
                                if (size >= this.f4106f && size > 0) {
                                    A(0);
                                    size--;
                                }
                                if (RecyclerView.F0 && size > 0 && !RecyclerView.this.f4002j0.d(uVar.mPosition)) {
                                    int i6 = size - 1;
                                    while (i6 >= 0) {
                                        if (!RecyclerView.this.f4002j0.d(((u) this.f4103c.get(i6)).mPosition)) {
                                            break;
                                        } else {
                                            i6--;
                                        }
                                    }
                                    size = i6 + 1;
                                }
                                this.f4103c.add(size, uVar);
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (!z7) {
                                a(uVar, true);
                            } else {
                                z9 = false;
                            }
                            z8 = z7;
                        }
                        RecyclerView.this.f3999i.q(uVar);
                        if (!z8 && !z9 && doesTransientStatePreventRecycling) {
                            uVar.mOwnerRecyclerView = null;
                            return;
                        }
                        return;
                    }
                    throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.Q());
                }
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + uVar + RecyclerView.this.Q());
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(uVar.isScrap());
            sb.append(" isAttached:");
            if (uVar.itemView.getParent() != null) {
                z8 = true;
            }
            sb.append(z8);
            sb.append(RecyclerView.this.Q());
            throw new IllegalArgumentException(sb.toString());
        }

        void D(View view) {
            u g02 = RecyclerView.g0(view);
            if (!g02.hasAnyOfTheFlags(12) && g02.isUpdated() && !RecyclerView.this.q(g02)) {
                if (this.f4102b == null) {
                    this.f4102b = new ArrayList();
                }
                g02.setScrapContainer(this, true);
                this.f4102b.add(g02);
                return;
            }
            if (g02.isInvalid() && !g02.isRemoved() && !RecyclerView.this.f4011o.hasStableIds()) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.Q());
            }
            g02.setScrapContainer(this, false);
            this.f4101a.add(g02);
        }

        void E(o oVar) {
            o oVar2 = this.f4107g;
            if (oVar2 != null) {
                oVar2.c();
            }
            this.f4107g = oVar;
            if (oVar != null && RecyclerView.this.getAdapter() != null) {
                this.f4107g.a();
            }
        }

        public void G(int i6) {
            this.f4105e = i6;
            K();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01a1  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x01cb A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01af  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public u I(int i6, boolean z6, long j6) {
            u uVar;
            boolean z7;
            u uVar2;
            boolean z8;
            boolean H;
            ViewGroup.LayoutParams layoutParams;
            l lVar;
            RecyclerView W;
            if (i6 >= 0 && i6 < RecyclerView.this.f4004k0.b()) {
                boolean z9 = true;
                if (RecyclerView.this.f4004k0.e()) {
                    uVar = h(i6);
                    if (uVar != null) {
                        z7 = true;
                        if (uVar == null && (uVar = m(i6, z6)) != null) {
                            if (L(uVar)) {
                                if (!z6) {
                                    uVar.addFlags(4);
                                    if (uVar.isScrap()) {
                                        RecyclerView.this.removeDetachedView(uVar.itemView, false);
                                        uVar.unScrap();
                                    } else if (uVar.wasReturnedFromScrap()) {
                                        uVar.clearReturnedFromScrapFlag();
                                    }
                                    C(uVar);
                                }
                                uVar = null;
                            } else {
                                z7 = true;
                            }
                        }
                        if (uVar == null) {
                            int m6 = RecyclerView.this.f3995g.m(i6);
                            if (m6 >= 0 && m6 < RecyclerView.this.f4011o.getItemCount()) {
                                int itemViewType = RecyclerView.this.f4011o.getItemViewType(m6);
                                if (RecyclerView.this.f4011o.hasStableIds() && (uVar = l(RecyclerView.this.f4011o.getItemId(m6), itemViewType, z6)) != null) {
                                    uVar.mPosition = m6;
                                    z7 = true;
                                }
                                if (uVar == null) {
                                    u f6 = i().f(itemViewType);
                                    if (f6 != null) {
                                        f6.resetInternal();
                                        if (RecyclerView.C0) {
                                            r(f6);
                                        }
                                    }
                                    uVar = f6;
                                }
                                if (uVar == null) {
                                    long nanoTime = RecyclerView.this.getNanoTime();
                                    if (j6 != Long.MAX_VALUE && !this.f4107g.l(itemViewType, nanoTime, j6)) {
                                        return null;
                                    }
                                    RecyclerView recyclerView = RecyclerView.this;
                                    uVar = recyclerView.f4011o.createViewHolder(recyclerView, itemViewType);
                                    if (RecyclerView.F0 && (W = RecyclerView.W(uVar.itemView)) != null) {
                                        uVar.mNestedRecyclerView = new WeakReference<>(W);
                                    }
                                    this.f4107g.e(itemViewType, RecyclerView.this.getNanoTime() - nanoTime);
                                }
                            } else {
                                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i6 + "(offset:" + m6 + ").state:" + RecyclerView.this.f4004k0.b() + RecyclerView.this.Q());
                            }
                        }
                        uVar2 = uVar;
                        z8 = z7;
                        if (z8 && !RecyclerView.this.f4004k0.e() && uVar2.hasAnyOfTheFlags(8192)) {
                            uVar2.setFlags(0, 8192);
                            if (RecyclerView.this.f4004k0.f4120k) {
                                int e6 = ItemAnimator.e(uVar2) | 4096;
                                RecyclerView recyclerView2 = RecyclerView.this;
                                RecyclerView.this.R0(uVar2, recyclerView2.P.t(recyclerView2.f4004k0, uVar2, e6, uVar2.getUnmodifiedPayloads()));
                            }
                        }
                        if (!RecyclerView.this.f4004k0.e() && uVar2.isBound()) {
                            uVar2.mPreLayoutPosition = i6;
                        } else if (uVar2.isBound() || uVar2.needsUpdate() || uVar2.isInvalid()) {
                            H = H(uVar2, RecyclerView.this.f3995g.m(i6), i6, j6);
                            layoutParams = uVar2.itemView.getLayoutParams();
                            if (layoutParams == null) {
                                lVar = (l) RecyclerView.this.generateDefaultLayoutParams();
                                uVar2.itemView.setLayoutParams(lVar);
                            } else if (!RecyclerView.this.checkLayoutParams(layoutParams)) {
                                lVar = (l) RecyclerView.this.generateLayoutParams(layoutParams);
                                uVar2.itemView.setLayoutParams(lVar);
                            } else {
                                lVar = (l) layoutParams;
                            }
                            lVar.f4091a = uVar2;
                            if (z8 || !H) {
                                z9 = false;
                            }
                            lVar.f4094d = z9;
                            return uVar2;
                        }
                        H = false;
                        layoutParams = uVar2.itemView.getLayoutParams();
                        if (layoutParams == null) {
                        }
                        lVar.f4091a = uVar2;
                        if (z8) {
                        }
                        z9 = false;
                        lVar.f4094d = z9;
                        return uVar2;
                    }
                } else {
                    uVar = null;
                }
                z7 = false;
                if (uVar == null) {
                    if (L(uVar)) {
                    }
                }
                if (uVar == null) {
                }
                uVar2 = uVar;
                z8 = z7;
                if (z8) {
                    uVar2.setFlags(0, 8192);
                    if (RecyclerView.this.f4004k0.f4120k) {
                    }
                }
                if (!RecyclerView.this.f4004k0.e()) {
                }
                if (uVar2.isBound()) {
                }
                H = H(uVar2, RecyclerView.this.f3995g.m(i6), i6, j6);
                layoutParams = uVar2.itemView.getLayoutParams();
                if (layoutParams == null) {
                }
                lVar.f4091a = uVar2;
                if (z8) {
                }
                z9 = false;
                lVar.f4094d = z9;
                return uVar2;
            }
            throw new IndexOutOfBoundsException("Invalid item position " + i6 + "(" + i6 + "). Item count:" + RecyclerView.this.f4004k0.b() + RecyclerView.this.Q());
        }

        void J(u uVar) {
            if (uVar.mInChangeScrap) {
                this.f4102b.remove(uVar);
            } else {
                this.f4101a.remove(uVar);
            }
            uVar.mScrapContainer = null;
            uVar.mInChangeScrap = false;
            uVar.clearReturnedFromScrapFlag();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void K() {
            int i6;
            LayoutManager layoutManager = RecyclerView.this.f4013p;
            if (layoutManager != null) {
                i6 = layoutManager.f4057m;
            } else {
                i6 = 0;
            }
            this.f4106f = this.f4105e + i6;
            for (int size = this.f4103c.size() - 1; size >= 0 && this.f4103c.size() > this.f4106f; size--) {
                A(size);
            }
        }

        boolean L(u uVar) {
            if (uVar.isRemoved()) {
                return RecyclerView.this.f4004k0.e();
            }
            int i6 = uVar.mPosition;
            if (i6 >= 0 && i6 < RecyclerView.this.f4011o.getItemCount()) {
                if (!RecyclerView.this.f4004k0.e() && RecyclerView.this.f4011o.getItemViewType(uVar.mPosition) != uVar.getItemViewType()) {
                    return false;
                }
                if (RecyclerView.this.f4011o.hasStableIds() && uVar.getItemId() != RecyclerView.this.f4011o.getItemId(uVar.mPosition)) {
                    return false;
                }
                return true;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + uVar + RecyclerView.this.Q());
        }

        void M(int i6, int i7) {
            int i8;
            int i9 = i7 + i6;
            for (int size = this.f4103c.size() - 1; size >= 0; size--) {
                u uVar = (u) this.f4103c.get(size);
                if (uVar != null && (i8 = uVar.mPosition) >= i6 && i8 < i9) {
                    uVar.addFlags(2);
                    A(size);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(u uVar, boolean z6) {
            androidx.core.view.a aVar;
            RecyclerView.s(uVar);
            View view = uVar.itemView;
            androidx.recyclerview.widget.h hVar = RecyclerView.this.f4018r0;
            if (hVar != null) {
                androidx.core.view.a n6 = hVar.n();
                if (n6 instanceof h.a) {
                    aVar = ((h.a) n6).n(view);
                } else {
                    aVar = null;
                }
                ViewCompat.p0(view, aVar);
            }
            if (z6) {
                g(uVar);
            }
            uVar.mOwnerRecyclerView = null;
            i().i(uVar);
        }

        public void c() {
            this.f4101a.clear();
            z();
        }

        void d() {
            int size = this.f4103c.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((u) this.f4103c.get(i6)).clearOldPosition();
            }
            int size2 = this.f4101a.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ((u) this.f4101a.get(i7)).clearOldPosition();
            }
            ArrayList arrayList = this.f4102b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    ((u) this.f4102b.get(i8)).clearOldPosition();
                }
            }
        }

        void e() {
            this.f4101a.clear();
            ArrayList arrayList = this.f4102b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i6) {
            if (i6 >= 0 && i6 < RecyclerView.this.f4004k0.b()) {
                if (!RecyclerView.this.f4004k0.e()) {
                    return i6;
                }
                return RecyclerView.this.f3995g.m(i6);
            }
            throw new IndexOutOfBoundsException("invalid position " + i6 + ". State item count is " + RecyclerView.this.f4004k0.b() + RecyclerView.this.Q());
        }

        void g(u uVar) {
            RecyclerListener recyclerListener = RecyclerView.this.f4015q;
            if (recyclerListener != null) {
                recyclerListener.a(uVar);
            }
            g gVar = RecyclerView.this.f4011o;
            if (gVar != null) {
                gVar.onViewRecycled(uVar);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f4004k0 != null) {
                recyclerView.f3999i.q(uVar);
            }
        }

        u h(int i6) {
            int size;
            int m6;
            ArrayList arrayList = this.f4102b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i7 = 0; i7 < size; i7++) {
                    u uVar = (u) this.f4102b.get(i7);
                    if (!uVar.wasReturnedFromScrap() && uVar.getLayoutPosition() == i6) {
                        uVar.addFlags(32);
                        return uVar;
                    }
                }
                if (RecyclerView.this.f4011o.hasStableIds() && (m6 = RecyclerView.this.f3995g.m(i6)) > 0 && m6 < RecyclerView.this.f4011o.getItemCount()) {
                    long itemId = RecyclerView.this.f4011o.getItemId(m6);
                    for (int i8 = 0; i8 < size; i8++) {
                        u uVar2 = (u) this.f4102b.get(i8);
                        if (!uVar2.wasReturnedFromScrap() && uVar2.getItemId() == itemId) {
                            uVar2.addFlags(32);
                            return uVar2;
                        }
                    }
                }
            }
            return null;
        }

        o i() {
            if (this.f4107g == null) {
                this.f4107g = new o();
            }
            return this.f4107g;
        }

        int j() {
            return this.f4101a.size();
        }

        public List k() {
            return this.f4104d;
        }

        u l(long j6, int i6, boolean z6) {
            for (int size = this.f4101a.size() - 1; size >= 0; size--) {
                u uVar = (u) this.f4101a.get(size);
                if (uVar.getItemId() == j6 && !uVar.wasReturnedFromScrap()) {
                    if (i6 == uVar.getItemViewType()) {
                        uVar.addFlags(32);
                        if (uVar.isRemoved() && !RecyclerView.this.f4004k0.e()) {
                            uVar.setFlags(2, 14);
                        }
                        return uVar;
                    }
                    if (!z6) {
                        this.f4101a.remove(size);
                        RecyclerView.this.removeDetachedView(uVar.itemView, false);
                        y(uVar.itemView);
                    }
                }
            }
            int size2 = this.f4103c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                u uVar2 = (u) this.f4103c.get(size2);
                if (uVar2.getItemId() == j6 && !uVar2.isAttachedToTransitionOverlay()) {
                    if (i6 == uVar2.getItemViewType()) {
                        if (!z6) {
                            this.f4103c.remove(size2);
                        }
                        return uVar2;
                    }
                    if (!z6) {
                        A(size2);
                        return null;
                    }
                }
            }
        }

        u m(int i6, boolean z6) {
            View e6;
            int size = this.f4101a.size();
            for (int i7 = 0; i7 < size; i7++) {
                u uVar = (u) this.f4101a.get(i7);
                if (!uVar.wasReturnedFromScrap() && uVar.getLayoutPosition() == i6 && !uVar.isInvalid() && (RecyclerView.this.f4004k0.f4117h || !uVar.isRemoved())) {
                    uVar.addFlags(32);
                    return uVar;
                }
            }
            if (!z6 && (e6 = RecyclerView.this.f3997h.e(i6)) != null) {
                u g02 = RecyclerView.g0(e6);
                RecyclerView.this.f3997h.s(e6);
                int m6 = RecyclerView.this.f3997h.m(e6);
                if (m6 != -1) {
                    RecyclerView.this.f3997h.d(m6);
                    D(e6);
                    g02.addFlags(8224);
                    return g02;
                }
                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + g02 + RecyclerView.this.Q());
            }
            int size2 = this.f4103c.size();
            for (int i8 = 0; i8 < size2; i8++) {
                u uVar2 = (u) this.f4103c.get(i8);
                if (!uVar2.isInvalid() && uVar2.getLayoutPosition() == i6 && !uVar2.isAttachedToTransitionOverlay()) {
                    if (!z6) {
                        this.f4103c.remove(i8);
                    }
                    return uVar2;
                }
            }
            return null;
        }

        View n(int i6) {
            return ((u) this.f4101a.get(i6)).itemView;
        }

        public View o(int i6) {
            return p(i6, false);
        }

        View p(int i6, boolean z6) {
            return I(i6, z6, Long.MAX_VALUE).itemView;
        }

        void s() {
            int size = this.f4103c.size();
            for (int i6 = 0; i6 < size; i6++) {
                l lVar = (l) ((u) this.f4103c.get(i6)).itemView.getLayoutParams();
                if (lVar != null) {
                    lVar.f4093c = true;
                }
            }
        }

        void t() {
            int size = this.f4103c.size();
            for (int i6 = 0; i6 < size; i6++) {
                u uVar = (u) this.f4103c.get(i6);
                if (uVar != null) {
                    uVar.addFlags(6);
                    uVar.addChangePayload(null);
                }
            }
            g gVar = RecyclerView.this.f4011o;
            if (gVar != null && gVar.hasStableIds()) {
                return;
            }
            z();
        }

        void u(int i6, int i7) {
            int size = this.f4103c.size();
            for (int i8 = 0; i8 < size; i8++) {
                u uVar = (u) this.f4103c.get(i8);
                if (uVar != null && uVar.mPosition >= i6) {
                    uVar.offsetPosition(i7, true);
                }
            }
        }

        void v(int i6, int i7) {
            int i8;
            int i9;
            int i10;
            int i11;
            if (i6 < i7) {
                i8 = -1;
                i10 = i6;
                i9 = i7;
            } else {
                i8 = 1;
                i9 = i6;
                i10 = i7;
            }
            int size = this.f4103c.size();
            for (int i12 = 0; i12 < size; i12++) {
                u uVar = (u) this.f4103c.get(i12);
                if (uVar != null && (i11 = uVar.mPosition) >= i10 && i11 <= i9) {
                    if (i11 == i6) {
                        uVar.offsetPosition(i7 - i6, false);
                    } else {
                        uVar.offsetPosition(i8, false);
                    }
                }
            }
        }

        void w(int i6, int i7, boolean z6) {
            int i8 = i6 + i7;
            for (int size = this.f4103c.size() - 1; size >= 0; size--) {
                u uVar = (u) this.f4103c.get(size);
                if (uVar != null) {
                    int i9 = uVar.mPosition;
                    if (i9 >= i8) {
                        uVar.offsetPosition(-i7, z6);
                    } else if (i9 >= i6) {
                        uVar.addFlags(8);
                        A(size);
                    }
                }
            }
        }

        void x(g gVar, g gVar2, boolean z6) {
            c();
            i().h(gVar, gVar2, z6);
        }

        void y(View view) {
            u g02 = RecyclerView.g0(view);
            g02.mScrapContainer = null;
            g02.mInChangeScrap = false;
            g02.clearReturnedFromScrapFlag();
            C(g02);
        }

        void z() {
            for (int size = this.f4103c.size() - 1; size >= 0; size--) {
                A(size);
            }
            this.f4103c.clear();
            if (RecyclerView.F0) {
                RecyclerView.this.f4002j0.b();
            }
        }

        void F(s sVar) {
        }
    }

    public void E0(View view) {
    }

    public void F0(View view) {
    }

    public void K0(int i6) {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class k {
        public void d(Rect rect, int i6, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void e(Rect rect, View view, RecyclerView recyclerView, r rVar) {
            d(rect, ((l) view.getLayoutParams()).a(), recyclerView);
        }

        public void g(Canvas canvas, RecyclerView recyclerView, r rVar) {
            f(canvas, recyclerView);
        }

        public void i(Canvas canvas, RecyclerView recyclerView, r rVar) {
            h(canvas, recyclerView);
        }

        public void f(Canvas canvas, RecyclerView recyclerView) {
        }

        public void h(Canvas canvas, RecyclerView recyclerView) {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class n {
        public void a(RecyclerView recyclerView, int i6) {
        }

        public void b(RecyclerView recyclerView, int i6, int i7) {
        }
    }

    public void L0(int i6, int i7) {
    }
}
