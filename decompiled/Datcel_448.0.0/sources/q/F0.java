package q;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import j.AbstractC0847a;
import java.lang.reflect.Method;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public class F0 implements p.B {

    /* renamed from: N, reason: collision with root package name */
    public static final Method f15125N;

    /* renamed from: O, reason: collision with root package name */
    public static final Method f15126O;

    /* renamed from: A, reason: collision with root package name */
    public C0 f15127A;

    /* renamed from: B, reason: collision with root package name */
    public View f15128B;

    /* renamed from: C, reason: collision with root package name */
    public AdapterView.OnItemClickListener f15129C;

    /* renamed from: D, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f15130D;

    /* renamed from: I, reason: collision with root package name */
    public final Handler f15135I;

    /* renamed from: K, reason: collision with root package name */
    public Rect f15137K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f15138L;

    /* renamed from: M, reason: collision with root package name */
    public final C1149z f15139M;

    /* renamed from: a, reason: collision with root package name */
    public final Context f15140a;

    /* renamed from: b, reason: collision with root package name */
    public ListAdapter f15141b;

    /* renamed from: c, reason: collision with root package name */
    public C1136s0 f15142c;

    /* renamed from: f, reason: collision with root package name */
    public int f15145f;

    /* renamed from: t, reason: collision with root package name */
    public int f15146t;

    /* renamed from: v, reason: collision with root package name */
    public boolean f15148v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f15149w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f15150x;

    /* renamed from: d, reason: collision with root package name */
    public final int f15143d = -2;

    /* renamed from: e, reason: collision with root package name */
    public int f15144e = -2;

    /* renamed from: u, reason: collision with root package name */
    public final int f15147u = 1002;

    /* renamed from: y, reason: collision with root package name */
    public int f15151y = 0;

    /* renamed from: z, reason: collision with root package name */
    public final int f15152z = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    /* renamed from: E, reason: collision with root package name */
    public final B0 f15131E = new B0(this, 1);

    /* renamed from: F, reason: collision with root package name */
    public final E0 f15132F = new E0(this);

    /* renamed from: G, reason: collision with root package name */
    public final D0 f15133G = new D0(this);

    /* renamed from: H, reason: collision with root package name */
    public final B0 f15134H = new B0(this, 0);

    /* renamed from: J, reason: collision with root package name */
    public final Rect f15136J = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f15125N = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f15126O = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public F0(Context context, AttributeSet attributeSet, int i9) {
        int resourceId;
        this.f15140a = context;
        this.f15135I = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0847a.f13288o, i9, 0);
        this.f15145f = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f15146t = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f15148v = true;
        }
        obtainStyledAttributes.recycle();
        C1149z c1149z = new C1149z(context, attributeSet, i9, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0847a.f13292s, i9, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            c1149z.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        c1149z.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : AbstractC1404c.l(context, resourceId));
        obtainStyledAttributes2.recycle();
        this.f15139M = c1149z;
        c1149z.setInputMethodMode(1);
    }

    public final int a() {
        return this.f15145f;
    }

    @Override // p.B
    public final boolean b() {
        return this.f15139M.isShowing();
    }

    @Override // p.B
    public final void c() {
        int i9;
        int paddingBottom;
        C1136s0 c1136s0;
        C1136s0 c1136s02 = this.f15142c;
        C1149z c1149z = this.f15139M;
        Context context = this.f15140a;
        if (c1136s02 == null) {
            C1136s0 q4 = q(context, !this.f15138L);
            this.f15142c = q4;
            q4.setAdapter(this.f15141b);
            this.f15142c.setOnItemClickListener(this.f15129C);
            this.f15142c.setFocusable(true);
            this.f15142c.setFocusableInTouchMode(true);
            this.f15142c.setOnItemSelectedListener(new C1148y0(this));
            this.f15142c.setOnScrollListener(this.f15133G);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f15130D;
            if (onItemSelectedListener != null) {
                this.f15142c.setOnItemSelectedListener(onItemSelectedListener);
            }
            c1149z.setContentView(this.f15142c);
        }
        Drawable background = c1149z.getBackground();
        Rect rect = this.f15136J;
        if (background != null) {
            background.getPadding(rect);
            int i10 = rect.top;
            i9 = rect.bottom + i10;
            if (!this.f15148v) {
                this.f15146t = -i10;
            }
        } else {
            rect.setEmpty();
            i9 = 0;
        }
        int a2 = AbstractC1150z0.a(c1149z, this.f15128B, this.f15146t, c1149z.getInputMethodMode() == 2);
        int i11 = this.f15143d;
        if (i11 == -1) {
            paddingBottom = a2 + i9;
        } else {
            int i12 = this.f15144e;
            int a4 = this.f15142c.a(i12 != -2 ? i12 != -1 ? View.MeasureSpec.makeMeasureSpec(i12, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), a2);
            paddingBottom = a4 + (a4 > 0 ? this.f15142c.getPaddingBottom() + this.f15142c.getPaddingTop() + i9 : 0);
        }
        boolean z8 = this.f15139M.getInputMethodMode() == 2;
        c1149z.setWindowLayoutType(this.f15147u);
        if (c1149z.isShowing()) {
            if (this.f15128B.isAttachedToWindow()) {
                int i13 = this.f15144e;
                if (i13 == -1) {
                    i13 = -1;
                } else if (i13 == -2) {
                    i13 = this.f15128B.getWidth();
                }
                if (i11 == -1) {
                    i11 = z8 ? paddingBottom : -1;
                    if (z8) {
                        c1149z.setWidth(this.f15144e == -1 ? -1 : 0);
                        c1149z.setHeight(0);
                    } else {
                        c1149z.setWidth(this.f15144e == -1 ? -1 : 0);
                        c1149z.setHeight(-1);
                    }
                } else if (i11 == -2) {
                    i11 = paddingBottom;
                }
                c1149z.setOutsideTouchable(true);
                View view = this.f15128B;
                int i14 = this.f15145f;
                int i15 = this.f15146t;
                if (i13 < 0) {
                    i13 = -1;
                }
                c1149z.update(view, i14, i15, i13, i11 < 0 ? -1 : i11);
                return;
            }
            return;
        }
        int i16 = this.f15144e;
        if (i16 == -1) {
            i16 = -1;
        } else if (i16 == -2) {
            i16 = this.f15128B.getWidth();
        }
        if (i11 == -1) {
            i11 = -1;
        } else if (i11 == -2) {
            i11 = paddingBottom;
        }
        c1149z.setWidth(i16);
        c1149z.setHeight(i11);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f15125N;
            if (method != null) {
                try {
                    method.invoke(c1149z, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            A0.b(c1149z, true);
        }
        c1149z.setOutsideTouchable(true);
        c1149z.setTouchInterceptor(this.f15132F);
        if (this.f15150x) {
            c1149z.setOverlapAnchor(this.f15149w);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f15126O;
            if (method2 != null) {
                try {
                    method2.invoke(c1149z, this.f15137K);
                } catch (Exception e9) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e9);
                }
            }
        } else {
            A0.a(c1149z, this.f15137K);
        }
        c1149z.showAsDropDown(this.f15128B, this.f15145f, this.f15146t, this.f15151y);
        this.f15142c.setSelection(-1);
        if ((!this.f15138L || this.f15142c.isInTouchMode()) && (c1136s0 = this.f15142c) != null) {
            c1136s0.setListSelectionHidden(true);
            c1136s0.requestLayout();
        }
        if (this.f15138L) {
            return;
        }
        this.f15135I.post(this.f15134H);
    }

    @Override // p.B
    public final void dismiss() {
        C1149z c1149z = this.f15139M;
        c1149z.dismiss();
        c1149z.setContentView(null);
        this.f15142c = null;
        this.f15135I.removeCallbacks(this.f15131E);
    }

    public final Drawable e() {
        return this.f15139M.getBackground();
    }

    @Override // p.B
    public final C1136s0 f() {
        return this.f15142c;
    }

    public final void h(Drawable drawable) {
        this.f15139M.setBackgroundDrawable(drawable);
    }

    public final void i(int i9) {
        this.f15146t = i9;
        this.f15148v = true;
    }

    public final void k(int i9) {
        this.f15145f = i9;
    }

    public final int m() {
        if (this.f15148v) {
            return this.f15146t;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        C0 c02 = this.f15127A;
        if (c02 == null) {
            this.f15127A = new C0(this);
        } else {
            ListAdapter listAdapter2 = this.f15141b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c02);
            }
        }
        this.f15141b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f15127A);
        }
        C1136s0 c1136s0 = this.f15142c;
        if (c1136s0 != null) {
            c1136s0.setAdapter(this.f15141b);
        }
    }

    public C1136s0 q(Context context, boolean z8) {
        return new C1136s0(context, z8);
    }

    public final void r(int i9) {
        Drawable background = this.f15139M.getBackground();
        if (background == null) {
            this.f15144e = i9;
            return;
        }
        Rect rect = this.f15136J;
        background.getPadding(rect);
        this.f15144e = rect.left + rect.right + i9;
    }
}
