package com.google.android.material.sidesheet;

import B6.g;
import B6.l;
import C6.f;
import E0.L;
import E0.V;
import F0.j;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.citymarket.nuevaapp.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p183l7.i;
import p340v6.h;

/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements p340v6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C6.d f20222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f20223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f20224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f20225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SideSheetBehavior<V>.d f20226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f20227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f20228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public N0.c f20230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f20231j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f20232k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20233l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f20234m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f20235n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f20236o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference<V> f20237p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public WeakReference<View> f20238q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f20239r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public VelocityTracker f20240s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public h f20241t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f20242u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final LinkedHashSet f20243v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a f20244w;

    public class a extends N0.c.AbstractC0069c {
        public a() {
        }

        @Override // N0.c.AbstractC0069c
        public final int a(int i10, @NonNull View view) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return p397z0.a.b(i10, sideSheetBehavior.f20222a.g(), sideSheetBehavior.f20222a.f());
        }

        @Override // N0.c.AbstractC0069c
        public final int b(int i10, @NonNull View view) {
            return view.getTop();
        }

        @Override // N0.c.AbstractC0069c
        public final int c(@NonNull View view) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return sideSheetBehavior.f20233l + sideSheetBehavior.f20236o;
        }

        @Override // N0.c.AbstractC0069c
        public final void f(int i10) {
            if (i10 == 1) {
                SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                if (sideSheetBehavior.f20228g) {
                    sideSheetBehavior.x(1);
                }
            }
        }

        @Override // N0.c.AbstractC0069c
        public final void g(@NonNull View view, int i10, int i11) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            WeakReference<View> weakReference = sideSheetBehavior.f20238q;
            View view2 = weakReference != null ? weakReference.get() : null;
            if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                sideSheetBehavior.f20222a.p(marginLayoutParams, view.getLeft(), view.getRight());
                view2.setLayoutParams(marginLayoutParams);
            }
            LinkedHashSet linkedHashSet = sideSheetBehavior.f20243v;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            sideSheetBehavior.f20222a.b(i10);
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((C6.c) it.next()).b();
            }
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0025  */
        @Override // N0.c.AbstractC0069c
        public final void h(@NonNull View view, float f10, float f11) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            int i10 = 3;
            if (!sideSheetBehavior.f20222a.k(f10)) {
                if (sideSheetBehavior.f20222a.n(view, f10)) {
                    if (sideSheetBehavior.f20222a.m(f10, f11) || sideSheetBehavior.f20222a.l(view)) {
                        i10 = 5;
                    }
                } else if (f10 == 0.0f || Math.abs(f10) <= Math.abs(f11)) {
                    int left = view.getLeft();
                    if (Math.abs(left - sideSheetBehavior.f20222a.d()) >= Math.abs(left - sideSheetBehavior.f20222a.e())) {
                        i10 = 5;
                    }
                } else {
                    i10 = 5;
                }
            }
            sideSheetBehavior.z(view, i10, true);
        }

        @Override // N0.c.AbstractC0069c
        public final boolean i(int i10, @NonNull View view) {
            WeakReference<V> weakReference;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return (sideSheetBehavior.f20229h == 1 || (weakReference = sideSheetBehavior.f20237p) == null || weakReference.get() != view) ? false : true;
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.x(5);
            WeakReference<V> weakReference = sideSheetBehavior.f20237p;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            sideSheetBehavior.f20237p.get().requestLayout();
        }
    }

    public static class c extends M0.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f20247c;

        public class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new c(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final c createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(@NonNull Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public c(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f20247c = parcel.readInt();
        }

        public c(Parcelable parcelable, @NonNull SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.f20247c = sideSheetBehavior.f20229h;
        }

        @Override // M0.a, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f20247c);
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f20249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C6.h f20250c = new C6.h(this, 0);

        public d() {
        }

        public final void a(int i10) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            WeakReference<V> weakReference = sideSheetBehavior.f20237p;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f20248a = i10;
            if (this.f20249b) {
                return;
            }
            V v10 = sideSheetBehavior.f20237p.get();
            C6.h hVar = this.f20250c;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            v10.postOnAnimation(hVar);
            this.f20249b = true;
        }
    }

    public SideSheetBehavior() {
        this.f20226e = new d();
        this.f20228g = true;
        this.f20229h = 5;
        this.f20232k = 0.1f;
        this.f20239r = -1;
        this.f20243v = new LinkedHashSet();
        this.f20244w = new a();
    }

    public SideSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20226e = new d();
        this.f20228g = true;
        this.f20229h = 5;
        this.f20232k = 0.1f;
        this.f20239r = -1;
        this.f20243v = new LinkedHashSet();
        this.f20244w = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p006a6.a.f10545I);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f20224c = p371x6.c.a(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f20225d = l.b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.f20239r = resourceId;
            WeakReference<View> weakReference = this.f20238q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f20238q = null;
            WeakReference<V> weakReference2 = this.f20237p;
            if (weakReference2 != null) {
                V v10 = weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    if (v10.isLaidOut()) {
                        v10.requestLayout();
                    }
                }
            }
        }
        l lVar = this.f20225d;
        if (lVar != null) {
            g gVar = new g(lVar);
            this.f20223b = gVar;
            gVar.k(context);
            ColorStateList colorStateList = this.f20224c;
            if (colorStateList != null) {
                this.f20223b.n(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f20223b.setTint(typedValue.data);
            }
        }
        this.f20227f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.f20228g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void A() {
        V v10;
        WeakReference<V> weakReference = this.f20237p;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        L.k(262144, v10);
        L.h(0, v10);
        L.k(1048576, v10);
        L.h(0, v10);
        final int i10 = 5;
        if (this.f20229h != 5) {
            L.l(v10, F0.h.a.f1950j, new j() { // from class: C6.e
                @Override // F0.j
                public final boolean a(View view) {
                    this.f984a.w(i10);
                    return true;
                }
            });
        }
        final int i11 = 3;
        if (this.f20229h != 3) {
            L.l(v10, F0.h.a.f1948h, new j() { // from class: C6.e
                @Override // F0.j
                public final boolean a(View view) {
                    this.f984a.w(i11);
                    return true;
                }
            });
        }
    }

    @Override // p340v6.b
    public final void a(@NonNull p079f.b bVar) {
        h hVar = this.f20241t;
        if (hVar == null) {
            return;
        }
        hVar.f36662f = bVar;
    }

    @Override // p340v6.b
    public final void b() {
        int i10;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        h hVar = this.f20241t;
        if (hVar == null) {
            return;
        }
        p079f.b bVar = hVar.f36662f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        hVar.f36662f = null;
        int i11 = 5;
        if (bVar == null || Build.VERSION.SDK_INT < 34) {
            w(5);
            return;
        }
        C6.d dVar = this.f20222a;
        if (dVar != null && dVar.j() != 0) {
            i11 = 3;
        }
        b bVar2 = new b();
        WeakReference<View> weakReference = this.f20238q;
        final View view = weakReference != null ? weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int iC = this.f20222a.c(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: C6.g
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f989a.f20222a.o(marginLayoutParams, p022b6.b.c(iC, 0, valueAnimator.getAnimatedFraction()));
                    view.requestLayout();
                }
            };
        }
        boolean z10 = bVar.f27121d == 0;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        V v10 = hVar.f36658b;
        boolean z11 = (Gravity.getAbsoluteGravity(i11, v10.getLayoutDirection()) & 3) == 3;
        float scaleX = v10.getScaleX() * v10.getWidth();
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            i10 = z11 ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin;
        } else {
            i10 = 0;
        }
        float f10 = scaleX + i10;
        Property property = View.TRANSLATION_X;
        if (z11) {
            f10 = -f10;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v10, (Property<V, Float>) property, f10);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new p001a1.b());
        objectAnimatorOfFloat.setDuration(p022b6.b.c(hVar.f36659c, hVar.f36660d, bVar.f27120c));
        objectAnimatorOfFloat.addListener(new p340v6.g(hVar, z10, i11));
        objectAnimatorOfFloat.addListener(bVar2);
        objectAnimatorOfFloat.start();
    }

    @Override // p340v6.b
    public final void c(@NonNull p079f.b bVar) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        h hVar = this.f20241t;
        if (hVar == null) {
            return;
        }
        C6.d dVar = this.f20222a;
        int i10 = 5;
        if (dVar != null && dVar.j() != 0) {
            i10 = 3;
        }
        if (hVar.f36662f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        p079f.b bVar2 = hVar.f36662f;
        hVar.f36662f = bVar;
        if (bVar2 != null) {
            hVar.b(bVar.f27120c, bVar.f27121d == 0, i10);
        }
        WeakReference<V> weakReference = this.f20237p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        V v10 = this.f20237p.get();
        WeakReference<View> weakReference2 = this.f20238q;
        View view = weakReference2 != null ? weakReference2.get() : null;
        if (view == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        this.f20222a.o(marginLayoutParams, (int) ((v10.getScaleX() * this.f20233l) + this.f20236o));
        view.requestLayout();
    }

    @Override // p340v6.b
    public final void d() {
        h hVar = this.f20241t;
        if (hVar == null || hVar.a() == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        V v10 = hVar.f36658b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(v10, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(v10, (Property<V, Float>) View.SCALE_Y, 1.0f));
        if (v10 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v10;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(hVar.f36661e);
        animatorSet.start();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void g(@NonNull CoordinatorLayout.f fVar) {
        this.f20237p = null;
        this.f20230i = null;
        this.f20241t = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void j() {
        this.f20237p = null;
        this.f20230i = null;
        this.f20241t = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
        N0.c cVar;
        VelocityTracker velocityTracker;
        if ((!v10.isShown() && L.d(v10) == null) || !this.f20228g) {
            this.f20231j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.f20240s) != null) {
            velocityTracker.recycle();
            this.f20240s = null;
        }
        if (this.f20240s == null) {
            this.f20240s = VelocityTracker.obtain();
        }
        this.f20240s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f20242u = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f20231j) {
            this.f20231j = false;
            return false;
        }
        return (this.f20231j || (cVar = this.f20230i) == null || !cVar.r(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
        V v11;
        V v12;
        int i11;
        View viewFindViewById;
        g gVar = this.f20223b;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (coordinatorLayout.getFitsSystemWindows() && !v10.getFitsSystemWindows()) {
            v10.setFitsSystemWindows(true);
        }
        int iH = 0;
        if (this.f20237p == null) {
            this.f20237p = new WeakReference<>(v10);
            this.f20241t = new h(v10);
            if (gVar != null) {
                v10.setBackground(gVar);
                float fI = this.f20227f;
                if (fI == -1.0f) {
                    fI = L.d.i(v10);
                }
                gVar.m(fI);
            } else {
                ColorStateList colorStateList = this.f20224c;
                if (colorStateList != null) {
                    L.d.q(v10, colorStateList);
                }
            }
            int i12 = this.f20229h == 5 ? 4 : 0;
            if (v10.getVisibility() != i12) {
                v10.setVisibility(i12);
            }
            A();
            if (v10.getImportantForAccessibility() == 0) {
                v10.setImportantForAccessibility(1);
            }
            if (L.d(v10) == null) {
                L.o(v10, v10.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i13 = Gravity.getAbsoluteGravity(((CoordinatorLayout.f) v10.getLayoutParams()).f14538c, i10) == 3 ? 1 : 0;
        C6.d dVar = this.f20222a;
        if (dVar == null || dVar.j() != i13) {
            l lVar = this.f20225d;
            CoordinatorLayout.f fVar = null;
            if (i13 == 0) {
                this.f20222a = new C6.b(this);
                if (lVar != null) {
                    WeakReference<V> weakReference = this.f20237p;
                    if (weakReference != null && (v12 = weakReference.get()) != null && (v12.getLayoutParams() instanceof CoordinatorLayout.f)) {
                        fVar = (CoordinatorLayout.f) v12.getLayoutParams();
                    }
                    if (fVar == null || ((ViewGroup.MarginLayoutParams) fVar).rightMargin <= 0) {
                        l.b bVar = new l.b(lVar);
                        bVar.f(0.0f);
                        bVar.d(0.0f);
                        l lVarA = bVar.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(lVarA);
                        }
                    }
                }
            } else {
                if (i13 != 1) {
                    throw new IllegalArgumentException(i.h("Invalid sheet edge position value: ", i13, ". Must be 0 or 1."));
                }
                this.f20222a = new C6.a(this);
                if (lVar != null) {
                    WeakReference<V> weakReference2 = this.f20237p;
                    if (weakReference2 != null && (v11 = weakReference2.get()) != null && (v11.getLayoutParams() instanceof CoordinatorLayout.f)) {
                        fVar = (CoordinatorLayout.f) v11.getLayoutParams();
                    }
                    if (fVar == null || ((ViewGroup.MarginLayoutParams) fVar).leftMargin <= 0) {
                        l.b bVar2 = new l.b(lVar);
                        bVar2.e(0.0f);
                        bVar2.c(0.0f);
                        l lVarA2 = bVar2.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(lVarA2);
                        }
                    }
                }
            }
        }
        if (this.f20230i == null) {
            this.f20230i = N0.c.g(coordinatorLayout, this.f20244w);
        }
        int iH2 = this.f20222a.h(v10);
        coordinatorLayout.r(i10, v10);
        this.f20234m = coordinatorLayout.getWidth();
        this.f20235n = this.f20222a.i(coordinatorLayout);
        this.f20233l = v10.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        this.f20236o = marginLayoutParams != null ? this.f20222a.a(marginLayoutParams) : 0;
        int i14 = this.f20229h;
        if (i14 == 1 || i14 == 2) {
            iH = iH2 - this.f20222a.h(v10);
        } else if (i14 != 3) {
            if (i14 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f20229h);
            }
            iH = this.f20222a.e();
        }
        v10.offsetLeftAndRight(iH);
        if (this.f20238q == null && (i11 = this.f20239r) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i11)) != null) {
            this.f20238q = new WeakReference<>(viewFindViewById);
        }
        for (C6.c cVar : this.f20243v) {
            if (cVar instanceof C6.i) {
                ((C6.i) cVar).getClass();
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void r(@NonNull View view, @NonNull Parcelable parcelable) {
        int i10 = ((c) parcelable).f20247c;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f20229h = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    @NonNull
    public final Parcelable s(@NonNull View view) {
        return new c((Parcelable) View.BaseSavedState.EMPTY_STATE, (SideSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean v(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f20229h == 1 && actionMasked == 0) {
            return true;
        }
        if (y()) {
            this.f20230i.l(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f20240s) != null) {
            velocityTracker.recycle();
            this.f20240s = null;
        }
        if (this.f20240s == null) {
            this.f20240s = VelocityTracker.obtain();
        }
        this.f20240s.addMovement(motionEvent);
        if (y() && actionMasked == 2 && !this.f20231j && y()) {
            float fAbs = Math.abs(this.f20242u - motionEvent.getX());
            N0.c cVar = this.f20230i;
            if (fAbs > cVar.f4856b) {
                cVar.b(motionEvent.getPointerId(motionEvent.getActionIndex()), v10);
            }
        }
        return !this.f20231j;
    }

    public final void w(int i10) {
        if (i10 == 1 || i10 == 2) {
            throw new IllegalArgumentException(p246p8.a.h(i10 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally.", new StringBuilder("STATE_")));
        }
        WeakReference<V> weakReference = this.f20237p;
        if (weakReference == null || weakReference.get() == null) {
            x(i10);
            return;
        }
        V v10 = this.f20237p.get();
        f fVar = new f(this, i10, 0);
        ViewParent parent = v10.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            if (v10.isAttachedToWindow()) {
                v10.post(fVar);
                return;
            }
        }
        fVar.run();
    }

    public final void x(int i10) {
        V v10;
        if (this.f20229h == i10) {
            return;
        }
        this.f20229h = i10;
        WeakReference<V> weakReference = this.f20237p;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        int i11 = this.f20229h == 5 ? 4 : 0;
        if (v10.getVisibility() != i11) {
            v10.setVisibility(i11);
        }
        Iterator it = this.f20243v.iterator();
        while (it.hasNext()) {
            ((C6.c) it.next()).a();
        }
        A();
    }

    public final boolean y() {
        return this.f20230i != null && (this.f20228g || this.f20229h == 1);
    }

    public final void z(View view, int i10, boolean z10) {
        int iD;
        if (i10 == 3) {
            iD = this.f20222a.d();
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException(Dc.a.k(i10, "Invalid state to get outer edge offset: "));
            }
            iD = this.f20222a.e();
        }
        N0.c cVar = this.f20230i;
        if (cVar == null || (!z10 ? cVar.s(view, iD, view.getTop()) : cVar.q(iD, view.getTop()))) {
            x(i10);
        } else {
            x(2);
            this.f20226e.a(i10);
        }
    }
}
