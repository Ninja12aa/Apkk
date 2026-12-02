package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import java.util.ArrayList;
import java.util.HashMap;
import n.d;
import n.e;
import n.j;
import n.k;
import okhttp3.internal.http2.Http2Connection;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static SharedValues A;

    /* renamed from: b, reason: collision with root package name */
    SparseArray f2088b;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f2089e;

    /* renamed from: f, reason: collision with root package name */
    protected n.f f2090f;

    /* renamed from: g, reason: collision with root package name */
    private int f2091g;

    /* renamed from: h, reason: collision with root package name */
    private int f2092h;

    /* renamed from: i, reason: collision with root package name */
    private int f2093i;

    /* renamed from: j, reason: collision with root package name */
    private int f2094j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f2095k;

    /* renamed from: l, reason: collision with root package name */
    private int f2096l;

    /* renamed from: m, reason: collision with root package name */
    private d f2097m;

    /* renamed from: n, reason: collision with root package name */
    protected androidx.constraintlayout.widget.c f2098n;

    /* renamed from: o, reason: collision with root package name */
    private int f2099o;

    /* renamed from: p, reason: collision with root package name */
    private HashMap f2100p;

    /* renamed from: q, reason: collision with root package name */
    private int f2101q;

    /* renamed from: r, reason: collision with root package name */
    private int f2102r;

    /* renamed from: s, reason: collision with root package name */
    int f2103s;

    /* renamed from: t, reason: collision with root package name */
    int f2104t;

    /* renamed from: u, reason: collision with root package name */
    int f2105u;

    /* renamed from: v, reason: collision with root package name */
    int f2106v;

    /* renamed from: w, reason: collision with root package name */
    private SparseArray f2107w;

    /* renamed from: x, reason: collision with root package name */
    c f2108x;

    /* renamed from: y, reason: collision with root package name */
    private int f2109y;

    /* renamed from: z, reason: collision with root package name */
    private int f2110z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2111a;

        static {
            int[] iArr = new int[e.b.values().length];
            f2111a = iArr;
            try {
                iArr[e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2111a[e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2111a[e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2111a[e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements BasicMeasure.Measurer {

        /* renamed from: a, reason: collision with root package name */
        ConstraintLayout f2162a;

        /* renamed from: b, reason: collision with root package name */
        int f2163b;

        /* renamed from: c, reason: collision with root package name */
        int f2164c;

        /* renamed from: d, reason: collision with root package name */
        int f2165d;

        /* renamed from: e, reason: collision with root package name */
        int f2166e;

        /* renamed from: f, reason: collision with root package name */
        int f2167f;

        /* renamed from: g, reason: collision with root package name */
        int f2168g;

        public c(ConstraintLayout constraintLayout) {
            this.f2162a = constraintLayout;
        }

        private boolean d(int i6, int i7, int i8) {
            if (i6 == i7) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i6);
            View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            int size = View.MeasureSpec.getSize(i7);
            if (mode2 == 1073741824) {
                if ((mode == Integer.MIN_VALUE || mode == 0) && i8 == size) {
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer
        public final void a() {
            int childCount = this.f2162a.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                this.f2162a.getChildAt(i6);
            }
            int size = this.f2162a.f2089e.size();
            if (size > 0) {
                for (int i7 = 0; i7 < size; i7++) {
                    ((androidx.constraintlayout.widget.b) this.f2162a.f2089e.get(i7)).l(this.f2162a);
                }
            }
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.BasicMeasure.Measurer
        public final void b(n.e eVar, BasicMeasure.a aVar) {
            int makeMeasureSpec;
            int makeMeasureSpec2;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11;
            int baseline;
            int i6;
            int i7;
            int i8;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            if (eVar != null) {
                if (eVar.V() == 8 && !eVar.j0()) {
                    aVar.f1998e = 0;
                    aVar.f1999f = 0;
                    aVar.f2000g = 0;
                    return;
                }
                if (eVar.K() != null) {
                    e.b bVar = aVar.f1994a;
                    e.b bVar2 = aVar.f1995b;
                    int i9 = aVar.f1996c;
                    int i10 = aVar.f1997d;
                    int i11 = this.f2163b + this.f2164c;
                    int i12 = this.f2165d;
                    View view = (View) eVar.s();
                    int[] iArr = a.f2111a;
                    int i13 = iArr[bVar.ordinal()];
                    if (i13 != 1) {
                        if (i13 != 2) {
                            if (i13 != 3) {
                                if (i13 != 4) {
                                    makeMeasureSpec = 0;
                                } else {
                                    makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2167f, i12, -2);
                                    if (eVar.f13815w == 1) {
                                        z16 = true;
                                    } else {
                                        z16 = false;
                                    }
                                    int i14 = aVar.f2003j;
                                    if (i14 == BasicMeasure.a.f1992l || i14 == BasicMeasure.a.f1993m) {
                                        if (view.getMeasuredHeight() == eVar.x()) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                        if (aVar.f2003j == BasicMeasure.a.f1993m || !z16 || ((z16 && z17) || eVar.n0())) {
                                            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.W(), 1073741824);
                                        }
                                    }
                                }
                            } else {
                                makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2167f, i12 + eVar.B(), -1);
                            }
                        } else {
                            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2167f, i12, -2);
                        }
                    } else {
                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
                    }
                    int i15 = iArr[bVar2.ordinal()];
                    if (i15 != 1) {
                        if (i15 != 2) {
                            if (i15 != 3) {
                                if (i15 != 4) {
                                    makeMeasureSpec2 = 0;
                                } else {
                                    makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2168g, i11, -2);
                                    if (eVar.f13817x == 1) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    int i16 = aVar.f2003j;
                                    if (i16 == BasicMeasure.a.f1992l || i16 == BasicMeasure.a.f1993m) {
                                        if (view.getMeasuredWidth() == eVar.W()) {
                                            z15 = true;
                                        } else {
                                            z15 = false;
                                        }
                                        if (aVar.f2003j == BasicMeasure.a.f1993m || !z14 || ((z14 && z15) || eVar.o0())) {
                                            makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.x(), 1073741824);
                                        }
                                    }
                                }
                            } else {
                                makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2168g, i11 + eVar.U(), -1);
                            }
                        } else {
                            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2168g, i11, -2);
                        }
                    } else {
                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                    }
                    n.f fVar = (n.f) eVar.K();
                    if (fVar != null && j.b(ConstraintLayout.this.f2096l, 256) && view.getMeasuredWidth() == eVar.W() && view.getMeasuredWidth() < fVar.W() && view.getMeasuredHeight() == eVar.x() && view.getMeasuredHeight() < fVar.x() && view.getBaseline() == eVar.p() && !eVar.m0() && d(eVar.C(), makeMeasureSpec, eVar.W()) && d(eVar.D(), makeMeasureSpec2, eVar.x())) {
                        aVar.f1998e = eVar.W();
                        aVar.f1999f = eVar.x();
                        aVar.f2000g = eVar.p();
                        return;
                    }
                    e.b bVar3 = e.b.MATCH_CONSTRAINT;
                    if (bVar == bVar3) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (bVar2 == bVar3) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    e.b bVar4 = e.b.MATCH_PARENT;
                    if (bVar2 != bVar4 && bVar2 != e.b.FIXED) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (bVar != bVar4 && bVar != e.b.FIXED) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    if (z6 && eVar.f13778d0 > 0.0f) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z7 && eVar.f13778d0 > 0.0f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (view == null) {
                        return;
                    }
                    b bVar5 = (b) view.getLayoutParams();
                    int i17 = aVar.f2003j;
                    if (i17 != BasicMeasure.a.f1992l && i17 != BasicMeasure.a.f1993m && z6 && eVar.f13815w == 0 && z7 && eVar.f13817x == 0) {
                        i8 = -1;
                        i7 = 0;
                        baseline = 0;
                        i6 = 0;
                    } else {
                        if ((view instanceof i) && (eVar instanceof k)) {
                            ((i) view).p((k) eVar, makeMeasureSpec, makeMeasureSpec2);
                        } else {
                            view.measure(makeMeasureSpec, makeMeasureSpec2);
                        }
                        eVar.V0(makeMeasureSpec, makeMeasureSpec2);
                        int measuredWidth = view.getMeasuredWidth();
                        int measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        int i18 = eVar.f13821z;
                        if (i18 > 0) {
                            i6 = Math.max(i18, measuredWidth);
                        } else {
                            i6 = measuredWidth;
                        }
                        int i19 = eVar.A;
                        if (i19 > 0) {
                            i6 = Math.min(i19, i6);
                        }
                        int i20 = eVar.C;
                        if (i20 > 0) {
                            i7 = Math.max(i20, measuredHeight);
                        } else {
                            i7 = measuredHeight;
                        }
                        boolean z18 = z9;
                        int i21 = eVar.D;
                        if (i21 > 0) {
                            i7 = Math.min(i21, i7);
                        }
                        if (!j.b(ConstraintLayout.this.f2096l, 1)) {
                            if (z10 && z8) {
                                i6 = (int) ((i7 * eVar.f13778d0) + 0.5f);
                            } else if (z11 && z18) {
                                i7 = (int) ((i6 / eVar.f13778d0) + 0.5f);
                            }
                        }
                        if (measuredWidth != i6 || measuredHeight != i7) {
                            if (measuredWidth != i6) {
                                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                            }
                            if (measuredHeight != i7) {
                                makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                            }
                            view.measure(makeMeasureSpec, makeMeasureSpec2);
                            eVar.V0(makeMeasureSpec, makeMeasureSpec2);
                            i6 = view.getMeasuredWidth();
                            i7 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                        i8 = -1;
                    }
                    if (baseline != i8) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (i6 == aVar.f1996c && i7 == aVar.f1997d) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    aVar.f2002i = z13;
                    if (bVar5.f2125g0) {
                        z12 = true;
                    }
                    if (z12 && baseline != -1 && eVar.p() != baseline) {
                        aVar.f2002i = true;
                    }
                    aVar.f1998e = i6;
                    aVar.f1999f = i7;
                    aVar.f2001h = z12;
                    aVar.f2000g = baseline;
                }
            }
        }

        public void c(int i6, int i7, int i8, int i9, int i10, int i11) {
            this.f2163b = i8;
            this.f2164c = i9;
            this.f2165d = i10;
            this.f2166e = i11;
            this.f2167f = i6;
            this.f2168g = i7;
        }
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2088b = new SparseArray();
        this.f2089e = new ArrayList(4);
        this.f2090f = new n.f();
        this.f2091g = 0;
        this.f2092h = 0;
        this.f2093i = Integer.MAX_VALUE;
        this.f2094j = Integer.MAX_VALUE;
        this.f2095k = true;
        this.f2096l = 257;
        this.f2097m = null;
        this.f2098n = null;
        this.f2099o = -1;
        this.f2100p = new HashMap();
        this.f2101q = -1;
        this.f2102r = -1;
        this.f2103s = -1;
        this.f2104t = -1;
        this.f2105u = 0;
        this.f2106v = 0;
        this.f2107w = new SparseArray();
        this.f2108x = new c(this);
        this.f2109y = 0;
        this.f2110z = 0;
        q(attributeSet, 0, 0);
    }

    private boolean A() {
        int childCount = getChildCount();
        boolean z6 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= childCount) {
                break;
            }
            if (getChildAt(i6).isLayoutRequested()) {
                z6 = true;
                break;
            }
            i6++;
        }
        if (z6) {
            w();
        }
        return z6;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int max2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        if (max2 > 0) {
            return max2;
        }
        return max;
    }

    public static SharedValues getSharedValues() {
        if (A == null) {
            A = new SharedValues();
        }
        return A;
    }

    private final n.e h(int i6) {
        if (i6 == 0) {
            return this.f2090f;
        }
        View view = (View) this.f2088b.get(i6);
        if (view == null && (view = findViewById(i6)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f2090f;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f2155v0;
    }

    private void q(AttributeSet attributeSet, int i6, int i7) {
        this.f2090f.B0(this);
        this.f2090f.V1(this.f2108x);
        this.f2088b.put(getId(), this);
        this.f2097m = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f2418n1, i6, i7);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = obtainStyledAttributes.getIndex(i8);
                if (index == h.f2488x1) {
                    this.f2091g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2091g);
                } else if (index == h.f2495y1) {
                    this.f2092h = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2092h);
                } else if (index == h.f2474v1) {
                    this.f2093i = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2093i);
                } else if (index == h.f2481w1) {
                    this.f2094j = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2094j);
                } else if (index == h.f2371g3) {
                    this.f2096l = obtainStyledAttributes.getInt(index, this.f2096l);
                } else if (index == h.f2333b2) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            t(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f2098n = null;
                        }
                    }
                } else if (index == h.F1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        d dVar = new d();
                        this.f2097m = dVar;
                        dVar.k(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f2097m = null;
                    }
                    this.f2099o = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2090f.W1(this.f2096l);
    }

    private void s() {
        this.f2095k = true;
        this.f2101q = -1;
        this.f2102r = -1;
        this.f2103s = -1;
        this.f2104t = -1;
        this.f2105u = 0;
        this.f2106v = 0;
    }

    private void w() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            n.e p6 = p(getChildAt(i6));
            if (p6 != null) {
                p6.t0();
            }
        }
        if (isInEditMode) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    x(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    h(childAt.getId()).C0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f2099o != -1) {
            for (int i8 = 0; i8 < childCount; i8++) {
                getChildAt(i8).getId();
            }
        }
        d dVar = this.f2097m;
        if (dVar != null) {
            dVar.d(this, true);
        }
        this.f2090f.u1();
        int size = this.f2089e.size();
        if (size > 0) {
            for (int i9 = 0; i9 < size; i9++) {
                ((androidx.constraintlayout.widget.b) this.f2089e.get(i9)).n(this);
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10);
        }
        this.f2107w.clear();
        this.f2107w.put(0, this.f2090f);
        this.f2107w.put(getId(), this.f2090f);
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            this.f2107w.put(childAt2.getId(), p(childAt2));
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt3 = getChildAt(i12);
            n.e p7 = p(childAt3);
            if (p7 != null) {
                b bVar = (b) childAt3.getLayoutParams();
                this.f2090f.b(p7);
                d(isInEditMode, childAt3, p7, bVar, this.f2107w);
            }
        }
    }

    private void z(n.e eVar, b bVar, SparseArray sparseArray, int i6, d.b bVar2) {
        View view = (View) this.f2088b.get(i6);
        n.e eVar2 = (n.e) sparseArray.get(i6);
        if (eVar2 != null && view != null && (view.getLayoutParams() instanceof b)) {
            bVar.f2125g0 = true;
            d.b bVar3 = d.b.BASELINE;
            if (bVar2 == bVar3) {
                b bVar4 = (b) view.getLayoutParams();
                bVar4.f2125g0 = true;
                bVar4.f2155v0.K0(true);
            }
            eVar.o(bVar3).b(eVar2.o(bVar2), bVar.D, bVar.C, true);
            eVar.K0(true);
            eVar.o(d.b.TOP).q();
            eVar.o(d.b.BOTTOM).q();
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void d(boolean z6, View view, n.e eVar, b bVar, SparseArray sparseArray) {
        n.e eVar2;
        n.e eVar3;
        n.e eVar4;
        n.e eVar5;
        b bVar2;
        n.e eVar6;
        float f6;
        int i6;
        bVar.a();
        bVar.f2157w0 = false;
        eVar.j1(view.getVisibility());
        if (bVar.f2131j0) {
            eVar.T0(true);
            eVar.j1(8);
        }
        eVar.B0(view);
        if (view instanceof androidx.constraintlayout.widget.b) {
            ((androidx.constraintlayout.widget.b) view).j(eVar, this.f2090f.P1());
        }
        if (bVar.f2127h0) {
            n.h hVar = (n.h) eVar;
            int i7 = bVar.f2149s0;
            int i8 = bVar.f2151t0;
            float f7 = bVar.f2153u0;
            if (f7 != -1.0f) {
                hVar.z1(f7);
                return;
            } else if (i7 != -1) {
                hVar.x1(i7);
                return;
            } else {
                if (i8 != -1) {
                    hVar.y1(i8);
                    return;
                }
                return;
            }
        }
        int i9 = bVar.f2135l0;
        int i10 = bVar.f2137m0;
        int i11 = bVar.f2139n0;
        int i12 = bVar.f2141o0;
        int i13 = bVar.f2143p0;
        int i14 = bVar.f2145q0;
        float f8 = bVar.f2147r0;
        int i15 = bVar.f2142p;
        if (i15 != -1) {
            n.e eVar7 = (n.e) sparseArray.get(i15);
            if (eVar7 != null) {
                eVar.l(eVar7, bVar.f2146r, bVar.f2144q);
            }
            eVar6 = eVar;
            bVar2 = bVar;
        } else {
            if (i9 != -1) {
                n.e eVar8 = (n.e) sparseArray.get(i9);
                if (eVar8 != null) {
                    d.b bVar3 = d.b.LEFT;
                    eVar.e0(bVar3, eVar8, bVar3, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i13);
                }
            } else if (i10 != -1 && (eVar2 = (n.e) sparseArray.get(i10)) != null) {
                eVar.e0(d.b.LEFT, eVar2, d.b.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i13);
            }
            if (i11 != -1) {
                n.e eVar9 = (n.e) sparseArray.get(i11);
                if (eVar9 != null) {
                    eVar.e0(d.b.RIGHT, eVar9, d.b.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i14);
                }
            } else if (i12 != -1 && (eVar3 = (n.e) sparseArray.get(i12)) != null) {
                d.b bVar4 = d.b.RIGHT;
                eVar.e0(bVar4, eVar3, bVar4, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i14);
            }
            int i16 = bVar.f2128i;
            if (i16 != -1) {
                n.e eVar10 = (n.e) sparseArray.get(i16);
                if (eVar10 != null) {
                    d.b bVar5 = d.b.TOP;
                    eVar.e0(bVar5, eVar10, bVar5, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f2158x);
                }
            } else {
                int i17 = bVar.f2130j;
                if (i17 != -1 && (eVar4 = (n.e) sparseArray.get(i17)) != null) {
                    eVar.e0(d.b.TOP, eVar4, d.b.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f2158x);
                }
            }
            int i18 = bVar.f2132k;
            if (i18 != -1) {
                n.e eVar11 = (n.e) sparseArray.get(i18);
                if (eVar11 != null) {
                    eVar.e0(d.b.BOTTOM, eVar11, d.b.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f2160z);
                }
            } else {
                int i19 = bVar.f2134l;
                if (i19 != -1 && (eVar5 = (n.e) sparseArray.get(i19)) != null) {
                    d.b bVar6 = d.b.BOTTOM;
                    eVar.e0(bVar6, eVar5, bVar6, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f2160z);
                }
            }
            int i20 = bVar.f2136m;
            if (i20 != -1) {
                bVar2 = bVar;
                z(eVar, bVar2, sparseArray, i20, d.b.BASELINE);
            } else {
                bVar2 = bVar;
                int i21 = bVar2.f2138n;
                if (i21 != -1) {
                    z(eVar, bVar2, sparseArray, i21, d.b.TOP);
                } else {
                    int i22 = bVar2.f2140o;
                    if (i22 != -1) {
                        z(eVar, bVar2, sparseArray, i22, d.b.BOTTOM);
                        eVar6 = eVar;
                        if (f8 >= 0.0f) {
                            eVar6.M0(f8);
                        }
                        f6 = bVar2.H;
                        if (f6 >= 0.0f) {
                            eVar6.d1(f6);
                        }
                    }
                }
            }
            eVar6 = eVar;
            if (f8 >= 0.0f) {
            }
            f6 = bVar2.H;
            if (f6 >= 0.0f) {
            }
        }
        if (z6 && ((i6 = bVar2.X) != -1 || bVar2.Y != -1)) {
            eVar6.b1(i6, bVar2.Y);
        }
        if (!bVar2.f2121e0) {
            if (((ViewGroup.MarginLayoutParams) bVar2).width == -1) {
                if (bVar2.f2113a0) {
                    eVar6.P0(e.b.MATCH_CONSTRAINT);
                } else {
                    eVar6.P0(e.b.MATCH_PARENT);
                }
                eVar6.o(d.b.LEFT).f13757g = ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
                eVar6.o(d.b.RIGHT).f13757g = ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
            } else {
                eVar6.P0(e.b.MATCH_CONSTRAINT);
                eVar6.k1(0);
            }
        } else {
            eVar6.P0(e.b.FIXED);
            eVar6.k1(((ViewGroup.MarginLayoutParams) bVar2).width);
            if (((ViewGroup.MarginLayoutParams) bVar2).width == -2) {
                eVar6.P0(e.b.WRAP_CONTENT);
            }
        }
        if (!bVar2.f2123f0) {
            if (((ViewGroup.MarginLayoutParams) bVar2).height == -1) {
                if (bVar2.f2115b0) {
                    eVar6.g1(e.b.MATCH_CONSTRAINT);
                } else {
                    eVar6.g1(e.b.MATCH_PARENT);
                }
                eVar6.o(d.b.TOP).f13757g = ((ViewGroup.MarginLayoutParams) bVar2).topMargin;
                eVar6.o(d.b.BOTTOM).f13757g = ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
            } else {
                eVar6.g1(e.b.MATCH_CONSTRAINT);
                eVar6.L0(0);
            }
        } else {
            eVar6.g1(e.b.FIXED);
            eVar6.L0(((ViewGroup.MarginLayoutParams) bVar2).height);
            if (((ViewGroup.MarginLayoutParams) bVar2).height == -2) {
                eVar6.g1(e.b.WRAP_CONTENT);
            }
        }
        eVar6.D0(bVar2.I);
        eVar6.R0(bVar2.L);
        eVar6.i1(bVar2.M);
        eVar6.N0(bVar2.N);
        eVar6.e1(bVar2.O);
        eVar6.l1(bVar2.f2119d0);
        eVar6.Q0(bVar2.P, bVar2.R, bVar2.T, bVar2.V);
        eVar6.h1(bVar2.Q, bVar2.S, bVar2.U, bVar2.W);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f2089e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((androidx.constraintlayout.widget.b) this.f2089e.get(i6)).m(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i8 = (int) ((parseInt / 1080.0f) * width);
                        int i9 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f6 = i8;
                        float f7 = i9;
                        float f8 = i8 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f6, f7, f8, f7, paint);
                        float parseInt4 = i9 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f8, f7, f8, parseInt4, paint);
                        canvas.drawLine(f8, parseInt4, f6, parseInt4, paint);
                        canvas.drawLine(f6, parseInt4, f6, f7, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f6, f7, f8, parseInt4, paint);
                        canvas.drawLine(f6, parseInt4, f8, f7, paint);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void forceLayout() {
        s();
        super.forceLayout();
    }

    public Object g(int i6, Object obj) {
        if (i6 == 0 && (obj instanceof String)) {
            String str = (String) obj;
            HashMap hashMap = this.f2100p;
            if (hashMap != null && hashMap.containsKey(str)) {
                return this.f2100p.get(str);
            }
            return null;
        }
        return null;
    }

    public int getMaxHeight() {
        return this.f2094j;
    }

    public int getMaxWidth() {
        return this.f2093i;
    }

    public int getMinHeight() {
        return this.f2092h;
    }

    public int getMinWidth() {
        return this.f2091g;
    }

    public int getOptimizationLevel() {
        return this.f2090f.J1();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.f2090f.f13799o == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.f2090f.f13799o = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.f2090f.f13799o = "parent";
            }
        }
        if (this.f2090f.t() == null) {
            n.f fVar = this.f2090f;
            fVar.C0(fVar.f13799o);
            this.f2090f.t();
        }
        ArrayList r12 = this.f2090f.r1();
        int size = r12.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = r12.get(i6);
            i6++;
            n.e eVar = (n.e) obj;
            View view = (View) eVar.s();
            if (view != null) {
                if (eVar.f13799o == null && (id = view.getId()) != -1) {
                    eVar.f13799o = getContext().getResources().getResourceEntryName(id);
                }
                if (eVar.t() == null) {
                    eVar.C0(eVar.f13799o);
                    eVar.t();
                }
            }
        }
        this.f2090f.O(sb);
        return sb.toString();
    }

    public View i(int i6) {
        return (View) this.f2088b.get(i6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            b bVar = (b) childAt.getLayoutParams();
            n.e eVar = bVar.f2155v0;
            if ((childAt.getVisibility() != 8 || bVar.f2127h0 || bVar.f2129i0 || bVar.f2133k0 || isInEditMode) && !bVar.f2131j0) {
                int X = eVar.X();
                int Y = eVar.Y();
                childAt.layout(X, Y, eVar.W() + X, eVar.x() + Y);
            }
        }
        int size = this.f2089e.size();
        if (size > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                ((androidx.constraintlayout.widget.b) this.f2089e.get(i11)).k(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i6, int i7) {
        if (this.f2109y == i6) {
            int i8 = this.f2110z;
        }
        if (!this.f2095k) {
            int childCount = getChildCount();
            int i9 = 0;
            while (true) {
                if (i9 >= childCount) {
                    break;
                }
                if (getChildAt(i9).isLayoutRequested()) {
                    this.f2095k = true;
                    break;
                }
                i9++;
            }
        }
        this.f2109y = i6;
        this.f2110z = i7;
        this.f2090f.Y1(r());
        if (this.f2095k) {
            this.f2095k = false;
            if (A()) {
                this.f2090f.a2();
            }
        }
        v(this.f2090f, this.f2096l, i6, i7);
        u(i6, i7, this.f2090f.W(), this.f2090f.x(), this.f2090f.Q1(), this.f2090f.O1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        n.e p6 = p(view);
        if ((view instanceof f) && !(p6 instanceof n.h)) {
            b bVar = (b) view.getLayoutParams();
            n.h hVar = new n.h();
            bVar.f2155v0 = hVar;
            bVar.f2127h0 = true;
            hVar.A1(bVar.Z);
        }
        if (view instanceof androidx.constraintlayout.widget.b) {
            androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) view;
            bVar2.o();
            ((b) view.getLayoutParams()).f2129i0 = true;
            if (!this.f2089e.contains(bVar2)) {
                this.f2089e.add(bVar2);
            }
        }
        this.f2088b.put(view.getId(), view);
        this.f2095k = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f2088b.remove(view.getId());
        this.f2090f.t1(p(view));
        this.f2089e.remove(view);
        this.f2095k = true;
    }

    public final n.e p(View view) {
        if (view == this) {
            return this.f2090f;
        }
        if (view != null) {
            if (view.getLayoutParams() instanceof b) {
                return ((b) view.getLayoutParams()).f2155v0;
            }
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (view.getLayoutParams() instanceof b) {
                return ((b) view.getLayoutParams()).f2155v0;
            }
            return null;
        }
        return null;
    }

    protected boolean r() {
        if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        s();
        super.requestLayout();
    }

    public void setConstraintSet(d dVar) {
        this.f2097m = dVar;
    }

    @Override // android.view.View
    public void setId(int i6) {
        this.f2088b.remove(getId());
        super.setId(i6);
        this.f2088b.put(getId(), this);
    }

    public void setMaxHeight(int i6) {
        if (i6 == this.f2094j) {
            return;
        }
        this.f2094j = i6;
        requestLayout();
    }

    public void setMaxWidth(int i6) {
        if (i6 == this.f2093i) {
            return;
        }
        this.f2093i = i6;
        requestLayout();
    }

    public void setMinHeight(int i6) {
        if (i6 == this.f2092h) {
            return;
        }
        this.f2092h = i6;
        requestLayout();
    }

    public void setMinWidth(int i6) {
        if (i6 == this.f2091g) {
            return;
        }
        this.f2091g = i6;
        requestLayout();
    }

    public void setOnConstraintsChanged(e eVar) {
        androidx.constraintlayout.widget.c cVar = this.f2098n;
        if (cVar != null) {
            cVar.c(eVar);
        }
    }

    public void setOptimizationLevel(int i6) {
        this.f2096l = i6;
        this.f2090f.W1(i6);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    protected void t(int i6) {
        this.f2098n = new androidx.constraintlayout.widget.c(getContext(), this, i6);
    }

    protected void u(int i6, int i7, int i8, int i9, boolean z6, boolean z7) {
        c cVar = this.f2108x;
        int i10 = cVar.f2166e;
        int resolveSizeAndState = View.resolveSizeAndState(i8 + cVar.f2165d, i6, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(i9 + i10, i7, 0) & 16777215;
        int min = Math.min(this.f2093i, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f2094j, resolveSizeAndState2);
        if (z6) {
            min |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        if (z7) {
            min2 |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        setMeasuredDimension(min, min2);
        this.f2101q = min;
        this.f2102r = min2;
    }

    protected void v(n.f fVar, int i6, int i7, int i8) {
        int i9;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i8);
        int size2 = View.MeasureSpec.getSize(i8);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i10 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.f2108x.c(i7, i8, max, max2, paddingWidth, i10);
        int max3 = Math.max(0, getPaddingStart());
        int max4 = Math.max(0, getPaddingEnd());
        if (max3 <= 0 && max4 <= 0) {
            max3 = Math.max(0, getPaddingLeft());
        } else if (r()) {
            i9 = max4;
            int i11 = size - paddingWidth;
            int i12 = size2 - i10;
            y(fVar, mode, i11, mode2, i12);
            fVar.R1(i6, mode, i11, mode2, i12, this.f2101q, this.f2102r, i9, max);
        }
        i9 = max3;
        int i112 = size - paddingWidth;
        int i122 = size2 - i10;
        y(fVar, mode, i112, mode2, i122);
        fVar.R1(i6, mode, i112, mode2, i122, this.f2101q, this.f2102r, i9, max);
    }

    public void x(int i6, Object obj, Object obj2) {
        if (i6 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f2100p == null) {
                this.f2100p = new HashMap();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.f2100p.put(str, (Integer) obj2);
        }
    }

    protected void y(n.f fVar, int i6, int i7, int i8, int i9) {
        e.b bVar;
        c cVar = this.f2108x;
        int i10 = cVar.f2166e;
        int i11 = cVar.f2165d;
        e.b bVar2 = e.b.FIXED;
        int childCount = getChildCount();
        if (i6 != Integer.MIN_VALUE) {
            if (i6 != 0) {
                if (i6 != 1073741824) {
                    bVar = bVar2;
                    i7 = 0;
                } else {
                    i7 = Math.min(this.f2093i - i11, i7);
                    bVar = bVar2;
                }
            } else {
                bVar = e.b.WRAP_CONTENT;
                if (childCount == 0) {
                    i7 = Math.max(0, this.f2091g);
                }
                i7 = 0;
            }
        } else {
            bVar = e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i7 = Math.max(0, this.f2091g);
            }
        }
        if (i8 != Integer.MIN_VALUE) {
            if (i8 != 0) {
                if (i8 == 1073741824) {
                    i9 = Math.min(this.f2094j - i10, i9);
                }
                i9 = 0;
            } else {
                bVar2 = e.b.WRAP_CONTENT;
                if (childCount == 0) {
                    i9 = Math.max(0, this.f2092h);
                }
                i9 = 0;
            }
        } else {
            bVar2 = e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i9 = Math.max(0, this.f2092h);
            }
        }
        if (i7 != fVar.W() || i9 != fVar.x()) {
            fVar.N1();
        }
        fVar.m1(0);
        fVar.n1(0);
        fVar.X0(this.f2093i - i11);
        fVar.W0(this.f2094j - i10);
        fVar.a1(0);
        fVar.Z0(0);
        fVar.P0(bVar);
        fVar.k1(i7);
        fVar.g1(bVar2);
        fVar.L0(i9);
        fVar.a1(this.f2091g - i11);
        fVar.Z0(this.f2092h - i10);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f2088b = new SparseArray();
        this.f2089e = new ArrayList(4);
        this.f2090f = new n.f();
        this.f2091g = 0;
        this.f2092h = 0;
        this.f2093i = Integer.MAX_VALUE;
        this.f2094j = Integer.MAX_VALUE;
        this.f2095k = true;
        this.f2096l = 257;
        this.f2097m = null;
        this.f2098n = null;
        this.f2099o = -1;
        this.f2100p = new HashMap();
        this.f2101q = -1;
        this.f2102r = -1;
        this.f2103s = -1;
        this.f2104t = -1;
        this.f2105u = 0;
        this.f2106v = 0;
        this.f2107w = new SparseArray();
        this.f2108x = new c(this);
        this.f2109y = 0;
        this.f2110z = 0;
        q(attributeSet, i6, 0);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends ViewGroup.MarginLayoutParams {
        public int A;
        public int B;
        public int C;
        public int D;
        boolean E;
        boolean F;
        public float G;
        public float H;
        public String I;
        float J;
        int K;
        public float L;
        public float M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public int R;
        public int S;
        public int T;
        public int U;
        public float V;
        public float W;
        public int X;
        public int Y;
        public int Z;

        /* renamed from: a, reason: collision with root package name */
        public int f2112a;

        /* renamed from: a0, reason: collision with root package name */
        public boolean f2113a0;

        /* renamed from: b, reason: collision with root package name */
        public int f2114b;

        /* renamed from: b0, reason: collision with root package name */
        public boolean f2115b0;

        /* renamed from: c, reason: collision with root package name */
        public float f2116c;

        /* renamed from: c0, reason: collision with root package name */
        public String f2117c0;

        /* renamed from: d, reason: collision with root package name */
        public boolean f2118d;

        /* renamed from: d0, reason: collision with root package name */
        public int f2119d0;

        /* renamed from: e, reason: collision with root package name */
        public int f2120e;

        /* renamed from: e0, reason: collision with root package name */
        boolean f2121e0;

        /* renamed from: f, reason: collision with root package name */
        public int f2122f;

        /* renamed from: f0, reason: collision with root package name */
        boolean f2123f0;

        /* renamed from: g, reason: collision with root package name */
        public int f2124g;

        /* renamed from: g0, reason: collision with root package name */
        boolean f2125g0;

        /* renamed from: h, reason: collision with root package name */
        public int f2126h;

        /* renamed from: h0, reason: collision with root package name */
        boolean f2127h0;

        /* renamed from: i, reason: collision with root package name */
        public int f2128i;

        /* renamed from: i0, reason: collision with root package name */
        boolean f2129i0;

        /* renamed from: j, reason: collision with root package name */
        public int f2130j;

        /* renamed from: j0, reason: collision with root package name */
        boolean f2131j0;

        /* renamed from: k, reason: collision with root package name */
        public int f2132k;

        /* renamed from: k0, reason: collision with root package name */
        boolean f2133k0;

        /* renamed from: l, reason: collision with root package name */
        public int f2134l;

        /* renamed from: l0, reason: collision with root package name */
        int f2135l0;

        /* renamed from: m, reason: collision with root package name */
        public int f2136m;

        /* renamed from: m0, reason: collision with root package name */
        int f2137m0;

        /* renamed from: n, reason: collision with root package name */
        public int f2138n;

        /* renamed from: n0, reason: collision with root package name */
        int f2139n0;

        /* renamed from: o, reason: collision with root package name */
        public int f2140o;

        /* renamed from: o0, reason: collision with root package name */
        int f2141o0;

        /* renamed from: p, reason: collision with root package name */
        public int f2142p;

        /* renamed from: p0, reason: collision with root package name */
        int f2143p0;

        /* renamed from: q, reason: collision with root package name */
        public int f2144q;

        /* renamed from: q0, reason: collision with root package name */
        int f2145q0;

        /* renamed from: r, reason: collision with root package name */
        public float f2146r;

        /* renamed from: r0, reason: collision with root package name */
        float f2147r0;

        /* renamed from: s, reason: collision with root package name */
        public int f2148s;

        /* renamed from: s0, reason: collision with root package name */
        int f2149s0;

        /* renamed from: t, reason: collision with root package name */
        public int f2150t;

        /* renamed from: t0, reason: collision with root package name */
        int f2151t0;

        /* renamed from: u, reason: collision with root package name */
        public int f2152u;

        /* renamed from: u0, reason: collision with root package name */
        float f2153u0;

        /* renamed from: v, reason: collision with root package name */
        public int f2154v;

        /* renamed from: v0, reason: collision with root package name */
        n.e f2155v0;

        /* renamed from: w, reason: collision with root package name */
        public int f2156w;

        /* renamed from: w0, reason: collision with root package name */
        public boolean f2157w0;

        /* renamed from: x, reason: collision with root package name */
        public int f2158x;

        /* renamed from: y, reason: collision with root package name */
        public int f2159y;

        /* renamed from: z, reason: collision with root package name */
        public int f2160z;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        private static class a {

            /* renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f2161a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f2161a = sparseIntArray;
                sparseIntArray.append(h.R2, 64);
                sparseIntArray.append(h.f2468u2, 65);
                sparseIntArray.append(h.D2, 8);
                sparseIntArray.append(h.E2, 9);
                sparseIntArray.append(h.G2, 10);
                sparseIntArray.append(h.H2, 11);
                sparseIntArray.append(h.N2, 12);
                sparseIntArray.append(h.M2, 13);
                sparseIntArray.append(h.f2398k2, 14);
                sparseIntArray.append(h.f2391j2, 15);
                sparseIntArray.append(h.f2363f2, 16);
                sparseIntArray.append(h.f2377h2, 52);
                sparseIntArray.append(h.f2370g2, 53);
                sparseIntArray.append(h.f2405l2, 2);
                sparseIntArray.append(h.f2419n2, 3);
                sparseIntArray.append(h.f2412m2, 4);
                sparseIntArray.append(h.W2, 49);
                sparseIntArray.append(h.X2, 50);
                sparseIntArray.append(h.f2447r2, 5);
                sparseIntArray.append(h.f2454s2, 6);
                sparseIntArray.append(h.f2461t2, 7);
                sparseIntArray.append(h.f2325a2, 67);
                sparseIntArray.append(h.f2425o1, 1);
                sparseIntArray.append(h.I2, 17);
                sparseIntArray.append(h.J2, 18);
                sparseIntArray.append(h.f2440q2, 19);
                sparseIntArray.append(h.f2433p2, 20);
                sparseIntArray.append(h.f2334b3, 21);
                sparseIntArray.append(h.f2357e3, 22);
                sparseIntArray.append(h.f2342c3, 23);
                sparseIntArray.append(h.Z2, 24);
                sparseIntArray.append(h.f2350d3, 25);
                sparseIntArray.append(h.f2326a3, 26);
                sparseIntArray.append(h.Y2, 55);
                sparseIntArray.append(h.f2364f3, 54);
                sparseIntArray.append(h.f2503z2, 29);
                sparseIntArray.append(h.O2, 30);
                sparseIntArray.append(h.f2426o2, 44);
                sparseIntArray.append(h.B2, 45);
                sparseIntArray.append(h.Q2, 46);
                sparseIntArray.append(h.A2, 47);
                sparseIntArray.append(h.P2, 48);
                sparseIntArray.append(h.f2349d2, 27);
                sparseIntArray.append(h.f2341c2, 28);
                sparseIntArray.append(h.S2, 31);
                sparseIntArray.append(h.f2475v2, 32);
                sparseIntArray.append(h.U2, 33);
                sparseIntArray.append(h.T2, 34);
                sparseIntArray.append(h.V2, 35);
                sparseIntArray.append(h.f2489x2, 36);
                sparseIntArray.append(h.f2482w2, 37);
                sparseIntArray.append(h.f2496y2, 38);
                sparseIntArray.append(h.C2, 39);
                sparseIntArray.append(h.L2, 40);
                sparseIntArray.append(h.F2, 41);
                sparseIntArray.append(h.f2384i2, 42);
                sparseIntArray.append(h.f2356e2, 43);
                sparseIntArray.append(h.K2, 51);
                sparseIntArray.append(h.f2378h3, 66);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2112a = -1;
            this.f2114b = -1;
            this.f2116c = -1.0f;
            this.f2118d = true;
            this.f2120e = -1;
            this.f2122f = -1;
            this.f2124g = -1;
            this.f2126h = -1;
            this.f2128i = -1;
            this.f2130j = -1;
            this.f2132k = -1;
            this.f2134l = -1;
            this.f2136m = -1;
            this.f2138n = -1;
            this.f2140o = -1;
            this.f2142p = -1;
            this.f2144q = 0;
            this.f2146r = 0.0f;
            this.f2148s = -1;
            this.f2150t = -1;
            this.f2152u = -1;
            this.f2154v = -1;
            this.f2156w = Integer.MIN_VALUE;
            this.f2158x = Integer.MIN_VALUE;
            this.f2159y = Integer.MIN_VALUE;
            this.f2160z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f2113a0 = false;
            this.f2115b0 = false;
            this.f2117c0 = null;
            this.f2119d0 = 0;
            this.f2121e0 = true;
            this.f2123f0 = true;
            this.f2125g0 = false;
            this.f2127h0 = false;
            this.f2129i0 = false;
            this.f2131j0 = false;
            this.f2133k0 = false;
            this.f2135l0 = -1;
            this.f2137m0 = -1;
            this.f2139n0 = -1;
            this.f2141o0 = -1;
            this.f2143p0 = Integer.MIN_VALUE;
            this.f2145q0 = Integer.MIN_VALUE;
            this.f2147r0 = 0.5f;
            this.f2155v0 = new n.e();
            this.f2157w0 = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f2418n1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                int i7 = a.f2161a.get(index);
                switch (i7) {
                    case 1:
                        this.Z = obtainStyledAttributes.getInt(index, this.Z);
                        break;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f2142p);
                        this.f2142p = resourceId;
                        if (resourceId == -1) {
                            this.f2142p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f2144q = obtainStyledAttributes.getDimensionPixelSize(index, this.f2144q);
                        break;
                    case 4:
                        float f6 = obtainStyledAttributes.getFloat(index, this.f2146r) % 360.0f;
                        this.f2146r = f6;
                        if (f6 < 0.0f) {
                            this.f2146r = (360.0f - f6) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f2112a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2112a);
                        break;
                    case 6:
                        this.f2114b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2114b);
                        break;
                    case 7:
                        this.f2116c = obtainStyledAttributes.getFloat(index, this.f2116c);
                        break;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f2120e);
                        this.f2120e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f2120e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f2122f);
                        this.f2122f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f2122f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f2124g);
                        this.f2124g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f2124g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f2126h);
                        this.f2126h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f2126h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f2128i);
                        this.f2128i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f2128i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f2130j);
                        this.f2130j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f2130j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f2132k);
                        this.f2132k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f2132k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f2134l);
                        this.f2134l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f2134l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f2136m);
                        this.f2136m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f2136m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f2148s);
                        this.f2148s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f2148s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f2150t);
                        this.f2150t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f2150t = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f2152u);
                        this.f2152u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f2152u = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f2154v);
                        this.f2154v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f2154v = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f2156w = obtainStyledAttributes.getDimensionPixelSize(index, this.f2156w);
                        break;
                    case 22:
                        this.f2158x = obtainStyledAttributes.getDimensionPixelSize(index, this.f2158x);
                        break;
                    case 23:
                        this.f2159y = obtainStyledAttributes.getDimensionPixelSize(index, this.f2159y);
                        break;
                    case 24:
                        this.f2160z = obtainStyledAttributes.getDimensionPixelSize(index, this.f2160z);
                        break;
                    case 25:
                        this.A = obtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = obtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.f2113a0 = obtainStyledAttributes.getBoolean(index, this.f2113a0);
                        break;
                    case 28:
                        this.f2115b0 = obtainStyledAttributes.getBoolean(index, this.f2115b0);
                        break;
                    case 29:
                        this.G = obtainStyledAttributes.getFloat(index, this.G);
                        break;
                    case 30:
                        this.H = obtainStyledAttributes.getFloat(index, this.H);
                        break;
                    case 31:
                        int i8 = obtainStyledAttributes.getInt(index, 0);
                        this.P = i8;
                        if (i8 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i9 = obtainStyledAttributes.getInt(index, 0);
                        this.Q = i9;
                        if (i9 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.R) == -2) {
                                this.R = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.T = obtainStyledAttributes.getDimensionPixelSize(index, this.T);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.T) == -2) {
                                this.T = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.V = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.V));
                        this.P = 2;
                        break;
                    case 36:
                        try {
                            this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.S) == -2) {
                                this.S = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.U = obtainStyledAttributes.getDimensionPixelSize(index, this.U);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.U) == -2) {
                                this.U = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.W = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.W));
                        this.Q = 2;
                        break;
                    default:
                        switch (i7) {
                            case 44:
                                d.p(this, obtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.L = obtainStyledAttributes.getFloat(index, this.L);
                                break;
                            case 46:
                                this.M = obtainStyledAttributes.getFloat(index, this.M);
                                break;
                            case 47:
                                this.N = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.O = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.X = obtainStyledAttributes.getDimensionPixelOffset(index, this.X);
                                break;
                            case 50:
                                this.Y = obtainStyledAttributes.getDimensionPixelOffset(index, this.Y);
                                break;
                            case 51:
                                this.f2117c0 = obtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = obtainStyledAttributes.getResourceId(index, this.f2138n);
                                this.f2138n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f2138n = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                int resourceId16 = obtainStyledAttributes.getResourceId(index, this.f2140o);
                                this.f2140o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f2140o = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                this.D = obtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                break;
                            case 55:
                                this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            default:
                                switch (i7) {
                                    case 64:
                                        d.n(this, obtainStyledAttributes, index, 0);
                                        this.E = true;
                                        break;
                                    case 65:
                                        d.n(this, obtainStyledAttributes, index, 1);
                                        this.F = true;
                                        break;
                                    case 66:
                                        this.f2119d0 = obtainStyledAttributes.getInt(index, this.f2119d0);
                                        break;
                                    case 67:
                                        this.f2118d = obtainStyledAttributes.getBoolean(index, this.f2118d);
                                        break;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.f2127h0 = false;
            this.f2121e0 = true;
            this.f2123f0 = true;
            int i6 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i6 == -2 && this.f2113a0) {
                this.f2121e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i7 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i7 == -2 && this.f2115b0) {
                this.f2123f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i6 == 0 || i6 == -1) {
                this.f2121e0 = false;
                if (i6 == 0 && this.P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f2113a0 = true;
                }
            }
            if (i7 == 0 || i7 == -1) {
                this.f2123f0 = false;
                if (i7 == 0 && this.Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f2115b0 = true;
                }
            }
            if (this.f2116c == -1.0f && this.f2112a == -1 && this.f2114b == -1) {
                return;
            }
            this.f2127h0 = true;
            this.f2121e0 = true;
            this.f2123f0 = true;
            if (!(this.f2155v0 instanceof n.h)) {
                this.f2155v0 = new n.h();
            }
            ((n.h) this.f2155v0).A1(this.Z);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void resolveLayoutDirection(int i6) {
            boolean z6;
            int i7;
            int i8;
            int i9;
            int i10;
            int i11 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i12 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i6);
            boolean z7 = false;
            if (1 == getLayoutDirection()) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f2139n0 = -1;
            this.f2141o0 = -1;
            this.f2135l0 = -1;
            this.f2137m0 = -1;
            this.f2143p0 = this.f2156w;
            this.f2145q0 = this.f2159y;
            float f6 = this.G;
            this.f2147r0 = f6;
            int i13 = this.f2112a;
            this.f2149s0 = i13;
            int i14 = this.f2114b;
            this.f2151t0 = i14;
            float f7 = this.f2116c;
            this.f2153u0 = f7;
            if (z6) {
                int i15 = this.f2148s;
                if (i15 != -1) {
                    this.f2139n0 = i15;
                } else {
                    int i16 = this.f2150t;
                    if (i16 != -1) {
                        this.f2141o0 = i16;
                    }
                    i7 = this.f2152u;
                    if (i7 != -1) {
                        this.f2137m0 = i7;
                        z7 = true;
                    }
                    i8 = this.f2154v;
                    if (i8 != -1) {
                        this.f2135l0 = i8;
                        z7 = true;
                    }
                    i9 = this.A;
                    if (i9 != Integer.MIN_VALUE) {
                        this.f2145q0 = i9;
                    }
                    i10 = this.B;
                    if (i10 != Integer.MIN_VALUE) {
                        this.f2143p0 = i10;
                    }
                    if (z7) {
                        this.f2147r0 = 1.0f - f6;
                    }
                    if (this.f2127h0 && this.Z == 1 && this.f2118d) {
                        if (f7 == -1.0f) {
                            this.f2153u0 = 1.0f - f7;
                            this.f2149s0 = -1;
                            this.f2151t0 = -1;
                        } else if (i13 != -1) {
                            this.f2151t0 = i13;
                            this.f2149s0 = -1;
                            this.f2153u0 = -1.0f;
                        } else if (i14 != -1) {
                            this.f2149s0 = i14;
                            this.f2151t0 = -1;
                            this.f2153u0 = -1.0f;
                        }
                    }
                }
                z7 = true;
                i7 = this.f2152u;
                if (i7 != -1) {
                }
                i8 = this.f2154v;
                if (i8 != -1) {
                }
                i9 = this.A;
                if (i9 != Integer.MIN_VALUE) {
                }
                i10 = this.B;
                if (i10 != Integer.MIN_VALUE) {
                }
                if (z7) {
                }
                if (this.f2127h0) {
                    if (f7 == -1.0f) {
                    }
                }
            } else {
                int i17 = this.f2148s;
                if (i17 != -1) {
                    this.f2137m0 = i17;
                }
                int i18 = this.f2150t;
                if (i18 != -1) {
                    this.f2135l0 = i18;
                }
                int i19 = this.f2152u;
                if (i19 != -1) {
                    this.f2139n0 = i19;
                }
                int i20 = this.f2154v;
                if (i20 != -1) {
                    this.f2141o0 = i20;
                }
                int i21 = this.A;
                if (i21 != Integer.MIN_VALUE) {
                    this.f2143p0 = i21;
                }
                int i22 = this.B;
                if (i22 != Integer.MIN_VALUE) {
                    this.f2145q0 = i22;
                }
            }
            if (this.f2152u == -1 && this.f2154v == -1 && this.f2150t == -1 && this.f2148s == -1) {
                int i23 = this.f2124g;
                if (i23 != -1) {
                    this.f2139n0 = i23;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i12 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i12;
                    }
                } else {
                    int i24 = this.f2126h;
                    if (i24 != -1) {
                        this.f2141o0 = i24;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i12 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i12;
                        }
                    }
                }
                int i25 = this.f2120e;
                if (i25 != -1) {
                    this.f2135l0 = i25;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0 && i11 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).leftMargin = i11;
                        return;
                    }
                    return;
                }
                int i26 = this.f2122f;
                if (i26 != -1) {
                    this.f2137m0 = i26;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0 && i11 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).leftMargin = i11;
                    }
                }
            }
        }

        public b(int i6, int i7) {
            super(i6, i7);
            this.f2112a = -1;
            this.f2114b = -1;
            this.f2116c = -1.0f;
            this.f2118d = true;
            this.f2120e = -1;
            this.f2122f = -1;
            this.f2124g = -1;
            this.f2126h = -1;
            this.f2128i = -1;
            this.f2130j = -1;
            this.f2132k = -1;
            this.f2134l = -1;
            this.f2136m = -1;
            this.f2138n = -1;
            this.f2140o = -1;
            this.f2142p = -1;
            this.f2144q = 0;
            this.f2146r = 0.0f;
            this.f2148s = -1;
            this.f2150t = -1;
            this.f2152u = -1;
            this.f2154v = -1;
            this.f2156w = Integer.MIN_VALUE;
            this.f2158x = Integer.MIN_VALUE;
            this.f2159y = Integer.MIN_VALUE;
            this.f2160z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f2113a0 = false;
            this.f2115b0 = false;
            this.f2117c0 = null;
            this.f2119d0 = 0;
            this.f2121e0 = true;
            this.f2123f0 = true;
            this.f2125g0 = false;
            this.f2127h0 = false;
            this.f2129i0 = false;
            this.f2131j0 = false;
            this.f2133k0 = false;
            this.f2135l0 = -1;
            this.f2137m0 = -1;
            this.f2139n0 = -1;
            this.f2141o0 = -1;
            this.f2143p0 = Integer.MIN_VALUE;
            this.f2145q0 = Integer.MIN_VALUE;
            this.f2147r0 = 0.5f;
            this.f2155v0 = new n.e();
            this.f2157w0 = false;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2112a = -1;
            this.f2114b = -1;
            this.f2116c = -1.0f;
            this.f2118d = true;
            this.f2120e = -1;
            this.f2122f = -1;
            this.f2124g = -1;
            this.f2126h = -1;
            this.f2128i = -1;
            this.f2130j = -1;
            this.f2132k = -1;
            this.f2134l = -1;
            this.f2136m = -1;
            this.f2138n = -1;
            this.f2140o = -1;
            this.f2142p = -1;
            this.f2144q = 0;
            this.f2146r = 0.0f;
            this.f2148s = -1;
            this.f2150t = -1;
            this.f2152u = -1;
            this.f2154v = -1;
            this.f2156w = Integer.MIN_VALUE;
            this.f2158x = Integer.MIN_VALUE;
            this.f2159y = Integer.MIN_VALUE;
            this.f2160z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f2113a0 = false;
            this.f2115b0 = false;
            this.f2117c0 = null;
            this.f2119d0 = 0;
            this.f2121e0 = true;
            this.f2123f0 = true;
            this.f2125g0 = false;
            this.f2127h0 = false;
            this.f2129i0 = false;
            this.f2131j0 = false;
            this.f2133k0 = false;
            this.f2135l0 = -1;
            this.f2137m0 = -1;
            this.f2139n0 = -1;
            this.f2141o0 = -1;
            this.f2143p0 = Integer.MIN_VALUE;
            this.f2145q0 = Integer.MIN_VALUE;
            this.f2147r0 = 0.5f;
            this.f2155v0 = new n.e();
            this.f2157w0 = false;
        }
    }
}
