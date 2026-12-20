package p253q;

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
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.huawei.hms.adapter.internal.CommonCode;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ListPopupWindow.java */
/* JADX INFO: loaded from: classes.dex */
public class P implements p237p.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final Method f34646A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Method f34647B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f34649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public K f34650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f34655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f34656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f34657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f34658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f34659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f34660m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d f34661n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f34662o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AdapterView.OnItemClickListener f34663p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f34664q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final g f34665r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f f34666s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e f34667t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final c f34668u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Handler f34669v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f34670w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Rect f34671x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f34672y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C3173s f34673z;

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public static class a {
        private a() {
        }

        public static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public static class b {
        private b() {
        }

        public static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        public static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            K k10 = P.this.f34650c;
            if (k10 != null) {
                k10.setListSelectionHidden(true);
                k10.requestLayout();
            }
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public class d extends DataSetObserver {
        public d() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            P p10 = P.this;
            if (p10.f34673z.isShowing()) {
                p10.show();
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            P.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public class e implements AbsListView.OnScrollListener {
        public e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 == 1) {
                P p10 = P.this;
                if (p10.f34673z.getInputMethodMode() == 2 || p10.f34673z.getContentView() == null) {
                    return;
                }
                Handler handler = p10.f34669v;
                g gVar = p10.f34665r;
                handler.removeCallbacks(gVar);
                gVar.run();
            }
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public class f implements View.OnTouchListener {
        public f() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            C3173s c3173s;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            P p10 = P.this;
            if (action == 0 && (c3173s = p10.f34673z) != null && c3173s.isShowing() && x10 >= 0 && x10 < p10.f34673z.getWidth() && y10 >= 0 && y10 < p10.f34673z.getHeight()) {
                p10.f34669v.postDelayed(p10.f34665r, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            p10.f34669v.removeCallbacks(p10.f34665r);
            return false;
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            P p10 = P.this;
            K k10 = p10.f34650c;
            if (k10 == null || !k10.isAttachedToWindow() || p10.f34650c.getCount() <= p10.f34650c.getChildCount() || p10.f34650c.getChildCount() > p10.f34660m) {
                return;
            }
            p10.f34673z.setInputMethodMode(2);
            p10.show();
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f34646A = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f34647B = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public P(@NonNull Context context) {
        this(context, null, R.attr.listPopupWindowStyle);
    }

    public P(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listPopupWindowStyle);
    }

    public P(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public P(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f34651d = -2;
        this.f34652e = -2;
        this.f34655h = CommonCode.BusInterceptor.PRIVACY_CANCEL;
        this.f34659l = 0;
        this.f34660m = Integer.MAX_VALUE;
        this.f34665r = new g();
        this.f34666s = new f();
        this.f34667t = new e();
        this.f34668u = new c();
        this.f34670w = new Rect();
        this.f34648a = context;
        this.f34669v = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p142j.a.f30502p, i10, i11);
        this.f34653f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f34654g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f34656i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C3173s c3173s = new C3173s(context, attributeSet, i10, i11);
        this.f34673z = c3173s;
        c3173s.setInputMethodMode(1);
    }

    @Override // p237p.f
    public final boolean a() {
        return this.f34673z.isShowing();
    }

    public final int b() {
        return this.f34653f;
    }

    public final void d(int i10) {
        this.f34653f = i10;
    }

    @Override // p237p.f
    public final void dismiss() {
        C3173s c3173s = this.f34673z;
        c3173s.dismiss();
        c3173s.setContentView(null);
        this.f34650c = null;
        this.f34669v.removeCallbacks(this.f34665r);
    }

    public final Drawable f() {
        return this.f34673z.getBackground();
    }

    @Override // p237p.f
    public final K h() {
        return this.f34650c;
    }

    public final void i(Drawable drawable) {
        this.f34673z.setBackgroundDrawable(drawable);
    }

    public final void j(int i10) {
        this.f34654g = i10;
        this.f34656i = true;
    }

    public final int m() {
        if (this.f34656i) {
            return this.f34654g;
        }
        return 0;
    }

    public void o(ListAdapter listAdapter) {
        d dVar = this.f34661n;
        if (dVar == null) {
            this.f34661n = new d();
        } else {
            ListAdapter listAdapter2 = this.f34649b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dVar);
            }
        }
        this.f34649b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f34661n);
        }
        K k10 = this.f34650c;
        if (k10 != null) {
            k10.setAdapter(this.f34649b);
        }
    }

    @NonNull
    public K p(Context context, boolean z10) {
        return new K(context, z10);
    }

    public final void q(int i10) {
        Drawable background = this.f34673z.getBackground();
        if (background == null) {
            this.f34652e = i10;
            return;
        }
        Rect rect = this.f34670w;
        background.getPadding(rect);
        this.f34652e = rect.left + rect.right + i10;
    }

    @Override // p237p.f
    public final void show() {
        int i10;
        int iMakeMeasureSpec;
        int paddingBottom;
        K k10;
        K k11 = this.f34650c;
        C3173s c3173s = this.f34673z;
        Context context = this.f34648a;
        if (k11 == null) {
            new N(this);
            K kP = p(context, !this.f34672y);
            this.f34650c = kP;
            kP.setAdapter(this.f34649b);
            this.f34650c.setOnItemClickListener(this.f34663p);
            this.f34650c.setFocusable(true);
            this.f34650c.setFocusableInTouchMode(true);
            this.f34650c.setOnItemSelectedListener(new O(this));
            this.f34650c.setOnScrollListener(this.f34667t);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f34664q;
            if (onItemSelectedListener != null) {
                this.f34650c.setOnItemSelectedListener(onItemSelectedListener);
            }
            c3173s.setContentView(this.f34650c);
        }
        Drawable background = c3173s.getBackground();
        Rect rect = this.f34670w;
        if (background != null) {
            background.getPadding(rect);
            int i11 = rect.top;
            i10 = rect.bottom + i11;
            if (!this.f34656i) {
                this.f34654g = -i11;
            }
        } else {
            rect.setEmpty();
            i10 = 0;
        }
        int iA = a.a(c3173s, this.f34662o, this.f34654g, c3173s.getInputMethodMode() == 2);
        int i12 = this.f34651d;
        if (i12 == -1) {
            paddingBottom = iA + i10;
        } else {
            int i13 = this.f34652e;
            if (i13 != -2) {
                iMakeMeasureSpec = i13 != -1 ? View.MeasureSpec.makeMeasureSpec(i13, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.f34650c.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.f34650c.getPaddingBottom() + this.f34650c.getPaddingTop() + i10 : 0);
        }
        boolean z10 = this.f34673z.getInputMethodMode() == 2;
        K0.g.d(c3173s, this.f34655h);
        if (c3173s.isShowing()) {
            if (this.f34662o.isAttachedToWindow()) {
                int width = this.f34652e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f34662o.getWidth();
                }
                if (i12 == -1) {
                    i12 = z10 ? paddingBottom : -1;
                    if (z10) {
                        c3173s.setWidth(this.f34652e == -1 ? -1 : 0);
                        c3173s.setHeight(0);
                    } else {
                        c3173s.setWidth(this.f34652e == -1 ? -1 : 0);
                        c3173s.setHeight(-1);
                    }
                } else if (i12 == -2) {
                    i12 = paddingBottom;
                }
                c3173s.setOutsideTouchable(true);
                View view = this.f34662o;
                int i14 = this.f34653f;
                int i15 = this.f34654g;
                if (width < 0) {
                    width = -1;
                }
                c3173s.update(view, i14, i15, width, i12 < 0 ? -1 : i12);
                return;
            }
            return;
        }
        int width2 = this.f34652e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f34662o.getWidth();
        }
        if (i12 == -1) {
            i12 = -1;
        } else if (i12 == -2) {
            i12 = paddingBottom;
        }
        c3173s.setWidth(width2);
        c3173s.setHeight(i12);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f34646A;
            if (method != null) {
                try {
                    method.invoke(c3173s, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            b.b(c3173s, true);
        }
        c3173s.setOutsideTouchable(true);
        c3173s.setTouchInterceptor(this.f34666s);
        if (this.f34658k) {
            K0.g.c(c3173s, this.f34657j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f34647B;
            if (method2 != null) {
                try {
                    method2.invoke(c3173s, this.f34671x);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            b.a(c3173s, this.f34671x);
        }
        c3173s.showAsDropDown(this.f34662o, this.f34653f, this.f34654g, this.f34659l);
        this.f34650c.setSelection(-1);
        if ((!this.f34672y || this.f34650c.isInTouchMode()) && (k10 = this.f34650c) != null) {
            k10.setListSelectionHidden(true);
            k10.requestLayout();
        }
        if (this.f34672y) {
            return;
        }
        this.f34669v.post(this.f34668u);
    }
}
