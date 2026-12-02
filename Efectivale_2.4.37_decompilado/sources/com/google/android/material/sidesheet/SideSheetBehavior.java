package com.google.android.material.sidesheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.accessibility.p;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import r.a;
import t2.i;
import t2.j;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.b implements Sheet<Object> {

    /* renamed from: w, reason: collision with root package name */
    private static final int f9910w = i.N;

    /* renamed from: x, reason: collision with root package name */
    private static final int f9911x = j.f14870j;

    /* renamed from: a, reason: collision with root package name */
    private com.google.android.material.sidesheet.b f9912a;

    /* renamed from: b, reason: collision with root package name */
    private float f9913b;

    /* renamed from: c, reason: collision with root package name */
    private MaterialShapeDrawable f9914c;

    /* renamed from: d, reason: collision with root package name */
    private ColorStateList f9915d;

    /* renamed from: e, reason: collision with root package name */
    private ShapeAppearanceModel f9916e;

    /* renamed from: f, reason: collision with root package name */
    private final b f9917f;

    /* renamed from: g, reason: collision with root package name */
    private float f9918g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9919h;

    /* renamed from: i, reason: collision with root package name */
    private int f9920i;

    /* renamed from: j, reason: collision with root package name */
    private int f9921j;

    /* renamed from: k, reason: collision with root package name */
    private r.a f9922k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f9923l;

    /* renamed from: m, reason: collision with root package name */
    private float f9924m;

    /* renamed from: n, reason: collision with root package name */
    private int f9925n;

    /* renamed from: o, reason: collision with root package name */
    private int f9926o;

    /* renamed from: p, reason: collision with root package name */
    private WeakReference f9927p;

    /* renamed from: q, reason: collision with root package name */
    private WeakReference f9928q;

    /* renamed from: r, reason: collision with root package name */
    private int f9929r;

    /* renamed from: s, reason: collision with root package name */
    private VelocityTracker f9930s;

    /* renamed from: t, reason: collision with root package name */
    private int f9931t;

    /* renamed from: u, reason: collision with root package name */
    private final Set f9932u;

    /* renamed from: v, reason: collision with root package name */
    private final a.c f9933v;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends a.c {
        a() {
        }

        @Override // r.a.c
        public int clampViewPositionHorizontal(View view, int i6, int i7) {
            return q.a.b(i6, SideSheetBehavior.this.Z(), SideSheetBehavior.this.f9926o);
        }

        @Override // r.a.c
        public int clampViewPositionVertical(View view, int i6, int i7) {
            return view.getTop();
        }

        @Override // r.a.c
        public int getViewHorizontalDragRange(View view) {
            return SideSheetBehavior.this.f9926o;
        }

        @Override // r.a.c
        public void onViewDragStateChanged(int i6) {
            if (i6 == 1 && SideSheetBehavior.this.f9919h) {
                SideSheetBehavior.this.q0(1);
            }
        }

        @Override // r.a.c
        public void onViewPositionChanged(View view, int i6, int i7, int i8, int i9) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View X = SideSheetBehavior.this.X();
            if (X != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) X.getLayoutParams()) != null) {
                SideSheetBehavior.this.f9912a.h(marginLayoutParams, view.getLeft(), view.getRight());
                X.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.T(view, i6);
        }

        @Override // r.a.c
        public void onViewReleased(View view, float f6, float f7) {
            int b7 = SideSheetBehavior.this.f9912a.b(view, f6, f7);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.u0(view, b7, sideSheetBehavior.t0());
        }

        @Override // r.a.c
        public boolean tryCaptureView(View view, int i6) {
            if (SideSheetBehavior.this.f9920i == 1 || SideSheetBehavior.this.f9927p == null || SideSheetBehavior.this.f9927p.get() != view) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a, reason: collision with root package name */
        private int f9936a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f9937b;

        /* renamed from: c, reason: collision with root package name */
        private final Runnable f9938c = new Runnable() { // from class: com.google.android.material.sidesheet.f
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.b.a(SideSheetBehavior.b.this);
            }
        };

        b() {
        }

        public static /* synthetic */ void a(b bVar) {
            bVar.f9937b = false;
            if (SideSheetBehavior.this.f9922k != null && SideSheetBehavior.this.f9922k.m(true)) {
                bVar.b(bVar.f9936a);
            } else if (SideSheetBehavior.this.f9920i == 2) {
                SideSheetBehavior.this.q0(bVar.f9936a);
            }
        }

        void b(int i6) {
            if (SideSheetBehavior.this.f9927p != null && SideSheetBehavior.this.f9927p.get() != null) {
                this.f9936a = i6;
                if (!this.f9937b) {
                    ViewCompat.h0((View) SideSheetBehavior.this.f9927p.get(), this.f9938c);
                    this.f9937b = true;
                }
            }
        }
    }

    public SideSheetBehavior() {
        this.f9917f = new b();
        this.f9919h = true;
        this.f9920i = 5;
        this.f9921j = 5;
        this.f9924m = 0.1f;
        this.f9929r = -1;
        this.f9932u = new LinkedHashSet();
        this.f9933v = new a();
    }

    public static /* synthetic */ boolean E(SideSheetBehavior sideSheetBehavior, int i6, View view, AccessibilityViewCommand.a aVar) {
        sideSheetBehavior.p0(i6);
        return true;
    }

    public static /* synthetic */ void F(SideSheetBehavior sideSheetBehavior, int i6) {
        View view = (View) sideSheetBehavior.f9927p.get();
        if (view != null) {
            sideSheetBehavior.u0(view, i6, false);
        }
    }

    private int O(int i6, View view) {
        int i7 = this.f9920i;
        if (i7 != 1 && i7 != 2) {
            if (i7 != 3) {
                if (i7 == 5) {
                    return this.f9912a.d();
                }
                throw new IllegalStateException("Unexpected value: " + this.f9920i);
            }
            return 0;
        }
        return i6 - this.f9912a.e(view);
    }

    private float P(float f6, float f7) {
        return Math.abs(f6 - f7);
    }

    private void Q() {
        WeakReference weakReference = this.f9928q;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f9928q = null;
    }

    private AccessibilityViewCommand R(final int i6) {
        return new AccessibilityViewCommand() { // from class: com.google.android.material.sidesheet.d
            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            public final boolean a(View view, AccessibilityViewCommand.a aVar) {
                return SideSheetBehavior.E(SideSheetBehavior.this, i6, view, aVar);
            }
        };
    }

    private void S(Context context) {
        if (this.f9916e == null) {
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f9916e);
        this.f9914c = materialShapeDrawable;
        materialShapeDrawable.J(context);
        ColorStateList colorStateList = this.f9915d;
        if (colorStateList != null) {
            this.f9914c.T(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f9914c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(View view, int i6) {
        if (!this.f9932u.isEmpty()) {
            float a7 = this.f9912a.a(i6);
            Iterator it = this.f9932u.iterator();
            while (it.hasNext()) {
                ((SheetCallback) it.next()).b(view, a7);
            }
        }
    }

    private void U(View view) {
        if (ViewCompat.p(view) == null) {
            ViewCompat.s0(view, view.getResources().getString(f9910w));
        }
    }

    private int V(int i6, int i7, int i8, int i9) {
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

    private int Y() {
        return 0;
    }

    private boolean g0(MotionEvent motionEvent) {
        if (!r0() || P(this.f9931t, motionEvent.getX()) <= this.f9922k.z()) {
            return false;
        }
        return true;
    }

    private boolean h0(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && ViewCompat.T(view)) {
            return true;
        }
        return false;
    }

    private void i0(CoordinatorLayout coordinatorLayout) {
        int i6;
        View findViewById;
        if (this.f9928q == null && (i6 = this.f9929r) != -1 && (findViewById = coordinatorLayout.findViewById(i6)) != null) {
            this.f9928q = new WeakReference(findViewById);
        }
    }

    private void j0(View view, p.a aVar, int i6) {
        ViewCompat.l0(view, aVar, null, R(i6));
    }

    private void k0() {
        VelocityTracker velocityTracker = this.f9930s;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f9930s = null;
        }
    }

    private void l0(View view, Runnable runnable) {
        if (h0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void o0(int i6) {
        com.google.android.material.sidesheet.b bVar = this.f9912a;
        if (bVar != null && bVar.f() == i6) {
            return;
        }
        if (i6 == 0) {
            this.f9912a = new com.google.android.material.sidesheet.a(this);
            return;
        }
        throw new IllegalArgumentException("Invalid sheet edge position value: " + i6 + ". Must be 0");
    }

    private boolean r0() {
        if (this.f9922k != null) {
            if (this.f9919h || this.f9920i == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean s0(View view) {
        if ((view.isShown() || ViewCompat.p(view) != null) && this.f9919h) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(View view, int i6, boolean z6) {
        if (this.f9912a.g(view, i6, z6)) {
            q0(2);
            this.f9917f.b(i6);
        } else {
            q0(i6);
        }
    }

    private void v0() {
        View view;
        WeakReference weakReference = this.f9927p;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            ViewCompat.j0(view, 262144);
            ViewCompat.j0(view, 1048576);
            if (this.f9920i != 5) {
                j0(view, p.a.f3010y, 5);
            }
            if (this.f9920i != 3) {
                j0(view, p.a.f3008w, 3);
            }
        }
    }

    private void w0(View view) {
        int i6;
        if (this.f9920i == 5) {
            i6 = 4;
        } else {
            i6 = 0;
        }
        if (view.getVisibility() != i6) {
            view.setVisibility(i6);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f9920i == 1 && actionMasked == 0) {
            return true;
        }
        if (r0()) {
            this.f9922k.F(motionEvent);
        }
        if (actionMasked == 0) {
            k0();
        }
        if (this.f9930s == null) {
            this.f9930s = VelocityTracker.obtain();
        }
        this.f9930s.addMovement(motionEvent);
        if (r0() && actionMasked == 2 && !this.f9923l && g0(motionEvent)) {
            this.f9922k.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f9923l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int W() {
        return this.f9925n;
    }

    public View X() {
        WeakReference weakReference = this.f9928q;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    public int Z() {
        return this.f9912a.c();
    }

    public float a0() {
        return this.f9924m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float b0() {
        return 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c0(int i6) {
        if (i6 != 3) {
            if (i6 == 5) {
                return this.f9912a.d();
            }
            throw new IllegalArgumentException("Invalid state to get outward edge offset: " + i6);
        }
        return Z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d0() {
        return this.f9926o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e0() {
        return 500;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r.a f0() {
        return this.f9922k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void g(CoordinatorLayout.d dVar) {
        super.g(dVar);
        this.f9927p = null;
        this.f9922k = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void j() {
        super.j();
        this.f9927p = null;
        this.f9922k = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        r.a aVar;
        if (!s0(view)) {
            this.f9923l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            k0();
        }
        if (this.f9930s == null) {
            this.f9930s = VelocityTracker.obtain();
        }
        this.f9930s.addMovement(motionEvent);
        if (actionMasked != 0) {
            if ((actionMasked == 1 || actionMasked == 3) && this.f9923l) {
                this.f9923l = false;
                return false;
            }
        } else {
            this.f9931t = (int) motionEvent.getX();
        }
        if (!this.f9923l && (aVar = this.f9922k) != null && aVar.P(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i6) {
        if (ViewCompat.y(coordinatorLayout) && !ViewCompat.y(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.f9927p == null) {
            this.f9927p = new WeakReference(view);
            MaterialShapeDrawable materialShapeDrawable = this.f9914c;
            if (materialShapeDrawable != null) {
                ViewCompat.t0(view, materialShapeDrawable);
                MaterialShapeDrawable materialShapeDrawable2 = this.f9914c;
                float f6 = this.f9918g;
                if (f6 == -1.0f) {
                    f6 = ViewCompat.w(view);
                }
                materialShapeDrawable2.S(f6);
            } else {
                ColorStateList colorStateList = this.f9915d;
                if (colorStateList != null) {
                    ViewCompat.u0(view, colorStateList);
                }
            }
            w0(view);
            v0();
            if (ViewCompat.z(view) == 0) {
                ViewCompat.z0(view, 1);
            }
            U(view);
        }
        if (this.f9922k == null) {
            this.f9922k = r.a.o(coordinatorLayout, this.f9933v);
        }
        int e6 = this.f9912a.e(view);
        coordinatorLayout.J(view, i6);
        this.f9926o = coordinatorLayout.getWidth();
        this.f9925n = view.getWidth();
        ViewCompat.Z(view, O(e6, view));
        i0(coordinatorLayout);
        for (SheetCallback sheetCallback : this.f9932u) {
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(V(i6, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, -1, marginLayoutParams.width), V(i8, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, -1, marginLayoutParams.height));
        return true;
    }

    public void m0(int i6) {
        this.f9929r = i6;
        Q();
        WeakReference weakReference = this.f9927p;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i6 != -1 && ViewCompat.U(view)) {
                view.requestLayout();
            }
        }
    }

    public void n0(boolean z6) {
        this.f9919h = z6;
    }

    public void p0(final int i6) {
        String str;
        if (i6 != 1 && i6 != 2) {
            WeakReference weakReference = this.f9927p;
            if (weakReference != null && weakReference.get() != null) {
                l0((View) this.f9927p.get(), new Runnable() { // from class: com.google.android.material.sidesheet.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        SideSheetBehavior.F(SideSheetBehavior.this, i6);
                    }
                });
                return;
            } else {
                q0(i6);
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

    void q0(int i6) {
        View view;
        if (this.f9920i != i6) {
            this.f9920i = i6;
            if (i6 == 3 || i6 == 5) {
                this.f9921j = i6;
            }
            WeakReference weakReference = this.f9927p;
            if (weakReference == null || (view = (View) weakReference.get()) == null) {
                return;
            }
            w0(view);
            Iterator it = this.f9932u.iterator();
            while (it.hasNext()) {
                ((SheetCallback) it.next()).a(view, i6);
            }
            v0();
        }
    }

    public boolean t0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.a() != null) {
            super.x(coordinatorLayout, view, savedState.a());
        }
        int i6 = savedState.f9934f;
        if (i6 == 1 || i6 == 2) {
            i6 = 5;
        }
        this.f9920i = i6;
        this.f9921j = i6;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.y(coordinatorLayout, view), this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        final int f9934f;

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
            this.f9934f = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f9934f);
        }

        public SavedState(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.f9934f = sideSheetBehavior.f9920i;
        }
    }

    public SideSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9917f = new b();
        this.f9919h = true;
        this.f9920i = 5;
        this.f9921j = 5;
        this.f9924m = 0.1f;
        this.f9929r = -1;
        this.f9932u = new LinkedHashSet();
        this.f9933v = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f15058y5);
        int i6 = k.A5;
        if (obtainStyledAttributes.hasValue(i6)) {
            this.f9915d = e3.b.a(context, obtainStyledAttributes, i6);
        }
        if (obtainStyledAttributes.hasValue(k.D5)) {
            this.f9916e = ShapeAppearanceModel.e(context, attributeSet, 0, f9911x).m();
        }
        int i7 = k.C5;
        if (obtainStyledAttributes.hasValue(i7)) {
            m0(obtainStyledAttributes.getResourceId(i7, -1));
        }
        S(context);
        this.f9918g = obtainStyledAttributes.getDimension(k.f15065z5, -1.0f);
        n0(obtainStyledAttributes.getBoolean(k.B5, true));
        obtainStyledAttributes.recycle();
        o0(Y());
        this.f9913b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
