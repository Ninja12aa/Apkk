package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* loaded from: classes.dex */
abstract class c {

    /* renamed from: a, reason: collision with root package name */
    final Context f1344a;

    /* renamed from: b, reason: collision with root package name */
    private androidx.collection.g f1345b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.collection.g f1346c;

    c(Context context) {
        this.f1344a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof x.b)) {
            return menuItem;
        }
        x.b bVar = (x.b) menuItem;
        if (this.f1345b == null) {
            this.f1345b = new androidx.collection.g();
        }
        MenuItem menuItem2 = (MenuItem) this.f1345b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j jVar = new j(this.f1344a, bVar);
        this.f1345b.put(bVar, jVar);
        return jVar;
    }

    final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }

    final void e() {
        androidx.collection.g gVar = this.f1345b;
        if (gVar != null) {
            gVar.clear();
        }
        androidx.collection.g gVar2 = this.f1346c;
        if (gVar2 != null) {
            gVar2.clear();
        }
    }

    final void f(int i10) {
        if (this.f1345b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f1345b.size()) {
            if (((x.b) this.f1345b.i(i11)).getGroupId() == i10) {
                this.f1345b.k(i11);
                i11--;
            }
            i11++;
        }
    }

    final void g(int i10) {
        if (this.f1345b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f1345b.size(); i11++) {
            if (((x.b) this.f1345b.i(i11)).getItemId() == i10) {
                this.f1345b.k(i11);
                return;
            }
        }
    }
}
