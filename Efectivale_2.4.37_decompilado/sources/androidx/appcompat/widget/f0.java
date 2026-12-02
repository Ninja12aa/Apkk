package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.DoNotInline;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f0 implements ShowableListMenu {
    private static Method J;
    private static Method K;
    private static Method L;
    private final h A;
    private final g B;
    private final e C;
    private Runnable D;
    final Handler E;
    private final Rect F;
    private Rect G;
    private boolean H;
    PopupWindow I;

    /* renamed from: b, reason: collision with root package name */
    private Context f1470b;

    /* renamed from: e, reason: collision with root package name */
    private ListAdapter f1471e;

    /* renamed from: f, reason: collision with root package name */
    d0 f1472f;

    /* renamed from: g, reason: collision with root package name */
    private int f1473g;

    /* renamed from: h, reason: collision with root package name */
    private int f1474h;

    /* renamed from: i, reason: collision with root package name */
    private int f1475i;

    /* renamed from: j, reason: collision with root package name */
    private int f1476j;

    /* renamed from: k, reason: collision with root package name */
    private int f1477k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f1478l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1479m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f1480n;

    /* renamed from: o, reason: collision with root package name */
    private int f1481o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f1482p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1483q;

    /* renamed from: r, reason: collision with root package name */
    int f1484r;

    /* renamed from: s, reason: collision with root package name */
    private View f1485s;

    /* renamed from: t, reason: collision with root package name */
    private int f1486t;

    /* renamed from: u, reason: collision with root package name */
    private DataSetObserver f1487u;

    /* renamed from: v, reason: collision with root package name */
    private View f1488v;

    /* renamed from: w, reason: collision with root package name */
    private Drawable f1489w;

    /* renamed from: x, reason: collision with root package name */
    private AdapterView.OnItemClickListener f1490x;

    /* renamed from: y, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f1491y;

    /* renamed from: z, reason: collision with root package name */
    final i f1492z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View t6 = f0.this.t();
            if (t6 != null && t6.getWindowToken() != null) {
                f0.this.h();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {
        @DoNotInline
        static int a(PopupWindow popupWindow, View view, int i6, boolean z6) {
            return popupWindow.getMaxAvailableHeight(view, i6, z6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {
        @DoNotInline
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        @DoNotInline
        static void b(PopupWindow popupWindow, boolean z6) {
            popupWindow.setIsClippedToScreen(z6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f0.this.r();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (f0.this.a()) {
                f0.this.h();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            f0.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x6 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = f0.this.I) != null && popupWindow.isShowing() && x6 >= 0 && x6 < f0.this.I.getWidth() && y6 >= 0 && y6 < f0.this.I.getHeight()) {
                f0 f0Var = f0.this;
                f0Var.E.postDelayed(f0Var.f1492z, 250L);
                return false;
            }
            if (action == 1) {
                f0 f0Var2 = f0.this;
                f0Var2.E.removeCallbacks(f0Var2.f1492z);
                return false;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d0 d0Var = f0.this.f1472f;
            if (d0Var != null && ViewCompat.T(d0Var) && f0.this.f1472f.getCount() > f0.this.f1472f.getChildCount()) {
                int childCount = f0.this.f1472f.getChildCount();
                f0 f0Var = f0.this;
                if (childCount <= f0Var.f1484r) {
                    f0Var.I.setInputMethodMode(2);
                    f0.this.h();
                }
            }
        }
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i6 <= 28) {
            try {
                J = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                L = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                K = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public f0(Context context) {
        this(context, null, c.a.C);
    }

    private void C() {
        View view = this.f1485s;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1485s);
            }
        }
    }

    private void O(boolean z6) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = J;
            if (method != null) {
                try {
                    method.invoke(this.I, Boolean.valueOf(z6));
                    return;
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                    return;
                }
            }
            return;
        }
        d.b(this.I, z6);
    }

    private int q() {
        int i6;
        int i7;
        int makeMeasureSpec;
        int i8;
        boolean z6 = true;
        if (this.f1472f == null) {
            Context context = this.f1470b;
            this.D = new a();
            d0 s6 = s(context, !this.H);
            this.f1472f = s6;
            Drawable drawable = this.f1489w;
            if (drawable != null) {
                s6.setSelector(drawable);
            }
            this.f1472f.setAdapter(this.f1471e);
            this.f1472f.setOnItemClickListener(this.f1490x);
            this.f1472f.setFocusable(true);
            this.f1472f.setFocusableInTouchMode(true);
            this.f1472f.setOnItemSelectedListener(new b());
            this.f1472f.setOnScrollListener(this.B);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f1491y;
            if (onItemSelectedListener != null) {
                this.f1472f.setOnItemSelectedListener(onItemSelectedListener);
            }
            View view = this.f1472f;
            View view2 = this.f1485s;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i9 = this.f1486t;
                if (i9 != 0) {
                    if (i9 != 1) {
                        Log.e("ListPopupWindow", "Invalid hint position " + this.f1486t);
                    } else {
                        linearLayout.addView(view, layoutParams);
                        linearLayout.addView(view2);
                    }
                } else {
                    linearLayout.addView(view2);
                    linearLayout.addView(view, layoutParams);
                }
                int i10 = this.f1474h;
                if (i10 >= 0) {
                    i8 = Integer.MIN_VALUE;
                } else {
                    i10 = 0;
                    i8 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i10, i8), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                i6 = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                i6 = 0;
            }
            this.I.setContentView(view);
        } else {
            View view3 = this.f1485s;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                i6 = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i6 = 0;
            }
        }
        Drawable background = this.I.getBackground();
        if (background != null) {
            background.getPadding(this.F);
            Rect rect = this.F;
            int i11 = rect.top;
            i7 = rect.bottom + i11;
            if (!this.f1478l) {
                this.f1476j = -i11;
            }
        } else {
            this.F.setEmpty();
            i7 = 0;
        }
        if (this.I.getInputMethodMode() != 2) {
            z6 = false;
        }
        int u6 = u(t(), this.f1476j, z6);
        if (!this.f1482p && this.f1473g != -1) {
            int i12 = this.f1474h;
            if (i12 != -2) {
                if (i12 != -1) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
                } else {
                    int i13 = this.f1470b.getResources().getDisplayMetrics().widthPixels;
                    Rect rect2 = this.F;
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13 - (rect2.left + rect2.right), 1073741824);
                }
            } else {
                int i14 = this.f1470b.getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = this.F;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14 - (rect3.left + rect3.right), Integer.MIN_VALUE);
            }
            int d6 = this.f1472f.d(makeMeasureSpec, 0, -1, u6 - i6, -1);
            if (d6 > 0) {
                i6 += i7 + this.f1472f.getPaddingTop() + this.f1472f.getPaddingBottom();
            }
            return d6 + i6;
        }
        return u6 + i7;
    }

    private int u(View view, int i6, boolean z6) {
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = K;
            if (method != null) {
                try {
                    return ((Integer) method.invoke(this.I, view, Integer.valueOf(i6), Boolean.valueOf(z6))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            return this.I.getMaxAvailableHeight(view, i6);
        }
        return c.a(this.I, view, i6, z6);
    }

    public boolean A() {
        if (this.I.getInputMethodMode() == 2) {
            return true;
        }
        return false;
    }

    public boolean B() {
        return this.H;
    }

    public void D(View view) {
        this.f1488v = view;
    }

    public void E(int i6) {
        this.I.setAnimationStyle(i6);
    }

    public void F(int i6) {
        Drawable background = this.I.getBackground();
        if (background != null) {
            background.getPadding(this.F);
            Rect rect = this.F;
            this.f1474h = rect.left + rect.right + i6;
            return;
        }
        R(i6);
    }

    public void G(int i6) {
        this.f1481o = i6;
    }

    public void H(Rect rect) {
        Rect rect2;
        if (rect != null) {
            rect2 = new Rect(rect);
        } else {
            rect2 = null;
        }
        this.G = rect2;
    }

    public void I(int i6) {
        this.I.setInputMethodMode(i6);
    }

    public void J(boolean z6) {
        this.H = z6;
        this.I.setFocusable(z6);
    }

    public void K(PopupWindow.OnDismissListener onDismissListener) {
        this.I.setOnDismissListener(onDismissListener);
    }

    public void L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1490x = onItemClickListener;
    }

    public void M(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1491y = onItemSelectedListener;
    }

    public void N(boolean z6) {
        this.f1480n = true;
        this.f1479m = z6;
    }

    public void P(int i6) {
        this.f1486t = i6;
    }

    public void Q(int i6) {
        d0 d0Var = this.f1472f;
        if (a() && d0Var != null) {
            d0Var.setListSelectionHidden(false);
            d0Var.setSelection(i6);
            if (d0Var.getChoiceMode() != 0) {
                d0Var.setItemChecked(i6, true);
            }
        }
    }

    public void R(int i6) {
        this.f1474h = i6;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public boolean a() {
        return this.I.isShowing();
    }

    public void b(Drawable drawable) {
        this.I.setBackgroundDrawable(drawable);
    }

    public int c() {
        return this.f1475i;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
        this.I.dismiss();
        C();
        this.I.setContentView(null);
        this.f1472f = null;
        this.E.removeCallbacks(this.f1492z);
    }

    public void e(int i6) {
        this.f1475i = i6;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void h() {
        boolean z6;
        int i6;
        int i7;
        int i8;
        int i9;
        int q6 = q();
        boolean A = A();
        androidx.core.widget.h.b(this.I, this.f1477k);
        boolean z7 = true;
        if (this.I.isShowing()) {
            if (ViewCompat.T(t())) {
                int i10 = this.f1474h;
                if (i10 == -1) {
                    i10 = -1;
                } else if (i10 == -2) {
                    i10 = t().getWidth();
                }
                int i11 = this.f1473g;
                if (i11 == -1) {
                    if (!A) {
                        q6 = -1;
                    }
                    if (A) {
                        PopupWindow popupWindow = this.I;
                        if (this.f1474h == -1) {
                            i9 = -1;
                        } else {
                            i9 = 0;
                        }
                        popupWindow.setWidth(i9);
                        this.I.setHeight(0);
                    } else {
                        PopupWindow popupWindow2 = this.I;
                        if (this.f1474h == -1) {
                            i8 = -1;
                        } else {
                            i8 = 0;
                        }
                        popupWindow2.setWidth(i8);
                        this.I.setHeight(-1);
                    }
                } else if (i11 != -2) {
                    q6 = i11;
                }
                PopupWindow popupWindow3 = this.I;
                if (this.f1483q || this.f1482p) {
                    z7 = false;
                }
                popupWindow3.setOutsideTouchable(z7);
                PopupWindow popupWindow4 = this.I;
                View t6 = t();
                int i12 = this.f1475i;
                int i13 = this.f1476j;
                if (i10 < 0) {
                    i6 = -1;
                } else {
                    i6 = i10;
                }
                if (q6 < 0) {
                    i7 = -1;
                } else {
                    i7 = q6;
                }
                popupWindow4.update(t6, i12, i13, i6, i7);
                return;
            }
            return;
        }
        int i14 = this.f1474h;
        if (i14 == -1) {
            i14 = -1;
        } else if (i14 == -2) {
            i14 = t().getWidth();
        }
        int i15 = this.f1473g;
        if (i15 == -1) {
            q6 = -1;
        } else if (i15 != -2) {
            q6 = i15;
        }
        this.I.setWidth(i14);
        this.I.setHeight(q6);
        O(true);
        PopupWindow popupWindow5 = this.I;
        if (!this.f1483q && !this.f1482p) {
            z6 = true;
        } else {
            z6 = false;
        }
        popupWindow5.setOutsideTouchable(z6);
        this.I.setTouchInterceptor(this.A);
        if (this.f1480n) {
            androidx.core.widget.h.a(this.I, this.f1479m);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = L;
            if (method != null) {
                try {
                    method.invoke(this.I, this.G);
                } catch (Exception e6) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e6);
                }
            }
        } else {
            d.a(this.I, this.G);
        }
        androidx.core.widget.h.c(this.I, t(), this.f1475i, this.f1476j, this.f1481o);
        this.f1472f.setSelection(-1);
        if (!this.H || this.f1472f.isInTouchMode()) {
            r();
        }
        if (!this.H) {
            this.E.post(this.C);
        }
    }

    public Drawable i() {
        return this.I.getBackground();
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public ListView k() {
        return this.f1472f;
    }

    public void l(int i6) {
        this.f1476j = i6;
        this.f1478l = true;
    }

    public int o() {
        if (!this.f1478l) {
            return 0;
        }
        return this.f1476j;
    }

    public void p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1487u;
        if (dataSetObserver == null) {
            this.f1487u = new f();
        } else {
            ListAdapter listAdapter2 = this.f1471e;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1471e = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1487u);
        }
        d0 d0Var = this.f1472f;
        if (d0Var != null) {
            d0Var.setAdapter(this.f1471e);
        }
    }

    public void r() {
        d0 d0Var = this.f1472f;
        if (d0Var != null) {
            d0Var.setListSelectionHidden(true);
            d0Var.requestLayout();
        }
    }

    d0 s(Context context, boolean z6) {
        return new d0(context, z6);
    }

    public View t() {
        return this.f1488v;
    }

    public Object v() {
        if (!a()) {
            return null;
        }
        return this.f1472f.getSelectedItem();
    }

    public long w() {
        if (!a()) {
            return Long.MIN_VALUE;
        }
        return this.f1472f.getSelectedItemId();
    }

    public int x() {
        if (!a()) {
            return -1;
        }
        return this.f1472f.getSelectedItemPosition();
    }

    public View y() {
        if (!a()) {
            return null;
        }
        return this.f1472f.getSelectedView();
    }

    public int z() {
        return this.f1474h;
    }

    public f0(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, 0);
    }

    public f0(Context context, AttributeSet attributeSet, int i6, int i7) {
        this.f1473g = -2;
        this.f1474h = -2;
        this.f1477k = 1002;
        this.f1481o = 0;
        this.f1482p = false;
        this.f1483q = false;
        this.f1484r = Integer.MAX_VALUE;
        this.f1486t = 0;
        this.f1492z = new i();
        this.A = new h();
        this.B = new g();
        this.C = new e();
        this.F = new Rect();
        this.f1470b = context;
        this.E = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.j.f5617l1, i6, i7);
        this.f1475i = obtainStyledAttributes.getDimensionPixelOffset(c.j.f5622m1, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(c.j.f5627n1, 0);
        this.f1476j = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1478l = true;
        }
        obtainStyledAttributes.recycle();
        r rVar = new r(context, attributeSet, i6, i7);
        this.I = rVar;
        rVar.setInputMethodMode(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i6, long j6) {
            d0 d0Var;
            if (i6 != -1 && (d0Var = f0.this.f1472f) != null) {
                d0Var.setListSelectionHidden(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i6) {
            if (i6 == 1 && !f0.this.A() && f0.this.I.getContentView() != null) {
                f0 f0Var = f0.this;
                f0Var.E.removeCallbacks(f0Var.f1492z);
                f0.this.f1492z.run();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i6, int i7, int i8) {
        }
    }
}
