package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.annotation.DoNotInline;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class j implements MenuHelper {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1096a;

    /* renamed from: b, reason: collision with root package name */
    private final MenuBuilder f1097b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f1098c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1099d;

    /* renamed from: e, reason: collision with root package name */
    private final int f1100e;

    /* renamed from: f, reason: collision with root package name */
    private View f1101f;

    /* renamed from: g, reason: collision with root package name */
    private int f1102g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1103h;

    /* renamed from: i, reason: collision with root package name */
    private MenuPresenter.Callback f1104i;

    /* renamed from: j, reason: collision with root package name */
    private i f1105j;

    /* renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1106k;

    /* renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f1107l;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            j.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {
        @DoNotInline
        static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public j(Context context, MenuBuilder menuBuilder, View view, boolean z6, int i6) {
        this(context, menuBuilder, view, z6, i6, 0);
    }

    private i a() {
        i lVar;
        Display defaultDisplay = ((WindowManager) this.f1096a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        b.a(defaultDisplay, point);
        if (Math.min(point.x, point.y) >= this.f1096a.getResources().getDimensionPixelSize(c.d.f5459a)) {
            lVar = new CascadingMenuPopup(this.f1096a, this.f1101f, this.f1099d, this.f1100e, this.f1098c);
        } else {
            lVar = new l(this.f1096a, this.f1097b, this.f1101f, this.f1099d, this.f1100e, this.f1098c);
        }
        lVar.n(this.f1097b);
        lVar.w(this.f1107l);
        lVar.r(this.f1101f);
        lVar.g(this.f1104i);
        lVar.t(this.f1103h);
        lVar.u(this.f1102g);
        return lVar;
    }

    private void l(int i6, int i7, boolean z6, boolean z7) {
        i c7 = c();
        c7.x(z7);
        if (z6) {
            if ((androidx.core.view.e.b(this.f1102g, ViewCompat.B(this.f1101f)) & 7) == 5) {
                i6 -= this.f1101f.getWidth();
            }
            c7.v(i6);
            c7.y(i7);
            int i8 = (int) ((this.f1096a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            c7.s(new Rect(i6 - i8, i7 - i8, i6 + i8, i7 + i8));
        }
        c7.h();
    }

    public void b() {
        if (d()) {
            this.f1105j.dismiss();
        }
    }

    public i c() {
        if (this.f1105j == null) {
            this.f1105j = a();
        }
        return this.f1105j;
    }

    public boolean d() {
        i iVar = this.f1105j;
        if (iVar != null && iVar.a()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() {
        this.f1105j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f1106k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f1101f = view;
    }

    public void g(boolean z6) {
        this.f1103h = z6;
        i iVar = this.f1105j;
        if (iVar != null) {
            iVar.t(z6);
        }
    }

    public void h(int i6) {
        this.f1102g = i6;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f1106k = onDismissListener;
    }

    public void j(MenuPresenter.Callback callback) {
        this.f1104i = callback;
        i iVar = this.f1105j;
        if (iVar != null) {
            iVar.g(callback);
        }
    }

    public void k() {
        if (m()) {
        } else {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f1101f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i6, int i7) {
        if (d()) {
            return true;
        }
        if (this.f1101f == null) {
            return false;
        }
        l(i6, i7, true, true);
        return true;
    }

    public j(Context context, MenuBuilder menuBuilder, View view, boolean z6, int i6, int i7) {
        this.f1102g = 8388611;
        this.f1107l = new a();
        this.f1096a = context;
        this.f1097b = menuBuilder;
        this.f1101f = view;
        this.f1098c = z6;
        this.f1099d = i6;
        this.f1100e = i7;
    }
}
