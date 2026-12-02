package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.accessibility.p;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import r.a;
import t2.i;
import t2.j;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.b {

    /* renamed from: h0, reason: collision with root package name */
    private static final int f9154h0 = j.f14864d;
    private boolean A;
    private final f B;
    private ValueAnimator C;
    int D;
    int E;
    int F;
    float G;
    int H;
    float I;
    boolean J;
    private boolean K;
    private boolean L;
    int M;
    int N;
    r.a O;
    private boolean P;
    private int Q;
    private boolean R;
    private float S;
    private int T;
    int U;
    int V;
    WeakReference W;
    WeakReference X;
    WeakReference Y;
    private final ArrayList Z;

    /* renamed from: a, reason: collision with root package name */
    private int f9155a;

    /* renamed from: a0, reason: collision with root package name */
    private VelocityTracker f9156a0;

    /* renamed from: b, reason: collision with root package name */
    private boolean f9157b;

    /* renamed from: b0, reason: collision with root package name */
    int f9158b0;

    /* renamed from: c, reason: collision with root package name */
    private boolean f9159c;

    /* renamed from: c0, reason: collision with root package name */
    private int f9160c0;

    /* renamed from: d, reason: collision with root package name */
    private float f9161d;

    /* renamed from: d0, reason: collision with root package name */
    boolean f9162d0;

    /* renamed from: e, reason: collision with root package name */
    private int f9163e;

    /* renamed from: e0, reason: collision with root package name */
    private Map f9164e0;

    /* renamed from: f, reason: collision with root package name */
    private int f9165f;

    /* renamed from: f0, reason: collision with root package name */
    final SparseIntArray f9166f0;

    /* renamed from: g, reason: collision with root package name */
    private boolean f9167g;

    /* renamed from: g0, reason: collision with root package name */
    private final a.c f9168g0;

    /* renamed from: h, reason: collision with root package name */
    private int f9169h;

    /* renamed from: i, reason: collision with root package name */
    private int f9170i;

    /* renamed from: j, reason: collision with root package name */
    private MaterialShapeDrawable f9171j;

    /* renamed from: k, reason: collision with root package name */
    private ColorStateList f9172k;

    /* renamed from: l, reason: collision with root package name */
    private int f9173l;

    /* renamed from: m, reason: collision with root package name */
    private int f9174m;

    /* renamed from: n, reason: collision with root package name */
    private int f9175n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f9176o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f9177p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f9178q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f9179r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f9180s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f9181t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f9182u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f9183v;

    /* renamed from: w, reason: collision with root package name */
    private int f9184w;

    /* renamed from: x, reason: collision with root package name */
    private int f9185x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f9186y;

    /* renamed from: z, reason: collision with root package name */
    private ShapeAppearanceModel f9187z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface SaveFlags {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface StableState {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface State {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f9193b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f9194e;

        a(View view, int i6) {
            this.f9193b = view;
            this.f9194e = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.S0(this.f9193b, this.f9194e, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f9171j != null) {
                BottomSheetBehavior.this.f9171j.U(floatValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements ViewUtils.OnApplyWindowInsetsListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f9197a;

        c(boolean z6) {
            this.f9197a = z6;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00c3  */
        @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat, ViewUtils.d dVar) {
            boolean z6;
            int i6;
            int i7;
            androidx.core.graphics.f f6 = windowInsetsCompat.f(WindowInsetsCompat.Type.d());
            androidx.core.graphics.f f7 = windowInsetsCompat.f(WindowInsetsCompat.Type.c());
            BottomSheetBehavior.this.f9185x = f6.f2750b;
            boolean h6 = ViewUtils.h(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f9177p) {
                BottomSheetBehavior.this.f9184w = windowInsetsCompat.j();
                paddingBottom = dVar.f9668d + BottomSheetBehavior.this.f9184w;
            }
            if (BottomSheetBehavior.this.f9178q) {
                if (h6) {
                    i7 = dVar.f9667c;
                } else {
                    i7 = dVar.f9665a;
                }
                paddingLeft = i7 + f6.f2749a;
            }
            if (BottomSheetBehavior.this.f9179r) {
                if (h6) {
                    i6 = dVar.f9665a;
                } else {
                    i6 = dVar.f9667c;
                }
                paddingRight = i6 + f6.f2751c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z7 = true;
            if (BottomSheetBehavior.this.f9181t) {
                int i8 = marginLayoutParams.leftMargin;
                int i9 = f6.f2749a;
                if (i8 != i9) {
                    marginLayoutParams.leftMargin = i9;
                    z6 = true;
                    if (BottomSheetBehavior.this.f9182u) {
                        int i10 = marginLayoutParams.rightMargin;
                        int i11 = f6.f2751c;
                        if (i10 != i11) {
                            marginLayoutParams.rightMargin = i11;
                            z6 = true;
                        }
                    }
                    if (BottomSheetBehavior.this.f9183v) {
                        int i12 = marginLayoutParams.topMargin;
                        int i13 = f6.f2750b;
                        if (i12 != i13) {
                            marginLayoutParams.topMargin = i13;
                            if (z7) {
                                view.setLayoutParams(marginLayoutParams);
                            }
                            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
                            if (this.f9197a) {
                                BottomSheetBehavior.this.f9175n = f7.f2752d;
                            }
                            if (!BottomSheetBehavior.this.f9177p || this.f9197a) {
                                BottomSheetBehavior.this.X0(false);
                                return windowInsetsCompat;
                            }
                            return windowInsetsCompat;
                        }
                    }
                    z7 = z6;
                    if (z7) {
                    }
                    view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
                    if (this.f9197a) {
                    }
                    if (!BottomSheetBehavior.this.f9177p) {
                    }
                    BottomSheetBehavior.this.X0(false);
                    return windowInsetsCompat;
                }
            }
            z6 = false;
            if (BottomSheetBehavior.this.f9182u) {
            }
            if (BottomSheetBehavior.this.f9183v) {
            }
            z7 = z6;
            if (z7) {
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f9197a) {
            }
            if (!BottomSheetBehavior.this.f9177p) {
            }
            BottomSheetBehavior.this.X0(false);
            return windowInsetsCompat;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d extends a.c {

        /* renamed from: a, reason: collision with root package name */
        private long f9199a;

        d() {
        }

        private boolean a(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (top > (bottomSheetBehavior.V + bottomSheetBehavior.k0()) / 2) {
                return true;
            }
            return false;
        }

        @Override // r.a.c
        public int clampViewPositionHorizontal(View view, int i6, int i7) {
            return view.getLeft();
        }

        @Override // r.a.c
        public int clampViewPositionVertical(View view, int i6, int i7) {
            return q.a.b(i6, BottomSheetBehavior.this.k0(), getViewVerticalDragRange(view));
        }

        @Override // r.a.c
        public int getViewVerticalDragRange(View view) {
            if (BottomSheetBehavior.this.c0()) {
                return BottomSheetBehavior.this.V;
            }
            return BottomSheetBehavior.this.H;
        }

        @Override // r.a.c
        public void onViewDragStateChanged(int i6) {
            if (i6 == 1 && BottomSheetBehavior.this.L) {
                BottomSheetBehavior.this.L0(1);
            }
        }

        @Override // r.a.c
        public void onViewPositionChanged(View view, int i6, int i7, int i8, int i9) {
            BottomSheetBehavior.this.h0(i7);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
        
            if (r7.f9200b.N0(r0, (r9 * 100.0f) / r10.V) != false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
        
            if (r9 > r7.f9200b.F) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0090, code lost:
        
            if (java.lang.Math.abs(r8.getTop() - r7.f9200b.k0()) < java.lang.Math.abs(r8.getTop() - r7.f9200b.F)) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cf, code lost:
        
            if (r7.f9200b.Q0() == false) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00f1, code lost:
        
            if (java.lang.Math.abs(r9 - r7.f9200b.E) < java.lang.Math.abs(r9 - r7.f9200b.H)) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x010d, code lost:
        
            if (r7.f9200b.Q0() != false) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x0127, code lost:
        
            if (r7.f9200b.Q0() == false) goto L63;
         */
        @Override // r.a.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onViewReleased(View view, float f6, float f7) {
            int i6 = 6;
            if (f7 < 0.0f) {
                if (!BottomSheetBehavior.this.f9157b) {
                    int top = view.getTop();
                    long currentTimeMillis = System.currentTimeMillis() - this.f9199a;
                    if (BottomSheetBehavior.this.Q0()) {
                    }
                }
                i6 = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.J && bottomSheetBehavior.P0(view, f7)) {
                    if ((Math.abs(f6) < Math.abs(f7) && f7 > BottomSheetBehavior.this.f9163e) || a(view)) {
                        i6 = 5;
                    } else {
                        if (!BottomSheetBehavior.this.f9157b) {
                        }
                        i6 = 3;
                    }
                } else if (f7 != 0.0f && Math.abs(f6) <= Math.abs(f7)) {
                    if (!BottomSheetBehavior.this.f9157b) {
                        int top2 = view.getTop();
                        if (Math.abs(top2 - BottomSheetBehavior.this.F) < Math.abs(top2 - BottomSheetBehavior.this.H)) {
                        }
                    }
                    i6 = 4;
                } else {
                    int top3 = view.getTop();
                    if (!BottomSheetBehavior.this.f9157b) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i7 = bottomSheetBehavior2.F;
                        if (top3 < i7) {
                            if (top3 >= Math.abs(top3 - bottomSheetBehavior2.H)) {
                            }
                            i6 = 3;
                        } else {
                            if (Math.abs(top3 - i7) < Math.abs(top3 - BottomSheetBehavior.this.H)) {
                            }
                            i6 = 4;
                        }
                    }
                }
            }
            BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
            bottomSheetBehavior3.S0(view, i6, bottomSheetBehavior3.R0());
        }

        @Override // r.a.c
        public boolean tryCaptureView(View view, int i6) {
            View view2;
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i7 = bottomSheetBehavior.M;
            if (i7 == 1 || bottomSheetBehavior.f9162d0) {
                return false;
            }
            if (i7 == 3 && bottomSheetBehavior.f9158b0 == i6) {
                WeakReference weakReference = bottomSheetBehavior.Y;
                if (weakReference != null) {
                    view2 = (View) weakReference.get();
                } else {
                    view2 = null;
                }
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f9199a = System.currentTimeMillis();
            WeakReference weakReference2 = BottomSheetBehavior.this.W;
            if (weakReference2 == null || weakReference2.get() != view) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e implements AccessibilityViewCommand {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9201a;

        e(int i6) {
            this.f9201a = i6;
        }

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public boolean a(View view, AccessibilityViewCommand.a aVar) {
            BottomSheetBehavior.this.K0(this.f9201a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.f9155a = 0;
        this.f9157b = true;
        this.f9159c = false;
        this.f9173l = -1;
        this.f9174m = -1;
        this.B = new f(this, null);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = 4;
        this.N = 4;
        this.S = 0.1f;
        this.Z = new ArrayList();
        this.f9166f0 = new SparseIntArray();
        this.f9168g0 = new d();
    }

    private void M0(View view) {
        boolean z6;
        if (Build.VERSION.SDK_INT >= 29 && !o0() && !this.f9167g) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!this.f9177p && !this.f9178q && !this.f9179r && !this.f9181t && !this.f9182u && !this.f9183v && !z6) {
            return;
        }
        ViewUtils.a(view, new c(z6));
    }

    private boolean O0() {
        if (this.O != null) {
            if (this.L || this.M == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S0(View view, int i6, boolean z6) {
        int l02 = l0(i6);
        r.a aVar = this.O;
        if (aVar != null && (!z6 ? aVar.Q(view, view.getLeft(), l02) : aVar.O(view.getLeft(), l02))) {
            L0(2);
            V0(i6, true);
            this.B.c(i6);
            return;
        }
        L0(i6);
    }

    private void T0() {
        WeakReference weakReference = this.W;
        if (weakReference != null) {
            U0((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.X;
        if (weakReference2 != null) {
            U0((View) weakReference2.get(), 1);
        }
    }

    private void U0(View view, int i6) {
        if (view != null) {
            d0(view, i6);
            int i7 = 6;
            if (!this.f9157b && this.M != 6) {
                this.f9166f0.put(i6, X(view, i.f14835a, 6));
            }
            if (this.J && q0() && this.M != 5) {
                t0(view, p.a.f3010y, 5);
            }
            int i8 = this.M;
            if (i8 != 3) {
                if (i8 != 4) {
                    if (i8 != 6) {
                        return;
                    }
                    t0(view, p.a.f3009x, 4);
                    t0(view, p.a.f3008w, 3);
                    return;
                }
                if (this.f9157b) {
                    i7 = 3;
                }
                t0(view, p.a.f3008w, i7);
                return;
            }
            if (this.f9157b) {
                i7 = 4;
            }
            t0(view, p.a.f3009x, i7);
        }
    }

    private void V0(int i6, boolean z6) {
        boolean n02;
        ValueAnimator valueAnimator;
        if (i6 != 2 && this.A != (n02 = n0()) && this.f9171j != null) {
            this.A = n02;
            float f6 = 0.0f;
            if (z6 && (valueAnimator = this.C) != null) {
                if (valueAnimator.isRunning()) {
                    this.C.reverse();
                    return;
                }
                if (!n02) {
                    f6 = 1.0f;
                }
                this.C.setFloatValues(1.0f - f6, f6);
                this.C.start();
                return;
            }
            ValueAnimator valueAnimator2 = this.C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.C.cancel();
            }
            MaterialShapeDrawable materialShapeDrawable = this.f9171j;
            if (!this.A) {
                f6 = 1.0f;
            }
            materialShapeDrawable.U(f6);
        }
    }

    private void W0(boolean z6) {
        Map map;
        WeakReference weakReference = this.W;
        if (weakReference != null) {
            ViewParent parent = ((View) weakReference.get()).getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (z6) {
                    if (this.f9164e0 == null) {
                        this.f9164e0 = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = coordinatorLayout.getChildAt(i6);
                    if (childAt != this.W.get()) {
                        if (z6) {
                            this.f9164e0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            if (this.f9159c) {
                                ViewCompat.z0(childAt, 4);
                            }
                        } else if (this.f9159c && (map = this.f9164e0) != null && map.containsKey(childAt)) {
                            ViewCompat.z0(childAt, ((Integer) this.f9164e0.get(childAt)).intValue());
                        }
                    }
                }
                if (!z6) {
                    this.f9164e0 = null;
                } else if (this.f9159c) {
                    ((View) this.W.get()).sendAccessibilityEvent(8);
                }
            }
        }
    }

    private int X(View view, int i6, int i7) {
        return ViewCompat.c(view, view.getResources().getString(i6), e0(i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0(boolean z6) {
        View view;
        if (this.W != null) {
            Y();
            if (this.M == 4 && (view = (View) this.W.get()) != null) {
                if (z6) {
                    K0(4);
                } else {
                    view.requestLayout();
                }
            }
        }
    }

    private void Y() {
        int a02 = a0();
        if (this.f9157b) {
            this.H = Math.max(this.V - a02, this.E);
        } else {
            this.H = this.V - a02;
        }
    }

    private void Z() {
        this.F = (int) (this.V * (1.0f - this.G));
    }

    private int a0() {
        int i6;
        if (this.f9167g) {
            return Math.min(Math.max(this.f9169h, this.V - ((this.U * 9) / 16)), this.T) + this.f9184w;
        }
        if (!this.f9176o && !this.f9177p && (i6 = this.f9175n) > 0) {
            return Math.max(this.f9165f, i6 + this.f9170i);
        }
        return this.f9165f + this.f9184w;
    }

    private float b0(int i6) {
        float f6;
        float f7;
        int i7 = this.H;
        if (i6 <= i7 && i7 != k0()) {
            int i8 = this.H;
            f6 = i8 - i6;
            f7 = i8 - k0();
        } else {
            int i9 = this.H;
            f6 = i9 - i6;
            f7 = this.V - i9;
        }
        return f6 / f7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c0() {
        if (p0() && q0()) {
            return true;
        }
        return false;
    }

    private void d0(View view, int i6) {
        if (view != null) {
            ViewCompat.j0(view, 524288);
            ViewCompat.j0(view, 262144);
            ViewCompat.j0(view, 1048576);
            int i7 = this.f9166f0.get(i6, -1);
            if (i7 != -1) {
                ViewCompat.j0(view, i7);
                this.f9166f0.delete(i6);
            }
        }
    }

    private AccessibilityViewCommand e0(int i6) {
        return new e(i6);
    }

    private void f0(Context context) {
        if (this.f9187z == null) {
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f9187z);
        this.f9171j = materialShapeDrawable;
        materialShapeDrawable.J(context);
        ColorStateList colorStateList = this.f9172k;
        if (colorStateList != null) {
            this.f9171j.T(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f9171j.setTint(typedValue.data);
    }

    private void g0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.C = ofFloat;
        ofFloat.setDuration(500L);
        this.C.addUpdateListener(new b());
    }

    private int j0(int i6, int i7, int i8, int i9) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, i7, i9);
        if (i8 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode != 1073741824) {
            if (size != 0) {
                i8 = Math.min(size, i8);
            }
            return View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, i8), 1073741824);
    }

    private int l0(int i6) {
        if (i6 != 3) {
            if (i6 != 4) {
                if (i6 != 5) {
                    if (i6 == 6) {
                        return this.F;
                    }
                    throw new IllegalArgumentException("Invalid state to get top offset: " + i6);
                }
                return this.V;
            }
            return this.H;
        }
        return k0();
    }

    private float m0() {
        VelocityTracker velocityTracker = this.f9156a0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f9161d);
        return this.f9156a0.getYVelocity(this.f9158b0);
    }

    private boolean n0() {
        if (this.M == 3) {
            if (this.f9186y || k0() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean r0(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && ViewCompat.T(view)) {
            return true;
        }
        return false;
    }

    private void t0(View view, p.a aVar, int i6) {
        ViewCompat.l0(view, aVar, null, e0(i6));
    }

    private void u0() {
        this.f9158b0 = -1;
        VelocityTracker velocityTracker = this.f9156a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f9156a0 = null;
        }
    }

    private void v0(SavedState savedState) {
        int i6 = this.f9155a;
        if (i6 != 0) {
            if (i6 == -1 || (i6 & 1) == 1) {
                this.f9165f = savedState.f9189g;
            }
            if (i6 == -1 || (i6 & 2) == 2) {
                this.f9157b = savedState.f9190h;
            }
            if (i6 == -1 || (i6 & 4) == 4) {
                this.J = savedState.f9191i;
            }
            if (i6 != -1 && (i6 & 8) != 8) {
                return;
            }
            this.K = savedState.f9192j;
        }
    }

    private void w0(View view, Runnable runnable) {
        if (r0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i7) {
        this.Q = 0;
        this.R = false;
        if ((i6 & 2) == 0) {
            return false;
        }
        return true;
    }

    public void A0(boolean z6) {
        this.f9176o = z6;
    }

    public void B0(float f6) {
        if (f6 > 0.0f && f6 < 1.0f) {
            this.G = f6;
            if (this.W != null) {
                Z();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0035, code lost:
    
        if (r4.getTop() <= r2.F) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a9, code lost:
    
        r0 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0065, code lost:
    
        if (java.lang.Math.abs(r3 - r2.E) < java.lang.Math.abs(r3 - r2.H)) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007b, code lost:
    
        if (Q0() != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.H)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a7, code lost:
    
        if (java.lang.Math.abs(r3 - r2.F) < java.lang.Math.abs(r3 - r2.H)) goto L51;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C(CoordinatorLayout coordinatorLayout, View view, View view2, int i6) {
        WeakReference weakReference;
        int i7 = 3;
        if (view.getTop() == k0()) {
            L0(3);
            return;
        }
        if (s0() && ((weakReference = this.Y) == null || view2 != weakReference.get() || !this.R)) {
            return;
        }
        if (this.Q > 0) {
            if (!this.f9157b) {
            }
            S0(view, i7, false);
            this.R = false;
        }
        if (this.J && P0(view, m0())) {
            i7 = 5;
        } else if (this.Q == 0) {
            int top = view.getTop();
            if (!this.f9157b) {
                int i8 = this.F;
                if (top < i8) {
                    if (top >= Math.abs(top - this.H)) {
                    }
                }
            }
        } else {
            if (!this.f9157b) {
                int top2 = view.getTop();
            }
            i7 = 4;
        }
        S0(view, i7, false);
        this.R = false;
    }

    public void C0(boolean z6) {
        if (this.J != z6) {
            this.J = z6;
            if (!z6 && this.M == 5) {
                K0(4);
            }
            T0();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.M == 1 && actionMasked == 0) {
            return true;
        }
        if (O0()) {
            this.O.F(motionEvent);
        }
        if (actionMasked == 0) {
            u0();
        }
        if (this.f9156a0 == null) {
            this.f9156a0 = VelocityTracker.obtain();
        }
        this.f9156a0.addMovement(motionEvent);
        if (O0() && actionMasked == 2 && !this.P && Math.abs(this.f9160c0 - motionEvent.getY()) > this.O.z()) {
            this.O.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.P;
    }

    public void D0(int i6) {
        this.f9174m = i6;
    }

    public void E0(int i6) {
        this.f9173l = i6;
    }

    public void F0(int i6) {
        G0(i6, false);
    }

    public final void G0(int i6, boolean z6) {
        if (i6 == -1) {
            if (!this.f9167g) {
                this.f9167g = true;
            } else {
                return;
            }
        } else {
            if (!this.f9167g && this.f9165f == i6) {
                return;
            }
            this.f9167g = false;
            this.f9165f = Math.max(0, i6);
        }
        X0(z6);
    }

    public void H0(int i6) {
        this.f9155a = i6;
    }

    public void I0(int i6) {
        this.f9163e = i6;
    }

    public void J0(boolean z6) {
        this.K = z6;
    }

    public void K0(int i6) {
        String str;
        int i7;
        if (i6 != 1 && i6 != 2) {
            if (!this.J && i6 == 5) {
                Log.w("BottomSheetBehavior", "Cannot set state: " + i6);
                return;
            }
            if (i6 == 6 && this.f9157b && l0(i6) <= this.E) {
                i7 = 3;
            } else {
                i7 = i6;
            }
            WeakReference weakReference = this.W;
            if (weakReference != null && weakReference.get() != null) {
                View view = (View) this.W.get();
                w0(view, new a(view, i7));
                return;
            } else {
                L0(i6);
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("STATE_");
        if (i6 == 1) {
            str = "DRAGGING";
        } else {
            str = "SETTLING";
        }
        sb.append(str);
        sb.append(" should not be set externally.");
        throw new IllegalArgumentException(sb.toString());
    }

    void L0(int i6) {
        if (this.M != i6) {
            this.M = i6;
            if (i6 == 4 || i6 == 3 || i6 == 6 || (this.J && i6 == 5)) {
                this.N = i6;
            }
            WeakReference weakReference = this.W;
            if (weakReference == null || ((View) weakReference.get()) == null) {
                return;
            }
            if (i6 == 3) {
                W0(true);
            } else if (i6 == 6 || i6 == 5 || i6 == 4) {
                W0(false);
            }
            V0(i6, true);
            if (this.Z.size() <= 0) {
                T0();
            } else {
                android.support.v4.media.session.a.a(this.Z.get(0));
                throw null;
            }
        }
    }

    public boolean N0(long j6, float f6) {
        return false;
    }

    boolean P0(View view, float f6) {
        if (this.K) {
            return true;
        }
        if (!q0() || view.getTop() < this.H) {
            return false;
        }
        if (Math.abs((view.getTop() + (f6 * this.S)) - this.H) / a0() > 0.5f) {
            return true;
        }
        return false;
    }

    public boolean Q0() {
        return false;
    }

    public boolean R0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void g(CoordinatorLayout.d dVar) {
        super.g(dVar);
        this.W = null;
        this.O = null;
    }

    void h0(int i6) {
        if (((View) this.W.get()) != null && !this.Z.isEmpty()) {
            b0(i6);
            if (this.Z.size() > 0) {
                android.support.v4.media.session.a.a(this.Z.get(0));
                throw null;
            }
        }
    }

    View i0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (ViewCompat.V(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View i02 = i0(viewGroup.getChildAt(i6));
                if (i02 != null) {
                    return i02;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void j() {
        super.j();
        this.W = null;
        this.O = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z6;
        View view2;
        r.a aVar;
        if (view.isShown() && this.L) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                u0();
            }
            if (this.f9156a0 == null) {
                this.f9156a0 = VelocityTracker.obtain();
            }
            this.f9156a0.addMovement(motionEvent);
            View view3 = null;
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.f9162d0 = false;
                    this.f9158b0 = -1;
                    if (this.P) {
                        this.P = false;
                        return false;
                    }
                }
            } else {
                int x6 = (int) motionEvent.getX();
                this.f9160c0 = (int) motionEvent.getY();
                if (this.M != 2) {
                    WeakReference weakReference = this.Y;
                    if (weakReference != null) {
                        view2 = (View) weakReference.get();
                    } else {
                        view2 = null;
                    }
                    if (view2 != null && coordinatorLayout.C(view2, x6, this.f9160c0)) {
                        this.f9158b0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                        this.f9162d0 = true;
                    }
                }
                if (this.f9158b0 == -1 && !coordinatorLayout.C(view, x6, this.f9160c0)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.P = z6;
            }
            if (!this.P && (aVar = this.O) != null && aVar.P(motionEvent)) {
                return true;
            }
            WeakReference weakReference2 = this.Y;
            if (weakReference2 != null) {
                view3 = (View) weakReference2.get();
            }
            if (actionMasked != 2 || view3 == null || this.P || this.M == 1 || coordinatorLayout.C(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.O == null || Math.abs(this.f9160c0 - motionEvent.getY()) <= this.O.z()) {
                return false;
            }
            return true;
        }
        this.P = true;
        return false;
    }

    public int k0() {
        int i6;
        if (this.f9157b) {
            return this.E;
        }
        int i7 = this.D;
        if (this.f9180s) {
            i6 = 0;
        } else {
            i6 = this.f9185x;
        }
        return Math.max(i7, i6);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i6) {
        if (ViewCompat.y(coordinatorLayout) && !ViewCompat.y(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.W == null) {
            this.f9169h = coordinatorLayout.getResources().getDimensionPixelSize(t2.d.f14746b);
            M0(view);
            this.W = new WeakReference(view);
            MaterialShapeDrawable materialShapeDrawable = this.f9171j;
            if (materialShapeDrawable != null) {
                ViewCompat.t0(view, materialShapeDrawable);
                MaterialShapeDrawable materialShapeDrawable2 = this.f9171j;
                float f6 = this.I;
                if (f6 == -1.0f) {
                    f6 = ViewCompat.w(view);
                }
                materialShapeDrawable2.S(f6);
            } else {
                ColorStateList colorStateList = this.f9172k;
                if (colorStateList != null) {
                    ViewCompat.u0(view, colorStateList);
                }
            }
            T0();
            if (ViewCompat.z(view) == 0) {
                ViewCompat.z0(view, 1);
            }
        }
        if (this.O == null) {
            this.O = r.a.o(coordinatorLayout, this.f9168g0);
        }
        int top = view.getTop();
        coordinatorLayout.J(view, i6);
        this.U = coordinatorLayout.getWidth();
        this.V = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.T = height;
        int i7 = this.V;
        int i8 = i7 - height;
        int i9 = this.f9185x;
        if (i8 < i9) {
            if (this.f9180s) {
                this.T = i7;
            } else {
                this.T = i7 - i9;
            }
        }
        this.E = Math.max(0, i7 - this.T);
        Z();
        Y();
        int i10 = this.M;
        if (i10 == 3) {
            ViewCompat.a0(view, k0());
        } else if (i10 == 6) {
            ViewCompat.a0(view, this.F);
        } else if (this.J && i10 == 5) {
            ViewCompat.a0(view, this.V);
        } else if (i10 == 4) {
            ViewCompat.a0(view, this.H);
        } else if (i10 == 1 || i10 == 2) {
            ViewCompat.a0(view, top - view.getTop());
        }
        V0(this.M, false);
        this.Y = new WeakReference(i0(view));
        if (this.Z.size() <= 0) {
            return true;
        }
        android.support.v4.media.session.a.a(this.Z.get(0));
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(j0(i6, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, this.f9173l, marginLayoutParams.width), j0(i8, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, this.f9174m, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean o(CoordinatorLayout coordinatorLayout, View view, View view2, float f6, float f7) {
        WeakReference weakReference;
        if (!s0() || (weakReference = this.Y) == null || view2 != weakReference.get() || (this.M == 3 && !super.o(coordinatorLayout, view, view2, f6, f7))) {
            return false;
        }
        return true;
    }

    public boolean o0() {
        return this.f9176o;
    }

    public boolean p0() {
        return this.J;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int[] iArr, int i8) {
        View view3;
        if (i8 != 1) {
            WeakReference weakReference = this.Y;
            if (weakReference != null) {
                view3 = (View) weakReference.get();
            } else {
                view3 = null;
            }
            if (!s0() || view2 == view3) {
                int top = view.getTop();
                int i9 = top - i7;
                if (i7 > 0) {
                    if (i9 < k0()) {
                        int k02 = top - k0();
                        iArr[1] = k02;
                        ViewCompat.a0(view, -k02);
                        L0(3);
                    } else if (this.L) {
                        iArr[1] = i7;
                        ViewCompat.a0(view, -i7);
                        L0(1);
                    } else {
                        return;
                    }
                } else if (i7 < 0 && !view2.canScrollVertically(-1)) {
                    if (i9 > this.H && !c0()) {
                        int i10 = top - this.H;
                        iArr[1] = i10;
                        ViewCompat.a0(view, -i10);
                        L0(4);
                    } else {
                        if (!this.L) {
                            return;
                        }
                        iArr[1] = i7;
                        ViewCompat.a0(view, -i7);
                        L0(1);
                    }
                }
                h0(view.getTop());
                this.Q = i7;
                this.R = true;
            }
        }
    }

    public boolean q0() {
        return true;
    }

    public boolean s0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.x(coordinatorLayout, view, savedState.a());
        v0(savedState);
        int i6 = savedState.f9188f;
        if (i6 != 1 && i6 != 2) {
            this.M = i6;
            this.N = i6;
        } else {
            this.M = 4;
            this.N = 4;
        }
    }

    public void x0(boolean z6) {
        this.L = z6;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.y(coordinatorLayout, view), this);
    }

    public void y0(int i6) {
        if (i6 >= 0) {
            this.D = i6;
            V0(this.M, true);
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    public void z0(boolean z6) {
        int i6;
        if (this.f9157b == z6) {
            return;
        }
        this.f9157b = z6;
        if (this.W != null) {
            Y();
        }
        if (this.f9157b && this.M == 6) {
            i6 = 3;
        } else {
            i6 = this.M;
        }
        L0(i6);
        V0(this.M, true);
        T0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class f {

        /* renamed from: a, reason: collision with root package name */
        private int f9203a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f9204b;

        /* renamed from: c, reason: collision with root package name */
        private final Runnable f9205c;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.f9204b = false;
                r.a aVar = BottomSheetBehavior.this.O;
                if (aVar != null && aVar.m(true)) {
                    f fVar = f.this;
                    fVar.c(fVar.f9203a);
                    return;
                }
                f fVar2 = f.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.M == 2) {
                    bottomSheetBehavior.L0(fVar2.f9203a);
                }
            }
        }

        private f() {
            this.f9205c = new a();
        }

        void c(int i6) {
            WeakReference weakReference = BottomSheetBehavior.this.W;
            if (weakReference != null && weakReference.get() != null) {
                this.f9203a = i6;
                if (!this.f9204b) {
                    ViewCompat.h0((View) BottomSheetBehavior.this.W.get(), this.f9205c);
                    this.f9204b = true;
                }
            }
        }

        /* synthetic */ f(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        final int f9188f;

        /* renamed from: g, reason: collision with root package name */
        int f9189g;

        /* renamed from: h, reason: collision with root package name */
        boolean f9190h;

        /* renamed from: i, reason: collision with root package name */
        boolean f9191i;

        /* renamed from: j, reason: collision with root package name */
        boolean f9192j;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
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
            this.f9188f = parcel.readInt();
            this.f9189g = parcel.readInt();
            this.f9190h = parcel.readInt() == 1;
            this.f9191i = parcel.readInt() == 1;
            this.f9192j = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f9188f);
            parcel.writeInt(this.f9189g);
            parcel.writeInt(this.f9190h ? 1 : 0);
            parcel.writeInt(this.f9191i ? 1 : 0);
            parcel.writeInt(this.f9192j ? 1 : 0);
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f9188f = bottomSheetBehavior.M;
            this.f9189g = bottomSheetBehavior.f9165f;
            this.f9190h = bottomSheetBehavior.f9157b;
            this.f9191i = bottomSheetBehavior.J;
            this.f9192j = bottomSheetBehavior.K;
        }
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        int i6;
        this.f9155a = 0;
        this.f9157b = true;
        this.f9159c = false;
        this.f9173l = -1;
        this.f9174m = -1;
        this.B = new f(this, null);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = 4;
        this.N = 4;
        this.S = 0.1f;
        this.Z = new ArrayList();
        this.f9166f0 = new SparseIntArray();
        this.f9168g0 = new d();
        this.f9170i = context.getResources().getDimensionPixelSize(t2.d.P);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.J);
        int i7 = k.N;
        if (obtainStyledAttributes.hasValue(i7)) {
            this.f9172k = e3.b.a(context, obtainStyledAttributes, i7);
        }
        if (obtainStyledAttributes.hasValue(k.f14920f0)) {
            this.f9187z = ShapeAppearanceModel.e(context, attributeSet, t2.b.f14711c, f9154h0).m();
        }
        f0(context);
        g0();
        this.I = obtainStyledAttributes.getDimension(k.M, -1.0f);
        int i8 = k.K;
        if (obtainStyledAttributes.hasValue(i8)) {
            E0(obtainStyledAttributes.getDimensionPixelSize(i8, -1));
        }
        int i9 = k.L;
        if (obtainStyledAttributes.hasValue(i9)) {
            D0(obtainStyledAttributes.getDimensionPixelSize(i9, -1));
        }
        int i10 = k.T;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i10);
        if (peekValue != null && (i6 = peekValue.data) == -1) {
            F0(i6);
        } else {
            F0(obtainStyledAttributes.getDimensionPixelSize(i10, -1));
        }
        C0(obtainStyledAttributes.getBoolean(k.S, false));
        A0(obtainStyledAttributes.getBoolean(k.X, false));
        z0(obtainStyledAttributes.getBoolean(k.Q, true));
        J0(obtainStyledAttributes.getBoolean(k.W, false));
        x0(obtainStyledAttributes.getBoolean(k.O, true));
        H0(obtainStyledAttributes.getInt(k.U, 0));
        B0(obtainStyledAttributes.getFloat(k.R, 0.5f));
        int i11 = k.P;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(i11);
        if (peekValue2 != null && peekValue2.type == 16) {
            y0(peekValue2.data);
        } else {
            y0(obtainStyledAttributes.getDimensionPixelOffset(i11, 0));
        }
        I0(obtainStyledAttributes.getInt(k.V, 500));
        this.f9177p = obtainStyledAttributes.getBoolean(k.f14890b0, false);
        this.f9178q = obtainStyledAttributes.getBoolean(k.f14898c0, false);
        this.f9179r = obtainStyledAttributes.getBoolean(k.f14906d0, false);
        this.f9180s = obtainStyledAttributes.getBoolean(k.f14913e0, true);
        this.f9181t = obtainStyledAttributes.getBoolean(k.Y, false);
        this.f9182u = obtainStyledAttributes.getBoolean(k.Z, false);
        this.f9183v = obtainStyledAttributes.getBoolean(k.f14882a0, false);
        this.f9186y = obtainStyledAttributes.getBoolean(k.f14927g0, true);
        obtainStyledAttributes.recycle();
        this.f9161d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
    }
}
