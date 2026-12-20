package com.google.android.material.floatingactionbutton;

import B6.l;
import E0.L;
import E0.V;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.citymarket.nuevaapp.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p308t6.s;

/* JADX INFO: loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final b f20006F = new b(Float.class, "width");

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final c f20007G = new c(Float.class, "height");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final d f20008H = new d(Float.class, "paddingStart");

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final e f20009I = new e(Float.class, "paddingEnd");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f20010A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f20011B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    @NonNull
    public ColorStateList f20012C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f20013D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f20014E;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f20015q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final f f20016r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final f f20017s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final i f20018t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final g f20019u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f20020v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f20021w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f20022x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final ExtendedFloatingActionButtonBehavior f20023y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f20024z;

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f20025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f20026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f20027c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f20026b = false;
            this.f20027c = true;
        }

        public ExtendedFloatingActionButtonBehavior(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p006a6.a.f10562l);
            this.f20026b = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.f20027c = typedArrayObtainStyledAttributes.getBoolean(1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final /* bridge */ /* synthetic */ boolean e(@NonNull View view, @NonNull Rect rect) {
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void g(@NonNull CoordinatorLayout.f fVar) {
            if (fVar.f14543h == 0) {
                fVar.f14543h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(CoordinatorLayout coordinatorLayout, @NonNull View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                w(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f14536a instanceof BottomSheetBehavior : false) {
                    x(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            ArrayList arrayListE = coordinatorLayout.e(extendedFloatingActionButton);
            int size = arrayListE.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view2 = (View) arrayListE.get(i11);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.f ? ((CoordinatorLayout.f) layoutParams).f14536a instanceof BottomSheetBehavior : false) && x(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (w(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.r(i10, extendedFloatingActionButton);
            return true;
        }

        public final boolean w(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams();
            if ((!this.f20026b && !this.f20027c) || fVar.f14541f != appBarLayout.getId()) {
                return false;
            }
            if (this.f20025a == null) {
                this.f20025a = new Rect();
            }
            Rect rect = this.f20025a;
            p308t6.e.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                ExtendedFloatingActionButton.f(extendedFloatingActionButton, this.f20027c ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.f(extendedFloatingActionButton, this.f20027c ? 3 : 0);
            }
            return true;
        }

        public final boolean x(@NonNull View view, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams();
            if ((!this.f20026b && !this.f20027c) || fVar.f14541f != view.getId()) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                ExtendedFloatingActionButton.f(extendedFloatingActionButton, this.f20027c ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.f(extendedFloatingActionButton, this.f20027c ? 3 : 0);
            }
            return true;
        }
    }

    public class a implements j {
        public a() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.j
        public final int a() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.j
        public final ViewGroup.LayoutParams b() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            return new ViewGroup.LayoutParams(extendedFloatingActionButton.getCollapsedSize(), extendedFloatingActionButton.getCollapsedSize());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.j
        public final int c() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.j
        public final int getHeight() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.j
        public final int getWidth() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }
    }

    public class b extends Property<View, Float> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        public final Float get(@NonNull View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        public final void set(@NonNull View view, @NonNull Float f10) {
            View view2 = view;
            view2.getLayoutParams().width = f10.intValue();
            view2.requestLayout();
        }
    }

    public class c extends Property<View, Float> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        public final Float get(@NonNull View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        public final void set(@NonNull View view, @NonNull Float f10) {
            View view2 = view;
            view2.getLayoutParams().height = f10.intValue();
            view2.requestLayout();
        }
    }

    public class d extends Property<View, Float> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        public final Float get(@NonNull View view) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            return Float.valueOf(view.getPaddingStart());
        }

        @Override // android.util.Property
        public final void set(@NonNull View view, @NonNull Float f10) {
            View view2 = view;
            int iIntValue = f10.intValue();
            int paddingTop = view2.getPaddingTop();
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            view2.setPaddingRelative(iIntValue, paddingTop, view2.getPaddingEnd(), view2.getPaddingBottom());
        }
    }

    public class e extends Property<View, Float> {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        public final Float get(@NonNull View view) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            return Float.valueOf(view.getPaddingEnd());
        }

        @Override // android.util.Property
        public final void set(@NonNull View view, @NonNull Float f10) {
            View view2 = view;
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            view2.setPaddingRelative(view2.getPaddingStart(), view2.getPaddingTop(), f10.intValue(), view2.getPaddingBottom());
        }
    }

    public class f extends p292s6.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final j f20029g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f20030h;

        public f(p292s6.a aVar, j jVar, boolean z10) {
            super(ExtendedFloatingActionButton.this, aVar);
            this.f20029g = jVar;
            this.f20030h = z10;
        }

        @Override // p292s6.b, com.google.android.material.floatingactionbutton.i
        public final void b() {
            super.b();
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f20010A = false;
            extendedFloatingActionButton.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            j jVar = this.f20029g;
            layoutParams.width = jVar.b().width;
            layoutParams.height = jVar.b().height;
        }

        @Override // com.google.android.material.floatingactionbutton.i
        public final int c() {
            return this.f20030h ? R.animator.mtrl_extended_fab_change_size_expand_motion_spec : R.animator.mtrl_extended_fab_change_size_collapse_motion_spec;
        }

        @Override // com.google.android.material.floatingactionbutton.i
        public final void d() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            boolean z10 = this.f20030h;
            extendedFloatingActionButton.f20024z = z10;
            ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (!z10) {
                extendedFloatingActionButton.f20013D = layoutParams.width;
                extendedFloatingActionButton.f20014E = layoutParams.height;
            }
            j jVar = this.f20029g;
            layoutParams.width = jVar.b().width;
            layoutParams.height = jVar.b().height;
            int iC = jVar.c();
            int paddingTop = extendedFloatingActionButton.getPaddingTop();
            int iA = jVar.a();
            int paddingBottom = extendedFloatingActionButton.getPaddingBottom();
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            extendedFloatingActionButton.setPaddingRelative(iC, paddingTop, iA, paddingBottom);
            extendedFloatingActionButton.requestLayout();
        }

        @Override // com.google.android.material.floatingactionbutton.i
        public final boolean e() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            return this.f20030h == extendedFloatingActionButton.f20024z || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(extendedFloatingActionButton.getText());
        }

        @Override // p292s6.b, com.google.android.material.floatingactionbutton.i
        @NonNull
        public final AnimatorSet f() {
            p022b6.i iVar = this.f35796f;
            if (iVar == null) {
                if (this.f35795e == null) {
                    this.f35795e = p022b6.i.b(this.f35791a, c());
                }
                iVar = this.f35795e;
                iVar.getClass();
            }
            boolean zG = iVar.g("width");
            j jVar = this.f20029g;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            if (zG) {
                PropertyValuesHolder[] propertyValuesHolderArrE = iVar.e("width");
                propertyValuesHolderArrE[0].setFloatValues(extendedFloatingActionButton.getWidth(), jVar.getWidth());
                iVar.h("width", propertyValuesHolderArrE);
            }
            if (iVar.g("height")) {
                PropertyValuesHolder[] propertyValuesHolderArrE2 = iVar.e("height");
                propertyValuesHolderArrE2[0].setFloatValues(extendedFloatingActionButton.getHeight(), jVar.getHeight());
                iVar.h("height", propertyValuesHolderArrE2);
            }
            if (iVar.g("paddingStart")) {
                PropertyValuesHolder[] propertyValuesHolderArrE3 = iVar.e("paddingStart");
                PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArrE3[0];
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                propertyValuesHolder.setFloatValues(extendedFloatingActionButton.getPaddingStart(), jVar.c());
                iVar.h("paddingStart", propertyValuesHolderArrE3);
            }
            if (iVar.g("paddingEnd")) {
                PropertyValuesHolder[] propertyValuesHolderArrE4 = iVar.e("paddingEnd");
                PropertyValuesHolder propertyValuesHolder2 = propertyValuesHolderArrE4[0];
                WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                propertyValuesHolder2.setFloatValues(extendedFloatingActionButton.getPaddingEnd(), jVar.a());
                iVar.h("paddingEnd", propertyValuesHolderArrE4);
            }
            if (iVar.g("labelOpacity")) {
                PropertyValuesHolder[] propertyValuesHolderArrE5 = iVar.e("labelOpacity");
                boolean z10 = this.f20030h;
                propertyValuesHolderArrE5[0].setFloatValues(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
                iVar.h("labelOpacity", propertyValuesHolderArrE5);
            }
            return g(iVar);
        }

        @Override // p292s6.b, com.google.android.material.floatingactionbutton.i
        public final void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f20024z = this.f20030h;
            extendedFloatingActionButton.f20010A = true;
            extendedFloatingActionButton.setHorizontallyScrolling(true);
        }
    }

    public class g extends p292s6.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f20032g;

        public g(p292s6.a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // p292s6.b, com.google.android.material.floatingactionbutton.i
        public final void a() {
            super.a();
            this.f20032g = true;
        }

        @Override // p292s6.b, com.google.android.material.floatingactionbutton.i
        public final void b() {
            super.b();
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.f20015q = 0;
            if (this.f20032g) {
                return;
            }
            extendedFloatingActionButton.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.i
        public final int c() {
            return R.animator.mtrl_extended_fab_hide_motion_spec;
        }

        @Override // com.google.android.material.floatingactionbutton.i
        public final void d() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.i
        public final boolean e() {
            b bVar = ExtendedFloatingActionButton.f20006F;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            if (extendedFloatingActionButton.getVisibility() == 0) {
                if (extendedFloatingActionButton.f20015q != 1) {
                    return false;
                }
            } else if (extendedFloatingActionButton.f20015q == 2) {
                return false;
            }
            return true;
        }

        @Override // p292s6.b, com.google.android.material.floatingactionbutton.i
        public final void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f20032g = false;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.f20015q = 1;
        }
    }

    public static abstract class h {
    }

    public class i extends p292s6.b {
        public i(p292s6.a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // p292s6.b, com.google.android.material.floatingactionbutton.i
        public final void b() {
            super.b();
            ExtendedFloatingActionButton.this.f20015q = 0;
        }

        @Override // com.google.android.material.floatingactionbutton.i
        public final int c() {
            return R.animator.mtrl_extended_fab_show_motion_spec;
        }

        @Override // com.google.android.material.floatingactionbutton.i
        public final void d() {
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.setAlpha(1.0f);
            extendedFloatingActionButton.setScaleY(1.0f);
            extendedFloatingActionButton.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.i
        public final boolean e() {
            b bVar = ExtendedFloatingActionButton.f20006F;
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            if (extendedFloatingActionButton.getVisibility() != 0) {
                if (extendedFloatingActionButton.f20015q != 2) {
                    return false;
                }
            } else if (extendedFloatingActionButton.f20015q == 1) {
                return false;
            }
            return true;
        }

        @Override // p292s6.b, com.google.android.material.floatingactionbutton.i
        public final void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
            extendedFloatingActionButton.setVisibility(0);
            extendedFloatingActionButton.f20015q = 2;
        }
    }

    public interface j {
        int a();

        ViewGroup.LayoutParams b();

        int c();

        int getHeight();

        int getWidth();
    }

    public ExtendedFloatingActionButton(@NonNull Context context) {
        this(context, null);
    }

    public ExtendedFloatingActionButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.extendedFloatingActionButtonStyle);
    }

    public ExtendedFloatingActionButton(@NonNull Context context, AttributeSet attributeSet, int i10) {
        boolean z10;
        j jVar;
        super(H6.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon), attributeSet, i10);
        this.f20015q = 0;
        p292s6.a aVar = new p292s6.a();
        i iVar = new i(aVar);
        this.f20018t = iVar;
        g gVar = new g(aVar);
        this.f20019u = gVar;
        this.f20024z = true;
        this.f20010A = false;
        this.f20011B = false;
        Context context2 = getContext();
        this.f20023y = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayD = s.d(context2, attributeSet, p006a6.a.f10561k, i10, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, new int[0]);
        p022b6.i iVarA = p022b6.i.a(context2, typedArrayD, 5);
        p022b6.i iVarA2 = p022b6.i.a(context2, typedArrayD, 4);
        p022b6.i iVarA3 = p022b6.i.a(context2, typedArrayD, 2);
        p022b6.i iVarA4 = p022b6.i.a(context2, typedArrayD, 6);
        this.f20020v = typedArrayD.getDimensionPixelSize(0, -1);
        int i11 = typedArrayD.getInt(3, 1);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        this.f20021w = getPaddingStart();
        this.f20022x = getPaddingEnd();
        p292s6.a aVar2 = new p292s6.a();
        com.google.android.material.floatingactionbutton.a aVar3 = new com.google.android.material.floatingactionbutton.a(this);
        com.google.android.material.floatingactionbutton.b bVar = new com.google.android.material.floatingactionbutton.b(this, aVar3);
        com.google.android.material.floatingactionbutton.c cVar = new com.google.android.material.floatingactionbutton.c(this, bVar, aVar3);
        if (i11 != 1) {
            jVar = i11 != 2 ? cVar : bVar;
            z10 = true;
        } else {
            z10 = true;
            jVar = aVar3;
        }
        f fVar = new f(aVar2, jVar, z10);
        this.f20017s = fVar;
        f fVar2 = new f(aVar2, new a(), false);
        this.f20016r = fVar2;
        iVar.f35796f = iVarA;
        gVar.f35796f = iVarA2;
        fVar.f35796f = iVarA3;
        fVar2.f35796f = iVarA4;
        typedArrayD.recycle();
        setShapeAppearanceModel(l.c(context2, attributeSet, i10, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, l.f415m).a());
        this.f20012C = getTextColors();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0046  */
    /* JADX WARN: Code duplicated, block: B:31:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x004e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0054  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[LOOP:0: B:37:0x0080->B:39:0x0086, LOOP_END] */
    public static void f(ExtendedFloatingActionButton extendedFloatingActionButton, int i10) {
        p292s6.b bVar;
        AnimatorSet animatorSetF;
        Iterator<Animator.AnimatorListener> it;
        ViewGroup.LayoutParams layoutParams;
        if (i10 == 0) {
            bVar = extendedFloatingActionButton.f20018t;
        } else if (i10 == 1) {
            bVar = extendedFloatingActionButton.f20019u;
        } else if (i10 == 2) {
            bVar = extendedFloatingActionButton.f20016r;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException(Dc.a.k(i10, "Unknown strategy type: "));
            }
            bVar = extendedFloatingActionButton.f20017s;
        }
        if (bVar.e()) {
            return;
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (extendedFloatingActionButton.isLaidOut()) {
            if (!extendedFloatingActionButton.isInEditMode()) {
                if (i10 == 2) {
                    layoutParams = extendedFloatingActionButton.getLayoutParams();
                    if (layoutParams != null) {
                        extendedFloatingActionButton.f20013D = layoutParams.width;
                        extendedFloatingActionButton.f20014E = layoutParams.height;
                    } else {
                        extendedFloatingActionButton.f20013D = extendedFloatingActionButton.getWidth();
                        extendedFloatingActionButton.f20014E = extendedFloatingActionButton.getHeight();
                    }
                }
                extendedFloatingActionButton.measure(0, 0);
                animatorSetF = bVar.f();
                animatorSetF.addListener(new com.google.android.material.floatingactionbutton.d(extendedFloatingActionButton, bVar, null));
                it = bVar.f35793c.iterator();
                while (it.hasNext()) {
                    animatorSetF.addListener(it.next());
                }
                animatorSetF.start();
                return;
            }
        } else if (extendedFloatingActionButton.getVisibility() != 0) {
            if (extendedFloatingActionButton.f20011B) {
                if (!extendedFloatingActionButton.isInEditMode()) {
                    if (i10 == 2) {
                        layoutParams = extendedFloatingActionButton.getLayoutParams();
                        if (layoutParams != null) {
                            extendedFloatingActionButton.f20013D = layoutParams.width;
                            extendedFloatingActionButton.f20014E = layoutParams.height;
                        } else {
                            extendedFloatingActionButton.f20013D = extendedFloatingActionButton.getWidth();
                            extendedFloatingActionButton.f20014E = extendedFloatingActionButton.getHeight();
                        }
                    }
                    extendedFloatingActionButton.measure(0, 0);
                    animatorSetF = bVar.f();
                    animatorSetF.addListener(new com.google.android.material.floatingactionbutton.d(extendedFloatingActionButton, bVar, null));
                    it = bVar.f35793c.iterator();
                    while (it.hasNext()) {
                        animatorSetF.addListener(it.next());
                    }
                    animatorSetF.start();
                    return;
                }
            }
        } else if (extendedFloatingActionButton.f20011B) {
            if (!extendedFloatingActionButton.isInEditMode()) {
                if (i10 == 2) {
                    layoutParams = extendedFloatingActionButton.getLayoutParams();
                    if (layoutParams != null) {
                        extendedFloatingActionButton.f20013D = layoutParams.width;
                        extendedFloatingActionButton.f20014E = layoutParams.height;
                    } else {
                        extendedFloatingActionButton.f20013D = extendedFloatingActionButton.getWidth();
                        extendedFloatingActionButton.f20014E = extendedFloatingActionButton.getHeight();
                    }
                }
                extendedFloatingActionButton.measure(0, 0);
                animatorSetF = bVar.f();
                animatorSetF.addListener(new com.google.android.material.floatingactionbutton.d(extendedFloatingActionButton, bVar, null));
                it = bVar.f35793c.iterator();
                while (it.hasNext()) {
                    animatorSetF.addListener(it.next());
                }
                animatorSetF.start();
                return;
            }
        }
        bVar.d();
    }

    public final void g(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.c<ExtendedFloatingActionButton> getBehavior() {
        return this.f20023y;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i10 = this.f20020v;
        if (i10 >= 0) {
            return i10;
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        return (Math.min(getPaddingStart(), getPaddingEnd()) * 2) + getIconSize();
    }

    public p022b6.i getExtendMotionSpec() {
        return this.f20017s.f35796f;
    }

    public p022b6.i getHideMotionSpec() {
        return this.f20019u.f35796f;
    }

    public p022b6.i getShowMotionSpec() {
        return this.f20018t.f35796f;
    }

    public p022b6.i getShrinkMotionSpec() {
        return this.f20016r.f35796f;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f20024z && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f20024z = false;
            this.f20016r.d();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z10) {
        this.f20011B = z10;
    }

    public void setExtendMotionSpec(p022b6.i iVar) {
        this.f20017s.f35796f = iVar;
    }

    public void setExtendMotionSpecResource(int i10) {
        setExtendMotionSpec(p022b6.i.b(getContext(), i10));
    }

    public void setExtended(boolean z10) {
        if (this.f20024z == z10) {
            return;
        }
        f fVar = z10 ? this.f20017s : this.f20016r;
        if (fVar.e()) {
            return;
        }
        fVar.d();
    }

    public void setHideMotionSpec(p022b6.i iVar) {
        this.f20019u.f35796f = iVar;
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(p022b6.i.b(getContext(), i10));
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        if (!this.f20024z || this.f20010A) {
            return;
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        this.f20021w = getPaddingStart();
        this.f20022x = getPaddingEnd();
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
        if (!this.f20024z || this.f20010A) {
            return;
        }
        this.f20021w = i10;
        this.f20022x = i12;
    }

    public void setShowMotionSpec(p022b6.i iVar) {
        this.f20018t.f35796f = iVar;
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(p022b6.i.b(getContext(), i10));
    }

    public void setShrinkMotionSpec(p022b6.i iVar) {
        this.f20016r.f35796f = iVar;
    }

    public void setShrinkMotionSpecResource(int i10) {
        setShrinkMotionSpec(p022b6.i.b(getContext(), i10));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i10) {
        super.setTextColor(i10);
        this.f20012C = getTextColors();
    }

    @Override // android.widget.TextView
    public void setTextColor(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        this.f20012C = getTextColors();
    }
}
