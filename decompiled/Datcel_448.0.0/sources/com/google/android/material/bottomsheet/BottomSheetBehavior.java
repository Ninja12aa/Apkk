package com.google.android.material.bottomsheet;

import B2.v;
import D2.p;
import G.a;
import G.d;
import L0.w;
import N1.C0150k;
import O6.B;
import T3.b;
import T3.c;
import U.C0276a;
import U.C0277b;
import U.D;
import U.L;
import U.T;
import U.U;
import U.V;
import V.e;
import Y0.j;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.PathInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b0.C0420d;
import b5.m;
import c4.ViewOnAttachStateChangeListenerC0531l;
import com.linn.datcel.R;
import i4.f;
import i4.g;
import i4.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends a {

    /* renamed from: A, reason: collision with root package name */
    public final B f10259A;

    /* renamed from: B, reason: collision with root package name */
    public final ValueAnimator f10260B;

    /* renamed from: C, reason: collision with root package name */
    public final int f10261C;

    /* renamed from: D, reason: collision with root package name */
    public int f10262D;

    /* renamed from: E, reason: collision with root package name */
    public int f10263E;

    /* renamed from: F, reason: collision with root package name */
    public final float f10264F;

    /* renamed from: G, reason: collision with root package name */
    public int f10265G;

    /* renamed from: H, reason: collision with root package name */
    public final float f10266H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f10267I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10268J;

    /* renamed from: K, reason: collision with root package name */
    public final boolean f10269K;

    /* renamed from: L, reason: collision with root package name */
    public int f10270L;

    /* renamed from: M, reason: collision with root package name */
    public C0420d f10271M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f10272N;

    /* renamed from: O, reason: collision with root package name */
    public int f10273O;
    public boolean P;

    /* renamed from: Q, reason: collision with root package name */
    public final float f10274Q;

    /* renamed from: R, reason: collision with root package name */
    public int f10275R;

    /* renamed from: S, reason: collision with root package name */
    public int f10276S;

    /* renamed from: T, reason: collision with root package name */
    public int f10277T;

    /* renamed from: U, reason: collision with root package name */
    public WeakReference f10278U;

    /* renamed from: V, reason: collision with root package name */
    public WeakReference f10279V;

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f10280W;

    /* renamed from: X, reason: collision with root package name */
    public VelocityTracker f10281X;

    /* renamed from: Y, reason: collision with root package name */
    public int f10282Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f10283Z;

    /* renamed from: a, reason: collision with root package name */
    public final int f10284a;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f10285a0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10286b;

    /* renamed from: b0, reason: collision with root package name */
    public HashMap f10287b0;

    /* renamed from: c, reason: collision with root package name */
    public final float f10288c;

    /* renamed from: c0, reason: collision with root package name */
    public final SparseIntArray f10289c0;

    /* renamed from: d, reason: collision with root package name */
    public final int f10290d;
    public final b d0;

    /* renamed from: e, reason: collision with root package name */
    public int f10291e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f10292f;

    /* renamed from: g, reason: collision with root package name */
    public int f10293g;

    /* renamed from: h, reason: collision with root package name */
    public final int f10294h;

    /* renamed from: i, reason: collision with root package name */
    public final g f10295i;

    /* renamed from: j, reason: collision with root package name */
    public final ColorStateList f10296j;

    /* renamed from: k, reason: collision with root package name */
    public final int f10297k;
    public final int l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f10298n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f10299o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f10300p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f10301q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f10302r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f10303s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f10304t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f10305u;

    /* renamed from: v, reason: collision with root package name */
    public int f10306v;

    /* renamed from: w, reason: collision with root package name */
    public int f10307w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f10308x;

    /* renamed from: y, reason: collision with root package name */
    public final k f10309y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f10310z;

    public BottomSheetBehavior() {
        this.f10284a = 0;
        this.f10286b = true;
        this.f10297k = -1;
        this.l = -1;
        this.f10259A = new B(this);
        this.f10264F = 0.5f;
        this.f10266H = -1.0f;
        this.f10269K = true;
        this.f10270L = 4;
        this.f10274Q = 0.1f;
        this.f10280W = new ArrayList();
        this.f10283Z = -1;
        this.f10289c0 = new SparseIntArray();
        this.d0 = new b(this, 0);
    }

    public static View v(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = L.f6624a;
        if (D.h(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View v9 = v(viewGroup.getChildAt(i9));
            if (v9 != null) {
                return v9;
            }
        }
        return null;
    }

    public static int w(int i9, int i10, int i11, int i12) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i9, i10, i12);
        if (i11 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i11), 1073741824);
        }
        if (size != 0) {
            i11 = Math.min(size, i11);
        }
        return View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE);
    }

    public final void A(int i9) {
        if (i9 == -1) {
            if (this.f10292f) {
                return;
            } else {
                this.f10292f = true;
            }
        } else {
            if (!this.f10292f && this.f10291e == i9) {
                return;
            }
            this.f10292f = false;
            this.f10291e = Math.max(0, i9);
        }
        I();
    }

    public final void B(int i9) {
        if (i9 == 1 || i9 == 2) {
            throw new IllegalArgumentException(v.n(new StringBuilder("STATE_"), i9 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.f10267I && i9 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i9);
            return;
        }
        int i10 = (i9 == 6 && this.f10286b && y(i9) <= this.f10262D) ? 3 : i9;
        WeakReference weakReference = this.f10278U;
        if (weakReference == null || weakReference.get() == null) {
            C(i9);
            return;
        }
        View view = (View) this.f10278U.get();
        T3.a aVar = new T3.a(this, view, i10);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = L.f6624a;
            if (view.isAttachedToWindow()) {
                view.post(aVar);
                return;
            }
        }
        aVar.run();
    }

    public final void C(int i9) {
        if (this.f10270L == i9) {
            return;
        }
        this.f10270L = i9;
        if (i9 != 4 && i9 != 3 && i9 != 6) {
            boolean z8 = this.f10267I;
        }
        WeakReference weakReference = this.f10278U;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        if (i9 == 3) {
            H(true);
        } else if (i9 == 6 || i9 == 5 || i9 == 4) {
            H(false);
        }
        G(i9, true);
        ArrayList arrayList = this.f10280W;
        if (arrayList.size() <= 0) {
            F();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final boolean D(View view, float f9) {
        if (this.f10268J) {
            return true;
        }
        if (view.getTop() < this.f10265G) {
            return false;
        }
        return Math.abs(((f9 * this.f10274Q) + ((float) view.getTop())) - ((float) this.f10265G)) / ((float) t()) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if (r3 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r1.o(r3.getLeft(), r0) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0032, code lost:
    
        C(2);
        G(r4, true);
        r2.f10259A.e(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003f, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(View view, int i9, boolean z8) {
        int y8 = y(i9);
        C0420d c0420d = this.f10271M;
        if (c0420d != null) {
            if (!z8) {
                int left = view.getLeft();
                c0420d.f9335r = view;
                c0420d.f9322c = -1;
                boolean h9 = c0420d.h(left, y8, 0, 0);
                if (!h9 && c0420d.f9320a == 0 && c0420d.f9335r != null) {
                    c0420d.f9335r = null;
                }
            }
        }
        C(i9);
    }

    public final void F() {
        View view;
        int i9;
        WeakReference weakReference = this.f10278U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        L.j(view, 524288);
        L.h(view, 0);
        L.j(view, 262144);
        L.h(view, 0);
        L.j(view, 1048576);
        L.h(view, 0);
        SparseIntArray sparseIntArray = this.f10289c0;
        int i10 = sparseIntArray.get(0, -1);
        if (i10 != -1) {
            L.j(view, i10);
            L.h(view, 0);
            sparseIntArray.delete(0);
        }
        if (!this.f10286b && this.f10270L != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            w wVar = new w(this, 6);
            ArrayList f9 = L.f(view);
            int i11 = 0;
            while (true) {
                if (i11 >= f9.size()) {
                    int i12 = -1;
                    for (int i13 = 0; i13 < 32 && i12 == -1; i13++) {
                        int i14 = L.f6627d[i13];
                        boolean z8 = true;
                        for (int i15 = 0; i15 < f9.size(); i15++) {
                            z8 &= ((e) f9.get(i15)).a() != i14;
                        }
                        if (z8) {
                            i12 = i14;
                        }
                    }
                    i9 = i12;
                } else {
                    if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((e) f9.get(i11)).f6896a).getLabel())) {
                        i9 = ((e) f9.get(i11)).a();
                        break;
                    }
                    i11++;
                }
            }
            if (i9 != -1) {
                e eVar = new e(null, i9, string, wVar, null);
                View.AccessibilityDelegate d4 = L.d(view);
                C0277b c0277b = d4 == null ? null : d4 instanceof C0276a ? ((C0276a) d4).f6662a : new C0277b(d4);
                if (c0277b == null) {
                    c0277b = new C0277b();
                }
                L.m(view, c0277b);
                L.j(view, eVar.a());
                L.f(view).add(eVar);
                L.h(view, 0);
            }
            sparseIntArray.put(0, i9);
        }
        if (this.f10267I && this.f10270L != 5) {
            L.k(view, e.f6894j, new w(this, 5));
        }
        int i16 = this.f10270L;
        if (i16 == 3) {
            L.k(view, e.f6893i, new w(this, this.f10286b ? 4 : 6));
            return;
        }
        if (i16 == 4) {
            L.k(view, e.f6892h, new w(this, this.f10286b ? 3 : 6));
        } else {
            if (i16 != 6) {
                return;
            }
            L.k(view, e.f6893i, new w(this, 4));
            L.k(view, e.f6892h, new w(this, 3));
        }
    }

    public final void G(int i9, boolean z8) {
        g gVar = this.f10295i;
        ValueAnimator valueAnimator = this.f10260B;
        if (i9 == 2) {
            return;
        }
        boolean z9 = this.f10270L == 3 && (this.f10308x || z());
        if (this.f10310z == z9 || gVar == null) {
            return;
        }
        this.f10310z = z9;
        if (z8 && valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            } else {
                valueAnimator.setFloatValues(gVar.f12493a.f12477i, z9 ? s() : 1.0f);
                valueAnimator.start();
                return;
            }
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float s5 = this.f10310z ? s() : 1.0f;
        f fVar = gVar.f12493a;
        if (fVar.f12477i != s5) {
            fVar.f12477i = s5;
            gVar.f12497e = true;
            gVar.invalidateSelf();
        }
    }

    public final void H(boolean z8) {
        WeakReference weakReference = this.f10278U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z8) {
                if (this.f10287b0 != null) {
                    return;
                } else {
                    this.f10287b0 = new HashMap(childCount);
                }
            }
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = coordinatorLayout.getChildAt(i9);
                if (childAt != this.f10278U.get() && z8) {
                    this.f10287b0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z8) {
                return;
            }
            this.f10287b0 = null;
        }
    }

    public final void I() {
        View view;
        if (this.f10278U != null) {
            r();
            if (this.f10270L != 4 || (view = (View) this.f10278U.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // G.a
    public final void c(d dVar) {
        this.f10278U = null;
        this.f10271M = null;
    }

    @Override // G.a
    public final void e() {
        this.f10278U = null;
        this.f10271M = null;
    }

    @Override // G.a
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i9;
        C0420d c0420d;
        if (!view.isShown() || !this.f10269K) {
            this.f10272N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f10282Y = -1;
            this.f10283Z = -1;
            VelocityTracker velocityTracker = this.f10281X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f10281X = null;
            }
        }
        if (this.f10281X == null) {
            this.f10281X = VelocityTracker.obtain();
        }
        this.f10281X.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x8 = (int) motionEvent.getX();
            this.f10283Z = (int) motionEvent.getY();
            if (this.f10270L != 2) {
                WeakReference weakReference = this.f10279V;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.o(view2, x8, this.f10283Z)) {
                    this.f10282Y = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f10285a0 = true;
                }
            }
            this.f10272N = this.f10282Y == -1 && !coordinatorLayout.o(view, x8, this.f10283Z);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f10285a0 = false;
            this.f10282Y = -1;
            if (this.f10272N) {
                this.f10272N = false;
                return false;
            }
        }
        if (this.f10272N || (c0420d = this.f10271M) == null || !c0420d.p(motionEvent)) {
            WeakReference weakReference2 = this.f10279V;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.f10272N || this.f10270L == 1 || coordinatorLayout.o(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f10271M == null || (i9 = this.f10283Z) == -1 || Math.abs(i9 - motionEvent.getY()) <= this.f10271M.f9321b) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r12v6, types: [int[], java.io.Serializable] */
    @Override // G.a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        CoordinatorLayout coordinatorLayout2;
        int i10 = this.l;
        g gVar = this.f10295i;
        int i11 = 3;
        WeakHashMap weakHashMap = L.f6624a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f10278U == null) {
            this.f10293g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            int i12 = Build.VERSION.SDK_INT;
            boolean z8 = (i12 < 29 || this.f10298n || this.f10292f) ? false : true;
            if (this.f10299o || this.f10300p || this.f10301q || this.f10303s || this.f10304t || this.f10305u || z8) {
                p pVar = new p(this, z8, 6);
                int paddingStart = view.getPaddingStart();
                view.getPaddingTop();
                int paddingEnd = view.getPaddingEnd();
                int paddingBottom = view.getPaddingBottom();
                j jVar = new j();
                jVar.f7687a = paddingStart;
                jVar.f7688b = paddingEnd;
                jVar.f7689c = paddingBottom;
                D.l(view, new m(i11, pVar, jVar));
                if (view.isAttachedToWindow()) {
                    U.B.c(view);
                } else {
                    view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0531l());
                }
            }
            J5.v vVar = new J5.v();
            vVar.f3958e = new int[2];
            vVar.f3957d = view;
            if (i12 >= 30) {
                view.setWindowInsetsAnimationCallback(new V(vVar));
            } else {
                PathInterpolator pathInterpolator = U.f6642e;
                View.OnApplyWindowInsetsListener t5 = new T(view, vVar);
                view.setTag(R.id.tag_window_insets_animation_callback, t5);
                if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
                    view.setOnApplyWindowInsetsListener(t5);
                }
            }
            this.f10278U = new WeakReference(view);
            Context context = view.getContext();
            p8.a.y(context, R.attr.motionEasingStandardDecelerateInterpolator, new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f));
            p8.a.x(R.attr.motionDurationMedium2, 300, context);
            p8.a.x(R.attr.motionDurationShort3, 150, context);
            p8.a.x(R.attr.motionDurationShort2, 100, context);
            Resources resources = view.getResources();
            resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
            resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
            if (gVar != null) {
                view.setBackground(gVar);
                float f9 = this.f10266H;
                if (f9 == -1.0f) {
                    f9 = D.e(view);
                }
                gVar.i(f9);
            } else {
                ColorStateList colorStateList = this.f10296j;
                if (colorStateList != null) {
                    D.i(view, colorStateList);
                }
            }
            F();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f10271M == null) {
            coordinatorLayout2 = coordinatorLayout;
            this.f10271M = new C0420d(coordinatorLayout.getContext(), coordinatorLayout2, this.d0);
        } else {
            coordinatorLayout2 = coordinatorLayout;
        }
        int top = view.getTop();
        coordinatorLayout.q(view, i9);
        this.f10276S = coordinatorLayout2.getWidth();
        this.f10277T = coordinatorLayout2.getHeight();
        int height = view.getHeight();
        this.f10275R = height;
        int i13 = this.f10277T;
        int i14 = i13 - height;
        int i15 = this.f10307w;
        if (i14 < i15) {
            if (this.f10302r) {
                if (i10 != -1) {
                    i13 = Math.min(i13, i10);
                }
                this.f10275R = i13;
            } else {
                int i16 = i13 - i15;
                if (i10 != -1) {
                    i16 = Math.min(i16, i10);
                }
                this.f10275R = i16;
            }
        }
        this.f10262D = Math.max(0, this.f10277T - this.f10275R);
        this.f10263E = (int) ((1.0f - this.f10264F) * this.f10277T);
        r();
        int i17 = this.f10270L;
        if (i17 == 3) {
            view.offsetTopAndBottom(x());
        } else if (i17 == 6) {
            view.offsetTopAndBottom(this.f10263E);
        } else if (this.f10267I && i17 == 5) {
            view.offsetTopAndBottom(this.f10277T);
        } else if (i17 == 4) {
            view.offsetTopAndBottom(this.f10265G);
        } else if (i17 == 1 || i17 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        G(this.f10270L, false);
        this.f10279V = new WeakReference(v(view));
        ArrayList arrayList = this.f10280W;
        if (arrayList.size() <= 0) {
            return true;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // G.a
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(w(i9, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, this.f10297k, marginLayoutParams.width), w(i11, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.l, marginLayoutParams.height));
        return true;
    }

    @Override // G.a
    public final boolean i(View view) {
        WeakReference weakReference = this.f10279V;
        return (weakReference == null || view != weakReference.get() || this.f10270L == 3) ? false : true;
    }

    @Override // G.a
    public final void j(CoordinatorLayout coordinatorLayout, View view, View view2, int i9, int i10, int[] iArr, int i11) {
        boolean z8 = this.f10269K;
        if (i11 == 1) {
            return;
        }
        WeakReference weakReference = this.f10279V;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i12 = top - i10;
        if (i10 > 0) {
            if (i12 < x()) {
                int x8 = top - x();
                iArr[1] = x8;
                WeakHashMap weakHashMap = L.f6624a;
                view.offsetTopAndBottom(-x8);
                C(3);
            } else {
                if (!z8) {
                    return;
                }
                iArr[1] = i10;
                WeakHashMap weakHashMap2 = L.f6624a;
                view.offsetTopAndBottom(-i10);
                C(1);
            }
        } else if (i10 < 0 && !view2.canScrollVertically(-1)) {
            int i13 = this.f10265G;
            if (i12 > i13 && !this.f10267I) {
                int i14 = top - i13;
                iArr[1] = i14;
                WeakHashMap weakHashMap3 = L.f6624a;
                view.offsetTopAndBottom(-i14);
                C(4);
            } else {
                if (!z8) {
                    return;
                }
                iArr[1] = i10;
                WeakHashMap weakHashMap4 = L.f6624a;
                view.offsetTopAndBottom(-i10);
                C(1);
            }
        }
        u(view.getTop());
        this.f10273O = i10;
        this.P = true;
    }

    @Override // G.a
    public final void m(View view, Parcelable parcelable) {
        c cVar = (c) parcelable;
        int i9 = this.f10284a;
        if (i9 != 0) {
            if (i9 == -1 || (i9 & 1) == 1) {
                this.f10291e = cVar.f6515d;
            }
            if (i9 == -1 || (i9 & 2) == 2) {
                this.f10286b = cVar.f6516e;
            }
            if (i9 == -1 || (i9 & 4) == 4) {
                this.f10267I = cVar.f6517f;
            }
            if (i9 == -1 || (i9 & 8) == 8) {
                this.f10268J = cVar.f6518t;
            }
        }
        int i10 = cVar.f6514c;
        if (i10 == 1 || i10 == 2) {
            this.f10270L = 4;
        } else {
            this.f10270L = i10;
        }
    }

    @Override // G.a
    public final Parcelable n(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new c(this);
    }

    @Override // G.a
    public final boolean o(View view, int i9, int i10) {
        this.f10273O = 0;
        this.P = false;
        return (i9 & 2) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r4.getTop() <= r3.f10263E) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        if (java.lang.Math.abs(r5 - r3.f10262D) < java.lang.Math.abs(r5 - r3.f10265G)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        if (r5 < java.lang.Math.abs(r5 - r3.f10265G)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0090, code lost:
    
        if (java.lang.Math.abs(r5 - r2) < java.lang.Math.abs(r5 - r3.f10265G)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ac, code lost:
    
        if (java.lang.Math.abs(r5 - r3.f10263E) < java.lang.Math.abs(r5 - r3.f10265G)) goto L50;
     */
    @Override // G.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(View view, View view2, int i9) {
        float yVelocity;
        int i10 = 3;
        if (view.getTop() == x()) {
            C(3);
            return;
        }
        WeakReference weakReference = this.f10279V;
        if (weakReference != null && view2 == weakReference.get() && this.P) {
            if (this.f10273O > 0) {
                if (!this.f10286b) {
                }
                E(view, i10, false);
                this.P = false;
            }
            if (this.f10267I) {
                VelocityTracker velocityTracker = this.f10281X;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(PipesIterator.DEFAULT_QUEUE_SIZE, this.f10288c);
                    yVelocity = this.f10281X.getYVelocity(this.f10282Y);
                }
                if (D(view, yVelocity)) {
                    i10 = 5;
                    E(view, i10, false);
                    this.P = false;
                }
            }
            if (this.f10273O == 0) {
                int top = view.getTop();
                if (!this.f10286b) {
                    int i11 = this.f10263E;
                    if (top < i11) {
                    }
                    i10 = 6;
                }
            } else {
                if (!this.f10286b) {
                    int top2 = view.getTop();
                }
                i10 = 4;
            }
            E(view, i10, false);
            this.P = false;
        }
    }

    @Override // G.a
    public final boolean q(View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i9 = this.f10270L;
        if (i9 == 1 && actionMasked == 0) {
            return true;
        }
        C0420d c0420d = this.f10271M;
        if (c0420d != null && (this.f10269K || i9 == 1)) {
            c0420d.j(motionEvent);
        }
        if (actionMasked == 0) {
            this.f10282Y = -1;
            this.f10283Z = -1;
            VelocityTracker velocityTracker = this.f10281X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f10281X = null;
            }
        }
        if (this.f10281X == null) {
            this.f10281X = VelocityTracker.obtain();
        }
        this.f10281X.addMovement(motionEvent);
        if (this.f10271M != null && ((this.f10269K || this.f10270L == 1) && actionMasked == 2 && !this.f10272N)) {
            float abs = Math.abs(this.f10283Z - motionEvent.getY());
            C0420d c0420d2 = this.f10271M;
            if (abs > c0420d2.f9321b) {
                c0420d2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f10272N;
    }

    public final void r() {
        int t5 = t();
        if (this.f10286b) {
            this.f10265G = Math.max(this.f10277T - t5, this.f10262D);
        } else {
            this.f10265G = this.f10277T - t5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float s() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        RoundedCorner roundedCorner;
        float f9;
        RoundedCorner roundedCorner2;
        int radius;
        int radius2;
        float f10 = 0.0f;
        if (this.f10295i != null && (weakReference = this.f10278U) != null && weakReference.get() != null && Build.VERSION.SDK_INT >= 31) {
            View view = (View) this.f10278U.get();
            if (z() && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                g gVar = this.f10295i;
                float a2 = gVar.f12493a.f12469a.f12522e.a(gVar.f());
                roundedCorner = rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    radius2 = roundedCorner.getRadius();
                    float f11 = radius2;
                    if (f11 > 0.0f && a2 > 0.0f) {
                        f9 = f11 / a2;
                        g gVar2 = this.f10295i;
                        float a4 = gVar2.f12493a.f12469a.f12523f.a(gVar2.f());
                        roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                        if (roundedCorner2 != null) {
                            radius = roundedCorner2.getRadius();
                            float f12 = radius;
                            if (f12 > 0.0f && a4 > 0.0f) {
                                f10 = f12 / a4;
                            }
                        }
                        return Math.max(f9, f10);
                    }
                }
                f9 = 0.0f;
                g gVar22 = this.f10295i;
                float a42 = gVar22.f12493a.f12469a.f12523f.a(gVar22.f());
                roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner2 != null) {
                }
                return Math.max(f9, f10);
            }
        }
        return 0.0f;
    }

    public final int t() {
        int i9;
        return this.f10292f ? Math.min(Math.max(this.f10293g, this.f10277T - ((this.f10276S * 9) / 16)), this.f10275R) + this.f10306v : (this.f10298n || this.f10299o || (i9 = this.m) <= 0) ? this.f10291e + this.f10306v : Math.max(this.f10291e, i9 + this.f10294h);
    }

    public final void u(int i9) {
        if (((View) this.f10278U.get()) != null) {
            ArrayList arrayList = this.f10280W;
            if (arrayList.isEmpty()) {
                return;
            }
            int i10 = this.f10265G;
            if (i9 <= i10 && i10 != x()) {
                x();
            }
            if (arrayList.size() <= 0) {
                return;
            }
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final int x() {
        if (this.f10286b) {
            return this.f10262D;
        }
        return Math.max(this.f10261C, this.f10302r ? 0 : this.f10307w);
    }

    public final int y(int i9) {
        if (i9 == 3) {
            return x();
        }
        if (i9 == 4) {
            return this.f10265G;
        }
        if (i9 == 5) {
            return this.f10277T;
        }
        if (i9 == 6) {
            return this.f10263E;
        }
        throw new IllegalArgumentException(h.e.i(i9, "Invalid state to get top offset: "));
    }

    public final boolean z() {
        WeakReference weakReference = this.f10278U;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f10278U.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i9;
        int i10 = 1;
        this.f10284a = 0;
        this.f10286b = true;
        this.f10297k = -1;
        this.l = -1;
        this.f10259A = new B(this);
        this.f10264F = 0.5f;
        this.f10266H = -1.0f;
        this.f10269K = true;
        this.f10270L = 4;
        this.f10274Q = 0.1f;
        this.f10280W = new ArrayList();
        this.f10283Z = -1;
        this.f10289c0 = new SparseIntArray();
        this.d0 = new b(this, 0);
        this.f10294h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O3.a.f4987a);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f10296j = D3.c.E(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(21)) {
            this.f10309y = k.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        k kVar = this.f10309y;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.f10295i = gVar;
            gVar.h(context);
            ColorStateList colorStateList = this.f10296j;
            if (colorStateList != null) {
                this.f10295i.j(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f10295i.setTint(typedValue.data);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(s(), 1.0f);
        this.f10260B = ofFloat;
        ofFloat.setDuration(500L);
        this.f10260B.addUpdateListener(new C0150k(this, i10));
        this.f10266H = obtainStyledAttributes.getDimension(2, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            this.f10297k = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.l = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(9);
        if (peekValue != null && (i9 = peekValue.data) == -1) {
            A(i9);
        } else {
            A(obtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        boolean z8 = obtainStyledAttributes.getBoolean(8, false);
        if (this.f10267I != z8) {
            this.f10267I = z8;
            if (!z8 && this.f10270L == 5) {
                B(4);
            }
            F();
        }
        this.f10298n = obtainStyledAttributes.getBoolean(13, false);
        boolean z9 = obtainStyledAttributes.getBoolean(6, true);
        if (this.f10286b != z9) {
            this.f10286b = z9;
            if (this.f10278U != null) {
                r();
            }
            C((this.f10286b && this.f10270L == 6) ? 3 : this.f10270L);
            G(this.f10270L, true);
            F();
        }
        this.f10268J = obtainStyledAttributes.getBoolean(12, false);
        this.f10269K = obtainStyledAttributes.getBoolean(4, true);
        this.f10284a = obtainStyledAttributes.getInt(10, 0);
        float f9 = obtainStyledAttributes.getFloat(7, 0.5f);
        if (f9 > 0.0f && f9 < 1.0f) {
            this.f10264F = f9;
            if (this.f10278U != null) {
                this.f10263E = (int) ((1.0f - f9) * this.f10277T);
            }
            TypedValue peekValue2 = obtainStyledAttributes.peekValue(5);
            if (peekValue2 != null && peekValue2.type == 16) {
                int i11 = peekValue2.data;
                if (i11 >= 0) {
                    this.f10261C = i11;
                    G(this.f10270L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.f10261C = dimensionPixelOffset;
                    G(this.f10270L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f10290d = obtainStyledAttributes.getInt(11, 500);
            this.f10299o = obtainStyledAttributes.getBoolean(17, false);
            this.f10300p = obtainStyledAttributes.getBoolean(18, false);
            this.f10301q = obtainStyledAttributes.getBoolean(19, false);
            this.f10302r = obtainStyledAttributes.getBoolean(20, true);
            this.f10303s = obtainStyledAttributes.getBoolean(14, false);
            this.f10304t = obtainStyledAttributes.getBoolean(15, false);
            this.f10305u = obtainStyledAttributes.getBoolean(16, false);
            this.f10308x = obtainStyledAttributes.getBoolean(23, true);
            obtainStyledAttributes.recycle();
            this.f10288c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    @Override // G.a
    public final void k(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11, int[] iArr) {
    }
}
