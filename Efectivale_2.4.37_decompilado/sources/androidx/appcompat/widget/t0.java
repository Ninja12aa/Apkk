package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class t0 implements DecorToolbar {

    /* renamed from: a, reason: collision with root package name */
    Toolbar f1612a;

    /* renamed from: b, reason: collision with root package name */
    private int f1613b;

    /* renamed from: c, reason: collision with root package name */
    private View f1614c;

    /* renamed from: d, reason: collision with root package name */
    private View f1615d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f1616e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f1617f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f1618g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1619h;

    /* renamed from: i, reason: collision with root package name */
    CharSequence f1620i;

    /* renamed from: j, reason: collision with root package name */
    private CharSequence f1621j;

    /* renamed from: k, reason: collision with root package name */
    private CharSequence f1622k;

    /* renamed from: l, reason: collision with root package name */
    Window.Callback f1623l;

    /* renamed from: m, reason: collision with root package name */
    boolean f1624m;

    /* renamed from: n, reason: collision with root package name */
    private ActionMenuPresenter f1625n;

    /* renamed from: o, reason: collision with root package name */
    private int f1626o;

    /* renamed from: p, reason: collision with root package name */
    private int f1627p;

    /* renamed from: q, reason: collision with root package name */
    private Drawable f1628q;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final androidx.appcompat.view.menu.a f1629b;

        a() {
            this.f1629b = new androidx.appcompat.view.menu.a(t0.this.f1612a.getContext(), 0, R.id.home, 0, 0, t0.this.f1620i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            t0 t0Var = t0.this;
            Window.Callback callback = t0Var.f1623l;
            if (callback != null && t0Var.f1624m) {
                callback.onMenuItemSelected(0, this.f1629b);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends androidx.core.view.v {

        /* renamed from: a, reason: collision with root package name */
        private boolean f1631a = false;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1632b;

        b(int i6) {
            this.f1632b = i6;
        }

        @Override // androidx.core.view.v, androidx.core.view.ViewPropertyAnimatorListener
        public void a(View view) {
            this.f1631a = true;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void b(View view) {
            if (!this.f1631a) {
                t0.this.f1612a.setVisibility(this.f1632b);
            }
        }

        @Override // androidx.core.view.v, androidx.core.view.ViewPropertyAnimatorListener
        public void c(View view) {
            t0.this.f1612a.setVisibility(0);
        }
    }

    public t0(Toolbar toolbar, boolean z6) {
        this(toolbar, z6, c.h.f5544a, c.e.f5485n);
    }

    private void F(CharSequence charSequence) {
        this.f1620i = charSequence;
        if ((this.f1613b & 8) != 0) {
            this.f1612a.setTitle(charSequence);
            if (this.f1619h) {
                ViewCompat.s0(this.f1612a.getRootView(), charSequence);
            }
        }
    }

    private void G() {
        if ((this.f1613b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1622k)) {
                this.f1612a.setNavigationContentDescription(this.f1627p);
            } else {
                this.f1612a.setNavigationContentDescription(this.f1622k);
            }
        }
    }

    private void H() {
        if ((this.f1613b & 4) != 0) {
            Toolbar toolbar = this.f1612a;
            Drawable drawable = this.f1618g;
            if (drawable == null) {
                drawable = this.f1628q;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.f1612a.setNavigationIcon((Drawable) null);
    }

    private void I() {
        Drawable drawable;
        int i6 = this.f1613b;
        if ((i6 & 2) != 0) {
            if ((i6 & 1) != 0) {
                drawable = this.f1617f;
                if (drawable == null) {
                    drawable = this.f1616e;
                }
            } else {
                drawable = this.f1616e;
            }
        } else {
            drawable = null;
        }
        this.f1612a.setLogo(drawable);
    }

    private int x() {
        if (this.f1612a.getNavigationIcon() != null) {
            this.f1628q = this.f1612a.getNavigationIcon();
            return 15;
        }
        return 11;
    }

    public void A(Drawable drawable) {
        this.f1617f = drawable;
        I();
    }

    public void B(int i6) {
        String string;
        if (i6 == 0) {
            string = null;
        } else {
            string = getContext().getString(i6);
        }
        C(string);
    }

    public void C(CharSequence charSequence) {
        this.f1622k = charSequence;
        G();
    }

    public void D(Drawable drawable) {
        this.f1618g = drawable;
        H();
    }

    public void E(CharSequence charSequence) {
        this.f1621j = charSequence;
        if ((this.f1613b & 8) != 0) {
            this.f1612a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void a(Menu menu, MenuPresenter.Callback callback) {
        if (this.f1625n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f1612a.getContext());
            this.f1625n = actionMenuPresenter;
            actionMenuPresenter.r(c.f.f5504g);
        }
        this.f1625n.g(callback);
        this.f1612a.K((MenuBuilder) menu, this.f1625n);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public boolean b() {
        return this.f1612a.B();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void c() {
        this.f1624m = true;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void collapseActionView() {
        this.f1612a.e();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public boolean d() {
        return this.f1612a.d();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public boolean e() {
        return this.f1612a.A();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public boolean f() {
        return this.f1612a.w();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public boolean g() {
        return this.f1612a.Q();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public Context getContext() {
        return this.f1612a.getContext();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public CharSequence getTitle() {
        return this.f1612a.getTitle();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void h() {
        this.f1612a.f();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void i(j0 j0Var) {
        View view = this.f1614c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1612a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1614c);
            }
        }
        this.f1614c = j0Var;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public boolean j() {
        return this.f1612a.v();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void k(int i6) {
        View view;
        int i7 = this.f1613b ^ i6;
        this.f1613b = i6;
        if (i7 != 0) {
            if ((i7 & 4) != 0) {
                if ((i6 & 4) != 0) {
                    G();
                }
                H();
            }
            if ((i7 & 3) != 0) {
                I();
            }
            if ((i7 & 8) != 0) {
                if ((i6 & 8) != 0) {
                    this.f1612a.setTitle(this.f1620i);
                    this.f1612a.setSubtitle(this.f1621j);
                } else {
                    this.f1612a.setTitle((CharSequence) null);
                    this.f1612a.setSubtitle((CharSequence) null);
                }
            }
            if ((i7 & 16) != 0 && (view = this.f1615d) != null) {
                if ((i6 & 16) != 0) {
                    this.f1612a.addView(view);
                } else {
                    this.f1612a.removeView(view);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public Menu l() {
        return this.f1612a.getMenu();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void m(int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = d.a.b(getContext(), i6);
        } else {
            drawable = null;
        }
        A(drawable);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public int n() {
        return this.f1626o;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public androidx.core.view.u o(int i6, long j6) {
        float f6;
        androidx.core.view.u e6 = ViewCompat.e(this.f1612a);
        if (i6 == 0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        return e6.b(f6).e(j6).g(new b(i6));
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void p(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.f1612a.L(callback, callback2);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void q(int i6) {
        this.f1612a.setVisibility(i6);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public ViewGroup r() {
        return this.f1612a;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setIcon(int i6) {
        setIcon(i6 != 0 ? d.a.b(getContext(), i6) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setTitle(CharSequence charSequence) {
        this.f1619h = true;
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setWindowCallback(Window.Callback callback) {
        this.f1623l = callback;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.f1619h) {
            F(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public int t() {
        return this.f1613b;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void u() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void w(boolean z6) {
        this.f1612a.setCollapsible(z6);
    }

    public void y(View view) {
        View view2 = this.f1615d;
        if (view2 != null && (this.f1613b & 16) != 0) {
            this.f1612a.removeView(view2);
        }
        this.f1615d = view;
        if (view != null && (this.f1613b & 16) != 0) {
            this.f1612a.addView(view);
        }
    }

    public void z(int i6) {
        if (i6 != this.f1627p) {
            this.f1627p = i6;
            if (TextUtils.isEmpty(this.f1612a.getNavigationContentDescription())) {
                B(this.f1627p);
            }
        }
    }

    public t0(Toolbar toolbar, boolean z6, int i6, int i7) {
        Drawable drawable;
        this.f1626o = 0;
        this.f1627p = 0;
        this.f1612a = toolbar;
        this.f1620i = toolbar.getTitle();
        this.f1621j = toolbar.getSubtitle();
        this.f1619h = this.f1620i != null;
        this.f1618g = toolbar.getNavigationIcon();
        p0 v6 = p0.v(toolbar.getContext(), null, c.j.f5560a, c.a.f5426c, 0);
        this.f1628q = v6.g(c.j.f5615l);
        if (z6) {
            CharSequence p6 = v6.p(c.j.f5645r);
            if (!TextUtils.isEmpty(p6)) {
                setTitle(p6);
            }
            CharSequence p7 = v6.p(c.j.f5635p);
            if (!TextUtils.isEmpty(p7)) {
                E(p7);
            }
            Drawable g6 = v6.g(c.j.f5625n);
            if (g6 != null) {
                A(g6);
            }
            Drawable g7 = v6.g(c.j.f5620m);
            if (g7 != null) {
                setIcon(g7);
            }
            if (this.f1618g == null && (drawable = this.f1628q) != null) {
                D(drawable);
            }
            k(v6.k(c.j.f5595h, 0));
            int n6 = v6.n(c.j.f5590g, 0);
            if (n6 != 0) {
                y(LayoutInflater.from(this.f1612a.getContext()).inflate(n6, (ViewGroup) this.f1612a, false));
                k(this.f1613b | 16);
            }
            int m6 = v6.m(c.j.f5605j, 0);
            if (m6 > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1612a.getLayoutParams();
                layoutParams.height = m6;
                this.f1612a.setLayoutParams(layoutParams);
            }
            int e6 = v6.e(c.j.f5585f, -1);
            int e7 = v6.e(c.j.f5580e, -1);
            if (e6 >= 0 || e7 >= 0) {
                this.f1612a.J(Math.max(e6, 0), Math.max(e7, 0));
            }
            int n7 = v6.n(c.j.f5650s, 0);
            if (n7 != 0) {
                Toolbar toolbar2 = this.f1612a;
                toolbar2.N(toolbar2.getContext(), n7);
            }
            int n8 = v6.n(c.j.f5640q, 0);
            if (n8 != 0) {
                Toolbar toolbar3 = this.f1612a;
                toolbar3.M(toolbar3.getContext(), n8);
            }
            int n9 = v6.n(c.j.f5630o, 0);
            if (n9 != 0) {
                this.f1612a.setPopupTheme(n9);
            }
        } else {
            this.f1613b = x();
        }
        v6.w();
        z(i6);
        this.f1622k = this.f1612a.getNavigationContentDescription();
        this.f1612a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setIcon(Drawable drawable) {
        this.f1616e = drawable;
        I();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void s(boolean z6) {
    }
}
