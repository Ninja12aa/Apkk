package m;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public final class s extends MenuC1570i implements SubMenu {

    /* renamed from: v, reason: collision with root package name */
    public final MenuC1570i f10861v;

    /* renamed from: w, reason: collision with root package name */
    public final MenuItemC1571j f10862w;

    public s(Context context, MenuC1570i menuC1570i, MenuItemC1571j menuItemC1571j) {
        super(context);
        this.f10861v = menuC1570i;
        this.f10862w = menuItemC1571j;
    }

    @Override // m.MenuC1570i
    public final boolean d(MenuItemC1571j menuItemC1571j) {
        return this.f10861v.d(menuItemC1571j);
    }

    @Override // m.MenuC1570i
    public final boolean e(MenuC1570i menuC1570i, MenuItem menuItem) {
        return super.e(menuC1570i, menuItem) || this.f10861v.e(menuC1570i, menuItem);
    }

    @Override // m.MenuC1570i
    public final boolean f(MenuItemC1571j menuItemC1571j) {
        return this.f10861v.f(menuItemC1571j);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f10862w;
    }

    @Override // m.MenuC1570i
    public final MenuC1570i j() {
        return this.f10861v.j();
    }

    @Override // m.MenuC1570i
    public final boolean l() {
        return this.f10861v.l();
    }

    @Override // m.MenuC1570i
    public final boolean m() {
        return this.f10861v.m();
    }

    @Override // m.MenuC1570i
    public final boolean n() {
        return this.f10861v.n();
    }

    @Override // m.MenuC1570i, android.view.Menu
    public final void setGroupDividerEnabled(boolean z2) {
        this.f10861v.setGroupDividerEnabled(z2);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        q(0, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        q(0, charSequence, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        q(0, null, 0, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f10862w.setIcon(drawable);
        return this;
    }

    @Override // m.MenuC1570i, android.view.Menu
    public final void setQwertyMode(boolean z2) {
        this.f10861v.setQwertyMode(z2);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i5) {
        q(0, null, i5, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i5) {
        q(i5, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i5) {
        this.f10862w.setIcon(i5);
        return this;
    }
}
