package m;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r extends h implements SubMenu {

    /* renamed from: v, reason: collision with root package name */
    public final h f11700v;

    /* renamed from: w, reason: collision with root package name */
    public final i f11701w;

    public r(Context context, h hVar, i iVar) {
        super(context);
        this.f11700v = hVar;
        this.f11701w = iVar;
    }

    @Override // m.h
    public final boolean d(i iVar) {
        return this.f11700v.d(iVar);
    }

    @Override // m.h
    public final boolean e(h hVar, MenuItem menuItem) {
        if (!super.e(hVar, menuItem) && !this.f11700v.e(hVar, menuItem)) {
            return false;
        }
        return true;
    }

    @Override // m.h
    public final boolean f(i iVar) {
        return this.f11700v.f(iVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f11701w;
    }

    @Override // m.h
    public final h j() {
        return this.f11700v.j();
    }

    @Override // m.h
    public final boolean l() {
        return this.f11700v.l();
    }

    @Override // m.h
    public final boolean m() {
        return this.f11700v.m();
    }

    @Override // m.h
    public final boolean n() {
        return this.f11700v.n();
    }

    @Override // m.h, android.view.Menu
    public final void setGroupDividerEnabled(boolean z3) {
        this.f11700v.setGroupDividerEnabled(z3);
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
        this.f11701w.setIcon(drawable);
        return this;
    }

    @Override // m.h, android.view.Menu
    public final void setQwertyMode(boolean z3) {
        this.f11700v.setQwertyMode(z3);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i6) {
        q(0, null, i6, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i6) {
        q(i6, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i6) {
        this.f11701w.setIcon(i6);
        return this;
    }
}
