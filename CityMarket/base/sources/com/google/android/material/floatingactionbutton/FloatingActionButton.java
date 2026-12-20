package com.google.android.material.floatingactionbutton;

import B6.q;
import E0.L;
import E0.V;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.citymarket.nuevaapp.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p022b6.l;
import p253q.C3165j;
import p253q.C3171p;
import p308t6.s;
import p308t6.v;
import p308t6.x;

/* JADX INFO: loaded from: classes.dex */
public class FloatingActionButton extends x implements p276r6.a, q, CoordinatorLayout.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f20035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f20036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f20037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f20038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f20039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f20042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f20043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f20044k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f20045l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f20046m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    public final C3171p f20047n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final p276r6.b f20048o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p292s6.f f20049p;

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f20050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f20051b;

        public BaseBehavior() {
            this.f20051b = true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p006a6.a.f10564n);
            this.f20051b = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean e(@NonNull View view, @NonNull Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            int left = floatingActionButton.getLeft();
            Rect rect2 = floatingActionButton.f20045l;
            rect.set(left + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void g(@NonNull CoordinatorLayout.f fVar) {
            if (fVar.f14543h == 0) {
                fVar.f14543h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(CoordinatorLayout coordinatorLayout, @NonNull View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                w(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f14536a instanceof BottomSheetBehavior : false) {
                    x(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList arrayListE = coordinatorLayout.e(floatingActionButton);
            int size = arrayListE.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                View view2 = (View) arrayListE.get(i12);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f14536a instanceof BottomSheetBehavior : false) && x(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (w(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.r(i10, floatingActionButton);
            Rect rect = floatingActionButton.f20045l;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) floatingActionButton.getLayoutParams();
                int i13 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) fVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) fVar).leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) {
                    i11 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) fVar).topMargin) {
                    i11 = -rect.top;
                }
                if (i11 != 0) {
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    floatingActionButton.offsetTopAndBottom(i11);
                }
                if (i13 != 0) {
                    WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                    floatingActionButton.offsetLeftAndRight(i13);
                }
            }
            return true;
        }

        public final boolean w(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull FloatingActionButton floatingActionButton) {
            if (!(this.f20051b && ((CoordinatorLayout.f) floatingActionButton.getLayoutParams()).f14541f == appBarLayout.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (this.f20050a == null) {
                this.f20050a = new Rect();
            }
            Rect rect = this.f20050a;
            p308t6.e.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.h(null, false);
            } else {
                floatingActionButton.m(null, false);
            }
            return true;
        }

        public final boolean x(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            if (!(this.f20051b && ((CoordinatorLayout.f) floatingActionButton.getLayoutParams()).f14541f == view.getId() && floatingActionButton.getUserSetVisibility() == 0)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.h(null, false);
            } else {
                floatingActionButton.m(null, false);
            }
            return true;
        }
    }

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static abstract class a {
        public void a(FloatingActionButton floatingActionButton) {
        }

        public void b() {
        }
    }

    public class b implements A6.b {
        public b() {
        }
    }

    public class c<T extends FloatingActionButton> implements h.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final l<T> f20053a;

        public c(l<T> lVar) {
            this.f20053a = lVar;
        }

        @Override // com.google.android.material.floatingactionbutton.h.f
        public final void a() {
            BottomAppBar.b bVar = (BottomAppBar.b) this.f20053a;
            bVar.getClass();
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.f19595d0 != 1) {
                return;
            }
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            float translationX = floatingActionButton.getTranslationX();
            float f10 = bottomAppBar.getTopEdgeTreatment().f26751e;
            B6.g gVar = bottomAppBar.f19590V;
            if (f10 != translationX) {
                bottomAppBar.getTopEdgeTreatment().f26751e = translationX;
                gVar.invalidateSelf();
            }
            float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (bottomAppBar.getTopEdgeTreatment().f26750d != fMax) {
                bottomAppBar.getTopEdgeTreatment().c(fMax);
                gVar.invalidateSelf();
            }
            gVar.o(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.h.f
        public final void b() {
            BottomAppBar.b bVar = (BottomAppBar.b) this.f20053a;
            bVar.getClass();
            BottomAppBar bottomAppBar = BottomAppBar.this;
            B6.g gVar = bottomAppBar.f19590V;
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            gVar.o((floatingActionButton.getVisibility() == 0 && bottomAppBar.f19595d0 == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof c) && ((c) obj).f20053a.equals(this.f20053a);
        }

        public final int hashCode() {
            return this.f20053a.hashCode();
        }
    }

    public FloatingActionButton(@NonNull Context context) {
        this(context, null);
    }

    public FloatingActionButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingActionButtonStyle);
    }

    public FloatingActionButton(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(H6.a.a(context, attributeSet, i10, R.style.Widget_Design_FloatingActionButton), attributeSet, i10);
        this.f20045l = new Rect();
        this.f20046m = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayD = s.d(context2, attributeSet, p006a6.a.f10563m, i10, R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.f20035b = p371x6.c.a(context2, typedArrayD, 1);
        this.f20036c = v.d(typedArrayD.getInt(2, -1), null);
        this.f20039f = p371x6.c.a(context2, typedArrayD, 12);
        this.f20040g = typedArrayD.getInt(7, -1);
        this.f20041h = typedArrayD.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(3, 0);
        float dimension = typedArrayD.getDimension(4, 0.0f);
        float dimension2 = typedArrayD.getDimension(9, 0.0f);
        float dimension3 = typedArrayD.getDimension(11, 0.0f);
        this.f20044k = typedArrayD.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayD.getDimensionPixelSize(10, 0));
        p022b6.i iVarA = p022b6.i.a(context2, typedArrayD, 15);
        p022b6.i iVarA2 = p022b6.i.a(context2, typedArrayD, 8);
        B6.l lVarA = B6.l.c(context2, attributeSet, i10, R.style.Widget_Design_FloatingActionButton, B6.l.f415m).a();
        boolean z10 = typedArrayD.getBoolean(5, false);
        setEnabled(typedArrayD.getBoolean(0, true));
        typedArrayD.recycle();
        C3171p c3171p = new C3171p(this);
        this.f20047n = c3171p;
        c3171p.b(attributeSet, i10);
        this.f20048o = new p276r6.b(this);
        getImpl().o(lVarA);
        getImpl().h(this.f20035b, this.f20036c, this.f20039f, dimensionPixelSize);
        getImpl().f20095k = dimensionPixelSize2;
        h impl = getImpl();
        if (impl.f20092h != dimension) {
            impl.f20092h = dimension;
            impl.l(dimension, impl.f20093i, impl.f20094j);
        }
        h impl2 = getImpl();
        if (impl2.f20093i != dimension2) {
            impl2.f20093i = dimension2;
            impl2.l(impl2.f20092h, dimension2, impl2.f20094j);
        }
        h impl3 = getImpl();
        if (impl3.f20094j != dimension3) {
            impl3.f20094j = dimension3;
            impl3.l(impl3.f20092h, impl3.f20093i, dimension3);
        }
        getImpl().f20098n = iVarA;
        getImpl().f20099o = iVarA2;
        getImpl().f20090f = z10;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private h getImpl() {
        if (this.f20049p == null) {
            this.f20049p = new p292s6.f(this, new b());
        }
        return this.f20049p;
    }

    @Override // p276r6.a
    public final boolean a() {
        return this.f20048o.f35659b;
    }

    public final void d(@NonNull AnimatorListenerAdapter animatorListenerAdapter) {
        h impl = getImpl();
        if (impl.f20105u == null) {
            impl.f20105u = new ArrayList<>();
        }
        impl.f20105u.add(animatorListenerAdapter);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().k(getDrawableState());
    }

    public final void e(@NonNull p070e6.d dVar) {
        h impl = getImpl();
        if (impl.f20104t == null) {
            impl.f20104t = new ArrayList<>();
        }
        impl.f20104t.add(dVar);
    }

    public final void f(@NonNull BottomAppBar.b bVar) {
        h impl = getImpl();
        c cVar = new c(bVar);
        if (impl.f20106v == null) {
            impl.f20106v = new ArrayList<>();
        }
        impl.f20106v.add(cVar);
    }

    public final int g(int i10) {
        int i11 = this.f20041h;
        if (i11 != 0) {
            return i11;
        }
        Resources resources = getResources();
        if (i10 != -1) {
            return i10 != 1 ? resources.getDimensionPixelSize(R.dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? g(1) : g(0);
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f20035b;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f20036c;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().f();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f20093i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f20094j;
    }

    public Drawable getContentBackground() {
        return getImpl().f20089e;
    }

    public int getCustomSize() {
        return this.f20041h;
    }

    public int getExpandedComponentIdHint() {
        return this.f20048o.f35660c;
    }

    public p022b6.i getHideMotionSpec() {
        return getImpl().f20099o;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f20039f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f20039f;
    }

    @NonNull
    public B6.l getShapeAppearanceModel() {
        B6.l lVar = getImpl().f20085a;
        lVar.getClass();
        return lVar;
    }

    public p022b6.i getShowMotionSpec() {
        return getImpl().f20098n;
    }

    public int getSize() {
        return this.f20040g;
    }

    public int getSizeDimension() {
        return g(this.f20040g);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f20037d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f20038e;
    }

    public boolean getUseCompatPadding() {
        return this.f20044k;
    }

    public final void h(p070e6.b bVar, boolean z10) {
        h impl = getImpl();
        e eVar = bVar == null ? null : new e(this, bVar);
        if (impl.f20107w.getVisibility() == 0) {
            if (impl.f20103s == 1) {
                return;
            }
        } else if (impl.f20103s != 2) {
            return;
        }
        Animator animator = impl.f20097m;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        FloatingActionButton floatingActionButton = impl.f20107w;
        if (!floatingActionButton.isLaidOut() || floatingActionButton.isInEditMode()) {
            floatingActionButton.b(z10 ? 8 : 4, z10);
            if (eVar != null) {
                eVar.f20062a.a(eVar.f20063b);
                return;
            }
            return;
        }
        p022b6.i iVar = impl.f20099o;
        AnimatorSet animatorSetB = iVar != null ? impl.b(iVar, 0.0f, 0.0f, 0.0f) : impl.c(0.0f, 0.4f, 0.4f, h.f20074G, h.f20075H);
        animatorSetB.addListener(new f(impl, z10, eVar));
        ArrayList<Animator.AnimatorListener> arrayList = impl.f20105u;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetB.addListener(it.next());
            }
        }
        animatorSetB.start();
    }

    public final boolean i() {
        h impl = getImpl();
        if (impl.f20107w.getVisibility() == 0) {
            if (impl.f20103s != 1) {
                return false;
            }
        } else if (impl.f20103s == 2) {
            return false;
        }
        return true;
    }

    public final boolean j() {
        h impl = getImpl();
        if (impl.f20107w.getVisibility() != 0) {
            if (impl.f20103s != 2) {
                return false;
            }
        } else if (impl.f20103s == 1) {
            return false;
        }
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().i();
    }

    public final void k(@NonNull Rect rect) {
        int i10 = rect.left;
        Rect rect2 = this.f20045l;
        rect.left = i10 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public final void l() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f20037d;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f20038e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C3165j.c(colorForState, mode));
    }

    public final void m(e6.b.a aVar, boolean z10) {
        h impl = getImpl();
        e eVar = aVar == null ? null : new e(this, aVar);
        if (impl.f20107w.getVisibility() != 0) {
            if (impl.f20103s == 2) {
                return;
            }
        } else if (impl.f20103s != 1) {
            return;
        }
        Animator animator = impl.f20097m;
        if (animator != null) {
            animator.cancel();
        }
        boolean z11 = impl.f20098n == null;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        FloatingActionButton floatingActionButton = impl.f20107w;
        boolean z12 = floatingActionButton.isLaidOut() && !floatingActionButton.isInEditMode();
        Matrix matrix = impl.f20083B;
        if (!z12) {
            floatingActionButton.b(0, z10);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.f20101q = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton.setImageMatrix(matrix);
            if (eVar != null) {
                eVar.f20062a.b();
                return;
            }
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(0.0f);
            floatingActionButton.setScaleY(z11 ? 0.4f : 0.0f);
            floatingActionButton.setScaleX(z11 ? 0.4f : 0.0f);
            float f10 = z11 ? 0.4f : 0.0f;
            impl.f20101q = f10;
            impl.a(f10, matrix);
            floatingActionButton.setImageMatrix(matrix);
        }
        p022b6.i iVar = impl.f20098n;
        AnimatorSet animatorSetB = iVar != null ? impl.b(iVar, 1.0f, 1.0f, 1.0f) : impl.c(1.0f, 1.0f, 1.0f, h.f20072E, h.f20073F);
        animatorSetB.addListener(new g(impl, z10, eVar));
        ArrayList<Animator.AnimatorListener> arrayList = impl.f20104t;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                animatorSetB.addListener(it.next());
            }
        }
        animatorSetB.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h impl = getImpl();
        B6.g gVar = impl.f20086b;
        FloatingActionButton floatingActionButton = impl.f20107w;
        if (gVar != null) {
            B6.i.b(floatingActionButton, gVar);
        }
        if (impl instanceof p292s6.f) {
            return;
        }
        ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
        if (impl.f20084C == null) {
            impl.f20084C = new p292s6.e(impl);
        }
        viewTreeObserver.addOnPreDrawListener(impl.f20084C);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f20107w.getViewTreeObserver();
        p292s6.e eVar = impl.f20084C;
        if (eVar != null) {
            viewTreeObserver.removeOnPreDrawListener(eVar);
            impl.f20084C = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int sizeDimension = getSizeDimension();
        this.f20042i = (sizeDimension - this.f20043j) / 2;
        getImpl().r();
        int iMin = Math.min(View.resolveSize(sizeDimension, i10), View.resolveSize(sizeDimension, i11));
        Rect rect = this.f20045l;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof E6.a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        E6.a aVar = (E6.a) parcelable;
        super.onRestoreInstanceState(aVar.f4648a);
        Bundle bundle = aVar.f1669c.get("expandableWidgetHelper");
        bundle.getClass();
        p276r6.b bVar = this.f20048o;
        bVar.getClass();
        bVar.f35659b = bundle.getBoolean("expanded", false);
        bVar.f35660c = bundle.getInt("expandedComponentIdHint", 0);
        if (bVar.f35659b) {
            View view = bVar.f35658a;
            ViewParent parent = view.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).c(view);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        E6.a aVar = new E6.a(parcelableOnSaveInstanceState);
        p080f0.h<String, Bundle> hVar = aVar.f1669c;
        p276r6.b bVar = this.f20048o;
        bVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", bVar.f35659b);
        bundle.putInt("expandedComponentIdHint", bVar.f35660c);
        hVar.put("expandableWidgetHelper", bundle);
        return aVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.f20046m;
            rect.set(0, 0, measuredWidth, measuredHeight);
            k(rect);
            p292s6.f fVar = this.f20049p;
            int i10 = -(fVar.f20090f ? Math.max((fVar.f20095k - fVar.f20107w.getSizeDimension()) / 2, 0) : 0);
            rect.inset(i10, i10);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f20035b != colorStateList) {
            this.f20035b = colorStateList;
            h impl = getImpl();
            B6.g gVar = impl.f20086b;
            if (gVar != null) {
                gVar.setTintList(colorStateList);
            }
            p292s6.c cVar = impl.f20088d;
            if (cVar != null) {
                if (colorStateList != null) {
                    cVar.f35810m = colorStateList.getColorForState(cVar.getState(), cVar.f35810m);
                }
                cVar.f35813p = colorStateList;
                cVar.f35811n = true;
                cVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f20036c != mode) {
            this.f20036c = mode;
            B6.g gVar = getImpl().f20086b;
            if (gVar != null) {
                gVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f10) {
        h impl = getImpl();
        if (impl.f20092h != f10) {
            impl.f20092h = f10;
            impl.l(f10, impl.f20093i, impl.f20094j);
        }
    }

    public void setCompatElevationResource(int i10) {
        setCompatElevation(getResources().getDimension(i10));
    }

    public void setCompatHoveredFocusedTranslationZ(float f10) {
        h impl = getImpl();
        if (impl.f20093i != f10) {
            impl.f20093i = f10;
            impl.l(impl.f20092h, f10, impl.f20094j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i10) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i10));
    }

    public void setCompatPressedTranslationZ(float f10) {
        h impl = getImpl();
        if (impl.f20094j != f10) {
            impl.f20094j = f10;
            impl.l(impl.f20092h, impl.f20093i, f10);
        }
    }

    public void setCompatPressedTranslationZResource(int i10) {
        setCompatPressedTranslationZ(getResources().getDimension(i10));
    }

    public void setCustomSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i10 != this.f20041h) {
            this.f20041h = i10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        B6.g gVar = getImpl().f20086b;
        if (gVar != null) {
            gVar.m(f10);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        if (z10 != getImpl().f20090f) {
            getImpl().f20090f = z10;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i10) {
        this.f20048o.f35660c = i10;
    }

    public void setHideMotionSpec(p022b6.i iVar) {
        getImpl().f20099o = iVar;
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(p022b6.i.b(getContext(), i10));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            h impl = getImpl();
            float f10 = impl.f20101q;
            impl.f20101q = f10;
            Matrix matrix = impl.f20083B;
            impl.a(f10, matrix);
            impl.f20107w.setImageMatrix(matrix);
            if (this.f20037d != null) {
                l();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f20047n.c(i10);
        l();
    }

    public void setMaxImageSize(int i10) {
        this.f20043j = i10;
        h impl = getImpl();
        if (impl.f20102r != i10) {
            impl.f20102r = i10;
            float f10 = impl.f20101q;
            impl.f20101q = f10;
            Matrix matrix = impl.f20083B;
            impl.a(f10, matrix);
            impl.f20107w.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(int i10) {
        setRippleColor(ColorStateList.valueOf(i10));
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f20039f != colorStateList) {
            this.f20039f = colorStateList;
            getImpl().n(this.f20039f);
        }
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        super.setScaleX(f10);
        ArrayList<h.f> arrayList = getImpl().f20106v;
        if (arrayList != null) {
            Iterator<h.f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        super.setScaleY(f10);
        ArrayList<h.f> arrayList = getImpl().f20106v;
        if (arrayList != null) {
            Iterator<h.f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public void setShadowPaddingEnabled(boolean z10) {
        h impl = getImpl();
        impl.f20091g = z10;
        impl.r();
    }

    @Override // B6.q
    public void setShapeAppearanceModel(@NonNull B6.l lVar) {
        getImpl().o(lVar);
    }

    public void setShowMotionSpec(p022b6.i iVar) {
        getImpl().f20098n = iVar;
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(p022b6.i.b(getContext(), i10));
    }

    public void setSize(int i10) {
        this.f20041h = 0;
        if (i10 != this.f20040g) {
            this.f20040g = i10;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f20037d != colorStateList) {
            this.f20037d = colorStateList;
            l();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f20038e != mode) {
            this.f20038e = mode;
            l();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        super.setTranslationX(f10);
        getImpl().m();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        super.setTranslationY(f10);
        getImpl().m();
    }

    @Override // android.view.View
    public void setTranslationZ(float f10) {
        super.setTranslationZ(f10);
        getImpl().m();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f20044k != z10) {
            this.f20044k = z10;
            getImpl().j();
        }
    }

    @Override // p308t6.x, android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }
}
