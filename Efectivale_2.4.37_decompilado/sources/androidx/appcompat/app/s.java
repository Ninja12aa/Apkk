package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.t0;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class s extends ActionBar {

    /* renamed from: a, reason: collision with root package name */
    final DecorToolbar f786a;

    /* renamed from: b, reason: collision with root package name */
    final Window.Callback f787b;

    /* renamed from: c, reason: collision with root package name */
    final AppCompatDelegateImpl.ActionBarMenuCallback f788c;

    /* renamed from: d, reason: collision with root package name */
    boolean f789d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f790e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f791f;

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f792g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f793h = new a();

    /* renamed from: i, reason: collision with root package name */
    private final Toolbar.OnMenuItemClickListener f794i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s.this.z();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Toolbar.OnMenuItemClickListener {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return s.this.f787b.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class c implements MenuPresenter.Callback {

        /* renamed from: b, reason: collision with root package name */
        private boolean f797b;

        c() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public void b(MenuBuilder menuBuilder, boolean z6) {
            if (this.f797b) {
                return;
            }
            this.f797b = true;
            s.this.f786a.h();
            s.this.f787b.onPanelClosed(108, menuBuilder);
            this.f797b = false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public boolean c(MenuBuilder menuBuilder) {
            s.this.f787b.onMenuOpened(108, menuBuilder);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class d implements MenuBuilder.Callback {
        d() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public boolean a(MenuBuilder menuBuilder, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public void b(MenuBuilder menuBuilder) {
            if (s.this.f786a.b()) {
                s.this.f787b.onPanelClosed(108, menuBuilder);
            } else if (s.this.f787b.onPreparePanel(0, null, menuBuilder)) {
                s.this.f787b.onMenuOpened(108, menuBuilder);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class e implements AppCompatDelegateImpl.ActionBarMenuCallback {
        e() {
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.ActionBarMenuCallback
        public boolean a(int i6) {
            if (i6 == 0) {
                s sVar = s.this;
                if (!sVar.f789d) {
                    sVar.f786a.c();
                    s.this.f789d = true;
                    return false;
                }
                return false;
            }
            return false;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.ActionBarMenuCallback
        public View onCreatePanelView(int i6) {
            if (i6 == 0) {
                return new View(s.this.f786a.getContext());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f794i = bVar;
        androidx.core.util.f.f(toolbar);
        t0 t0Var = new t0(toolbar, false);
        this.f786a = t0Var;
        this.f787b = (Window.Callback) androidx.core.util.f.f(callback);
        t0Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        t0Var.setWindowTitle(charSequence);
        this.f788c = new e();
    }

    private Menu y() {
        if (!this.f790e) {
            this.f786a.p(new c(), new d());
            this.f790e = true;
        }
        return this.f786a.l();
    }

    public void A(int i6, int i7) {
        this.f786a.k((i6 & i7) | ((~i7) & this.f786a.t()));
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean f() {
        return this.f786a.f();
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean g() {
        if (this.f786a.j()) {
            this.f786a.collapseActionView();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void h(boolean z6) {
        if (z6 != this.f791f) {
            this.f791f = z6;
            int size = this.f792g.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((ActionBar.OnMenuVisibilityListener) this.f792g.get(i6)).onMenuVisibilityChanged(z6);
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public int i() {
        return this.f786a.t();
    }

    @Override // androidx.appcompat.app.ActionBar
    public Context j() {
        return this.f786a.getContext();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void k() {
        this.f786a.q(8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean l() {
        this.f786a.r().removeCallbacks(this.f793h);
        ViewCompat.h0(this.f786a.r(), this.f793h);
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public void m(Configuration configuration) {
        super.m(configuration);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.app.ActionBar
    public void n() {
        this.f786a.r().removeCallbacks(this.f793h);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean o(int i6, KeyEvent keyEvent) {
        int i7;
        Menu y6 = y();
        if (y6 == null) {
            return false;
        }
        if (keyEvent != null) {
            i7 = keyEvent.getDeviceId();
        } else {
            i7 = -1;
        }
        boolean z6 = true;
        if (KeyCharacterMap.load(i7).getKeyboardType() == 1) {
            z6 = false;
        }
        y6.setQwertyMode(z6);
        return y6.performShortcut(i6, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean p(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            q();
        }
        return true;
    }

    @Override // androidx.appcompat.app.ActionBar
    public boolean q() {
        return this.f786a.g();
    }

    @Override // androidx.appcompat.app.ActionBar
    public void s(boolean z6) {
        int i6;
        if (z6) {
            i6 = 4;
        } else {
            i6 = 0;
        }
        A(i6, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void u(CharSequence charSequence) {
        this.f786a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void v(CharSequence charSequence) {
        this.f786a.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public void w() {
        this.f786a.q(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void z() {
        MenuBuilder menuBuilder;
        Menu y6 = y();
        if (y6 instanceof MenuBuilder) {
            menuBuilder = (MenuBuilder) y6;
        } else {
            menuBuilder = null;
        }
        if (menuBuilder != null) {
            menuBuilder.h0();
        }
        try {
            y6.clear();
            if (this.f787b.onCreatePanelMenu(0, y6)) {
                if (!this.f787b.onPreparePanel(0, null, y6)) {
                }
                if (menuBuilder == null) {
                    menuBuilder.g0();
                    return;
                }
                return;
            }
            y6.clear();
            if (menuBuilder == null) {
            }
        } catch (Throwable th) {
            if (menuBuilder != null) {
                menuBuilder.g0();
            }
            throw th;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public void r(boolean z6) {
    }

    @Override // androidx.appcompat.app.ActionBar
    public void t(boolean z6) {
    }
}
