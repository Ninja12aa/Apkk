package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.y0;
import androidx.core.view.k0;

/* loaded from: classes.dex */
final class q extends k implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: v, reason: collision with root package name */
    private static final int f1457v = f.g.f27566o;

    /* renamed from: b, reason: collision with root package name */
    private final Context f1458b;

    /* renamed from: c, reason: collision with root package name */
    private final g f1459c;

    /* renamed from: d, reason: collision with root package name */
    private final f f1460d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f1461e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1462f;

    /* renamed from: g, reason: collision with root package name */
    private final int f1463g;

    /* renamed from: h, reason: collision with root package name */
    private final int f1464h;

    /* renamed from: i, reason: collision with root package name */
    final y0 f1465i;

    /* renamed from: l, reason: collision with root package name */
    private PopupWindow.OnDismissListener f1468l;

    /* renamed from: m, reason: collision with root package name */
    private View f1469m;

    /* renamed from: n, reason: collision with root package name */
    View f1470n;

    /* renamed from: o, reason: collision with root package name */
    private m.a f1471o;

    /* renamed from: p, reason: collision with root package name */
    ViewTreeObserver f1472p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1473q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f1474r;

    /* renamed from: s, reason: collision with root package name */
    private int f1475s;

    /* renamed from: u, reason: collision with root package name */
    private boolean f1477u;

    /* renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1466j = new a();

    /* renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1467k = new b();

    /* renamed from: t, reason: collision with root package name */
    private int f1476t = 0;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!q.this.a() || q.this.f1465i.z()) {
                return;
            }
            View view = q.this.f1470n;
            if (view == null || !view.isShown()) {
                q.this.dismiss();
            } else {
                q.this.f1465i.show();
            }
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.f1472p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.f1472p = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.f1472p.removeGlobalOnLayoutListener(qVar.f1466j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(Context context, g gVar, View view, int i10, int i11, boolean z10) {
        this.f1458b = context;
        this.f1459c = gVar;
        this.f1461e = z10;
        this.f1460d = new f(gVar, LayoutInflater.from(context), z10, f1457v);
        this.f1463g = i10;
        this.f1464h = i11;
        Resources resources = context.getResources();
        this.f1462f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(f.d.f27488b));
        this.f1469m = view;
        this.f1465i = new y0(context, null, i10, i11);
        gVar.addMenuPresenter(this, context);
    }

    private boolean q() {
        View view;
        if (a()) {
            return true;
        }
        if (this.f1473q || (view = this.f1469m) == null) {
            return false;
        }
        this.f1470n = view;
        this.f1465i.I(this);
        this.f1465i.J(this);
        this.f1465i.H(true);
        View view2 = this.f1470n;
        boolean z10 = this.f1472p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f1472p = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f1466j);
        }
        view2.addOnAttachStateChangeListener(this.f1467k);
        this.f1465i.B(view2);
        this.f1465i.E(this.f1476t);
        if (!this.f1474r) {
            this.f1475s = k.e(this.f1460d, null, this.f1458b, this.f1462f);
            this.f1474r = true;
        }
        this.f1465i.D(this.f1475s);
        this.f1465i.G(2);
        this.f1465i.F(d());
        this.f1465i.show();
        ListView h10 = this.f1465i.h();
        h10.setOnKeyListener(this);
        if (this.f1477u && this.f1459c.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f1458b).inflate(f.g.f27565n, (ViewGroup) h10, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f1459c.getHeaderTitle());
            }
            frameLayout.setEnabled(false);
            h10.addHeaderView(frameLayout, null, false);
        }
        this.f1465i.n(this.f1460d);
        this.f1465i.show();
        return true;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return !this.f1473q && this.f1465i.a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(g gVar) {
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        if (a()) {
            this.f1465i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void f(View view) {
        this.f1469m = view;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView h() {
        return this.f1465i.h();
    }

    @Override // androidx.appcompat.view.menu.k
    public void i(boolean z10) {
        this.f1460d.d(z10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void j(int i10) {
        this.f1476t = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void k(int i10) {
        this.f1465i.d(i10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void l(PopupWindow.OnDismissListener onDismissListener) {
        this.f1468l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void m(boolean z10) {
        this.f1477u = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void n(int i10) {
        this.f1465i.j(i10);
    }

    @Override // androidx.appcompat.view.menu.m
    public void onCloseMenu(g gVar, boolean z10) {
        if (gVar != this.f1459c) {
            return;
        }
        dismiss();
        m.a aVar = this.f1471o;
        if (aVar != null) {
            aVar.onCloseMenu(gVar, z10);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f1473q = true;
        this.f1459c.close();
        ViewTreeObserver viewTreeObserver = this.f1472p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f1472p = this.f1470n.getViewTreeObserver();
            }
            this.f1472p.removeGlobalOnLayoutListener(this.f1466j);
            this.f1472p = null;
        }
        this.f1470n.removeOnAttachStateChangeListener(this.f1467k);
        PopupWindow.OnDismissListener onDismissListener = this.f1468l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean onSubMenuSelected(r rVar) {
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f1458b, rVar, this.f1470n, this.f1461e, this.f1463g, this.f1464h);
            lVar.j(this.f1471o);
            lVar.g(k.o(rVar));
            lVar.i(this.f1468l);
            this.f1468l = null;
            this.f1459c.close(false);
            int b10 = this.f1465i.b();
            int m10 = this.f1465i.m();
            if ((Gravity.getAbsoluteGravity(this.f1476t, k0.E(this.f1469m)) & 7) == 5) {
                b10 += this.f1469m.getWidth();
            }
            if (lVar.n(b10, m10)) {
                m.a aVar = this.f1471o;
                if (aVar == null) {
                    return true;
                }
                aVar.a(rVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void setCallback(m.a aVar) {
        this.f1471o = aVar;
    }

    @Override // androidx.appcompat.view.menu.p
    public void show() {
        if (!q()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void updateMenuView(boolean z10) {
        this.f1474r = false;
        f fVar = this.f1460d;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }
}
