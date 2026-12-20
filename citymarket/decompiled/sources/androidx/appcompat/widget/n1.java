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
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;

/* loaded from: classes.dex */
public class n1 implements m0 {

    /* renamed from: a, reason: collision with root package name */
    Toolbar f1891a;

    /* renamed from: b, reason: collision with root package name */
    private int f1892b;

    /* renamed from: c, reason: collision with root package name */
    private View f1893c;

    /* renamed from: d, reason: collision with root package name */
    private View f1894d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f1895e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f1896f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f1897g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1898h;

    /* renamed from: i, reason: collision with root package name */
    CharSequence f1899i;

    /* renamed from: j, reason: collision with root package name */
    private CharSequence f1900j;

    /* renamed from: k, reason: collision with root package name */
    private CharSequence f1901k;

    /* renamed from: l, reason: collision with root package name */
    Window.Callback f1902l;

    /* renamed from: m, reason: collision with root package name */
    boolean f1903m;

    /* renamed from: n, reason: collision with root package name */
    private c f1904n;

    /* renamed from: o, reason: collision with root package name */
    private int f1905o;

    /* renamed from: p, reason: collision with root package name */
    private int f1906p;

    /* renamed from: q, reason: collision with root package name */
    private Drawable f1907q;

    class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final androidx.appcompat.view.menu.a f1908a;

        a() {
            this.f1908a = new androidx.appcompat.view.menu.a(n1.this.f1891a.getContext(), 0, R.id.home, 0, 0, n1.this.f1899i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            n1 n1Var = n1.this;
            Window.Callback callback = n1Var.f1902l;
            if (callback == null || !n1Var.f1903m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1908a);
        }
    }

    class b extends androidx.core.view.s0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f1910a = false;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1911b;

        b(int i10) {
            this.f1911b = i10;
        }

        @Override // androidx.core.view.s0, androidx.core.view.r0
        public void a(View view) {
            this.f1910a = true;
        }

        @Override // androidx.core.view.r0
        public void b(View view) {
            if (this.f1910a) {
                return;
            }
            n1.this.f1891a.setVisibility(this.f1911b);
        }

        @Override // androidx.core.view.s0, androidx.core.view.r0
        public void c(View view) {
            n1.this.f1891a.setVisibility(0);
        }
    }

    public n1(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, f.h.f27574a, f.e.f27513n);
    }

    private int C() {
        if (this.f1891a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1907q = this.f1891a.getNavigationIcon();
        return 15;
    }

    private void H(CharSequence charSequence) {
        this.f1899i = charSequence;
        if ((this.f1892b & 8) != 0) {
            this.f1891a.setTitle(charSequence);
            if (this.f1898h) {
                androidx.core.view.k0.v0(this.f1891a.getRootView(), charSequence);
            }
        }
    }

    private void I() {
        if ((this.f1892b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1901k)) {
                this.f1891a.setNavigationContentDescription(this.f1906p);
            } else {
                this.f1891a.setNavigationContentDescription(this.f1901k);
            }
        }
    }

    private void J() {
        Toolbar toolbar;
        Drawable drawable;
        if ((this.f1892b & 4) != 0) {
            toolbar = this.f1891a;
            drawable = this.f1897g;
            if (drawable == null) {
                drawable = this.f1907q;
            }
        } else {
            toolbar = this.f1891a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void K() {
        Drawable drawable;
        int i10 = this.f1892b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f1896f) == null) {
            drawable = this.f1895e;
        }
        this.f1891a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.m0
    public void A(Drawable drawable) {
        this.f1897g = drawable;
        J();
    }

    @Override // androidx.appcompat.widget.m0
    public void B(boolean z10) {
        this.f1891a.setCollapsible(z10);
    }

    public void D(int i10) {
        if (i10 == this.f1906p) {
            return;
        }
        this.f1906p = i10;
        if (TextUtils.isEmpty(this.f1891a.getNavigationContentDescription())) {
            w(this.f1906p);
        }
    }

    public void E(Drawable drawable) {
        this.f1896f = drawable;
        K();
    }

    public void F(CharSequence charSequence) {
        this.f1900j = charSequence;
        if ((this.f1892b & 8) != 0) {
            this.f1891a.setSubtitle(charSequence);
        }
    }

    public void G(CharSequence charSequence) {
        this.f1898h = true;
        H(charSequence);
    }

    @Override // androidx.appcompat.widget.m0
    public void a(Menu menu, m.a aVar) {
        if (this.f1904n == null) {
            c cVar = new c(this.f1891a.getContext());
            this.f1904n = cVar;
            cVar.i(f.f.f27532g);
        }
        this.f1904n.setCallback(aVar);
        this.f1891a.setMenu((androidx.appcompat.view.menu.g) menu, this.f1904n);
    }

    @Override // androidx.appcompat.widget.m0
    public boolean b() {
        return this.f1891a.isOverflowMenuShowing();
    }

    @Override // androidx.appcompat.widget.m0
    public void c() {
        this.f1903m = true;
    }

    @Override // androidx.appcompat.widget.m0
    public void collapseActionView() {
        this.f1891a.collapseActionView();
    }

    @Override // androidx.appcompat.widget.m0
    public boolean d() {
        return this.f1891a.canShowOverflowMenu();
    }

    @Override // androidx.appcompat.widget.m0
    public boolean e() {
        return this.f1891a.isOverflowMenuShowPending();
    }

    @Override // androidx.appcompat.widget.m0
    public boolean f() {
        return this.f1891a.hideOverflowMenu();
    }

    @Override // androidx.appcompat.widget.m0
    public boolean g() {
        return this.f1891a.showOverflowMenu();
    }

    @Override // androidx.appcompat.widget.m0
    public Context getContext() {
        return this.f1891a.getContext();
    }

    @Override // androidx.appcompat.widget.m0
    public CharSequence getTitle() {
        return this.f1891a.getTitle();
    }

    @Override // androidx.appcompat.widget.m0
    public void h() {
        this.f1891a.dismissPopupMenus();
    }

    @Override // androidx.appcompat.widget.m0
    public void i(d1 d1Var) {
        View view = this.f1893c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1891a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1893c);
            }
        }
        this.f1893c = d1Var;
    }

    @Override // androidx.appcompat.widget.m0
    public int j() {
        return this.f1891a.getVisibility();
    }

    @Override // androidx.appcompat.widget.m0
    public boolean k() {
        return this.f1891a.hasExpandedActionView();
    }

    @Override // androidx.appcompat.widget.m0
    public void l(int i10) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i11 = this.f1892b ^ i10;
        this.f1892b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    I();
                }
                J();
            }
            if ((i11 & 3) != 0) {
                K();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f1891a.setTitle(this.f1899i);
                    toolbar = this.f1891a;
                    charSequence = this.f1900j;
                } else {
                    charSequence = null;
                    this.f1891a.setTitle((CharSequence) null);
                    toolbar = this.f1891a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i11 & 16) == 0 || (view = this.f1894d) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.f1891a.addView(view);
            } else {
                this.f1891a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.m0
    public void m(CharSequence charSequence) {
        this.f1901k = charSequence;
        I();
    }

    @Override // androidx.appcompat.widget.m0
    public Menu n() {
        return this.f1891a.getMenu();
    }

    @Override // androidx.appcompat.widget.m0
    public void o(int i10) {
        E(i10 != 0 ? g.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.m0
    public int p() {
        return this.f1905o;
    }

    @Override // androidx.appcompat.widget.m0
    public androidx.core.view.q0 q(int i10, long j10) {
        return androidx.core.view.k0.e(this.f1891a).b(i10 == 0 ? 1.0f : 0.0f).f(j10).h(new b(i10));
    }

    @Override // androidx.appcompat.widget.m0
    public void r(m.a aVar, g.a aVar2) {
        this.f1891a.setMenuCallbacks(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.m0
    public void s(int i10) {
        this.f1891a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.m0
    public void setBackgroundDrawable(Drawable drawable) {
        androidx.core.view.k0.w0(this.f1891a, drawable);
    }

    @Override // androidx.appcompat.widget.m0
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? g.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.m0
    public void setWindowCallback(Window.Callback callback) {
        this.f1902l = callback;
    }

    @Override // androidx.appcompat.widget.m0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1898h) {
            return;
        }
        H(charSequence);
    }

    @Override // androidx.appcompat.widget.m0
    public ViewGroup t() {
        return this.f1891a;
    }

    @Override // androidx.appcompat.widget.m0
    public void u(boolean z10) {
    }

    @Override // androidx.appcompat.widget.m0
    public int v() {
        return this.f1892b;
    }

    @Override // androidx.appcompat.widget.m0
    public void w(int i10) {
        m(i10 == 0 ? null : getContext().getString(i10));
    }

    @Override // androidx.appcompat.widget.m0
    public void x(View view) {
        View view2 = this.f1894d;
        if (view2 != null && (this.f1892b & 16) != 0) {
            this.f1891a.removeView(view2);
        }
        this.f1894d = view;
        if (view == null || (this.f1892b & 16) == 0) {
            return;
        }
        this.f1891a.addView(view);
    }

    @Override // androidx.appcompat.widget.m0
    public void y() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.m0
    public void z() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    public n1(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f1905o = 0;
        this.f1906p = 0;
        this.f1891a = toolbar;
        this.f1899i = toolbar.getTitle();
        this.f1900j = toolbar.getSubtitle();
        this.f1898h = this.f1899i != null;
        this.f1897g = toolbar.getNavigationIcon();
        k1 v10 = k1.v(toolbar.getContext(), null, f.j.f27598a, f.a.f27454c, 0);
        this.f1907q = v10.g(f.j.f27657l);
        if (z10) {
            CharSequence p10 = v10.p(f.j.f27687r);
            if (!TextUtils.isEmpty(p10)) {
                G(p10);
            }
            CharSequence p11 = v10.p(f.j.f27677p);
            if (!TextUtils.isEmpty(p11)) {
                F(p11);
            }
            Drawable g10 = v10.g(f.j.f27667n);
            if (g10 != null) {
                E(g10);
            }
            Drawable g11 = v10.g(f.j.f27662m);
            if (g11 != null) {
                setIcon(g11);
            }
            if (this.f1897g == null && (drawable = this.f1907q) != null) {
                A(drawable);
            }
            l(v10.k(f.j.f27637h, 0));
            int n10 = v10.n(f.j.f27632g, 0);
            if (n10 != 0) {
                x(LayoutInflater.from(this.f1891a.getContext()).inflate(n10, (ViewGroup) this.f1891a, false));
                l(this.f1892b | 16);
            }
            int m10 = v10.m(f.j.f27647j, 0);
            if (m10 > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1891a.getLayoutParams();
                layoutParams.height = m10;
                this.f1891a.setLayoutParams(layoutParams);
            }
            int e10 = v10.e(f.j.f27627f, -1);
            int e11 = v10.e(f.j.f27622e, -1);
            if (e10 >= 0 || e11 >= 0) {
                this.f1891a.setContentInsetsRelative(Math.max(e10, 0), Math.max(e11, 0));
            }
            int n11 = v10.n(f.j.f27692s, 0);
            if (n11 != 0) {
                Toolbar toolbar2 = this.f1891a;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), n11);
            }
            int n12 = v10.n(f.j.f27682q, 0);
            if (n12 != 0) {
                Toolbar toolbar3 = this.f1891a;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), n12);
            }
            int n13 = v10.n(f.j.f27672o, 0);
            if (n13 != 0) {
                this.f1891a.setPopupTheme(n13);
            }
        } else {
            this.f1892b = C();
        }
        v10.w();
        D(i10);
        this.f1901k = this.f1891a.getNavigationContentDescription();
        this.f1891a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.m0
    public void setIcon(Drawable drawable) {
        this.f1895e = drawable;
        K();
    }
}
