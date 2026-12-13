package androidx.coordinatorlayout.widget;

import B.f;
import B.g;
import D0.j;
import E0.x;
import F.a;
import G.c;
import G.d;
import G.e;
import G.h;
import J5.B;
import T.b;
import U.D;
import U.InterfaceC0287l;
import U.InterfaceC0288m;
import U.L;
import U.q0;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.WeakHashMap;
import x.C1432j;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC0287l, InterfaceC0288m {

    /* renamed from: G, reason: collision with root package name */
    public static final String f8783G;

    /* renamed from: H, reason: collision with root package name */
    public static final Class[] f8784H;

    /* renamed from: I, reason: collision with root package name */
    public static final ThreadLocal f8785I;

    /* renamed from: J, reason: collision with root package name */
    public static final g f8786J;

    /* renamed from: K, reason: collision with root package name */
    public static final b f8787K;

    /* renamed from: A, reason: collision with root package name */
    public q0 f8788A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f8789B;

    /* renamed from: C, reason: collision with root package name */
    public Drawable f8790C;

    /* renamed from: D, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f8791D;

    /* renamed from: E, reason: collision with root package name */
    public x f8792E;

    /* renamed from: F, reason: collision with root package name */
    public final j f8793F;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f8794a;

    /* renamed from: b, reason: collision with root package name */
    public final B f8795b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f8796c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f8797d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f8798e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f8799f;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8800t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f8801u;

    /* renamed from: v, reason: collision with root package name */
    public final int[] f8802v;

    /* renamed from: w, reason: collision with root package name */
    public View f8803w;

    /* renamed from: x, reason: collision with root package name */
    public View f8804x;

    /* renamed from: y, reason: collision with root package name */
    public e f8805y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f8806z;

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        f8783G = r02 != null ? r02.getName() : null;
        f8786J = new g(1);
        f8784H = new Class[]{Context.class, AttributeSet.class};
        f8785I = new ThreadLocal();
        f8787K = new b();
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.f8794a = new ArrayList();
        this.f8795b = new B(7);
        this.f8796c = new ArrayList();
        this.f8797d = new ArrayList();
        this.f8798e = new int[2];
        this.f8799f = new int[2];
        this.f8793F = new j(3);
        int[] iArr = a.f2090a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f8802v = intArray;
            float f9 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i9 = 0; i9 < length; i9++) {
                this.f8802v[i9] = (int) (r2[i9] * f9);
            }
        }
        this.f8790C = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        w();
        super.setOnHierarchyChangeListener(new c(this));
        WeakHashMap weakHashMap = L.f6624a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static Rect g() {
        Rect rect = (Rect) f8787K.a();
        return rect == null ? new Rect() : rect;
    }

    public static void l(int i9, Rect rect, Rect rect2, d dVar, int i10, int i11) {
        int i12 = dVar.f2277c;
        if (i12 == 0) {
            i12 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i12, i9);
        int i13 = dVar.f2278d;
        if ((i13 & 7) == 0) {
            i13 |= 8388611;
        }
        if ((i13 & 112) == 0) {
            i13 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i13, i9);
        int i14 = absoluteGravity & 7;
        int i15 = absoluteGravity & 112;
        int i16 = absoluteGravity2 & 7;
        int i17 = absoluteGravity2 & 112;
        int width = i16 != 1 ? i16 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i17 != 16 ? i17 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i14 == 1) {
            width -= i10 / 2;
        } else if (i14 != 5) {
            width -= i10;
        }
        if (i15 == 16) {
            height -= i11 / 2;
        } else if (i15 != 80) {
            height -= i11;
        }
        rect2.set(width, height, i10 + width, i11 + height);
    }

    public static d n(View view) {
        d dVar = (d) view.getLayoutParams();
        if (!dVar.f2276b) {
            G.b bVar = null;
            for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                bVar = (G.b) cls.getAnnotation(G.b.class);
                if (bVar != null) {
                    break;
                }
            }
            if (bVar != null) {
                try {
                    G.a aVar = (G.a) bVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    G.a aVar2 = dVar.f2275a;
                    if (aVar2 != aVar) {
                        if (aVar2 != null) {
                            aVar2.e();
                        }
                        dVar.f2275a = aVar;
                        dVar.f2276b = true;
                        if (aVar != null) {
                            aVar.c(dVar);
                        }
                    }
                } catch (Exception e9) {
                    Log.e("CoordinatorLayout", "Default behavior class " + bVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e9);
                }
            }
            dVar.f2276b = true;
        }
        return dVar;
    }

    public static void u(View view, int i9) {
        d dVar = (d) view.getLayoutParams();
        int i10 = dVar.f2283i;
        if (i10 != i9) {
            WeakHashMap weakHashMap = L.f6624a;
            view.offsetLeftAndRight(i9 - i10);
            dVar.f2283i = i9;
        }
    }

    public static void v(View view, int i9) {
        d dVar = (d) view.getLayoutParams();
        int i10 = dVar.f2284j;
        if (i10 != i9) {
            WeakHashMap weakHashMap = L.f6624a;
            view.offsetTopAndBottom(i9 - i10);
            dVar.f2284j = i9;
        }
    }

    @Override // U.InterfaceC0287l
    public final void a(View view, View view2, int i9, int i10) {
        j jVar = this.f8793F;
        if (i10 == 1) {
            jVar.f1283c = i9;
        } else {
            jVar.f1282b = i9;
        }
        this.f8804x = view2;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            ((d) getChildAt(i11).getLayoutParams()).getClass();
        }
    }

    @Override // U.InterfaceC0287l
    public final void b(View view, int i9) {
        j jVar = this.f8793F;
        if (i9 == 1) {
            jVar.f1283c = 0;
        } else {
            jVar.f1282b = 0;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            d dVar = (d) childAt.getLayoutParams();
            if (dVar.a(i9)) {
                G.a aVar = dVar.f2275a;
                if (aVar != null) {
                    aVar.p(childAt, view, i9);
                }
                if (i9 == 0) {
                    dVar.m = false;
                } else if (i9 == 1) {
                    dVar.f2286n = false;
                }
            }
        }
        this.f8804x = null;
    }

    @Override // U.InterfaceC0287l
    public final void c(View view, int i9, int i10, int[] iArr, int i11) {
        G.a aVar;
        int childCount = getChildCount();
        boolean z8 = false;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.a(i11) && (aVar = dVar.f2275a) != null) {
                    int[] iArr2 = this.f8798e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    aVar.j(this, childAt, view, i9, i10, iArr2, i11);
                    i12 = i9 > 0 ? Math.max(i12, iArr2[0]) : Math.min(i12, iArr2[0]);
                    i13 = i10 > 0 ? Math.max(i13, iArr2[1]) : Math.min(i13, iArr2[1]);
                    z8 = true;
                }
            }
        }
        iArr[0] = i12;
        iArr[1] = i13;
        if (z8) {
            p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof d) && super.checkLayoutParams(layoutParams);
    }

    @Override // U.InterfaceC0288m
    public final void d(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        G.a aVar;
        int childCount = getChildCount();
        int i14 = 0;
        int i15 = 0;
        boolean z8 = false;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.a(i13) && (aVar = dVar.f2275a) != null) {
                    int[] iArr2 = this.f8798e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    aVar.k(this, childAt, i10, i11, i12, iArr2);
                    i14 = i11 > 0 ? Math.max(i14, iArr2[0]) : Math.min(i14, iArr2[0]);
                    i15 = i12 > 0 ? Math.max(i15, iArr2[1]) : Math.min(i15, iArr2[1]);
                    z8 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i14;
        iArr[1] = iArr[1] + i15;
        if (z8) {
            p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j9) {
        G.a aVar = ((d) view.getLayoutParams()).f2275a;
        if (aVar != null) {
            aVar.getClass();
        }
        return super.drawChild(canvas, view, j9);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f8790C;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // U.InterfaceC0287l
    public final void e(View view, int i9, int i10, int i11, int i12, int i13) {
        d(view, i9, i10, i11, i12, 0, this.f8799f);
    }

    @Override // U.InterfaceC0287l
    public final boolean f(View view, View view2, int i9, int i10) {
        int childCount = getChildCount();
        boolean z8 = false;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                G.a aVar = dVar.f2275a;
                if (aVar != null) {
                    boolean o8 = aVar.o(childAt, i9, i10);
                    z8 |= o8;
                    if (i10 == 0) {
                        dVar.m = o8;
                    } else if (i10 == 1) {
                        dVar.f2286n = o8;
                    }
                } else if (i10 == 0) {
                    dVar.m = false;
                } else if (i10 == 1) {
                    dVar.f2286n = false;
                }
            }
        }
        return z8;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new d();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        s();
        return Collections.unmodifiableList(this.f8794a);
    }

    public final q0 getLastWindowInsets() {
        return this.f8788A;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        j jVar = this.f8793F;
        return jVar.f1283c | jVar.f1282b;
    }

    public Drawable getStatusBarBackground() {
        return this.f8790C;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h(d dVar, Rect rect, int i9, int i10) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i9) - ((ViewGroup.MarginLayoutParams) dVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i10) - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin));
        rect.set(max, max2, i9 + max, i10 + max2);
    }

    public final void i(View view, Rect rect, boolean z8) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z8) {
            k(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList j(View view) {
        C1432j c1432j = (C1432j) this.f8795b.f3831c;
        int i9 = c1432j.f17364c;
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < i9; i10++) {
            ArrayList arrayList2 = (ArrayList) c1432j.j(i10);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c1432j.f(i10));
            }
        }
        ArrayList arrayList3 = this.f8797d;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final void k(View view, Rect rect) {
        ThreadLocal threadLocal = h.f2291a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = h.f2291a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        h.a(this, view, matrix);
        ThreadLocal threadLocal3 = h.f2292b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int m(int i9) {
        int[] iArr = this.f8802v;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i9);
            return 0;
        }
        if (i9 >= 0 && i9 < iArr.length) {
            return iArr[i9];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i9 + " out of range for " + this);
        return 0;
    }

    public final boolean o(View view, int i9, int i10) {
        b bVar = f8787K;
        Rect g2 = g();
        k(view, g2);
        try {
            return g2.contains(i9, i10);
        } finally {
            g2.setEmpty();
            bVar.c(g2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t(false);
        if (this.f8806z) {
            if (this.f8805y == null) {
                this.f8805y = new e(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f8805y);
        }
        if (this.f8788A == null) {
            WeakHashMap weakHashMap = L.f6624a;
            if (getFitsSystemWindows()) {
                U.B.c(this);
            }
        }
        this.f8801u = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t(false);
        if (this.f8806z && this.f8805y != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f8805y);
        }
        View view = this.f8804x;
        if (view != null) {
            b(view, 0);
        }
        this.f8801u = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f8789B || this.f8790C == null) {
            return;
        }
        q0 q0Var = this.f8788A;
        int d4 = q0Var != null ? q0Var.d() : 0;
        if (d4 > 0) {
            this.f8790C.setBounds(0, 0, getWidth(), d4);
            this.f8790C.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            t(true);
        }
        boolean r9 = r(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return r9;
        }
        t(true);
        return r9;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        G.a aVar;
        WeakHashMap weakHashMap = L.f6624a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f8794a;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            View view = (View) arrayList.get(i13);
            if (view.getVisibility() != 8 && ((aVar = ((d) view.getLayoutParams()).f2275a) == null || !aVar.g(this, view, layoutDirection))) {
                q(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x018c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i9, int i10) {
        boolean z8;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        G.a aVar;
        int i17;
        View view;
        ArrayList arrayList;
        int i18;
        int i19;
        int i20;
        boolean z9;
        int i21;
        int i22;
        int i23;
        int max;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.s();
        int childCount = coordinatorLayout.getChildCount();
        int i24 = 0;
        loop0: while (true) {
            if (i24 >= childCount) {
                z8 = false;
                break;
            }
            View childAt = coordinatorLayout.getChildAt(i24);
            C1432j c1432j = (C1432j) coordinatorLayout.f8795b.f3831c;
            int i25 = c1432j.f17364c;
            for (int i26 = 0; i26 < i25; i26++) {
                ArrayList arrayList2 = (ArrayList) c1432j.j(i26);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z8 = true;
                    break loop0;
                }
            }
            i24++;
        }
        if (z8 != coordinatorLayout.f8806z) {
            if (z8) {
                if (coordinatorLayout.f8801u) {
                    if (coordinatorLayout.f8805y == null) {
                        coordinatorLayout.f8805y = new e(coordinatorLayout);
                    }
                    coordinatorLayout.getViewTreeObserver().addOnPreDrawListener(coordinatorLayout.f8805y);
                }
                coordinatorLayout.f8806z = true;
            } else {
                if (coordinatorLayout.f8801u && coordinatorLayout.f8805y != null) {
                    coordinatorLayout.getViewTreeObserver().removeOnPreDrawListener(coordinatorLayout.f8805y);
                }
                coordinatorLayout.f8806z = false;
            }
        }
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        WeakHashMap weakHashMap = L.f6624a;
        int layoutDirection = coordinatorLayout.getLayoutDirection();
        boolean z10 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        int i27 = paddingLeft + paddingRight;
        int i28 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z11 = coordinatorLayout.f8788A != null && coordinatorLayout.getFitsSystemWindows();
        ArrayList arrayList3 = coordinatorLayout.f8794a;
        int size3 = arrayList3.size();
        int i29 = 0;
        int i30 = 0;
        while (i29 < size3) {
            View view2 = (View) arrayList3.get(i29);
            int i31 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                arrayList = arrayList3;
                i14 = size3;
                i21 = paddingLeft;
                i19 = paddingRight;
                suggestedMinimumWidth = i31;
                z9 = false;
                i23 = i29;
            } else {
                d dVar = (d) view2.getLayoutParams();
                int i32 = dVar.f2279e;
                if (i32 < 0 || mode == 0) {
                    i11 = suggestedMinimumHeight;
                } else {
                    int m = coordinatorLayout.m(i32);
                    int i33 = dVar.f2277c;
                    if (i33 == 0) {
                        i33 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i33, layoutDirection) & 7;
                    i11 = suggestedMinimumHeight;
                    if ((absoluteGravity == 3 && !z10) || (absoluteGravity == 5 && z10)) {
                        max = Math.max(0, (size - paddingRight) - m);
                    } else if ((absoluteGravity == 5 && !z10) || (absoluteGravity == 3 && z10)) {
                        max = Math.max(0, m - paddingLeft);
                    }
                    int i34 = size3;
                    i13 = max;
                    i12 = i34;
                    if (z11 || view2.getFitsSystemWindows()) {
                        i14 = i12;
                        i15 = i9;
                        i16 = i10;
                    } else {
                        i14 = i12;
                        int c3 = coordinatorLayout.f8788A.c() + coordinatorLayout.f8788A.b();
                        int a2 = coordinatorLayout.f8788A.a() + coordinatorLayout.f8788A.d();
                        i15 = View.MeasureSpec.makeMeasureSpec(size - c3, mode);
                        i16 = View.MeasureSpec.makeMeasureSpec(size2 - a2, mode2);
                    }
                    aVar = dVar.f2275a;
                    if (aVar == null) {
                        ArrayList arrayList4 = arrayList3;
                        int i35 = i15;
                        arrayList = arrayList4;
                        z9 = false;
                        i19 = paddingRight;
                        i20 = i11;
                        i21 = paddingLeft;
                        i22 = i31;
                        i23 = i29;
                        int i36 = i16;
                        boolean h9 = aVar.h(this, view2, i35, i13, i36);
                        view = view2;
                        i15 = i35;
                        i18 = i13;
                        i17 = i36;
                        if (h9) {
                            coordinatorLayout = this;
                            int max2 = Math.max(i22, view.getMeasuredWidth() + i27 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                            int max3 = Math.max(i20, view.getMeasuredHeight() + i28 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                            i30 = View.combineMeasuredStates(i30, view.getMeasuredState());
                            suggestedMinimumWidth = max2;
                            suggestedMinimumHeight = max3;
                        }
                    } else {
                        int i37 = i13;
                        i17 = i16;
                        view = view2;
                        arrayList = arrayList3;
                        i18 = i37;
                        i19 = paddingRight;
                        i20 = i11;
                        z9 = false;
                        i21 = paddingLeft;
                        i22 = i31;
                        i23 = i29;
                    }
                    coordinatorLayout = this;
                    coordinatorLayout.measureChildWithMargins(view, i15, i18, i17, 0);
                    int max22 = Math.max(i22, view.getMeasuredWidth() + i27 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                    int max32 = Math.max(i20, view.getMeasuredHeight() + i28 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                    i30 = View.combineMeasuredStates(i30, view.getMeasuredState());
                    suggestedMinimumWidth = max22;
                    suggestedMinimumHeight = max32;
                }
                i12 = size3;
                i13 = 0;
                if (z11) {
                }
                i14 = i12;
                i15 = i9;
                i16 = i10;
                aVar = dVar.f2275a;
                if (aVar == null) {
                }
                coordinatorLayout = this;
                coordinatorLayout.measureChildWithMargins(view, i15, i18, i17, 0);
                int max222 = Math.max(i22, view.getMeasuredWidth() + i27 + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                int max322 = Math.max(i20, view.getMeasuredHeight() + i28 + ((ViewGroup.MarginLayoutParams) dVar).topMargin + ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
                i30 = View.combineMeasuredStates(i30, view.getMeasuredState());
                suggestedMinimumWidth = max222;
                suggestedMinimumHeight = max322;
            }
            i29 = i23 + 1;
            arrayList3 = arrayList;
            size3 = i14;
            paddingLeft = i21;
            paddingRight = i19;
        }
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i9, (-16777216) & i30), View.resolveSizeAndState(suggestedMinimumHeight, i10, i30 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f9, float f10, boolean z8) {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.a(0)) {
                    G.a aVar = dVar.f2275a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f9, float f10) {
        G.a aVar;
        int childCount = getChildCount();
        boolean z8 = false;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                if (dVar.a(0) && (aVar = dVar.f2275a) != null) {
                    z8 |= aVar.i(view);
                }
            }
        }
        return z8;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i9, int i10, int[] iArr) {
        c(view, i9, i10, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i9, int i10, int i11, int i12) {
        e(view, i9, i10, i11, i12, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i9) {
        a(view, view2, i9, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof G.g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        G.g gVar = (G.g) parcelable;
        super.onRestoreInstanceState(gVar.f8251a);
        SparseArray sparseArray = gVar.f2290c;
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            int id = childAt.getId();
            G.a aVar = n(childAt).f2275a;
            if (id != -1 && aVar != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                aVar.m(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable n2;
        G.g gVar = new G.g(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            int id = childAt.getId();
            G.a aVar = ((d) childAt.getLayoutParams()).f2275a;
            if (id != -1 && aVar != null && (n2 = aVar.n(childAt)) != null) {
                sparseArray.append(id, n2);
            }
        }
        gVar.f2290c = sparseArray;
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i9) {
        return f(view, view2, i9, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r3 != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z8;
        boolean q4;
        MotionEvent motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f8803w == null) {
            z8 = r(motionEvent, 1);
        } else {
            z8 = false;
        }
        G.a aVar = ((d) this.f8803w.getLayoutParams()).f2275a;
        if (aVar != null) {
            q4 = aVar.q(this.f8803w, motionEvent);
            motionEvent2 = null;
            if (this.f8803w != null) {
                q4 |= super.onTouchEvent(motionEvent);
            } else if (z8) {
                long uptimeMillis = SystemClock.uptimeMillis();
                motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEvent2);
            }
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return q4;
            }
            t(false);
            return q4;
        }
        q4 = false;
        motionEvent2 = null;
        if (this.f8803w != null) {
        }
        if (motionEvent2 != null) {
        }
        if (actionMasked == 1) {
        }
        t(false);
        return q4;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0047 A[EDGE_INSN: B:117:0x0047->B:9:0x0047 BREAK  A[LOOP:2: B:109:0x02ad->B:115:0x02c4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(int i9) {
        Rect rect;
        int i10;
        Rect rect2;
        int i11;
        int i12;
        boolean z8;
        boolean z9;
        int width;
        int i13;
        int i14;
        int i15;
        int height;
        int i16;
        int i17;
        int i18;
        int i19;
        ArrayList arrayList;
        Rect rect3;
        Rect rect4;
        int i20;
        b bVar;
        int i21;
        G.a aVar;
        WeakHashMap weakHashMap = L.f6624a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList2 = this.f8794a;
        int size = arrayList2.size();
        Rect g2 = g();
        Rect g9 = g();
        Rect g10 = g();
        int i22 = 0;
        while (true) {
            b bVar2 = f8787K;
            if (i22 >= size) {
                Rect rect5 = g9;
                Rect rect6 = g10;
                g2.setEmpty();
                bVar2.c(g2);
                rect5.setEmpty();
                bVar2.c(rect5);
                rect6.setEmpty();
                bVar2.c(rect6);
                return;
            }
            View view = (View) arrayList2.get(i22);
            d dVar = (d) view.getLayoutParams();
            if (i9 == 0 && view.getVisibility() == 8) {
                rect = g9;
                rect2 = g10;
                i10 = i22;
                i12 = size;
            } else {
                int i23 = 0;
                while (i23 < i22) {
                    if (dVar.l == ((View) arrayList2.get(i23))) {
                        d dVar2 = (d) view.getLayoutParams();
                        if (dVar2.f2285k != null) {
                            rect3 = g9;
                            Rect g11 = g();
                            Rect g12 = g();
                            Rect rect7 = g10;
                            Rect g13 = g();
                            i19 = i23;
                            k(dVar2.f2285k, g11);
                            i(view, g12, false);
                            i20 = i22;
                            int measuredWidth = view.getMeasuredWidth();
                            b bVar3 = bVar2;
                            int measuredHeight = view.getMeasuredHeight();
                            bVar = bVar3;
                            arrayList = arrayList2;
                            l(layoutDirection, g11, g13, dVar2, measuredWidth, measuredHeight);
                            i21 = size;
                            rect4 = rect7;
                            boolean z10 = (g13.left == g12.left && g13.top == g12.top) ? false : true;
                            h(dVar2, g13, measuredWidth, measuredHeight);
                            int i24 = g13.left - g12.left;
                            int i25 = g13.top - g12.top;
                            if (i24 != 0) {
                                WeakHashMap weakHashMap2 = L.f6624a;
                                view.offsetLeftAndRight(i24);
                            }
                            if (i25 != 0) {
                                WeakHashMap weakHashMap3 = L.f6624a;
                                view.offsetTopAndBottom(i25);
                            }
                            if (z10 && (aVar = dVar2.f2275a) != null) {
                                aVar.d(this, view, dVar2.f2285k);
                            }
                            g11.setEmpty();
                            bVar.c(g11);
                            g12.setEmpty();
                            bVar.c(g12);
                            g13.setEmpty();
                            bVar.c(g13);
                            bVar2 = bVar;
                            i23 = i19 + 1;
                            g9 = rect3;
                            i22 = i20;
                            arrayList2 = arrayList;
                            size = i21;
                            g10 = rect4;
                        }
                    }
                    i19 = i23;
                    arrayList = arrayList2;
                    rect3 = g9;
                    rect4 = g10;
                    i20 = i22;
                    bVar = bVar2;
                    i21 = size;
                    bVar2 = bVar;
                    i23 = i19 + 1;
                    g9 = rect3;
                    i22 = i20;
                    arrayList2 = arrayList;
                    size = i21;
                    g10 = rect4;
                }
                ArrayList arrayList3 = arrayList2;
                rect = g9;
                Rect rect8 = g10;
                i10 = i22;
                f fVar = bVar2;
                int i26 = size;
                i(view, rect, true);
                if (dVar.f2281g != 0 && !rect.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(dVar.f2281g, layoutDirection);
                    int i27 = absoluteGravity & 112;
                    if (i27 == 48) {
                        g2.top = Math.max(g2.top, rect.bottom);
                    } else if (i27 == 80) {
                        g2.bottom = Math.max(g2.bottom, getHeight() - rect.top);
                    }
                    int i28 = absoluteGravity & 7;
                    if (i28 == 3) {
                        g2.left = Math.max(g2.left, rect.right);
                    } else if (i28 == 5) {
                        g2.right = Math.max(g2.right, getWidth() - rect.left);
                    }
                }
                if (dVar.f2282h != 0 && view.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = L.f6624a;
                    if (view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
                        d dVar3 = (d) view.getLayoutParams();
                        G.a aVar2 = dVar3.f2275a;
                        Rect g14 = g();
                        Rect g15 = g();
                        g15.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                        if (aVar2 == null || !aVar2.a(view)) {
                            g14.set(g15);
                        } else if (!g15.contains(g14)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + g14.toShortString() + " | Bounds:" + g15.toShortString());
                        }
                        g15.setEmpty();
                        fVar.c(g15);
                        if (!g14.isEmpty()) {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(dVar3.f2282h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i17 = (g14.top - ((ViewGroup.MarginLayoutParams) dVar3).topMargin) - dVar3.f2284j) >= (i18 = g2.top)) {
                                z8 = false;
                            } else {
                                v(view, i18 - i17);
                                z8 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - g14.bottom) - ((ViewGroup.MarginLayoutParams) dVar3).bottomMargin) + dVar3.f2284j) < (i16 = g2.bottom)) {
                                v(view, height - i16);
                                z8 = true;
                            }
                            if (!z8) {
                                v(view, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i14 = (g14.left - ((ViewGroup.MarginLayoutParams) dVar3).leftMargin) - dVar3.f2283i) >= (i15 = g2.left)) {
                                z9 = false;
                            } else {
                                u(view, i15 - i14);
                                z9 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - g14.right) - ((ViewGroup.MarginLayoutParams) dVar3).rightMargin) + dVar3.f2283i) < (i13 = g2.right)) {
                                u(view, width - i13);
                                z9 = true;
                            }
                            if (!z9) {
                                u(view, 0);
                            }
                            g14.setEmpty();
                            fVar.c(g14);
                            if (i9 == 2) {
                                rect2 = rect8;
                                rect2.set(((d) view.getLayoutParams()).f2287o);
                                if (rect2.equals(rect)) {
                                    arrayList2 = arrayList3;
                                    i12 = i26;
                                } else {
                                    ((d) view.getLayoutParams()).f2287o.set(rect);
                                }
                            } else {
                                rect2 = rect8;
                            }
                            i11 = i10 + 1;
                            i12 = i26;
                            while (true) {
                                arrayList2 = arrayList3;
                                if (i11 < i12) {
                                    break;
                                }
                                View view2 = (View) arrayList2.get(i11);
                                G.a aVar3 = ((d) view2.getLayoutParams()).f2275a;
                                if (aVar3 != null) {
                                    aVar3.b(view2);
                                }
                                i11++;
                                arrayList3 = arrayList2;
                            }
                        } else {
                            g14.setEmpty();
                            fVar.c(g14);
                        }
                    }
                }
                if (i9 == 2) {
                }
                i11 = i10 + 1;
                i12 = i26;
                while (true) {
                    arrayList2 = arrayList3;
                    if (i11 < i12) {
                    }
                    i11++;
                    arrayList3 = arrayList2;
                }
            }
            i22 = i10 + 1;
            size = i12;
            g10 = rect2;
            g9 = rect;
        }
    }

    public final void q(View view, int i9) {
        Rect g2;
        Rect g9;
        d dVar = (d) view.getLayoutParams();
        View view2 = dVar.f2285k;
        if (view2 == null && dVar.f2280f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        b bVar = f8787K;
        if (view2 != null) {
            g2 = g();
            g9 = g();
            try {
                k(view2, g2);
                d dVar2 = (d) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                l(i9, g2, g9, dVar2, measuredWidth, measuredHeight);
                h(dVar2, g9, measuredWidth, measuredHeight);
                view.layout(g9.left, g9.top, g9.right, g9.bottom);
                return;
            } finally {
                g2.setEmpty();
                bVar.c(g2);
                g9.setEmpty();
                bVar.c(g9);
            }
        }
        int i10 = dVar.f2279e;
        if (i10 < 0) {
            d dVar3 = (d) view.getLayoutParams();
            g2 = g();
            g2.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) dVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) dVar3).bottomMargin);
            if (this.f8788A != null) {
                WeakHashMap weakHashMap = L.f6624a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    g2.left = this.f8788A.b() + g2.left;
                    g2.top = this.f8788A.d() + g2.top;
                    g2.right -= this.f8788A.c();
                    g2.bottom -= this.f8788A.a();
                }
            }
            g9 = g();
            int i11 = dVar3.f2277c;
            if ((i11 & 7) == 0) {
                i11 |= 8388611;
            }
            if ((i11 & 112) == 0) {
                i11 |= 48;
            }
            Gravity.apply(i11, view.getMeasuredWidth(), view.getMeasuredHeight(), g2, g9, i9);
            view.layout(g9.left, g9.top, g9.right, g9.bottom);
            return;
        }
        d dVar4 = (d) view.getLayoutParams();
        int i12 = dVar4.f2277c;
        if (i12 == 0) {
            i12 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i12, i9);
        int i13 = absoluteGravity & 7;
        int i14 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i9 == 1) {
            i10 = width - i10;
        }
        int m = m(i10) - measuredWidth2;
        if (i13 == 1) {
            m += measuredWidth2 / 2;
        } else if (i13 == 5) {
            m += measuredWidth2;
        }
        int i15 = i14 != 16 ? i14 != 80 ? 0 : measuredHeight2 : measuredHeight2 / 2;
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar4).leftMargin, Math.min(m, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) dVar4).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) dVar4).topMargin, Math.min(i15, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) dVar4).bottomMargin));
        view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
    }

    public final boolean r(MotionEvent motionEvent, int i9) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f8796c;
        arrayList.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            arrayList.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
        }
        g gVar = f8786J;
        if (gVar != null) {
            Collections.sort(arrayList, gVar);
        }
        int size = arrayList.size();
        MotionEvent motionEvent2 = null;
        boolean z8 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) arrayList.get(i11);
            G.a aVar = ((d) view.getLayoutParams()).f2275a;
            if (z8 && actionMasked != 0) {
                if (aVar != null) {
                    if (motionEvent2 == null) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    if (i9 == 0) {
                        aVar.f(this, view, motionEvent2);
                    } else if (i9 == 1) {
                        aVar.q(view, motionEvent2);
                    }
                }
            } else if (!z8 && aVar != null) {
                if (i9 == 0) {
                    z8 = aVar.f(this, view, motionEvent);
                } else if (i9 == 1) {
                    z8 = aVar.q(view, motionEvent);
                }
                if (z8) {
                    this.f8803w = view;
                }
            }
        }
        arrayList.clear();
        return z8;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z8) {
        G.a aVar = ((d) view.getLayoutParams()).f2275a;
        if (aVar != null) {
            aVar.l(this, view);
        }
        return super.requestChildRectangleOnScreen(view, rect, z8);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z8) {
        super.requestDisallowInterceptTouchEvent(z8);
        if (!z8 || this.f8800t) {
            return;
        }
        t(false);
        this.f8800t = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0144, code lost:
    
        throw new java.lang.IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s() {
        f fVar;
        ArrayList arrayList = this.f8794a;
        arrayList.clear();
        B b9 = this.f8795b;
        C1432j c1432j = (C1432j) b9.f3831c;
        int i9 = c1432j.f17364c;
        int i10 = 0;
        while (true) {
            fVar = (f) b9.f3830b;
            if (i10 >= i9) {
                break;
            }
            ArrayList arrayList2 = (ArrayList) c1432j.j(i10);
            if (arrayList2 != null) {
                arrayList2.clear();
                fVar.c(arrayList2);
            }
            i10++;
        }
        c1432j.clear();
        int childCount = getChildCount();
        int i11 = 0;
        loop1: while (true) {
            C1432j c1432j2 = (C1432j) b9.f3831c;
            if (i11 >= childCount) {
                ArrayList arrayList3 = (ArrayList) b9.f3832d;
                arrayList3.clear();
                HashSet hashSet = (HashSet) b9.f3833e;
                hashSet.clear();
                int i12 = c1432j2.f17364c;
                for (int i13 = 0; i13 < i12; i13++) {
                    b9.o(c1432j2.f(i13), arrayList3, hashSet);
                }
                arrayList.addAll(arrayList3);
                Collections.reverse(arrayList);
                return;
            }
            View childAt = getChildAt(i11);
            d n2 = n(childAt);
            int i14 = n2.f2280f;
            if (i14 == -1) {
                n2.l = null;
                n2.f2285k = null;
            } else {
                View view = n2.f2285k;
                if (view != null && view.getId() == i14) {
                    View view2 = n2.f2285k;
                    for (ViewParent parent = view2.getParent(); parent != this; parent = parent.getParent()) {
                        if (parent == null || parent == childAt) {
                            n2.l = null;
                            n2.f2285k = null;
                        } else {
                            if (parent instanceof View) {
                                view2 = parent;
                            }
                        }
                    }
                    n2.l = view2;
                }
                View findViewById = findViewById(i14);
                n2.f2285k = findViewById;
                if (findViewById == null) {
                    if (!isInEditMode()) {
                        throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + getResources().getResourceName(i14) + " to anchor view " + childAt);
                    }
                    n2.l = null;
                    n2.f2285k = null;
                } else if (findViewById != this) {
                    for (ViewParent parent2 = findViewById.getParent(); parent2 != this && parent2 != null; parent2 = parent2.getParent()) {
                        if (parent2 != childAt) {
                            if (parent2 instanceof View) {
                                findViewById = parent2;
                            }
                        } else {
                            if (!isInEditMode()) {
                                throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                            }
                            n2.l = null;
                            n2.f2285k = null;
                        }
                    }
                    n2.l = findViewById;
                } else {
                    if (!isInEditMode()) {
                        throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                    }
                    n2.l = null;
                    n2.f2285k = null;
                }
            }
            if (!c1432j2.containsKey(childAt)) {
                c1432j2.put(childAt, null);
            }
            for (int i15 = 0; i15 < childCount; i15++) {
                if (i15 != i11) {
                    View childAt2 = getChildAt(i15);
                    if (childAt2 != n2.l) {
                        WeakHashMap weakHashMap = L.f6624a;
                        int layoutDirection = getLayoutDirection();
                        int absoluteGravity = Gravity.getAbsoluteGravity(((d) childAt2.getLayoutParams()).f2281g, layoutDirection);
                        if (absoluteGravity == 0 || (Gravity.getAbsoluteGravity(n2.f2282h, layoutDirection) & absoluteGravity) != absoluteGravity) {
                            G.a aVar = n2.f2275a;
                            if (aVar != null) {
                                aVar.b(childAt);
                            }
                        }
                    }
                    if (!c1432j2.containsKey(childAt2) && !c1432j2.containsKey(childAt2)) {
                        c1432j2.put(childAt2, null);
                    }
                    if (!c1432j2.containsKey(childAt2) || !c1432j2.containsKey(childAt)) {
                        break loop1;
                    }
                    ArrayList arrayList4 = (ArrayList) c1432j2.get(childAt2);
                    if (arrayList4 == null) {
                        arrayList4 = (ArrayList) fVar.a();
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        c1432j2.put(childAt2, arrayList4);
                    }
                    arrayList4.add(childAt);
                }
            }
            i11++;
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z8) {
        super.setFitsSystemWindows(z8);
        w();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f8791D = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f8790C;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f8790C = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.f8790C.setState(getDrawableState());
                }
                Drawable drawable3 = this.f8790C;
                WeakHashMap weakHashMap = L.f6624a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.f8790C.setVisible(getVisibility() == 0, false);
                this.f8790C.setCallback(this);
            }
            WeakHashMap weakHashMap2 = L.f6624a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i9) {
        setStatusBarBackground(new ColorDrawable(i9));
    }

    public void setStatusBarBackgroundResource(int i9) {
        setStatusBarBackground(i9 != 0 ? getContext().getDrawable(i9) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        super.setVisibility(i9);
        boolean z8 = i9 == 0;
        Drawable drawable = this.f8790C;
        if (drawable == null || drawable.isVisible() == z8) {
            return;
        }
        this.f8790C.setVisible(z8, false);
    }

    public final void t(boolean z8) {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            G.a aVar = ((d) childAt.getLayoutParams()).f2275a;
            if (aVar != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z8) {
                    aVar.f(this, childAt, obtain);
                } else {
                    aVar.q(childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            ((d) getChildAt(i10).getLayoutParams()).getClass();
        }
        this.f8803w = null;
        this.f8800t = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f8790C;
    }

    public final void w() {
        WeakHashMap weakHashMap = L.f6624a;
        if (!getFitsSystemWindows()) {
            D.l(this, null);
            return;
        }
        if (this.f8792E == null) {
            this.f8792E = new x(this, 1);
        }
        D.l(this, this.f8792E);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d ? new d((d) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new d((ViewGroup.MarginLayoutParams) layoutParams) : new d(layoutParams);
    }
}
