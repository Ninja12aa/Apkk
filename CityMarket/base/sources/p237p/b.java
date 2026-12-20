package p237p;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import p080f0.h;
import p365x0.c;

/* JADX INFO: compiled from: BaseMenuWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h<p365x0.b, MenuItem> f34148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h<c, SubMenu> f34149c;

    public b(Context context) {
        this.f34147a = context;
    }

    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof p365x0.b)) {
            return menuItem;
        }
        p365x0.b bVar = (p365x0.b) menuItem;
        if (this.f34148b == null) {
            this.f34148b = new h<>();
        }
        MenuItem menuItem2 = this.f34148b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c(this.f34147a, bVar);
        this.f34148b.put(bVar, cVar);
        return cVar;
    }

    public final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof c)) {
            return subMenu;
        }
        c cVar = (c) subMenu;
        if (this.f34149c == null) {
            this.f34149c = new h<>();
        }
        SubMenu subMenu2 = this.f34149c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        g gVar = new g(this.f34147a, cVar);
        this.f34149c.put(cVar, gVar);
        return gVar;
    }
}
