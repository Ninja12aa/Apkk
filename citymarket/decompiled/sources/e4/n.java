package e4;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.Iterator;
import java.util.List;
import u3.g0;
import y3.t2;

/* loaded from: classes.dex */
class n extends f {

    /* renamed from: c, reason: collision with root package name */
    private final Context f27312c;

    public n(Context context) {
        this.f27312c = context;
    }

    private void i(MenuItem menuItem, e eVar) {
        menuItem.setShowAsAction(eVar.b() == 3 ? 5 : eVar.b() == 1 ? 0 : 1);
        menuItem.setEnabled(eVar.isEnabled());
        menuItem.setVisible(eVar.isVisible());
        if (eVar.a() != null) {
            t2.h(this.f27312c, menuItem, eVar.a(), (m) n5.d.a(m.class, eVar));
        }
    }

    private void l(Menu menu, List list, boolean z10) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            if (mVar.e() == 1) {
                MenuItem add = menu.add(0, mVar.k(), 0, mVar.getCaption());
                i(add, mVar);
                mVar.q(add);
            } else if (mVar.e() == 3) {
                SubMenu addSubMenu = menu.addSubMenu(0, mVar.k(), 0, mVar.getCaption());
                i(addSubMenu.getItem(), mVar);
                mVar.q(addSubMenu.getItem());
                if (z10) {
                    l(addSubMenu, mVar.c(), false);
                } else {
                    g0.f34465j.d(String.format("Android does not support nested SubMenus. Ignoring children of '%s'.", mVar.getName()));
                }
            }
        }
    }

    public void j() {
        Iterator it = a().iterator();
        while (it.hasNext()) {
            ((m) it.next()).q(null);
        }
    }

    public void k(Menu menu) {
        l(menu, e(), true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // e4.f
    /* renamed from: m */
    public m g(k3.f fVar, int i10) {
        return new m(fVar, i10, this.f27312c);
    }
}
