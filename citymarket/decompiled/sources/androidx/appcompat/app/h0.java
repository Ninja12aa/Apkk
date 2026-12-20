package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.a;
import androidx.appcompat.app.i;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.m0;
import androidx.appcompat.widget.n1;
import java.util.ArrayList;

/* loaded from: classes.dex */
class h0 extends androidx.appcompat.app.a {

    /* renamed from: a, reason: collision with root package name */
    final m0 f1079a;

    /* renamed from: b, reason: collision with root package name */
    final Window.Callback f1080b;

    /* renamed from: c, reason: collision with root package name */
    final i.g f1081c;

    /* renamed from: d, reason: collision with root package name */
    boolean f1082d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1083e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1084f;

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f1085g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f1086h = new a();

    /* renamed from: i, reason: collision with root package name */
    private final Toolbar.h f1087i;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.this.M();
        }
    }

    class b implements Toolbar.h {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return h0.this.f1080b.onMenuItemSelected(0, menuItem);
        }
    }

    private final class c implements m.a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f1090a;

        c() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean a(androidx.appcompat.view.menu.g gVar) {
            h0.this.f1080b.onMenuOpened(108, gVar);
            return true;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void onCloseMenu(androidx.appcompat.view.menu.g gVar, boolean z10) {
            if (this.f1090a) {
                return;
            }
            this.f1090a = true;
            h0.this.f1079a.h();
            h0.this.f1080b.onPanelClosed(108, gVar);
            this.f1090a = false;
        }
    }

    private final class d implements g.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean onMenuItemSelected(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void onMenuModeChange(androidx.appcompat.view.menu.g gVar) {
            if (h0.this.f1079a.b()) {
                h0.this.f1080b.onPanelClosed(108, gVar);
            } else if (h0.this.f1080b.onPreparePanel(0, null, gVar)) {
                h0.this.f1080b.onMenuOpened(108, gVar);
            }
        }
    }

    private class e implements i.g {
        e() {
        }

        @Override // androidx.appcompat.app.i.g
        public boolean a(int i10) {
            if (i10 != 0) {
                return false;
            }
            h0 h0Var = h0.this;
            if (h0Var.f1082d) {
                return false;
            }
            h0Var.f1079a.c();
            h0.this.f1082d = true;
            return false;
        }

        @Override // androidx.appcompat.app.i.g
        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(h0.this.f1079a.getContext());
            }
            return null;
        }
    }

    h0(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f1087i = bVar;
        androidx.core.util.h.g(toolbar);
        n1 n1Var = new n1(toolbar, false);
        this.f1079a = n1Var;
        this.f1080b = (Window.Callback) androidx.core.util.h.g(callback);
        n1Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        n1Var.setWindowTitle(charSequence);
        this.f1081c = new e();
    }

    private Menu L() {
        if (!this.f1083e) {
            this.f1079a.r(new c(), new d());
            this.f1083e = true;
        }
        return this.f1079a.n();
    }

    @Override // androidx.appcompat.app.a
    public void A(boolean z10) {
        y(z10 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void B(float f10) {
        androidx.core.view.k0.A0(this.f1079a.t(), f10);
    }

    @Override // androidx.appcompat.app.a
    public void C(int i10) {
        this.f1079a.w(i10);
    }

    @Override // androidx.appcompat.app.a
    public void D(CharSequence charSequence) {
        this.f1079a.m(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void E(Drawable drawable) {
        this.f1079a.A(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void F(boolean z10) {
    }

    @Override // androidx.appcompat.app.a
    public void G(Drawable drawable) {
        this.f1079a.setIcon(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void H(boolean z10) {
    }

    @Override // androidx.appcompat.app.a
    public void I(CharSequence charSequence) {
        this.f1079a.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void J() {
        this.f1079a.s(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void M() {
        Menu L = L();
        androidx.appcompat.view.menu.g gVar = L instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) L : null;
        if (gVar != null) {
            gVar.stopDispatchingItemsChanged();
        }
        try {
            L.clear();
            if (this.f1080b.onCreatePanelMenu(0, L)) {
                if (!this.f1080b.onPreparePanel(0, null, L)) {
                }
                if (gVar == null) {
                    gVar.startDispatchingItemsChanged();
                    return;
                }
                return;
            }
            L.clear();
            if (gVar == null) {
            }
        } catch (Throwable th) {
            if (gVar != null) {
                gVar.startDispatchingItemsChanged();
            }
            throw th;
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        return this.f1079a.f();
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        if (!this.f1079a.k()) {
            return false;
        }
        this.f1079a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z10) {
        if (z10 == this.f1084f) {
            return;
        }
        this.f1084f = z10;
        if (this.f1085g.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f1085g.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f1079a.v();
    }

    @Override // androidx.appcompat.app.a
    public float k() {
        return androidx.core.view.k0.y(this.f1079a.t());
    }

    @Override // androidx.appcompat.app.a
    public Context l() {
        return this.f1079a.getContext();
    }

    @Override // androidx.appcompat.app.a
    public void m() {
        this.f1079a.s(8);
    }

    @Override // androidx.appcompat.app.a
    public boolean n() {
        this.f1079a.t().removeCallbacks(this.f1086h);
        androidx.core.view.k0.k0(this.f1079a.t(), this.f1086h);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean o() {
        return this.f1079a.j() == 0;
    }

    @Override // androidx.appcompat.app.a
    public void p(Configuration configuration) {
        super.p(configuration);
    }

    @Override // androidx.appcompat.app.a
    void q() {
        this.f1079a.t().removeCallbacks(this.f1086h);
    }

    @Override // androidx.appcompat.app.a
    public boolean r(int i10, KeyEvent keyEvent) {
        Menu L = L();
        if (L == null) {
            return false;
        }
        L.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return L.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public boolean s(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            t();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean t() {
        return this.f1079a.g();
    }

    @Override // androidx.appcompat.app.a
    public void u(Drawable drawable) {
        this.f1079a.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void v(View view, a.C0010a c0010a) {
        if (view != null) {
            view.setLayoutParams(c0010a);
        }
        this.f1079a.x(view);
    }

    @Override // androidx.appcompat.app.a
    public void w(boolean z10) {
    }

    @Override // androidx.appcompat.app.a
    public void x(boolean z10) {
        y(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void y(int i10, int i11) {
        this.f1079a.l((i10 & i11) | ((~i11) & this.f1079a.v()));
    }

    @Override // androidx.appcompat.app.a
    public void z(boolean z10) {
        y(z10 ? 2 : 0, 2);
    }
}
