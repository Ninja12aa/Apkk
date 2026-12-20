package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.m;
import androidx.core.view.k0;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1443a;

    /* renamed from: b, reason: collision with root package name */
    private final g f1444b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f1445c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1446d;

    /* renamed from: e, reason: collision with root package name */
    private final int f1447e;

    /* renamed from: f, reason: collision with root package name */
    private View f1448f;

    /* renamed from: g, reason: collision with root package name */
    private int f1449g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1450h;

    /* renamed from: i, reason: collision with root package name */
    private m.a f1451i;

    /* renamed from: j, reason: collision with root package name */
    private k f1452j;

    /* renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1453k;

    /* renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f1454l;

    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            l.this.e();
        }
    }

    static class b {
        static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public l(Context context, g gVar, View view) {
        this(context, gVar, view, false, f.a.H, 0);
    }

    private k a() {
        Display defaultDisplay = ((WindowManager) this.f1443a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        b.a(defaultDisplay, point);
        k dVar = Math.min(point.x, point.y) >= this.f1443a.getResources().getDimensionPixelSize(f.d.f27487a) ? new d(this.f1443a, this.f1448f, this.f1446d, this.f1447e, this.f1445c) : new q(this.f1443a, this.f1444b, this.f1448f, this.f1446d, this.f1447e, this.f1445c);
        dVar.b(this.f1444b);
        dVar.l(this.f1454l);
        dVar.f(this.f1448f);
        dVar.setCallback(this.f1451i);
        dVar.i(this.f1450h);
        dVar.j(this.f1449g);
        return dVar;
    }

    private void l(int i10, int i11, boolean z10, boolean z11) {
        k c10 = c();
        c10.m(z11);
        if (z10) {
            if ((androidx.core.view.o.b(this.f1449g, k0.E(this.f1448f)) & 7) == 5) {
                i10 -= this.f1448f.getWidth();
            }
            c10.k(i10);
            c10.n(i11);
            int i12 = (int) ((this.f1443a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            c10.g(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        c10.show();
    }

    public void b() {
        if (d()) {
            this.f1452j.dismiss();
        }
    }

    public k c() {
        if (this.f1452j == null) {
            this.f1452j = a();
        }
        return this.f1452j;
    }

    public boolean d() {
        k kVar = this.f1452j;
        return kVar != null && kVar.a();
    }

    protected void e() {
        this.f1452j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f1453k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f1448f = view;
    }

    public void g(boolean z10) {
        this.f1450h = z10;
        k kVar = this.f1452j;
        if (kVar != null) {
            kVar.i(z10);
        }
    }

    public void h(int i10) {
        this.f1449g = i10;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f1453k = onDismissListener;
    }

    public void j(m.a aVar) {
        this.f1451i = aVar;
        k kVar = this.f1452j;
        if (kVar != null) {
            kVar.setCallback(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f1448f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i10, int i11) {
        if (d()) {
            return true;
        }
        if (this.f1448f == null) {
            return false;
        }
        l(i10, i11, true, true);
        return true;
    }

    public l(Context context, g gVar, View view, boolean z10, int i10) {
        this(context, gVar, view, z10, i10, 0);
    }

    public l(Context context, g gVar, View view, boolean z10, int i10, int i11) {
        this.f1449g = 8388611;
        this.f1454l = new a();
        this.f1443a = context;
        this.f1444b = gVar;
        this.f1448f = view;
        this.f1445c = z10;
        this.f1446d = i10;
        this.f1447e = i11;
    }
}
