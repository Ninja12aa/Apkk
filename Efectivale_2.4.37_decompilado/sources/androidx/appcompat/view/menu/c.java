package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.internal.view.SupportSubMenu;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    final Context f1032a;

    /* renamed from: b, reason: collision with root package name */
    private k.g f1033b;

    /* renamed from: c, reason: collision with root package name */
    private k.g f1034c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context) {
        this.f1032a = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final MenuItem c(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            SupportMenuItem supportMenuItem = (SupportMenuItem) menuItem;
            if (this.f1033b == null) {
                this.f1033b = new k.g();
            }
            MenuItem menuItem2 = (MenuItem) this.f1033b.get(supportMenuItem);
            if (menuItem2 == null) {
                h hVar = new h(this.f1032a, supportMenuItem);
                this.f1033b.put(supportMenuItem, hVar);
                return hVar;
            }
            return menuItem2;
        }
        return menuItem;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final SubMenu d(SubMenu subMenu) {
        if (subMenu instanceof SupportSubMenu) {
            SupportSubMenu supportSubMenu = (SupportSubMenu) subMenu;
            if (this.f1034c == null) {
                this.f1034c = new k.g();
            }
            SubMenu subMenu2 = (SubMenu) this.f1034c.get(supportSubMenu);
            if (subMenu2 == null) {
                n nVar = new n(this.f1032a, supportSubMenu);
                this.f1034c.put(supportSubMenu, nVar);
                return nVar;
            }
            return subMenu2;
        }
        return subMenu;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e() {
        k.g gVar = this.f1033b;
        if (gVar != null) {
            gVar.clear();
        }
        k.g gVar2 = this.f1034c;
        if (gVar2 != null) {
            gVar2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f(int i6) {
        if (this.f1033b != null) {
            int i7 = 0;
            while (i7 < this.f1033b.size()) {
                if (((SupportMenuItem) this.f1033b.i(i7)).getGroupId() == i6) {
                    this.f1033b.k(i7);
                    i7--;
                }
                i7++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(int i6) {
        if (this.f1033b != null) {
            for (int i7 = 0; i7 < this.f1033b.size(); i7++) {
                if (((SupportMenuItem) this.f1033b.i(i7)).getItemId() == i6) {
                    this.f1033b.k(i7);
                    return;
                }
            }
        }
    }
}
