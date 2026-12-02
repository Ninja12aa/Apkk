package n;

import O2.AbstractC0192d7;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import i.AbstractC1040a;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1416d0 implements m.p {

    /* renamed from: p0, reason: collision with root package name */
    public static final Method f11909p0;

    /* renamed from: q0, reason: collision with root package name */
    public static final Method f11910q0;

    /* renamed from: H, reason: collision with root package name */
    public final Context f11911H;

    /* renamed from: L, reason: collision with root package name */
    public ListAdapter f11912L;

    /* renamed from: M, reason: collision with root package name */
    public C1424h0 f11913M;

    /* renamed from: X, reason: collision with root package name */
    public int f11915X;

    /* renamed from: Y, reason: collision with root package name */
    public int f11916Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f11917Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f11918a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f11919b0;

    /* renamed from: d0, reason: collision with root package name */
    public C1410a0 f11921d0;

    /* renamed from: e0, reason: collision with root package name */
    public View f11922e0;

    /* renamed from: f0, reason: collision with root package name */
    public m.j f11923f0;

    /* renamed from: k0, reason: collision with root package name */
    public final Handler f11927k0;

    /* renamed from: m0, reason: collision with root package name */
    public Rect f11929m0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f11930n0;

    /* renamed from: o0, reason: collision with root package name */
    public final r f11931o0;

    /* renamed from: Q, reason: collision with root package name */
    public int f11914Q = -2;

    /* renamed from: c0, reason: collision with root package name */
    public int f11920c0 = 0;

    /* renamed from: g0, reason: collision with root package name */
    public final Z f11924g0 = new Z(this, 1);
    public final ViewOnTouchListenerC1414c0 h0 = new ViewOnTouchListenerC1414c0(this);

    /* renamed from: i0, reason: collision with root package name */
    public final C1412b0 f11925i0 = new C1412b0(this);

    /* renamed from: j0, reason: collision with root package name */
    public final Z f11926j0 = new Z(this, 0);

    /* renamed from: l0, reason: collision with root package name */
    public final Rect f11928l0 = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f11909p0 = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f11910q0 = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [n.r, android.widget.PopupWindow] */
    public AbstractC1416d0(Context context, int i6) {
        Drawable drawable;
        int resourceId;
        this.f11911H = context;
        this.f11927k0 = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC1040a.f7691k, i6, 0);
        this.f11915X = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f11916Y = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f11917Z = true;
        }
        obtainStyledAttributes.recycle();
        ?? popupWindow = new PopupWindow(context, (AttributeSet) null, i6, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(null, AbstractC1040a.f7695o, i6, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            popupWindow.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        if (obtainStyledAttributes2.hasValue(0) && (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) != 0) {
            drawable = AbstractC0192d7.b(context, resourceId);
        } else {
            drawable = obtainStyledAttributes2.getDrawable(0);
        }
        popupWindow.setBackgroundDrawable(drawable);
        obtainStyledAttributes2.recycle();
        this.f11931o0 = popupWindow;
        popupWindow.setInputMethodMode(1);
    }

    @Override // m.p
    public final void a() {
        int i6;
        boolean z3;
        int makeMeasureSpec;
        C1424h0 c1424h0;
        int i7;
        int i8;
        C1424h0 c1424h02 = this.f11913M;
        Context context = this.f11911H;
        r rVar = this.f11931o0;
        if (c1424h02 == null) {
            C1424h0 c1424h03 = new C1424h0(context, !this.f11930n0);
            c1424h03.setHoverListener((C1426i0) this);
            this.f11913M = c1424h03;
            c1424h03.setAdapter(this.f11912L);
            this.f11913M.setOnItemClickListener(this.f11923f0);
            this.f11913M.setFocusable(true);
            this.f11913M.setFocusableInTouchMode(true);
            this.f11913M.setOnItemSelectedListener(new W(this));
            this.f11913M.setOnScrollListener(this.f11925i0);
            rVar.setContentView(this.f11913M);
        }
        Drawable background = rVar.getBackground();
        Rect rect = this.f11928l0;
        int i9 = 0;
        if (background != null) {
            background.getPadding(rect);
            int i10 = rect.top;
            i6 = rect.bottom + i10;
            if (!this.f11917Z) {
                this.f11916Y = -i10;
            }
        } else {
            rect.setEmpty();
            i6 = 0;
        }
        if (rVar.getInputMethodMode() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        int a6 = X.a(rVar, this.f11922e0, this.f11916Y, z3);
        int i11 = this.f11914Q;
        if (i11 != -2) {
            if (i11 != -1) {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            }
        } else {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
        }
        int a7 = this.f11913M.a(makeMeasureSpec, a6);
        if (a7 > 0) {
            i9 = this.f11913M.getPaddingBottom() + this.f11913M.getPaddingTop() + i6;
        }
        int i12 = a7 + i9;
        rVar.getInputMethodMode();
        rVar.setWindowLayoutType(1002);
        if (rVar.isShowing()) {
            if (this.f11922e0.isAttachedToWindow()) {
                int i13 = this.f11914Q;
                if (i13 == -1) {
                    i13 = -1;
                } else if (i13 == -2) {
                    i13 = this.f11922e0.getWidth();
                }
                rVar.setOutsideTouchable(true);
                View view = this.f11922e0;
                int i14 = this.f11915X;
                int i15 = this.f11916Y;
                if (i13 < 0) {
                    i7 = -1;
                } else {
                    i7 = i13;
                }
                if (i12 < 0) {
                    i8 = -1;
                } else {
                    i8 = i12;
                }
                rVar.update(view, i14, i15, i7, i8);
                return;
            }
            return;
        }
        int i16 = this.f11914Q;
        if (i16 == -1) {
            i16 = -1;
        } else if (i16 == -2) {
            i16 = this.f11922e0.getWidth();
        }
        rVar.setWidth(i16);
        rVar.setHeight(i12);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f11909p0;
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
        rVar.setTouchInterceptor(this.h0);
        if (this.f11919b0) {
            rVar.setOverlapAnchor(this.f11918a0);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f11910q0;
            if (method2 != null) {
                try {
                    method2.invoke(rVar, this.f11929m0);
                } catch (Exception e5) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e5);
                }
            }
        } else {
            Y.a(rVar, this.f11929m0);
        }
        rVar.showAsDropDown(this.f11922e0, this.f11915X, this.f11916Y, this.f11920c0);
        this.f11913M.setSelection(-1);
        if ((!this.f11930n0 || this.f11913M.isInTouchMode()) && (c1424h0 = this.f11913M) != null) {
            c1424h0.setListSelectionHidden(true);
            c1424h0.requestLayout();
        }
        if (!this.f11930n0) {
            this.f11927k0.post(this.f11926j0);
        }
    }

    public final void b(ListAdapter listAdapter) {
        C1410a0 c1410a0 = this.f11921d0;
        if (c1410a0 == null) {
            this.f11921d0 = new C1410a0(this);
        } else {
            ListAdapter listAdapter2 = this.f11912L;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c1410a0);
            }
        }
        this.f11912L = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f11921d0);
        }
        C1424h0 c1424h0 = this.f11913M;
        if (c1424h0 != null) {
            c1424h0.setAdapter(this.f11912L);
        }
    }

    @Override // m.p
    public final ListView d() {
        return this.f11913M;
    }

    @Override // m.p
    public final void dismiss() {
        r rVar = this.f11931o0;
        rVar.dismiss();
        rVar.setContentView(null);
        this.f11913M = null;
        this.f11927k0.removeCallbacks(this.f11924g0);
    }

    @Override // m.p
    public final boolean i() {
        return this.f11931o0.isShowing();
    }
}
