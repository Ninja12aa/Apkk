package n;

import X2.AbstractC0322s4;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import i.AbstractC1449a;
import java.lang.reflect.Method;
import m.AbstractC1572k;
import m.InterfaceC1578q;

/* renamed from: n.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1596d0 implements InterfaceC1578q {

    /* renamed from: o0, reason: collision with root package name */
    public static final Method f11111o0;
    public static final Method p0;

    /* renamed from: S, reason: collision with root package name */
    public final Context f11112S;

    /* renamed from: T, reason: collision with root package name */
    public ListAdapter f11113T;

    /* renamed from: U, reason: collision with root package name */
    public C1604h0 f11114U;

    /* renamed from: W, reason: collision with root package name */
    public int f11116W;

    /* renamed from: X, reason: collision with root package name */
    public int f11117X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f11118Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f11119Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f11120a0;

    /* renamed from: c0, reason: collision with root package name */
    public C1590a0 f11122c0;

    /* renamed from: d0, reason: collision with root package name */
    public View f11123d0;

    /* renamed from: e0, reason: collision with root package name */
    public AbstractC1572k f11124e0;

    /* renamed from: j0, reason: collision with root package name */
    public final Handler f11129j0;

    /* renamed from: l0, reason: collision with root package name */
    public Rect f11131l0;
    public boolean m0;

    /* renamed from: n0, reason: collision with root package name */
    public final r f11132n0;

    /* renamed from: V, reason: collision with root package name */
    public int f11115V = -2;

    /* renamed from: b0, reason: collision with root package name */
    public int f11121b0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public final Z f11125f0 = new Z(this, 1);

    /* renamed from: g0, reason: collision with root package name */
    public final ViewOnTouchListenerC1594c0 f11126g0 = new ViewOnTouchListenerC1594c0(this);

    /* renamed from: h0, reason: collision with root package name */
    public final C1592b0 f11127h0 = new C1592b0(this);

    /* renamed from: i0, reason: collision with root package name */
    public final Z f11128i0 = new Z(this, 0);

    /* renamed from: k0, reason: collision with root package name */
    public final Rect f11130k0 = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f11111o0 = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                p0 = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public AbstractC1596d0(Context context, int i5) {
        int resourceId;
        this.f11112S = context;
        this.f11129j0 = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC1449a.f9967k, i5, 0);
        this.f11116W = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f11117X = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f11118Y = true;
        }
        obtainStyledAttributes.recycle();
        r rVar = new r(context, null, i5, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(null, AbstractC1449a.f9971o, i5, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            rVar.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        rVar.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : AbstractC0322s4.b(context, resourceId));
        obtainStyledAttributes2.recycle();
        this.f11132n0 = rVar;
        rVar.setInputMethodMode(1);
    }

    public final void a(ListAdapter listAdapter) {
        C1590a0 c1590a0 = this.f11122c0;
        if (c1590a0 == null) {
            this.f11122c0 = new C1590a0(this);
        } else {
            ListAdapter listAdapter2 = this.f11113T;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c1590a0);
            }
        }
        this.f11113T = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f11122c0);
        }
        C1604h0 c1604h0 = this.f11114U;
        if (c1604h0 != null) {
            c1604h0.setAdapter(this.f11113T);
        }
    }

    @Override // m.InterfaceC1578q
    public final ListView c() {
        return this.f11114U;
    }

    @Override // m.InterfaceC1578q
    public final void dismiss() {
        r rVar = this.f11132n0;
        rVar.dismiss();
        rVar.setContentView(null);
        this.f11114U = null;
        this.f11129j0.removeCallbacks(this.f11125f0);
    }

    @Override // m.InterfaceC1578q
    public final boolean h() {
        return this.f11132n0.isShowing();
    }

    @Override // m.InterfaceC1578q
    public final void show() {
        int i5;
        C1604h0 c1604h0;
        C1604h0 c1604h02 = this.f11114U;
        r rVar = this.f11132n0;
        Context context = this.f11112S;
        if (c1604h02 == null) {
            C1604h0 c1604h03 = new C1604h0(context, !this.m0);
            c1604h03.setHoverListener((i0) this);
            this.f11114U = c1604h03;
            c1604h03.setAdapter(this.f11113T);
            this.f11114U.setOnItemClickListener(this.f11124e0);
            this.f11114U.setFocusable(true);
            this.f11114U.setFocusableInTouchMode(true);
            this.f11114U.setOnItemSelectedListener(new W(this));
            this.f11114U.setOnScrollListener(this.f11127h0);
            rVar.setContentView(this.f11114U);
        }
        Drawable background = rVar.getBackground();
        Rect rect = this.f11130k0;
        if (background != null) {
            background.getPadding(rect);
            int i6 = rect.top;
            i5 = rect.bottom + i6;
            if (!this.f11118Y) {
                this.f11117X = -i6;
            }
        } else {
            rect.setEmpty();
            i5 = 0;
        }
        int a3 = X.a(rVar, this.f11123d0, this.f11117X, rVar.getInputMethodMode() == 2);
        int i7 = this.f11115V;
        int a6 = this.f11114U.a(i7 != -2 ? i7 != -1 ? View.MeasureSpec.makeMeasureSpec(i7, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), a3);
        int paddingBottom = a6 + (a6 > 0 ? this.f11114U.getPaddingBottom() + this.f11114U.getPaddingTop() + i5 : 0);
        this.f11132n0.getInputMethodMode();
        rVar.setWindowLayoutType(1002);
        if (rVar.isShowing()) {
            if (this.f11123d0.isAttachedToWindow()) {
                int i8 = this.f11115V;
                if (i8 == -1) {
                    i8 = -1;
                } else if (i8 == -2) {
                    i8 = this.f11123d0.getWidth();
                }
                rVar.setOutsideTouchable(true);
                int i9 = i8;
                View view = this.f11123d0;
                int i10 = this.f11116W;
                int i11 = i9;
                int i12 = this.f11117X;
                if (i11 < 0) {
                    i11 = -1;
                }
                rVar.update(view, i10, i12, i11, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int i13 = this.f11115V;
        if (i13 == -1) {
            i13 = -1;
        } else if (i13 == -2) {
            i13 = this.f11123d0.getWidth();
        }
        rVar.setWidth(i13);
        rVar.setHeight(paddingBottom);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f11111o0;
            if (method != null) {
                try {
                    method.invoke(rVar, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            Y.b(rVar, true);
        }
        rVar.setOutsideTouchable(true);
        rVar.setTouchInterceptor(this.f11126g0);
        if (this.f11120a0) {
            rVar.setOverlapAnchor(this.f11119Z);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = p0;
            if (method2 != null) {
                try {
                    method2.invoke(rVar, this.f11131l0);
                } catch (Exception e6) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e6);
                }
            }
        } else {
            Y.a(rVar, this.f11131l0);
        }
        rVar.showAsDropDown(this.f11123d0, this.f11116W, this.f11117X, this.f11121b0);
        this.f11114U.setSelection(-1);
        if ((!this.m0 || this.f11114U.isInTouchMode()) && (c1604h0 = this.f11114U) != null) {
            c1604h0.setListSelectionHidden(true);
            c1604h0.requestLayout();
        }
        if (this.m0) {
            return;
        }
        this.f11129j0.post(this.f11128i0);
    }
}
