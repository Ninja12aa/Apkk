package com.genexus.android.layout;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.ImageView;
import androidx.core.view.k0;
import com.genexus.android.core.controls.GxTextView;
import com.genexus.android.core.controls.g1;
import com.genexus.android.core.controls.v1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import k3.c0;
import k3.g0;

/* loaded from: classes.dex */
public class GxLayout extends ViewGroup implements n {

    /* renamed from: a, reason: collision with root package name */
    private g0 f7652a;

    /* renamed from: b, reason: collision with root package name */
    private d5.c f7653b;

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f7654c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7655d;

    /* renamed from: e, reason: collision with root package name */
    private v1 f7656e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f7657f;

    /* renamed from: g, reason: collision with root package name */
    private final HashMap f7658g;

    /* renamed from: h, reason: collision with root package name */
    private final SparseIntArray f7659h;

    /* renamed from: i, reason: collision with root package name */
    private final Rect f7660i;

    /* renamed from: j, reason: collision with root package name */
    private final Rect f7661j;

    /* renamed from: k, reason: collision with root package name */
    private final v f7662k;

    /* renamed from: l, reason: collision with root package name */
    private final List f7663l;

    /* renamed from: m, reason: collision with root package name */
    private int f7664m;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f7665a;

        /* renamed from: b, reason: collision with root package name */
        public final int f7666b;

        /* renamed from: c, reason: collision with root package name */
        public final int f7667c;

        /* renamed from: d, reason: collision with root package name */
        public final int f7668d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f7669e;

        /* renamed from: f, reason: collision with root package name */
        public final int f7670f;

        /* renamed from: g, reason: collision with root package name */
        public final int f7671g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f7672h;

        public a() {
            this.f7665a = 0;
            this.f7666b = 0;
            this.f7667c = 0;
            this.f7668d = 0;
            this.f7670f = 0;
            this.f7671g = 1;
            this.f7669e = true;
        }

        public a(k3.j jVar) {
            this.f7665a = jVar.O1();
            this.f7666b = jVar.M1();
            this.f7667c = jVar.P1();
            this.f7668d = jVar.Q1();
            this.f7670f = jVar.T1();
            this.f7671g = jVar.U1();
            this.f7669e = jVar.R1() != null && jVar.R1().n1();
        }
    }

    public static class b extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f7673a;

        /* renamed from: b, reason: collision with root package name */
        public int f7674b;

        /* renamed from: c, reason: collision with root package name */
        public a f7675c;

        /* renamed from: d, reason: collision with root package name */
        private k3.j f7676d;

        /* renamed from: e, reason: collision with root package name */
        public int f7677e;

        public b(int i10, int i11, int i12, int i13) {
            super(i10, i11);
            this.f7677e = 0;
            this.f7673a = i12;
            this.f7674b = i13;
            this.f7675c = new a();
        }

        public void a() {
            k3.j jVar = this.f7676d;
            if (jVar != null) {
                a aVar = this.f7675c;
                boolean z10 = aVar != null && aVar.f7672h;
                this.f7675c = new a(jVar);
                ((ViewGroup.MarginLayoutParams) this).width = this.f7676d.O1();
                if (z10) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f7675c.f7672h = true;
                } else {
                    ((ViewGroup.MarginLayoutParams) this).height = this.f7676d.M1();
                }
                a aVar2 = this.f7675c;
                this.f7673a = aVar2.f7667c;
                this.f7674b = aVar2.f7668d;
            }
        }

        public k3.j b() {
            return this.f7676d;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f7677e = 0;
            this.f7673a = 0;
            this.f7674b = 0;
            this.f7675c = new a();
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f7677e = 0;
            this.f7675c = new a();
        }

        public b(k3.j jVar, k3.w wVar, View view) {
            super(jVar.O1(), jVar.M1());
            this.f7677e = 0;
            this.f7676d = jVar;
            this.f7677e = wVar.Q0();
            a();
        }
    }

    public GxLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7654c = new LinkedHashMap();
        this.f7658g = new LinkedHashMap();
        this.f7659h = new SparseIntArray();
        this.f7660i = new Rect();
        this.f7661j = new Rect();
        this.f7662k = new v();
        this.f7663l = new ArrayList();
        this.f7656e = new v1(this);
        m();
    }

    private void B() {
        List<Integer> list = this.f7663l;
        list.clear();
        list.addAll(this.f7658g.keySet());
        Collections.sort(list);
        int i10 = 0;
        int i11 = 0;
        for (Integer num : list) {
            i11 += ((Integer) this.f7658g.get(num)).intValue();
            this.f7658g.put(num, Integer.valueOf(i11));
        }
        for (Integer num2 : list) {
            int intValue = ((Integer) this.f7658g.get(num2)).intValue();
            if (intValue >= 0) {
                this.f7658g.put(num2, Integer.valueOf(i10));
            }
            i10 = intValue;
        }
    }

    private void C(View view, b bVar, k3.w wVar, p3.j jVar) {
        ((ViewGroup.MarginLayoutParams) bVar).width = wVar.g1(jVar);
        if (wVar.w1()) {
            bVar.f7675c.f7672h = true;
            boolean z10 = view instanceof s4.h;
            if (!z10) {
                ((ViewGroup.MarginLayoutParams) bVar).height = -2;
                view.setMinimumHeight(wVar.f1(jVar));
            }
            if (!z10 || !(wVar instanceof k3.n)) {
                return;
            }
            k3.n nVar = (k3.n) wVar;
            if (!nVar.j2()) {
                return;
            }
            if (!nVar.m2() || nVar.l2()) {
                ((ViewGroup.MarginLayoutParams) bVar).height = -2;
                view.setMinimumHeight(wVar.f1(jVar));
                return;
            }
        }
        ((ViewGroup.MarginLayoutParams) bVar).height = wVar.f1(jVar);
    }

    private void D(c0 c0Var, v vVar) {
        int i10;
        int i11 = vVar.f7732c;
        if (i11 > 0 && i11 > (i10 = vVar.f7731b)) {
            vVar.f7730a += Math.max(0, i11 - i10);
        }
        this.f7659h.put(c0Var.N1() + 1, vVar.f7730a);
    }

    private int a(View view, int i10) {
        b bVar = (b) view.getLayoutParams();
        return i10 + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
    }

    private void b() {
        B();
        for (c0 c0Var : this.f7652a.K) {
            Iterator it = c0Var.C.iterator();
            a aVar = null;
            int i10 = 0;
            while (it.hasNext()) {
                View g10 = g((k3.j) it.next());
                b k10 = k(g10);
                if (k10 != null) {
                    aVar = k10.f7675c;
                    int i11 = this.f7659h.get(aVar.f7670f);
                    a aVar2 = k10.f7675c;
                    k10.f7674b = (aVar2.f7668d + ((Integer) this.f7658g.get(Integer.valueOf(aVar2.f7670f))).intValue()) - i11;
                    a aVar3 = k10.f7675c;
                    if (aVar3.f7671g == 1) {
                        int max = Math.max(aVar3.f7666b, g10.getMeasuredHeight());
                        if (g10.getMeasuredHeight() > k10.f7675c.f7666b) {
                            max = e(g10, max);
                        }
                        i10 = Math.max(i10, max);
                    }
                }
            }
            if (aVar != null) {
                z(c0Var, aVar, i10);
            }
        }
    }

    private void c() {
        x3.k kVar = new x3.k();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            com.genexus.android.core.controls.d dVar = (com.genexus.android.core.controls.d) n5.d.a(com.genexus.android.core.controls.d.class, getChildAt(i10));
            if (dVar != null) {
                k3.w definition = dVar.getDefinition();
                k3.j jVar = (k3.j) n5.d.a(k3.j.class, definition.s1());
                if (jVar != null && definition.o1().equals("Left")) {
                    kVar.b(Integer.valueOf(jVar.P1()), dVar);
                }
            }
        }
        for (Collection collection : kVar.c()) {
            if (collection.size() > 1) {
                ArrayList arrayList = new ArrayList();
                Iterator it = collection.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    GxTextView label = ((com.genexus.android.core.controls.d) it.next()).getLabel();
                    if (label != null && label.getText() != null) {
                        int measureText = ((int) label.getPaint().measureText(label.getText().toString())) + label.getTotalPaddingLeft() + label.getTotalPaddingRight();
                        arrayList.add(label);
                        i11 = Math.max(i11, measureText);
                    }
                }
                if (i11 != 0) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((GxTextView) it2.next()).setWidth(i11);
                    }
                }
            }
        }
        this.f7655d = false;
    }

    private void d(p3.j jVar) {
        E(new com.genexus.android.core.controls.y(getContext(), this.f7652a, jVar));
    }

    private int e(View view, int i10) {
        p3.j themeClass;
        return ((view instanceof com.genexus.android.core.controls.d) && (themeClass = ((com.genexus.android.core.controls.d) view).getDefinition().getThemeClass()) != null && themeClass.r2()) ? i10 + themeClass.D1().f32567d : i10;
    }

    private View g(k3.j jVar) {
        if (jVar == null || jVar.R1() == null) {
            return null;
        }
        View c10 = this.f7653b.c(jVar.R1().getName());
        return ((c10 instanceof GxLayout) && (c10.getParent() instanceof z)) ? (View) c10.getParent() : c10;
    }

    private Rect i(a aVar) {
        Rect rect = this.f7661j;
        rect.setEmpty();
        rect.left = aVar.f7667c;
        int i10 = aVar.f7668d;
        rect.top = i10;
        rect.bottom = i10 + aVar.f7666b;
        if (this.f7657f) {
            rect.left = (this.f7652a.g1(null) - aVar.f7667c) - aVar.f7665a;
        }
        return rect;
    }

    private static b k(View view) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            layoutParams = ((View) view.getParent()).getLayoutParams();
        }
        if (layoutParams instanceof b) {
            return (b) layoutParams;
        }
        return null;
    }

    private void m() {
        this.f7657f = u3.g0.f34456a.j();
    }

    private void o(v vVar) {
        vVar.f7731b = 0;
        vVar.f7732c = 0;
    }

    private int p() {
        g0 g0Var = this.f7652a;
        int i10 = g0Var != null ? this.f7659h.get(g0Var.K.size()) : 0;
        g0 g0Var2 = this.f7652a;
        if (g0Var2 != null && g0Var2.f2() && this.f7652a.Z1() != null && this.f7652a.Z1().equals(e3.u.f27217d)) {
            i10 = 0;
        }
        g0 g0Var3 = this.f7652a;
        if (g0Var3 == null || g0Var3.w1()) {
            return i10;
        }
        return 0;
    }

    private void r(View view, a aVar, Rect rect, v vVar) {
        int i10;
        int height;
        boolean z10 = (view.getVisibility() == 0 || aVar.f7669e) ? false : true;
        Rect i11 = i(aVar);
        if (!this.f7658g.containsKey(Integer.valueOf(aVar.f7670f))) {
            this.f7658g.put(Integer.valueOf(aVar.f7670f), 0);
        }
        int height2 = i11.height();
        int i12 = i11.top;
        if (i12 + height2 > rect.top) {
            rect.top = i12 + height2;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof b) {
            b bVar = (b) view.getLayoutParams();
            if (this.f7657f) {
                bVar.f7673a = i11.left;
            }
            a aVar2 = bVar.f7675c;
            int i13 = aVar2.f7666b;
            boolean z11 = aVar2.f7672h;
            if (z11 && (view instanceof com.genexus.android.core.controls.d)) {
                ((ViewGroup.MarginLayoutParams) bVar).height = -2;
            }
            if (((ViewGroup.MarginLayoutParams) bVar).height == -2 && !z11) {
                ((ViewGroup.MarginLayoutParams) bVar).height = i13;
            }
            int a10 = a(view, view.getMeasuredHeight());
            if (bVar.f7675c.f7672h) {
                if (i13 < a10) {
                    Integer valueOf = Integer.valueOf(a10 - i13);
                    if (valueOf.intValue() > ((Integer) this.f7658g.get(Integer.valueOf(aVar.f7670f))).intValue()) {
                        this.f7658g.put(Integer.valueOf(aVar.f7670f), valueOf);
                        i11.bottom += valueOf.intValue();
                    }
                } else if (((ViewGroup.MarginLayoutParams) bVar).height != -2) {
                    ((ViewGroup.MarginLayoutParams) bVar).height = i13;
                }
            }
            if (z10) {
                if (aVar.f7671g == 1) {
                    i10 = vVar.f7732c;
                    height = Math.max(i13, i11.height());
                } else {
                    i10 = vVar.f7732c;
                    height = i11.height();
                }
                vVar.f7732c = Math.max(i10, height);
            } else if ((view instanceof GxLayout) && a10 < i13) {
                int min = Math.min(i13 - a10, ((GxLayout) view).p());
                vVar.f7732c = min;
                if (min > 0) {
                    return;
                }
            }
        }
        if (z10) {
            return;
        }
        int i14 = vVar.f7731b;
        int i15 = layoutParams.height;
        if (i15 <= 0) {
            i15 = view.getMeasuredHeight();
        }
        vVar.f7731b = Math.max(i14, i15);
    }

    private void s(c0 c0Var, v vVar) {
        Rect rect = this.f7660i;
        rect.setEmpty();
        Iterator it = c0Var.C.iterator();
        while (it.hasNext()) {
            View g10 = g((k3.j) it.next());
            b k10 = k(g10);
            if (k10 != null) {
                r(g10, k10.f7675c, rect, vVar);
            }
        }
    }

    private void v(int i10, int i11) {
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i10, 0, i11, 0);
            }
        }
    }

    private void y(int i10, int i11) {
        g0 g0Var;
        WindowInsets rootWindowInsets;
        int navigationBars;
        Insets insets;
        int i12;
        int i13;
        int childCount = getChildCount();
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            b bVar = (b) childAt.getLayoutParams();
            if (childAt.getVisibility() == 0 || bVar.f7675c.f7669e) {
                int max = bVar.f7673a + Math.max(childAt.getMeasuredWidth(), ((ViewGroup.MarginLayoutParams) bVar).width) + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
                int max2 = bVar.f7674b + Math.max(childAt.getMeasuredHeight(), ((ViewGroup.MarginLayoutParams) bVar).height) + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
                i14 = Math.max(i14, max);
                i15 = Math.max(i15, max2);
            }
        }
        int paddingLeft = i14 + getPaddingLeft() + getPaddingRight();
        int max3 = Math.max(i15 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight() - p());
        int max4 = Math.max(paddingLeft, getSuggestedMinimumWidth());
        if (Build.VERSION.SDK_INT >= 30 && (g0Var = this.f7652a) != null && g0Var.W1()) {
            ViewParent parent = getParent();
            while (parent != null && (!(parent instanceof androidx.viewpager.widget.b) || ((androidx.viewpager.widget.b) parent).getId() != i2.t.f29095g0)) {
                parent = parent.getParent();
            }
            if (parent == null) {
                rootWindowInsets = getRootWindowInsets();
                navigationBars = WindowInsets.Type.navigationBars();
                insets = rootWindowInsets.getInsets(navigationBars);
                i12 = insets.bottom;
                i13 = insets.top;
                max3 += i12 + i13;
            }
        }
        setMeasuredDimension(View.resolveSize(max4, i10), View.resolveSize(max3, i11));
    }

    private void z(c0 c0Var, a aVar, int i10) {
        if (aVar == null) {
            throw new IllegalArgumentException("lastCell must not be null");
        }
        View view = (View) this.f7654c.get(c0Var);
        int i11 = this.f7659h.get(c0Var.N1());
        Integer num = (Integer) this.f7658g.get(Integer.valueOf(aVar.f7670f));
        if (view == null || num == null) {
            return;
        }
        b bVar = (b) view.getLayoutParams();
        int intValue = ((aVar.f7668d + num.intValue()) + i10) - i11;
        bVar.f7674b = intValue;
        if (intValue > 0) {
            bVar.f7674b = intValue - 1;
        }
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        this.f7656e.A(jVar);
        d(jVar);
    }

    @Override // com.genexus.android.layout.n
    public void E(com.genexus.android.core.controls.y yVar) {
        View view;
        int size = this.f7652a.K.size() - 1;
        for (int i10 = 0; i10 < size; i10++) {
            c0 c0Var = (c0) this.f7652a.K.get(i10);
            View view2 = (View) this.f7654c.get(c0Var);
            if (view2 != null) {
                removeView(view2);
                this.f7654c.remove(c0Var);
            }
            if (yVar.d()) {
                if (yVar.c()) {
                    view = LayoutInflater.from(getContext()).inflate(i2.u.f29148r, (ViewGroup) null);
                } else {
                    ImageView imageView = new ImageView(getContext());
                    imageView.setImageDrawable(yVar.a());
                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                    view = imageView;
                }
                view.setLayoutParams(new b(-1, yVar.b(), 0, c0Var.M1()));
                view.setTag(c0Var);
                this.f7654c.put(c0Var, view);
                addView(view);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new b(-2, -2, 0, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    protected d5.c getCoordinator() {
        return this.f7653b;
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f7656e.getThemeClass();
    }

    @Override // d3.l
    public p3.r getThemeOverrideProperties() {
        return this.f7656e.getThemeOverrideProperties();
    }

    @Override // com.genexus.android.layout.n
    public void h(k3.j jVar, k3.w wVar, View view) {
        b bVar = (b) n5.d.a(b.class, view.getLayoutParams());
        if (bVar != null) {
            C(view, bVar, wVar, wVar.getThemeClass());
            return;
        }
        u3.g0.f34465j.d("updateChildLayoutParams view lp are not GxLayout.LayoutParams " + view.getLayoutParams().toString());
    }

    @Override // d3.l
    public void j(String str, String str2) {
        this.f7656e.j(str, str2);
    }

    public p3.j l(p3.j jVar) {
        g0 g0Var = this.f7652a;
        if (g0Var != null) {
            return g0Var.a2(jVar != null ? jVar.getName() : null);
        }
        return null;
    }

    @Override // com.genexus.android.layout.n
    public void n(d5.c cVar, g0 g0Var) {
        this.f7653b = cVar;
        this.f7652a = g0Var;
        this.f7656e.a(g0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0057, code lost:
    
        if (((r3 + r4) + ((android.view.ViewGroup.MarginLayoutParams) r11).bottomMargin) > r0) goto L25;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                b bVar = (b) childAt.getLayoutParams();
                int b10 = androidx.core.view.o.b(bVar.f7677e, k0.E(childAt));
                a aVar = bVar.f7675c;
                int i16 = aVar.f7665a;
                int i17 = aVar.f7666b;
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i18 = b10 & 7;
                int i19 = i18 != 1 ? i18 != 5 ? ((ViewGroup.MarginLayoutParams) bVar).leftMargin : (i16 - measuredWidth) - ((ViewGroup.MarginLayoutParams) bVar).rightMargin : (((i16 + ((ViewGroup.MarginLayoutParams) bVar).leftMargin) - ((ViewGroup.MarginLayoutParams) bVar).rightMargin) - measuredWidth) / 2;
                if (bVar.f7675c.f7672h) {
                    i14 = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                }
                int i20 = b10 & 112;
                i14 = i20 != 16 ? i20 != 80 ? ((ViewGroup.MarginLayoutParams) bVar).topMargin : (i17 - measuredHeight) - ((ViewGroup.MarginLayoutParams) bVar).bottomMargin : (((i17 + ((ViewGroup.MarginLayoutParams) bVar).topMargin) - ((ViewGroup.MarginLayoutParams) bVar).bottomMargin) - measuredHeight) / 2;
                int paddingLeft = getPaddingLeft();
                int i21 = bVar.f7673a;
                int i22 = paddingLeft + i21 + i19;
                if (this.f7657f) {
                    i22 = (i21 - getPaddingRight()) + i19;
                }
                int paddingTop = getPaddingTop() + bVar.f7674b + i14;
                childAt.layout(i22, paddingTop, measuredWidth + i22, measuredHeight + paddingTop);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        g0 g0Var = this.f7652a;
        if (g0Var != null && g0Var.d2() && x3.v.h(this.f7652a.getName(), "GxAutoMeasure")) {
            x(i11);
        }
        if (this.f7655d) {
            c();
        }
        v(i10, i11);
        if (this.f7652a == null) {
            u3.g0.f34465j.b("GxLayout with out definition");
        }
        v vVar = this.f7662k;
        vVar.a();
        if (this.f7652a != null) {
            this.f7658g.clear();
            this.f7659h.clear();
            for (c0 c0Var : this.f7652a.K) {
                o(vVar);
                s(c0Var, vVar);
                D(c0Var, vVar);
            }
            b();
        }
        y(i10, i11);
    }

    @Override // com.genexus.android.layout.n
    public void q(View view) {
        addView(view);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.f7656e.b(layoutParams);
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f7656e.setThemeClass(jVar);
        d(jVar);
    }

    @Override // com.genexus.android.layout.n
    public void t() {
        this.f7655d = true;
        requestLayout();
    }

    @Override // com.genexus.android.layout.n
    public void u(k3.j jVar, k3.w wVar, View view) {
        view.setLayoutParams(new b(jVar, wVar, view));
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
        super.updateViewLayout(view, layoutParams);
        g1 g1Var = (g1) n5.d.a(g1.class, view);
        b bVar = (b) n5.d.a(b.class, view.getLayoutParams());
        if (g1Var == null || bVar == null || bVar.b() == null || bVar.b().R1() == null) {
            return;
        }
        C(view, bVar, bVar.b().R1(), g1Var.getThemeClass());
    }

    @Override // com.genexus.android.layout.n
    public void w() {
    }

    protected void x(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == 1073741824 || mode == Integer.MIN_VALUE) {
            int size = View.MeasureSpec.getSize(i10);
            if (size > 0 && size != this.f7664m) {
                if (this.f7652a.getThemeClass() == null || this.f7652a.c2()) {
                    this.f7652a.h2(size);
                } else {
                    this.f7652a.h2(this.f7652a.getThemeClass().D1().e() + size);
                }
                for (View view : i2.y.d(View.class, this)) {
                    if (view != this && (view.getLayoutParams() instanceof b)) {
                        ((b) view.getLayoutParams()).a();
                    }
                }
            }
            this.f7664m = size;
        }
    }

    public GxLayout(Context context, g0 g0Var, d5.c cVar) {
        super(context);
        this.f7654c = new LinkedHashMap();
        this.f7658g = new LinkedHashMap();
        this.f7659h = new SparseIntArray();
        this.f7660i = new Rect();
        this.f7661j = new Rect();
        this.f7662k = new v();
        this.f7663l = new ArrayList();
        this.f7652a = g0Var;
        this.f7653b = cVar;
        this.f7656e = new v1(this, g0Var);
        setTag(g0Var.getName());
        m();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }
}
