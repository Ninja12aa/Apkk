package com.google.android.material.bottomappbar;

import B6.g;
import B6.j;
import E0.L;
import E0.V;
import E0.a0;
import F6.m;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.citymarket.nuevaapp.R;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.mlkit.common.MlKitException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p022b6.l;
import p308t6.s;
import p308t6.u;
import p308t6.v;
import p340v6.i;

/* JADX INFO: loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final /* synthetic */ int f19588u0 = 0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Integer f19589U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final g f19590V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public AnimatorSet f19591W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public AnimatorSet f19592a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f19593b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f19594c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f19595d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f19596e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f19597f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f19598g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final boolean f19599h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f19600i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final boolean f19601j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final boolean f19602k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final boolean f19603l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f19604m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f19605n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public Behavior f19606o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f19607p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f19608q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f19609r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    @NonNull
    public final a f19610s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    @NonNull
    public final b f19611t0;

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NonNull
        public final Rect f19612j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public WeakReference<BottomAppBar> f19613k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f19614l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final a f19615m;

        public class a implements View.OnLayoutChangeListener {
            public a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                Behavior behavior = Behavior.this;
                BottomAppBar bottomAppBar = behavior.f19613k.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    int measuredWidth = floatingActionButton.getMeasuredWidth();
                    int measuredHeight = floatingActionButton.getMeasuredHeight();
                    Rect rect = behavior.f19612j;
                    rect.set(0, 0, measuredWidth, measuredHeight);
                    floatingActionButton.k(rect);
                    int iHeight = rect.height();
                    bottomAppBar.I(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().f420e.a(new RectF(rect)));
                    height = iHeight;
                }
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
                if (behavior.f19614l == 0) {
                    if (bottomAppBar.f19595d0 == 1) {
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) fVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) fVar).rightMargin = bottomAppBar.getRightInset();
                    boolean zC = v.c(view);
                    int i18 = bottomAppBar.f19596e0;
                    if (zC) {
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin += i18;
                    } else {
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin += i18;
                    }
                }
                int i19 = BottomAppBar.f19588u0;
                bottomAppBar.H();
            }
        }

        public Behavior() {
            this.f19615m = new a();
            this.f19612j = new Rect();
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f19615m = new a();
            this.f19612j = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f19613k = new WeakReference<>(bottomAppBar);
            int i11 = BottomAppBar.f19588u0;
            View viewB = bottomAppBar.B();
            if (viewB != null) {
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                if (!viewB.isLaidOut()) {
                    BottomAppBar.K(bottomAppBar, viewB);
                    this.f19614l = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) viewB.getLayoutParams())).bottomMargin;
                    if (viewB instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) viewB;
                        if (bottomAppBar.f19595d0 == 0 && bottomAppBar.f19599h0) {
                            L.d.s(floatingActionButton, 0.0f);
                            floatingActionButton.setCompatElevation(0.0f);
                        }
                        if (floatingActionButton.getShowMotionSpec() == null) {
                            floatingActionButton.setShowMotionSpecResource(R.animator.mtrl_fab_show_motion_spec);
                        }
                        if (floatingActionButton.getHideMotionSpec() == null) {
                            floatingActionButton.setHideMotionSpecResource(R.animator.mtrl_fab_hide_motion_spec);
                        }
                        floatingActionButton.d(bottomAppBar.f19610s0);
                        floatingActionButton.e(new p070e6.d(bottomAppBar));
                        floatingActionButton.f(bottomAppBar.f19611t0);
                    }
                    viewB.addOnLayoutChangeListener(this.f19615m);
                    bottomAppBar.H();
                }
            }
            coordinatorLayout.r(i10, bottomAppBar);
            super.l(coordinatorLayout, bottomAppBar, i10);
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean t(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2, @NonNull View view3, int i10, int i11) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.t(coordinatorLayout, bottomAppBar, view2, view3, i10, i11);
        }
    }

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.f19604m0) {
                return;
            }
            bottomAppBar.F(bottomAppBar.f19593b0, bottomAppBar.f19605n0);
        }
    }

    public class b implements l<FloatingActionButton> {
        public b() {
        }
    }

    public class c implements v.b {
        public c() {
        }

        @Override // t6.v.b
        @NonNull
        public final a0 e(View view, @NonNull a0 a0Var, @NonNull v.c cVar) {
            boolean z10;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.f19601j0) {
                bottomAppBar.f19607p0 = a0Var.a();
            }
            boolean z11 = false;
            if (bottomAppBar.f19602k0) {
                z10 = bottomAppBar.f19609r0 != a0Var.b();
                bottomAppBar.f19609r0 = a0Var.b();
            } else {
                z10 = false;
            }
            if (bottomAppBar.f19603l0) {
                boolean z12 = bottomAppBar.f19608q0 != a0Var.c();
                bottomAppBar.f19608q0 = a0Var.c();
                z11 = z12;
            }
            if (z10 || z11) {
                AnimatorSet animatorSet = bottomAppBar.f19592a0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = bottomAppBar.f19591W;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                bottomAppBar.H();
                bottomAppBar.G();
            }
            return a0Var;
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i10 = BottomAppBar.f19588u0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.getClass();
            bottomAppBar.f19604m0 = false;
            bottomAppBar.f19592a0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i10 = BottomAppBar.f19588u0;
            BottomAppBar.this.getClass();
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ActionMenuView f19621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f19622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f19623c;

        public e(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f19621a = actionMenuView;
            this.f19622b = i10;
            this.f19623c = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = this.f19622b;
            boolean z10 = this.f19623c;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            ActionMenuView actionMenuView = this.f19621a;
            actionMenuView.setTranslationX(bottomAppBar.C(actionMenuView, i10, z10));
        }
    }

    public static class f extends M0.a {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f19625c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f19626d;

        public class a implements Parcelable.ClassLoaderCreator<f> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new f(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final f createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new f(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i10) {
                return new f[i10];
            }
        }

        public f(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f19625c = parcel.readInt();
            this.f19626d = parcel.readInt() != 0;
        }

        public f(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // M0.a, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f19625c);
            parcel.writeInt(this.f19626d ? 1 : 0);
        }
    }

    public BottomAppBar(@NonNull Context context) {
        this(context, null);
    }

    public BottomAppBar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomAppBarStyle);
    }

    public BottomAppBar(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(H6.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_BottomAppBar), attributeSet, i10);
        g gVar = new g();
        this.f19590V = gVar;
        this.f19604m0 = false;
        this.f19605n0 = true;
        this.f19610s0 = new a();
        this.f19611t0 = new b();
        Context context2 = getContext();
        TypedArray typedArrayD = s.d(context2, attributeSet, p006a6.a.f10553c, i10, R.style.Widget_MaterialComponents_BottomAppBar, new int[0]);
        ColorStateList colorStateListA = p371x6.c.a(context2, typedArrayD, 1);
        if (typedArrayD.hasValue(12)) {
            setNavigationIconTint(typedArrayD.getColor(12, -1));
        }
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(2, 0);
        float dimensionPixelOffset = typedArrayD.getDimensionPixelOffset(7, 0);
        float dimensionPixelOffset2 = typedArrayD.getDimensionPixelOffset(8, 0);
        float dimensionPixelOffset3 = typedArrayD.getDimensionPixelOffset(9, 0);
        this.f19593b0 = typedArrayD.getInt(3, 0);
        this.f19594c0 = typedArrayD.getInt(6, 0);
        this.f19595d0 = typedArrayD.getInt(5, 1);
        this.f19599h0 = typedArrayD.getBoolean(16, true);
        this.f19598g0 = typedArrayD.getInt(11, 0);
        this.f19600i0 = typedArrayD.getBoolean(10, false);
        this.f19601j0 = typedArrayD.getBoolean(13, false);
        this.f19602k0 = typedArrayD.getBoolean(14, false);
        this.f19603l0 = typedArrayD.getBoolean(15, false);
        this.f19597f0 = typedArrayD.getDimensionPixelOffset(4, -1);
        boolean z10 = typedArrayD.getBoolean(0, true);
        typedArrayD.recycle();
        this.f19596e0 = getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        p070e6.e eVar = new p070e6.e(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        j jVar = B6.l.f415m;
        B6.l.b bVar = new B6.l.b();
        bVar.f436i = eVar;
        gVar.setShapeAppearanceModel(bVar.a());
        if (z10) {
            gVar.s(2);
        } else {
            gVar.s(1);
            if (Build.VERSION.SDK_INT >= 28) {
                setOutlineAmbientShadowColor(0);
                setOutlineSpotShadowColor(0);
            }
        }
        gVar.p(Paint.Style.FILL);
        gVar.k(context2);
        setElevation(dimensionPixelSize);
        p334v0.a.C0478a.h(gVar, colorStateListA);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        setBackground(gVar);
        c cVar = new c();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p006a6.a.f10567q, i10, R.style.Widget_MaterialComponents_BottomAppBar);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        typedArrayObtainStyledAttributes.recycle();
        v.b(this, new u(z11, z12, z13, cVar));
    }

    public static void K(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        fVar.f14539d = 17;
        int i10 = bottomAppBar.f19595d0;
        if (i10 == 1) {
            fVar.f14539d = 49;
        }
        if (i10 == 0) {
            fVar.f14539d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f19607p0;
    }

    private int getFabAlignmentAnimationDuration() {
        return i.c(getContext(), R.attr.motionDurationLong2, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return D(this.f19593b0);
    }

    private float getFabTranslationY() {
        if (this.f19595d0 == 1) {
            return -getTopEdgeTreatment().f26750d;
        }
        View viewB = B();
        return viewB != null ? (-((getMeasuredHeight() + getBottomInset()) - viewB.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f19609r0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f19608q0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public p070e6.e getTopEdgeTreatment() {
        return (p070e6.e) this.f19590V.f370a.f394a.f424i;
    }

    public final FloatingActionButton A() {
        View viewB = B();
        if (viewB instanceof FloatingActionButton) {
            return (FloatingActionButton) viewB;
        }
        return null;
    }

    public final View B() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) getParent();
        ArrayList<View> arrayList = coordinatorLayout.f14516b.f33422b.get(this);
        ArrayList<View> arrayList2 = coordinatorLayout.f14518d;
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        for (View view : arrayList2) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    public final int C(@NonNull ActionMenuView actionMenuView, int i10, boolean z10) {
        int dimensionPixelOffset = 0;
        if (this.f19598g0 != 1 && (i10 != 1 || !z10)) {
            return 0;
        }
        boolean zC = v.c(this);
        int measuredWidth = zC ? getMeasuredWidth() : 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if ((childAt.getLayoutParams() instanceof Toolbar.g) && (((Toolbar.g) childAt.getLayoutParams()).f30813a & 8388615) == 8388611) {
                measuredWidth = zC ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zC ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i12 = zC ? this.f19608q0 : -this.f19609r0;
        if (getNavigationIcon() == null) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.m3_bottomappbar_horizontal_padding);
            if (!zC) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
        }
        return measuredWidth - ((right + i12) + dimensionPixelOffset);
    }

    public final float D(int i10) {
        boolean zC = v.c(this);
        if (i10 != 1) {
            return 0.0f;
        }
        View viewB = B();
        int i11 = zC ? this.f19609r0 : this.f19608q0;
        return ((getMeasuredWidth() / 2) - ((this.f19597f0 == -1 || viewB == null) ? this.f19596e0 + i11 : ((viewB.getMeasuredWidth() / 2) + this.f19597f0) + i11)) * (zC ? -1 : 1);
    }

    public final boolean E() {
        FloatingActionButton floatingActionButtonA = A();
        return floatingActionButtonA != null && floatingActionButtonA.j();
    }

    public final void F(int i10, boolean z10) {
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (!isLaidOut()) {
            this.f19604m0 = false;
            return;
        }
        AnimatorSet animatorSet = this.f19592a0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!E()) {
            i10 = 0;
            z10 = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            objectAnimatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
            if (Math.abs(actionMenuView.getTranslationX() - C(actionMenuView, i10, z10)) > 1.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                objectAnimatorOfFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
                objectAnimatorOfFloat2.addListener(new p070e6.c(this, actionMenuView, i10, z10));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                arrayList.add(animatorSet2);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(objectAnimatorOfFloat);
            }
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(arrayList);
        this.f19592a0 = animatorSet3;
        animatorSet3.addListener(new d());
        this.f19592a0.start();
    }

    public final void G() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f19592a0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (E()) {
            J(actionMenuView, this.f19593b0, this.f19605n0, false);
        } else {
            J(actionMenuView, 0, false, false);
        }
    }

    public final void H() {
        getTopEdgeTreatment().f26751e = getFabTranslationX();
        this.f19590V.o((this.f19605n0 && E() && this.f19595d0 == 1) ? 1.0f : 0.0f);
        View viewB = B();
        if (viewB != null) {
            viewB.setTranslationY(getFabTranslationY());
            viewB.setTranslationX(getFabTranslationX());
        }
    }

    public final void I(int i10) {
        float f10 = i10;
        if (f10 != getTopEdgeTreatment().f26749c) {
            getTopEdgeTreatment().f26749c = f10;
            this.f19590V.invalidateSelf();
        }
    }

    public final void J(@NonNull ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        e eVar = new e(actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(eVar);
        } else {
            eVar.run();
        }
    }

    public ColorStateList getBackgroundTint() {
        return this.f19590V.f370a.f398e;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public Behavior getBehavior() {
        if (this.f19606o0 == null) {
            this.f19606o0 = new Behavior();
        }
        return this.f19606o0;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f26750d;
    }

    public int getFabAlignmentMode() {
        return this.f19593b0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f19597f0;
    }

    public int getFabAnchorMode() {
        return this.f19595d0;
    }

    public int getFabAnimationMode() {
        return this.f19594c0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f26748b;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f26747a;
    }

    public boolean getHideOnScroll() {
        return this.f19600i0;
    }

    public int getMenuAlignmentMode() {
        return this.f19598g0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        B6.i.b(this, this.f19590V);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            AnimatorSet animatorSet = this.f19592a0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.f19591W;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            H();
            View viewB = B();
            if (viewB != null) {
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                if (viewB.isLaidOut()) {
                    viewB.post(new m(viewB, 24));
                }
            }
        }
        G();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.f4648a);
        this.f19593b0 = fVar.f19625c;
        this.f19605n0 = fVar.f19626d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @NonNull
    public final Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        fVar.f19625c = this.f19593b0;
        fVar.f19626d = this.f19605n0;
        return fVar;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        p334v0.a.C0478a.h(this.f19590V, colorStateList);
    }

    public void setCradleVerticalOffset(float f10) {
        if (f10 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().c(f10);
            this.f19590V.invalidateSelf();
            H();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        g gVar = this.f19590V;
        gVar.m(f10);
        int iH = gVar.f370a.f408o - gVar.h();
        Behavior behavior = getBehavior();
        behavior.f19571h = iH;
        if (behavior.f19570g == 1) {
            setTranslationY(behavior.f19569f + iH);
        }
    }

    public void setFabAlignmentMode(int i10) {
        this.f19604m0 = true;
        F(i10, this.f19605n0);
        if (this.f19593b0 != i10) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            if (isLaidOut()) {
                AnimatorSet animatorSet = this.f19591W;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                if (this.f19594c0 == 1) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(A(), "translationX", D(i10));
                    objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
                    arrayList.add(objectAnimatorOfFloat);
                } else {
                    FloatingActionButton floatingActionButtonA = A();
                    if (floatingActionButtonA != null && !floatingActionButtonA.i()) {
                        floatingActionButtonA.h(new p070e6.b(this, i10), true);
                    }
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(arrayList);
                animatorSet2.setInterpolator(i.d(getContext(), R.attr.motionEasingEmphasizedInterpolator, p022b6.b.f16263a));
                this.f19591W = animatorSet2;
                animatorSet2.addListener(new p070e6.a(this));
                this.f19591W.start();
            }
        }
        this.f19593b0 = i10;
    }

    public void setFabAlignmentModeEndMargin(int i10) {
        if (this.f19597f0 != i10) {
            this.f19597f0 = i10;
            H();
        }
    }

    public void setFabAnchorMode(int i10) {
        this.f19595d0 = i10;
        H();
        View viewB = B();
        if (viewB != null) {
            K(this, viewB);
            viewB.requestLayout();
            this.f19590V.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i10) {
        this.f19594c0 = i10;
    }

    public void setFabCornerSize(float f10) {
        if (f10 != getTopEdgeTreatment().f26752f) {
            getTopEdgeTreatment().f26752f = f10;
            this.f19590V.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f10) {
        if (f10 != getFabCradleMargin()) {
            getTopEdgeTreatment().f26748b = f10;
            this.f19590V.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f10) {
        if (f10 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().f26747a = f10;
            this.f19590V.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.f19600i0 = z10;
    }

    public void setMenuAlignmentMode(int i10) {
        if (this.f19598g0 != i10) {
            this.f19598g0 = i10;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                J(actionMenuView, this.f19593b0, E(), false);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f19589U != null) {
            drawable = drawable.mutate();
            p334v0.a.C0478a.g(drawable, this.f19589U.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i10) {
        this.f19589U = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
