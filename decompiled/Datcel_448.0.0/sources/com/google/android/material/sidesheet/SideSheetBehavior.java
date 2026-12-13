package com.google.android.material.sidesheet;

import C0.C;
import D3.c;
import G.a;
import G.d;
import O6.B;
import T3.b;
import U.D;
import U.L;
import U4.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b0.C0420d;
import com.linn.datcel.R;
import i4.C0811a;
import i4.g;
import i4.j;
import i4.k;
import j4.C0861a;
import j4.C0862b;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import o4.AbstractC1032b;

/* loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends a {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC1032b f10467a;

    /* renamed from: b, reason: collision with root package name */
    public final g f10468b;

    /* renamed from: c, reason: collision with root package name */
    public final ColorStateList f10469c;

    /* renamed from: d, reason: collision with root package name */
    public final k f10470d;

    /* renamed from: e, reason: collision with root package name */
    public final B f10471e;

    /* renamed from: f, reason: collision with root package name */
    public final float f10472f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f10473g;

    /* renamed from: h, reason: collision with root package name */
    public int f10474h;

    /* renamed from: i, reason: collision with root package name */
    public C0420d f10475i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10476j;

    /* renamed from: k, reason: collision with root package name */
    public final float f10477k;
    public int l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public int f10478n;

    /* renamed from: o, reason: collision with root package name */
    public int f10479o;

    /* renamed from: p, reason: collision with root package name */
    public WeakReference f10480p;

    /* renamed from: q, reason: collision with root package name */
    public WeakReference f10481q;

    /* renamed from: r, reason: collision with root package name */
    public final int f10482r;

    /* renamed from: s, reason: collision with root package name */
    public VelocityTracker f10483s;

    /* renamed from: t, reason: collision with root package name */
    public int f10484t;

    /* renamed from: u, reason: collision with root package name */
    public final LinkedHashSet f10485u;

    /* renamed from: v, reason: collision with root package name */
    public final b f10486v;

    public SideSheetBehavior() {
        this.f10471e = new B(this);
        this.f10473g = true;
        this.f10474h = 5;
        this.f10477k = 0.1f;
        this.f10482r = -1;
        this.f10485u = new LinkedHashSet();
        this.f10486v = new b(this, 1);
    }

    @Override // G.a
    public final void c(d dVar) {
        this.f10480p = null;
        this.f10475i = null;
    }

    @Override // G.a
    public final void e() {
        this.f10480p = null;
        this.f10475i = null;
    }

    @Override // G.a
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C0420d c0420d;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && L.e(view) == null) || !this.f10473g) {
            this.f10476j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.f10483s) != null) {
            velocityTracker.recycle();
            this.f10483s = null;
        }
        if (this.f10483s == null) {
            this.f10483s = VelocityTracker.obtain();
        }
        this.f10483s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f10484t = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f10476j) {
            this.f10476j = false;
            return false;
        }
        return (this.f10476j || (c0420d = this.f10475i) == null || !c0420d.p(motionEvent)) ? false : true;
    }

    @Override // G.a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        View view2;
        View view3;
        int i10;
        View findViewById;
        int i11 = 0;
        int i12 = 1;
        g gVar = this.f10468b;
        WeakHashMap weakHashMap = L.f6624a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f10480p == null) {
            this.f10480p = new WeakReference(view);
            Context context = view.getContext();
            p8.a.y(context, R.attr.motionEasingStandardDecelerateInterpolator, new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f));
            p8.a.x(R.attr.motionDurationMedium2, 300, context);
            p8.a.x(R.attr.motionDurationShort3, 150, context);
            p8.a.x(R.attr.motionDurationShort2, 100, context);
            Resources resources = view.getResources();
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
            if (gVar != null) {
                view.setBackground(gVar);
                float f9 = this.f10472f;
                if (f9 == -1.0f) {
                    f9 = D.e(view);
                }
                gVar.i(f9);
            } else {
                ColorStateList colorStateList = this.f10469c;
                if (colorStateList != null) {
                    D.i(view, colorStateList);
                }
            }
            int i13 = this.f10474h == 5 ? 4 : 0;
            if (view.getVisibility() != i13) {
                view.setVisibility(i13);
            }
            u();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (L.e(view) == null) {
                L.n(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i14 = Gravity.getAbsoluteGravity(((d) view.getLayoutParams()).f2277c, i9) == 3 ? 1 : 0;
        AbstractC1032b abstractC1032b = this.f10467a;
        if (abstractC1032b == null || abstractC1032b.z() != i14) {
            k kVar = this.f10470d;
            d dVar = null;
            if (i14 == 0) {
                this.f10467a = new C0861a(this, i12);
                if (kVar != null) {
                    WeakReference weakReference = this.f10480p;
                    if (weakReference != null && (view3 = (View) weakReference.get()) != null && (view3.getLayoutParams() instanceof d)) {
                        dVar = (d) view3.getLayoutParams();
                    }
                    if (dVar == null || ((ViewGroup.MarginLayoutParams) dVar).rightMargin <= 0) {
                        j e9 = kVar.e();
                        e9.f12512f = new C0811a(0.0f);
                        e9.f12513g = new C0811a(0.0f);
                        k a2 = e9.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(a2);
                        }
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalArgumentException(e.g("Invalid sheet edge position value: ", i14, ". Must be 0 or 1."));
                }
                this.f10467a = new C0861a(this, i11);
                if (kVar != null) {
                    WeakReference weakReference2 = this.f10480p;
                    if (weakReference2 != null && (view2 = (View) weakReference2.get()) != null && (view2.getLayoutParams() instanceof d)) {
                        dVar = (d) view2.getLayoutParams();
                    }
                    if (dVar == null || ((ViewGroup.MarginLayoutParams) dVar).leftMargin <= 0) {
                        j e10 = kVar.e();
                        e10.f12511e = new C0811a(0.0f);
                        e10.f12514h = new C0811a(0.0f);
                        k a4 = e10.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(a4);
                        }
                    }
                }
            }
        }
        if (this.f10475i == null) {
            this.f10475i = new C0420d(coordinatorLayout.getContext(), coordinatorLayout, this.f10486v);
        }
        int x8 = this.f10467a.x(view);
        coordinatorLayout.q(view, i9);
        this.m = coordinatorLayout.getWidth();
        this.f10478n = this.f10467a.y(coordinatorLayout);
        this.l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f10479o = marginLayoutParams != null ? this.f10467a.a(marginLayoutParams) : 0;
        int i15 = this.f10474h;
        if (i15 == 1 || i15 == 2) {
            i11 = x8 - this.f10467a.x(view);
        } else if (i15 != 3) {
            if (i15 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f10474h);
            }
            i11 = this.f10467a.u();
        }
        view.offsetLeftAndRight(i11);
        if (this.f10481q == null && (i10 = this.f10482r) != -1 && (findViewById = coordinatorLayout.findViewById(i10)) != null) {
            this.f10481q = new WeakReference(findViewById);
        }
        Iterator it = this.f10485u.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // G.a
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i9, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i11, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // G.a
    public final void m(View view, Parcelable parcelable) {
        int i9 = ((C0862b) parcelable).f13385c;
        if (i9 == 1 || i9 == 2) {
            i9 = 5;
        }
        this.f10474h = i9;
    }

    @Override // G.a
    public final Parcelable n(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new C0862b(this);
    }

    @Override // G.a
    public final boolean q(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f10474h == 1 && actionMasked == 0) {
            return true;
        }
        if (s()) {
            this.f10475i.j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f10483s) != null) {
            velocityTracker.recycle();
            this.f10483s = null;
        }
        if (this.f10483s == null) {
            this.f10483s = VelocityTracker.obtain();
        }
        this.f10483s.addMovement(motionEvent);
        if (s() && actionMasked == 2 && !this.f10476j && s()) {
            float abs = Math.abs(this.f10484t - motionEvent.getX());
            C0420d c0420d = this.f10475i;
            if (abs > c0420d.f9321b) {
                c0420d.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f10476j;
    }

    public final void r(int i9) {
        View view;
        if (this.f10474h == i9) {
            return;
        }
        this.f10474h = i9;
        WeakReference weakReference = this.f10480p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i10 = this.f10474h == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
        Iterator it = this.f10485u.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        u();
    }

    public final boolean s() {
        if (this.f10475i != null) {
            return this.f10473g || this.f10474h == 1;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        if (r1.o(r0, r3.getTop()) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004d, code lost:
    
        r(2);
        r2.f10471e.e(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r3 != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(View view, int i9, boolean z8) {
        int t5;
        if (i9 == 3) {
            t5 = this.f10467a.t();
        } else {
            if (i9 != 5) {
                throw new IllegalArgumentException(h.e.i(i9, "Invalid state to get outer edge offset: "));
            }
            t5 = this.f10467a.u();
        }
        C0420d c0420d = this.f10475i;
        if (c0420d != null) {
            if (!z8) {
                int top = view.getTop();
                c0420d.f9335r = view;
                c0420d.f9322c = -1;
                boolean h9 = c0420d.h(t5, top, 0, 0);
                if (!h9 && c0420d.f9320a == 0 && c0420d.f9335r != null) {
                    c0420d.f9335r = null;
                }
            }
        }
        r(i9);
    }

    public final void u() {
        View view;
        WeakReference weakReference = this.f10480p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        L.j(view, 262144);
        L.h(view, 0);
        L.j(view, 1048576);
        L.h(view, 0);
        int i9 = 5;
        if (this.f10474h != 5) {
            L.k(view, V.e.f6894j, new C(this, i9, 2));
        }
        int i10 = 3;
        if (this.f10474h != 3) {
            L.k(view, V.e.f6892h, new C(this, i10, 2));
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.f10471e = new B(this);
        this.f10473g = true;
        this.f10474h = 5;
        this.f10477k = 0.1f;
        this.f10482r = -1;
        this.f10485u = new LinkedHashSet();
        this.f10486v = new b(this, 1);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O3.a.f5007w);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f10469c = c.E(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.f10470d = k.b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (obtainStyledAttributes.hasValue(5)) {
            int resourceId = obtainStyledAttributes.getResourceId(5, -1);
            this.f10482r = resourceId;
            WeakReference weakReference = this.f10481q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f10481q = null;
            WeakReference weakReference2 = this.f10480p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = L.f6624a;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        k kVar = this.f10470d;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.f10468b = gVar;
            gVar.h(context);
            ColorStateList colorStateList = this.f10469c;
            if (colorStateList != null) {
                this.f10468b.j(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f10468b.setTint(typedValue.data);
            }
        }
        this.f10472f = obtainStyledAttributes.getDimension(2, -1.0f);
        this.f10473g = obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
