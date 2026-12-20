package com.google.android.material.bottomsheet;

import B6.g;
import B6.l;
import E0.C0580a;
import E0.L;
import E0.V;
import E0.Z;
import F0.h;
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
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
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
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.citymarket.nuevaapp.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import p308t6.v;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements p340v6.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final BottomSheetBehavior<V>.f f19627A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ValueAnimator f19628B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f19629C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f19630D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f19631E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final float f19632F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f19633G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final float f19634H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f19635I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f19636J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final boolean f19637K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f19638L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public N0.c f19639M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f19640N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f19641O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f19642P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final float f19643Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f19644R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f19645S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f19646T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public WeakReference<V> f19647U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public WeakReference<View> f19648V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    @NonNull
    public final ArrayList<d> f19649W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public VelocityTracker f19650X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public p340v6.e f19651Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f19652Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19653a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f19654a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19655b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f19656b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19657c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public HashMap f19658c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19659d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final SparseIntArray f19660d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19661e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final c f19662e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f19665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f19666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ColorStateList f19667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f19668k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f19669l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19670m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f19671n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f19672o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f19673p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f19674q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f19675r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f19676s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f19677t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f19678u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f19679v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f19680w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f19681x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final l f19682y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f19683z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f19684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f19685b;

        public a(View view, int i10) {
            this.f19684a = view;
            this.f19685b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BottomSheetBehavior.this.J(this.f19684a, this.f19685b, false);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            bottomSheetBehavior.H(5);
            WeakReference<V> weakReference = bottomSheetBehavior.f19647U;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            bottomSheetBehavior.f19647U.get().requestLayout();
        }
    }

    public class c extends N0.c.AbstractC0069c {
        public c() {
        }

        @Override // N0.c.AbstractC0069c
        public final int a(int i10, @NonNull View view) {
            return view.getLeft();
        }

        @Override // N0.c.AbstractC0069c
        public final int b(int i10, @NonNull View view) {
            return p397z0.a.b(i10, BottomSheetBehavior.this.C(), d());
        }

        @Override // N0.c.AbstractC0069c
        public final int d() {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.f19635I ? bottomSheetBehavior.f19646T : bottomSheetBehavior.f19633G;
        }

        @Override // N0.c.AbstractC0069c
        public final void f(int i10) {
            if (i10 == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f19637K) {
                    bottomSheetBehavior.H(1);
                }
            }
        }

        @Override // N0.c.AbstractC0069c
        public final void g(@NonNull View view, int i10, int i11) {
            BottomSheetBehavior.this.z(i11);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x004c  */
        /* JADX WARN: Code duplicated, block: B:34:0x0085  */
        /* JADX WARN: Code duplicated, block: B:6:0x000d  */
        @Override // N0.c.AbstractC0069c
        public final void h(@NonNull View view, float f10, float f11) {
            int i10 = 6;
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (f11 < 0.0f) {
                if (bottomSheetBehavior.f19655b) {
                    i10 = 3;
                } else {
                    int top = view.getTop();
                    System.currentTimeMillis();
                    bottomSheetBehavior.getClass();
                    if (top <= bottomSheetBehavior.f19631E) {
                        i10 = 3;
                    }
                }
            } else if (bottomSheetBehavior.f19635I && bottomSheetBehavior.I(view, f11)) {
                if (Math.abs(f10) >= Math.abs(f11) || f11 <= bottomSheetBehavior.f19659d) {
                    if (view.getTop() > (bottomSheetBehavior.C() + bottomSheetBehavior.f19646T) / 2) {
                        i10 = 5;
                    } else if (bottomSheetBehavior.f19655b || Math.abs(view.getTop() - bottomSheetBehavior.C()) < Math.abs(view.getTop() - bottomSheetBehavior.f19631E)) {
                        i10 = 3;
                    }
                } else {
                    i10 = 5;
                }
            } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                int top2 = view.getTop();
                if (!bottomSheetBehavior.f19655b) {
                    int i11 = bottomSheetBehavior.f19631E;
                    if (top2 < i11) {
                        if (top2 < Math.abs(top2 - bottomSheetBehavior.f19633G)) {
                            i10 = 3;
                        } else {
                            bottomSheetBehavior.getClass();
                        }
                    } else if (Math.abs(top2 - i11) < Math.abs(top2 - bottomSheetBehavior.f19633G)) {
                        bottomSheetBehavior.getClass();
                    } else {
                        i10 = 4;
                    }
                } else if (Math.abs(top2 - bottomSheetBehavior.f19630D) < Math.abs(top2 - bottomSheetBehavior.f19633G)) {
                    i10 = 3;
                } else {
                    i10 = 4;
                }
            } else if (bottomSheetBehavior.f19655b) {
                i10 = 4;
            } else {
                int top3 = view.getTop();
                if (Math.abs(top3 - bottomSheetBehavior.f19631E) < Math.abs(top3 - bottomSheetBehavior.f19633G)) {
                    bottomSheetBehavior.getClass();
                } else {
                    i10 = 4;
                }
            }
            bottomSheetBehavior.getClass();
            bottomSheetBehavior.J(view, i10, true);
        }

        @Override // N0.c.AbstractC0069c
        public final boolean i(int i10, @NonNull View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.f19638L;
            if (i11 == 1 || bottomSheetBehavior.f19656b0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f19652Z == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.f19648V;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            System.currentTimeMillis();
            WeakReference<V> weakReference2 = bottomSheetBehavior.f19647U;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    public static abstract class d {
        public abstract void a();

        public abstract void b();
    }

    public static class e extends M0.a {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f19690d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f19691e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f19692f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f19693g;

        public class a implements Parcelable.ClassLoaderCreator<e> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new e(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final e createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new e(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e(@NonNull Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public e(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f19689c = parcel.readInt();
            this.f19690d = parcel.readInt();
            this.f19691e = parcel.readInt() == 1;
            this.f19692f = parcel.readInt() == 1;
            this.f19693g = parcel.readInt() == 1;
        }

        @Deprecated
        public e(Parcelable parcelable, int i10) {
            super(parcelable);
            this.f19689c = i10;
        }

        public e(Parcelable parcelable, @NonNull BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f19689c = bottomSheetBehavior.f19638L;
            this.f19690d = bottomSheetBehavior.f19661e;
            this.f19691e = bottomSheetBehavior.f19655b;
            this.f19692f = bottomSheetBehavior.f19635I;
            this.f19693g = bottomSheetBehavior.f19636J;
        }

        @Override // M0.a, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f19689c);
            parcel.writeInt(this.f19690d);
            parcel.writeInt(this.f19691e ? 1 : 0);
            parcel.writeInt(this.f19692f ? 1 : 0);
            parcel.writeInt(this.f19693g ? 1 : 0);
        }
    }

    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f19695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f19696c;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                f fVar = f.this;
                fVar.f19695b = false;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                N0.c cVar = bottomSheetBehavior.f19639M;
                if (cVar != null && cVar.f()) {
                    fVar.a(fVar.f19694a);
                } else if (bottomSheetBehavior.f19638L == 2) {
                    bottomSheetBehavior.H(fVar.f19694a);
                }
            }
        }

        private f() {
            this.f19696c = new a();
        }

        public /* synthetic */ f(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }

        public final void a(int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            WeakReference<V> weakReference = bottomSheetBehavior.f19647U;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f19694a = i10;
            if (this.f19695b) {
                return;
            }
            V v10 = bottomSheetBehavior.f19647U.get();
            a aVar = this.f19696c;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            v10.postOnAnimation(aVar);
            this.f19695b = true;
        }
    }

    public BottomSheetBehavior() {
        this.f19653a = 0;
        this.f19655b = true;
        this.f19668k = -1;
        this.f19669l = -1;
        this.f19627A = new f(this, null);
        this.f19632F = 0.5f;
        this.f19634H = -1.0f;
        this.f19637K = true;
        this.f19638L = 4;
        this.f19643Q = 0.1f;
        this.f19649W = new ArrayList<>();
        this.f19654a0 = -1;
        this.f19660d0 = new SparseIntArray();
        this.f19662e0 = new c();
    }

    public BottomSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f19653a = 0;
        this.f19655b = true;
        this.f19668k = -1;
        this.f19669l = -1;
        this.f19627A = new f(this, null);
        this.f19632F = 0.5f;
        this.f19634H = -1.0f;
        this.f19637K = true;
        this.f19638L = 4;
        this.f19643Q = 0.1f;
        this.f19649W = new ArrayList<>();
        this.f19654a0 = -1;
        this.f19660d0 = new SparseIntArray();
        this.f19662e0 = new c();
        this.f19665h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p006a6.a.f10554d);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f19667j = p371x6.c.a(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.f19682y = l.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        l lVar = this.f19682y;
        if (lVar != null) {
            g gVar = new g(lVar);
            this.f19666i = gVar;
            gVar.k(context);
            ColorStateList colorStateList = this.f19667j;
            if (colorStateList != null) {
                this.f19666i.n(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f19666i.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(x(), 1.0f);
        this.f19628B = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f19628B.addUpdateListener(new p086f6.a(this));
        this.f19634H = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f19668k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f19669l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue == null || (i10 = typedValuePeekValue.data) != -1) {
            F(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        } else {
            F(i10);
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(8, false);
        if (this.f19635I != z10) {
            this.f19635I = z10;
            if (!z10 && this.f19638L == 5) {
                G(4);
            }
            K();
        }
        this.f19671n = typedArrayObtainStyledAttributes.getBoolean(13, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f19655b != z11) {
            this.f19655b = z11;
            if (this.f19647U != null) {
                w();
            }
            H((this.f19655b && this.f19638L == 6) ? 3 : this.f19638L);
            L(this.f19638L, true);
            K();
        }
        this.f19636J = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.f19637K = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f19653a = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f10 = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f19632F = f10;
        if (this.f19647U != null) {
            this.f19631E = (int) ((1.0f - f10) * this.f19646T);
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
            if (dimensionPixelOffset < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
            this.f19629C = dimensionPixelOffset;
            L(this.f19638L, true);
        } else {
            int i11 = typedValuePeekValue2.data;
            if (i11 < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
            this.f19629C = i11;
            L(this.f19638L, true);
        }
        this.f19659d = typedArrayObtainStyledAttributes.getInt(11, 500);
        this.f19672o = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.f19673p = typedArrayObtainStyledAttributes.getBoolean(18, false);
        this.f19674q = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.f19675r = typedArrayObtainStyledAttributes.getBoolean(20, true);
        this.f19676s = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f19677t = typedArrayObtainStyledAttributes.getBoolean(15, false);
        this.f19678u = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.f19681x = typedArrayObtainStyledAttributes.getBoolean(23, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f19657c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static View A(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (L.d.p(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View viewA = A(viewGroup.getChildAt(i10));
                if (viewA != null) {
                    return viewA;
                }
            }
        }
        return null;
    }

    public static int B(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    public final int C() {
        if (this.f19655b) {
            return this.f19630D;
        }
        return Math.max(this.f19629C, this.f19675r ? 0 : this.f19680w);
    }

    public final int D(int i10) {
        if (i10 == 3) {
            return C();
        }
        if (i10 == 4) {
            return this.f19633G;
        }
        if (i10 == 5) {
            return this.f19646T;
        }
        if (i10 == 6) {
            return this.f19631E;
        }
        throw new IllegalArgumentException(Dc.a.k(i10, "Invalid state to get top offset: "));
    }

    public final boolean E() {
        WeakReference<V> weakReference = this.f19647U;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        int[] iArr = new int[2];
        this.f19647U.get().getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    public final void F(int i10) {
        if (i10 == -1) {
            if (this.f19663f) {
                return;
            } else {
                this.f19663f = true;
            }
        } else {
            if (!this.f19663f && this.f19661e == i10) {
                return;
            }
            this.f19663f = false;
            this.f19661e = Math.max(0, i10);
        }
        N();
    }

    public final void G(int i10) {
        if (i10 == 1 || i10 == 2) {
            throw new IllegalArgumentException(p246p8.a.h(i10 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally.", new StringBuilder("STATE_")));
        }
        if (!this.f19635I && i10 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
            return;
        }
        int i11 = (i10 == 6 && this.f19655b && D(i10) <= this.f19630D) ? 3 : i10;
        WeakReference<V> weakReference = this.f19647U;
        if (weakReference == null || weakReference.get() == null) {
            H(i10);
            return;
        }
        V v10 = this.f19647U.get();
        a aVar = new a(v10, i11);
        ViewParent parent = v10.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            if (v10.isAttachedToWindow()) {
                v10.post(aVar);
                return;
            }
        }
        aVar.run();
    }

    public final void H(int i10) {
        if (this.f19638L == i10) {
            return;
        }
        this.f19638L = i10;
        if (i10 != 4 && i10 != 3 && i10 != 6) {
            boolean z10 = this.f19635I;
        }
        WeakReference<V> weakReference = this.f19647U;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        int i11 = 0;
        if (i10 == 3) {
            M(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            M(false);
        }
        L(i10, true);
        while (true) {
            ArrayList<d> arrayList = this.f19649W;
            if (i11 >= arrayList.size()) {
                K();
                return;
            } else {
                arrayList.get(i11).b();
                i11++;
            }
        }
    }

    public final boolean I(@NonNull View view, float f10) {
        if (this.f19636J) {
            return true;
        }
        if (view.getTop() < this.f19633G) {
            return false;
        }
        return Math.abs(((f10 * this.f19643Q) + ((float) view.getTop())) - ((float) this.f19633G)) / ((float) y()) > 0.5f;
    }

    public final void J(View view, int i10, boolean z10) {
        int iD = D(i10);
        N0.c cVar = this.f19639M;
        if (cVar == null || (!z10 ? cVar.s(view, view.getLeft(), iD) : cVar.q(view.getLeft(), iD))) {
            H(i10);
            return;
        }
        H(2);
        L(i10, true);
        this.f19627A.a(i10);
    }

    public final void K() {
        V v10;
        int iA;
        WeakReference<V> weakReference = this.f19647U;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        L.k(524288, v10);
        L.h(0, v10);
        L.k(262144, v10);
        L.h(0, v10);
        L.k(1048576, v10);
        L.h(0, v10);
        SparseIntArray sparseIntArray = this.f19660d0;
        int i10 = sparseIntArray.get(0, -1);
        if (i10 != -1) {
            L.k(i10, v10);
            L.h(0, v10);
            sparseIntArray.delete(0);
        }
        if (!this.f19655b && this.f19638L != 6) {
            String string = v10.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            p086f6.c cVar = new p086f6.c(this, 6);
            ArrayList arrayListE = L.e(v10);
            int i11 = 0;
            while (true) {
                if (i11 >= arrayListE.size()) {
                    int i12 = -1;
                    for (int i13 = 0; i13 < 32 && i12 == -1; i13++) {
                        int i14 = L.f1472d[i13];
                        boolean z10 = true;
                        for (int i15 = 0; i15 < arrayListE.size(); i15++) {
                            z10 &= ((h.a) arrayListE.get(i15)).a() != i14;
                        }
                        if (z10) {
                            i12 = i14;
                        }
                    }
                    iA = i12;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((h.a) arrayListE.get(i11)).f1953a).getLabel())) {
                    iA = ((h.a) arrayListE.get(i11)).a();
                    break;
                }
                i11++;
            }
            if (iA != -1) {
                h.a aVar = new h.a(iA, string, cVar);
                View.AccessibilityDelegate accessibilityDelegateC = L.c(v10);
                C0580a c0580a = accessibilityDelegateC == null ? null : accessibilityDelegateC instanceof C0580a.C0021a ? ((C0580a.C0021a) accessibilityDelegateC).f1526a : new C0580a(accessibilityDelegateC);
                if (c0580a == null) {
                    c0580a = new C0580a();
                }
                L.n(v10, c0580a);
                L.k(aVar.a(), v10);
                L.e(v10).add(aVar);
                L.h(0, v10);
            }
            sparseIntArray.put(0, iA);
        }
        if (this.f19635I && this.f19638L != 5) {
            L.l(v10, h.a.f1950j, new p086f6.c(this, 5));
        }
        int i16 = this.f19638L;
        if (i16 == 3) {
            L.l(v10, h.a.f1949i, new p086f6.c(this, this.f19655b ? 4 : 6));
            return;
        }
        if (i16 == 4) {
            L.l(v10, h.a.f1948h, new p086f6.c(this, this.f19655b ? 3 : 6));
        } else {
            if (i16 != 6) {
                return;
            }
            L.l(v10, h.a.f1949i, new p086f6.c(this, 4));
            L.l(v10, h.a.f1948h, new p086f6.c(this, 3));
        }
    }

    public final void L(int i10, boolean z10) {
        g gVar = this.f19666i;
        ValueAnimator valueAnimator = this.f19628B;
        if (i10 == 2) {
            return;
        }
        boolean z11 = this.f19638L == 3 && (this.f19681x || E());
        if (this.f19683z == z11 || gVar == null) {
            return;
        }
        this.f19683z = z11;
        if (!z10 || valueAnimator == null) {
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            gVar.o(this.f19683z ? x() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.reverse();
        } else {
            valueAnimator.setFloatValues(gVar.f370a.f402i, z11 ? x() : 1.0f);
            valueAnimator.start();
        }
    }

    public final void M(boolean z10) {
        WeakReference<V> weakReference = this.f19647U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f19658c0 != null) {
                    return;
                } else {
                    this.f19658c0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f19647U.get() && z10) {
                    this.f19658c0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z10) {
                return;
            }
            this.f19658c0 = null;
        }
    }

    public final void N() {
        V v10;
        if (this.f19647U != null) {
            w();
            if (this.f19638L != 4 || (v10 = this.f19647U.get()) == null) {
                return;
            }
            v10.requestLayout();
        }
    }

    @Override // p340v6.b
    public final void a(@NonNull p079f.b bVar) {
        p340v6.e eVar = this.f19651Y;
        if (eVar == null) {
            return;
        }
        eVar.f36662f = bVar;
    }

    @Override // p340v6.b
    public final void b() {
        p340v6.e eVar = this.f19651Y;
        if (eVar == null) {
            return;
        }
        p079f.b bVar = eVar.f36662f;
        eVar.f36662f = null;
        if (bVar == null || Build.VERSION.SDK_INT < 34) {
            G(this.f19635I ? 5 : 4);
            return;
        }
        boolean z10 = this.f19635I;
        int i10 = eVar.f36660d;
        int i11 = eVar.f36659c;
        float f10 = bVar.f27120c;
        if (!z10) {
            AnimatorSet animatorSetB = eVar.b();
            animatorSetB.setDuration(p022b6.b.c(i11, i10, f10));
            animatorSetB.start();
            G(4);
            return;
        }
        b bVar2 = new b();
        V v10 = eVar.f36658b;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v10, (Property<V, Float>) View.TRANSLATION_Y, v10.getScaleY() * v10.getHeight());
        objectAnimatorOfFloat.setInterpolator(new p001a1.b());
        objectAnimatorOfFloat.setDuration(p022b6.b.c(i11, i10, f10));
        objectAnimatorOfFloat.addListener(new p340v6.d(eVar));
        objectAnimatorOfFloat.addListener(bVar2);
        objectAnimatorOfFloat.start();
    }

    @Override // p340v6.b
    public final void c(@NonNull p079f.b bVar) {
        p340v6.e eVar = this.f19651Y;
        if (eVar == null) {
            return;
        }
        if (eVar.f36662f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        p079f.b bVar2 = eVar.f36662f;
        eVar.f36662f = bVar;
        if (bVar2 == null) {
            return;
        }
        eVar.c(bVar.f27120c);
    }

    @Override // p340v6.b
    public final void d() {
        p340v6.e eVar = this.f19651Y;
        if (eVar == null || eVar.a() == null) {
            return;
        }
        AnimatorSet animatorSetB = eVar.b();
        animatorSetB.setDuration(eVar.f36661e);
        animatorSetB.start();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void g(@NonNull CoordinatorLayout.f fVar) {
        this.f19647U = null;
        this.f19639M = null;
        this.f19651Y = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void j() {
        this.f19647U = null;
        this.f19639M = null;
        this.f19651Y = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
        int i10;
        N0.c cVar;
        if (!v10.isShown() || !this.f19637K) {
            this.f19640N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f19652Z = -1;
            this.f19654a0 = -1;
            VelocityTracker velocityTracker = this.f19650X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f19650X = null;
            }
        }
        if (this.f19650X == null) {
            this.f19650X = VelocityTracker.obtain();
        }
        this.f19650X.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.f19654a0 = (int) motionEvent.getY();
            if (this.f19638L != 2) {
                WeakReference<View> weakReference = this.f19648V;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.p(view, x10, this.f19654a0)) {
                    this.f19652Z = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f19656b0 = true;
                }
            }
            this.f19640N = this.f19652Z == -1 && !coordinatorLayout.p(v10, x10, this.f19654a0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f19656b0 = false;
            this.f19652Z = -1;
            if (this.f19640N) {
                this.f19640N = false;
                return false;
            }
        }
        if (!this.f19640N && (cVar = this.f19639M) != null && cVar.r(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f19648V;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.f19640N || this.f19638L == 1 || coordinatorLayout.p(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f19639M == null || (i10 = this.f19654a0) == -1 || Math.abs(((float) i10) - motionEvent.getY()) <= ((float) this.f19639M.f4856b)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
        int i11 = this.f19669l;
        g gVar = this.f19666i;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (coordinatorLayout.getFitsSystemWindows() && !v10.getFitsSystemWindows()) {
            v10.setFitsSystemWindows(true);
        }
        int i12 = 0;
        if (this.f19647U == null) {
            this.f19664g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            int i13 = Build.VERSION.SDK_INT;
            boolean z10 = (i13 < 29 || this.f19671n || this.f19663f) ? false : true;
            if (this.f19672o || this.f19673p || this.f19674q || this.f19676s || this.f19677t || this.f19678u || z10) {
                v.b(v10, new p086f6.b(this, z10));
            }
            p086f6.d dVar = new p086f6.d(v10);
            if (i13 >= 30) {
                v10.setWindowInsetsAnimationCallback(new Z.d.a(dVar));
            } else {
                PathInterpolator pathInterpolator = Z.c.f1498e;
                Object tag = v10.getTag(R.id.tag_on_apply_window_listener);
                View.OnApplyWindowInsetsListener aVar = new Z.c.a(v10, dVar);
                v10.setTag(R.id.tag_window_insets_animation_callback, aVar);
                if (tag == null) {
                    v10.setOnApplyWindowInsetsListener(aVar);
                }
            }
            this.f19647U = new WeakReference<>(v10);
            this.f19651Y = new p340v6.e(v10);
            if (gVar != null) {
                v10.setBackground(gVar);
                float fI = this.f19634H;
                if (fI == -1.0f) {
                    fI = L.d.i(v10);
                }
                gVar.m(fI);
            } else {
                ColorStateList colorStateList = this.f19667j;
                if (colorStateList != null) {
                    L.d.q(v10, colorStateList);
                }
            }
            K();
            if (v10.getImportantForAccessibility() == 0) {
                v10.setImportantForAccessibility(1);
            }
        }
        if (this.f19639M == null) {
            this.f19639M = N0.c.g(coordinatorLayout, this.f19662e0);
        }
        int top = v10.getTop();
        coordinatorLayout.r(i10, v10);
        this.f19645S = coordinatorLayout.getWidth();
        this.f19646T = coordinatorLayout.getHeight();
        int height = v10.getHeight();
        this.f19644R = height;
        int iMin = this.f19646T;
        int i14 = iMin - height;
        int i15 = this.f19680w;
        if (i14 < i15) {
            if (this.f19675r) {
                if (i11 != -1) {
                    iMin = Math.min(iMin, i11);
                }
                this.f19644R = iMin;
            } else {
                int iMin2 = iMin - i15;
                if (i11 != -1) {
                    iMin2 = Math.min(iMin2, i11);
                }
                this.f19644R = iMin2;
            }
        }
        this.f19630D = Math.max(0, this.f19646T - this.f19644R);
        this.f19631E = (int) ((1.0f - this.f19632F) * this.f19646T);
        w();
        int i16 = this.f19638L;
        if (i16 == 3) {
            v10.offsetTopAndBottom(C());
        } else if (i16 == 6) {
            v10.offsetTopAndBottom(this.f19631E);
        } else if (this.f19635I && i16 == 5) {
            v10.offsetTopAndBottom(this.f19646T);
        } else if (i16 == 4) {
            v10.offsetTopAndBottom(this.f19633G);
        } else if (i16 == 1 || i16 == 2) {
            v10.offsetTopAndBottom(top - v10.getTop());
        }
        L(this.f19638L, false);
        this.f19648V = new WeakReference<>(A(v10));
        while (true) {
            ArrayList<d> arrayList = this.f19649W;
            if (i12 >= arrayList.size()) {
                return true;
            }
            arrayList.get(i12).getClass();
            i12++;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(B(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f19668k, marginLayoutParams.width), B(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f19669l, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean n(@NonNull View view) {
        WeakReference<View> weakReference = this.f19648V;
        return (weakReference == null || view != weakReference.get() || this.f19638L == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        boolean z10 = this.f19637K;
        if (i12 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f19648V;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v10.getTop();
        int i13 = top - i11;
        if (i11 > 0) {
            if (i13 < C()) {
                int iC = top - C();
                iArr[1] = iC;
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                v10.offsetTopAndBottom(-iC);
                H(3);
            } else {
                if (!z10) {
                    return;
                }
                iArr[1] = i11;
                WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                v10.offsetTopAndBottom(-i11);
                H(1);
            }
        } else if (i11 < 0 && !view.canScrollVertically(-1)) {
            int i14 = this.f19633G;
            if (i13 > i14 && !this.f19635I) {
                int i15 = top - i14;
                iArr[1] = i15;
                WeakHashMap<View, V> weakHashMap3 = L.f1469a;
                v10.offsetTopAndBottom(-i15);
                H(4);
            } else {
                if (!z10) {
                    return;
                }
                iArr[1] = i11;
                WeakHashMap<View, V> weakHashMap4 = L.f1469a;
                v10.offsetTopAndBottom(-i11);
                H(1);
            }
        }
        z(v10.getTop());
        this.f19641O = i11;
        this.f19642P = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12, @NonNull int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void r(@NonNull View view, @NonNull Parcelable parcelable) {
        e eVar = (e) parcelable;
        int i10 = this.f19653a;
        if (i10 != 0) {
            if (i10 == -1 || (i10 & 1) == 1) {
                this.f19661e = eVar.f19690d;
            }
            if (i10 == -1 || (i10 & 2) == 2) {
                this.f19655b = eVar.f19691e;
            }
            if (i10 == -1 || (i10 & 4) == 4) {
                this.f19635I = eVar.f19692f;
            }
            if (i10 == -1 || (i10 & 8) == 8) {
                this.f19636J = eVar.f19693g;
            }
        }
        int i11 = eVar.f19689c;
        if (i11 == 1 || i11 == 2) {
            this.f19638L = 4;
        } else {
            this.f19638L = i11;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    @NonNull
    public final Parcelable s(@NonNull View view) {
        return new e((Parcelable) View.BaseSavedState.EMPTY_STATE, (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean t(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, @NonNull View view2, int i10, int i11) {
        this.f19641O = 0;
        this.f19642P = false;
        return (i10 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull View view, int i10) {
        int top;
        int top2;
        int i11;
        float yVelocity;
        int i12 = 3;
        if (v10.getTop() == C()) {
            H(3);
            return;
        }
        WeakReference<View> weakReference = this.f19648V;
        if (weakReference != null && view == weakReference.get() && this.f19642P) {
            if (this.f19641O > 0) {
                if (!this.f19655b && v10.getTop() > this.f19631E) {
                    i12 = 6;
                }
            } else if (this.f19635I) {
                VelocityTracker velocityTracker = this.f19650X;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.f19657c);
                    yVelocity = this.f19650X.getYVelocity(this.f19652Z);
                }
                if (I(v10, yVelocity)) {
                    i12 = 5;
                } else if (this.f19641O == 0) {
                    top2 = v10.getTop();
                    if (this.f19655b) {
                        i11 = this.f19631E;
                        if (top2 < i11) {
                            if (top2 >= Math.abs(top2 - this.f19633G)) {
                            }
                        } else if (Math.abs(top2 - i11) < Math.abs(top2 - this.f19633G)) {
                            i12 = 4;
                        }
                        i12 = 6;
                    } else if (Math.abs(top2 - this.f19630D) >= Math.abs(top2 - this.f19633G)) {
                        i12 = 4;
                    }
                } else {
                    if (!this.f19655b) {
                        top = v10.getTop();
                        if (Math.abs(top - this.f19631E) < Math.abs(top - this.f19633G)) {
                            i12 = 6;
                        }
                    }
                    i12 = 4;
                }
            } else if (this.f19641O == 0) {
                top2 = v10.getTop();
                if (this.f19655b) {
                    i11 = this.f19631E;
                    if (top2 < i11) {
                        if (top2 >= Math.abs(top2 - this.f19633G)) {
                        }
                    } else if (Math.abs(top2 - i11) < Math.abs(top2 - this.f19633G)) {
                        i12 = 4;
                    }
                    i12 = 6;
                } else if (Math.abs(top2 - this.f19630D) >= Math.abs(top2 - this.f19633G)) {
                    i12 = 4;
                }
            } else {
                if (!this.f19655b) {
                    top = v10.getTop();
                    if (Math.abs(top - this.f19631E) < Math.abs(top - this.f19633G)) {
                        i12 = 6;
                    }
                }
                i12 = 4;
            }
            J(v10, i12, false);
            this.f19642P = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean v(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.f19638L;
        if (i10 == 1 && actionMasked == 0) {
            return true;
        }
        N0.c cVar = this.f19639M;
        if (cVar != null && (this.f19637K || i10 == 1)) {
            cVar.l(motionEvent);
        }
        if (actionMasked == 0) {
            this.f19652Z = -1;
            this.f19654a0 = -1;
            VelocityTracker velocityTracker = this.f19650X;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f19650X = null;
            }
        }
        if (this.f19650X == null) {
            this.f19650X = VelocityTracker.obtain();
        }
        this.f19650X.addMovement(motionEvent);
        if (this.f19639M != null && ((this.f19637K || this.f19638L == 1) && actionMasked == 2 && !this.f19640N)) {
            float fAbs = Math.abs(this.f19654a0 - motionEvent.getY());
            N0.c cVar2 = this.f19639M;
            if (fAbs > cVar2.f4856b) {
                cVar2.b(motionEvent.getPointerId(motionEvent.getActionIndex()), v10);
            }
        }
        return !this.f19640N;
    }

    public final void w() {
        int iY = y();
        if (this.f19655b) {
            this.f19633G = Math.max(this.f19646T - iY, this.f19630D);
        } else {
            this.f19633G = this.f19646T - iY;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final float x() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        float f10;
        float f11 = 0.0f;
        if (this.f19666i != null && (weakReference = this.f19647U) != null && weakReference.get() != null && Build.VERSION.SDK_INT >= 31) {
            V v10 = this.f19647U.get();
            if (E() && (rootWindowInsets = v10.getRootWindowInsets()) != null) {
                float fI = this.f19666i.i();
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    float radius = roundedCorner.getRadius();
                    if (radius <= 0.0f || fI <= 0.0f) {
                        f10 = 0.0f;
                    } else {
                        f10 = radius / fI;
                    }
                } else {
                    f10 = 0.0f;
                }
                g gVar = this.f19666i;
                float fA = gVar.f370a.f394a.f421f.a(gVar.g());
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner2 != null) {
                    float radius2 = roundedCorner2.getRadius();
                    if (radius2 > 0.0f && fA > 0.0f) {
                        f11 = radius2 / fA;
                    }
                }
                return Math.max(f10, f11);
            }
        }
        return 0.0f;
    }

    public final int y() {
        int i10;
        if (this.f19663f) {
            return Math.min(Math.max(this.f19664g, this.f19646T - ((this.f19645S * 9) / 16)), this.f19644R) + this.f19679v;
        }
        return (this.f19671n || this.f19672o || (i10 = this.f19670m) <= 0) ? this.f19661e + this.f19679v : Math.max(this.f19661e, i10 + this.f19665h);
    }

    public final void z(int i10) {
        if (this.f19647U.get() != null) {
            ArrayList<d> arrayList = this.f19649W;
            if (arrayList.isEmpty()) {
                return;
            }
            int i11 = this.f19633G;
            if (i10 <= i11 && i11 != C()) {
                C();
            }
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                arrayList.get(i12).a();
            }
        }
    }
}
