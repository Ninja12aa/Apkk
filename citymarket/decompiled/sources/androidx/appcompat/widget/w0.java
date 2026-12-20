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
import com.google.android.gms.common.api.Api;
import com.google.common.primitives.Ints;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class w0 implements androidx.appcompat.view.menu.p {
    private static Method G;
    private static Method H;
    private static Method I;
    private Runnable A;
    final Handler B;
    private final Rect C;
    private Rect D;
    private boolean E;
    PopupWindow F;

    /* renamed from: a, reason: collision with root package name */
    private Context f1994a;

    /* renamed from: b, reason: collision with root package name */
    private ListAdapter f1995b;

    /* renamed from: c, reason: collision with root package name */
    s0 f1996c;

    /* renamed from: d, reason: collision with root package name */
    private int f1997d;

    /* renamed from: e, reason: collision with root package name */
    private int f1998e;

    /* renamed from: f, reason: collision with root package name */
    private int f1999f;

    /* renamed from: g, reason: collision with root package name */
    private int f2000g;

    /* renamed from: h, reason: collision with root package name */
    private int f2001h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2002i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f2003j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f2004k;

    /* renamed from: l, reason: collision with root package name */
    private int f2005l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f2006m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f2007n;

    /* renamed from: o, reason: collision with root package name */
    int f2008o;

    /* renamed from: p, reason: collision with root package name */
    private View f2009p;

    /* renamed from: q, reason: collision with root package name */
    private int f2010q;

    /* renamed from: r, reason: collision with root package name */
    private DataSetObserver f2011r;

    /* renamed from: s, reason: collision with root package name */
    private View f2012s;

    /* renamed from: t, reason: collision with root package name */
    private Drawable f2013t;

    /* renamed from: u, reason: collision with root package name */
    private AdapterView.OnItemClickListener f2014u;

    /* renamed from: v, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f2015v;

    /* renamed from: w, reason: collision with root package name */
    final i f2016w;

    /* renamed from: x, reason: collision with root package name */
    private final h f2017x;

    /* renamed from: y, reason: collision with root package name */
    private final g f2018y;

    /* renamed from: z, reason: collision with root package name */
    private final e f2019z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View r10 = w0.this.r();
            if (r10 == null || r10.getWindowToken() == null) {
                return;
            }
            w0.this.show();
        }
    }

    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            s0 s0Var;
            if (i10 == -1 || (s0Var = w0.this.f1996c) == null) {
                return;
            }
            s0Var.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    static class c {
        static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w0.this.p();
        }
    }

    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (w0.this.a()) {
                w0.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            w0.this.dismiss();
        }
    }

    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || w0.this.y() || w0.this.F.getContentView() == null) {
                return;
            }
            w0 w0Var = w0.this;
            w0Var.B.removeCallbacks(w0Var.f2016w);
            w0.this.f2016w.run();
        }
    }

    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = w0.this.F) != null && popupWindow.isShowing() && x10 >= 0 && x10 < w0.this.F.getWidth() && y10 >= 0 && y10 < w0.this.F.getHeight()) {
                w0 w0Var = w0.this;
                w0Var.B.postDelayed(w0Var.f2016w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            w0 w0Var2 = w0.this;
            w0Var2.B.removeCallbacks(w0Var2.f2016w);
            return false;
        }
    }

    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s0 s0Var = w0.this.f1996c;
            if (s0Var == null || !androidx.core.view.k0.V(s0Var) || w0.this.f1996c.getCount() <= w0.this.f1996c.getChildCount()) {
                return;
            }
            int childCount = w0.this.f1996c.getChildCount();
            w0 w0Var = w0.this;
            if (childCount <= w0Var.f2008o) {
                w0Var.F.setInputMethodMode(2);
                w0.this.show();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                G = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                I = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                H = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public w0(Context context) {
        this(context, null, f.a.F);
    }

    private void A() {
        View view = this.f2009p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f2009p);
            }
        }
    }

    private void L(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            d.b(this.F, z10);
            return;
        }
        Method method = G;
        if (method != null) {
            try {
                method.invoke(this.F, Boolean.valueOf(z10));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int o() {
        int i10;
        int i11;
        int makeMeasureSpec;
        int d10;
        int i12;
        int i13 = Integer.MIN_VALUE;
        if (this.f1996c == null) {
            Context context = this.f1994a;
            this.A = new a();
            s0 q10 = q(context, !this.E);
            this.f1996c = q10;
            Drawable drawable = this.f2013t;
            if (drawable != null) {
                q10.setSelector(drawable);
            }
            this.f1996c.setAdapter(this.f1995b);
            this.f1996c.setOnItemClickListener(this.f2014u);
            this.f1996c.setFocusable(true);
            this.f1996c.setFocusableInTouchMode(true);
            this.f1996c.setOnItemSelectedListener(new b());
            this.f1996c.setOnScrollListener(this.f2018y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f2015v;
            if (onItemSelectedListener != null) {
                this.f1996c.setOnItemSelectedListener(onItemSelectedListener);
            }
            View view = this.f1996c;
            View view2 = this.f2009p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i14 = this.f2010q;
                if (i14 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(view, layoutParams);
                } else if (i14 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f2010q);
                } else {
                    linearLayout.addView(view, layoutParams);
                    linearLayout.addView(view2);
                }
                int i15 = this.f1998e;
                if (i15 >= 0) {
                    i12 = Integer.MIN_VALUE;
                } else {
                    i15 = 0;
                    i12 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i15, i12), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                i10 = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                i10 = 0;
            }
            this.F.setContentView(view);
        } else {
            View view3 = this.f2009p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                i10 = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                i10 = 0;
            }
        }
        Drawable background = this.F.getBackground();
        if (background != null) {
            background.getPadding(this.C);
            Rect rect = this.C;
            int i16 = rect.top;
            i11 = rect.bottom + i16;
            if (!this.f2002i) {
                this.f2000g = -i16;
            }
        } else {
            this.C.setEmpty();
            i11 = 0;
        }
        int s10 = s(r(), this.f2000g, this.F.getInputMethodMode() == 2);
        if (this.f2006m || this.f1997d == -1) {
            return s10 + i11;
        }
        int i17 = this.f1998e;
        if (i17 != -2) {
            i13 = Ints.MAX_POWER_OF_TWO;
            if (i17 != -1) {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17, Ints.MAX_POWER_OF_TWO);
                d10 = this.f1996c.d(makeMeasureSpec, 0, -1, s10 - i10, -1);
                if (d10 > 0) {
                    i10 += i11 + this.f1996c.getPaddingTop() + this.f1996c.getPaddingBottom();
                }
                return d10 + i10;
            }
        }
        int i18 = this.f1994a.getResources().getDisplayMetrics().widthPixels;
        Rect rect2 = this.C;
        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18 - (rect2.left + rect2.right), i13);
        d10 = this.f1996c.d(makeMeasureSpec, 0, -1, s10 - i10, -1);
        if (d10 > 0) {
        }
        return d10 + i10;
    }

    private int s(View view, int i10, boolean z10) {
        if (Build.VERSION.SDK_INT > 23) {
            return c.a(this.F, view, i10, z10);
        }
        Method method = H;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.F, view, Integer.valueOf(i10), Boolean.valueOf(z10))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.F.getMaxAvailableHeight(view, i10);
    }

    public void B(View view) {
        this.f2012s = view;
    }

    public void C(int i10) {
        this.F.setAnimationStyle(i10);
    }

    public void D(int i10) {
        Drawable background = this.F.getBackground();
        if (background == null) {
            O(i10);
            return;
        }
        background.getPadding(this.C);
        Rect rect = this.C;
        this.f1998e = rect.left + rect.right + i10;
    }

    public void E(int i10) {
        this.f2005l = i10;
    }

    public void F(Rect rect) {
        this.D = rect != null ? new Rect(rect) : null;
    }

    public void G(int i10) {
        this.F.setInputMethodMode(i10);
    }

    public void H(boolean z10) {
        this.E = z10;
        this.F.setFocusable(z10);
    }

    public void I(PopupWindow.OnDismissListener onDismissListener) {
        this.F.setOnDismissListener(onDismissListener);
    }

    public void J(AdapterView.OnItemClickListener onItemClickListener) {
        this.f2014u = onItemClickListener;
    }

    public void K(boolean z10) {
        this.f2004k = true;
        this.f2003j = z10;
    }

    public void M(int i10) {
        this.f2010q = i10;
    }

    public void N(int i10) {
        s0 s0Var = this.f1996c;
        if (!a() || s0Var == null) {
            return;
        }
        s0Var.setListSelectionHidden(false);
        s0Var.setSelection(i10);
        if (s0Var.getChoiceMode() != 0) {
            s0Var.setItemChecked(i10, true);
        }
    }

    public void O(int i10) {
        this.f1998e = i10;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return this.F.isShowing();
    }

    public int b() {
        return this.f1999f;
    }

    public void d(int i10) {
        this.f1999f = i10;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        this.F.dismiss();
        A();
        this.F.setContentView(null);
        this.f1996c = null;
        this.B.removeCallbacks(this.f2016w);
    }

    public Drawable g() {
        return this.F.getBackground();
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView h() {
        return this.f1996c;
    }

    public void j(int i10) {
        this.f2000g = i10;
        this.f2002i = true;
    }

    public int m() {
        if (this.f2002i) {
            return this.f2000g;
        }
        return 0;
    }

    public void n(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f2011r;
        if (dataSetObserver == null) {
            this.f2011r = new f();
        } else {
            ListAdapter listAdapter2 = this.f1995b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1995b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f2011r);
        }
        s0 s0Var = this.f1996c;
        if (s0Var != null) {
            s0Var.setAdapter(this.f1995b);
        }
    }

    public void p() {
        s0 s0Var = this.f1996c;
        if (s0Var != null) {
            s0Var.setListSelectionHidden(true);
            s0Var.requestLayout();
        }
    }

    s0 q(Context context, boolean z10) {
        return new s0(context, z10);
    }

    public View r() {
        return this.f2012s;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        this.F.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.view.menu.p
    public void show() {
        int o10 = o();
        boolean y10 = y();
        androidx.core.widget.h.b(this.F, this.f2001h);
        if (this.F.isShowing()) {
            if (androidx.core.view.k0.V(r())) {
                int i10 = this.f1998e;
                if (i10 == -1) {
                    i10 = -1;
                } else if (i10 == -2) {
                    i10 = r().getWidth();
                }
                int i11 = this.f1997d;
                if (i11 == -1) {
                    if (!y10) {
                        o10 = -1;
                    }
                    if (y10) {
                        this.F.setWidth(this.f1998e == -1 ? -1 : 0);
                        this.F.setHeight(0);
                    } else {
                        this.F.setWidth(this.f1998e == -1 ? -1 : 0);
                        this.F.setHeight(-1);
                    }
                } else if (i11 != -2) {
                    o10 = i11;
                }
                this.F.setOutsideTouchable((this.f2007n || this.f2006m) ? false : true);
                this.F.update(r(), this.f1999f, this.f2000g, i10 < 0 ? -1 : i10, o10 < 0 ? -1 : o10);
                return;
            }
            return;
        }
        int i12 = this.f1998e;
        if (i12 == -1) {
            i12 = -1;
        } else if (i12 == -2) {
            i12 = r().getWidth();
        }
        int i13 = this.f1997d;
        if (i13 == -1) {
            o10 = -1;
        } else if (i13 != -2) {
            o10 = i13;
        }
        this.F.setWidth(i12);
        this.F.setHeight(o10);
        L(true);
        this.F.setOutsideTouchable((this.f2007n || this.f2006m) ? false : true);
        this.F.setTouchInterceptor(this.f2017x);
        if (this.f2004k) {
            androidx.core.widget.h.a(this.F, this.f2003j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = I;
            if (method != null) {
                try {
                    method.invoke(this.F, this.D);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            d.a(this.F, this.D);
        }
        androidx.core.widget.h.c(this.F, r(), this.f1999f, this.f2000g, this.f2005l);
        this.f1996c.setSelection(-1);
        if (!this.E || this.f1996c.isInTouchMode()) {
            p();
        }
        if (this.E) {
            return;
        }
        this.B.post(this.f2019z);
    }

    public Object t() {
        if (a()) {
            return this.f1996c.getSelectedItem();
        }
        return null;
    }

    public long u() {
        if (a()) {
            return this.f1996c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int v() {
        if (a()) {
            return this.f1996c.getSelectedItemPosition();
        }
        return -1;
    }

    public View w() {
        if (a()) {
            return this.f1996c.getSelectedView();
        }
        return null;
    }

    public int x() {
        return this.f1998e;
    }

    public boolean y() {
        return this.F.getInputMethodMode() == 2;
    }

    public boolean z() {
        return this.E;
    }

    public w0(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public w0(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f1997d = -2;
        this.f1998e = -2;
        this.f2001h = 1002;
        this.f2005l = 0;
        this.f2006m = false;
        this.f2007n = false;
        this.f2008o = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f2010q = 0;
        this.f2016w = new i();
        this.f2017x = new h();
        this.f2018y = new g();
        this.f2019z = new e();
        this.C = new Rect();
        this.f1994a = context;
        this.B = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.j.f27709v1, i10, i11);
        this.f1999f = obtainStyledAttributes.getDimensionPixelOffset(f.j.f27714w1, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(f.j.f27719x1, 0);
        this.f2000g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f2002i = true;
        }
        obtainStyledAttributes.recycle();
        u uVar = new u(context, attributeSet, i10, i11);
        this.F = uVar;
        uVar.setInputMethodMode(1);
    }
}
