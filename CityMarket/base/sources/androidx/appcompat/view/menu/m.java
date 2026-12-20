package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: SubMenuBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends f implements SubMenu {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final h f11201A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final f f11202z;

    public m(Context context, f fVar, h hVar) {
        super(context);
        this.f11202z = fVar;
        this.f11201A = hVar;
    }

    @Override // androidx.appcompat.view.menu.f
    public final boolean d(h hVar) {
        return this.f11202z.d(hVar);
    }

    @Override // androidx.appcompat.view.menu.f
    public final boolean e(@NonNull f fVar, @NonNull MenuItem menuItem) {
        return super.e(fVar, menuItem) || this.f11202z.e(fVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.f
    public final boolean f(h hVar) {
        return this.f11202z.f(hVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f11201A;
    }

    @Override // androidx.appcompat.view.menu.f
    public final String j() {
        h hVar = this.f11201A;
        int i10 = hVar != null ? hVar.f11139a : 0;
        if (i10 == 0) {
            return null;
        }
        return Dc.a.k(i10, "android:menu:actionviewstates:");
    }

    @Override // androidx.appcompat.view.menu.f
    public final f k() {
        return this.f11202z.k();
    }

    @Override // androidx.appcompat.view.menu.f
    public final boolean m() {
        return this.f11202z.m();
    }

    @Override // androidx.appcompat.view.menu.f
    public final boolean n() {
        return this.f11202z.n();
    }

    @Override // androidx.appcompat.view.menu.f
    public final boolean o() {
        return this.f11202z.o();
    }

    @Override // androidx.appcompat.view.menu.f, android.view.Menu
    public final void setGroupDividerEnabled(boolean z10) {
        this.f11202z.setGroupDividerEnabled(z10);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i10) {
        u(0, null, i10, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i10) {
        u(i10, null, 0, null, null);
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
    public final SubMenu setIcon(int i10) {
        this.f11201A.setIcon(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f11201A.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.f, android.view.Menu
    public final void setQwertyMode(boolean z10) {
        this.f11202z.setQwertyMode(z10);
    }
}
