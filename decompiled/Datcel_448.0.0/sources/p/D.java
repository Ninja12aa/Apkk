package p;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public final class D extends l implements SubMenu {

    /* renamed from: M, reason: collision with root package name */
    public final l f14749M;

    /* renamed from: N, reason: collision with root package name */
    public final n f14750N;

    public D(Context context, l lVar, n nVar) {
        super(context);
        this.f14749M = lVar;
        this.f14750N = nVar;
    }

    @Override // p.l
    public final boolean d(n nVar) {
        return this.f14749M.d(nVar);
    }

    @Override // p.l
    public final boolean e(l lVar, MenuItem menuItem) {
        return super.e(lVar, menuItem) || this.f14749M.e(lVar, menuItem);
    }

    @Override // p.l
    public final boolean f(n nVar) {
        return this.f14749M.f(nVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f14750N;
    }

    @Override // p.l
    public final String j() {
        n nVar = this.f14750N;
        int i9 = nVar != null ? nVar.f14856a : 0;
        if (i9 == 0) {
            return null;
        }
        return h.e.i(i9, "android:menu:actionviewstates:");
    }

    @Override // p.l
    public final l k() {
        return this.f14749M.k();
    }

    @Override // p.l
    public final boolean m() {
        return this.f14749M.m();
    }

    @Override // p.l
    public final boolean n() {
        return this.f14749M.n();
    }

    @Override // p.l
    public final boolean o() {
        return this.f14749M.o();
    }

    @Override // p.l, android.view.Menu
    public final void setGroupDividerEnabled(boolean z8) {
        this.f14749M.setGroupDividerEnabled(z8);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f14750N.setIcon(drawable);
        return this;
    }

    @Override // p.l, android.view.Menu
    public final void setQwertyMode(boolean z8) {
        this.f14749M.setQwertyMode(z8);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i9) {
        u(0, null, i9, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i9) {
        u(i9, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i9) {
        this.f14750N.setIcon(i9);
        return this;
    }
}
