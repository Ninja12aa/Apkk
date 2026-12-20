package z5;

import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import q5.q0;
import q5.s0;

/* loaded from: classes.dex */
public abstract class v {

    private static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a, reason: collision with root package name */
        private final MenuItem f36887a;

        /* renamed from: b, reason: collision with root package name */
        private final i4.h f36888b;

        /* renamed from: c, reason: collision with root package name */
        private final i4.e f36889c;

        public a(MenuItem menuItem, i4.h hVar, i4.e eVar) {
            this.f36887a = menuItem;
            this.f36888b = hVar;
            this.f36889c = eVar;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            this.f36888b.setMapType(this.f36889c);
            this.f36887a.setChecked(true);
            return true;
        }
    }

    public static void a(i4.h hVar, Menu menu) {
        SubMenu addSubMenu = menu.addSubMenu(0, q0.f32944d, 0, s0.f32960h);
        MenuItem b10 = b(hVar, addSubMenu, i4.e.Standard, 1, s0.f32961i);
        i4.e eVar = i4.e.Satellite;
        MenuItem b11 = b(hVar, addSubMenu, eVar, 3, s0.f32958f);
        i4.e eVar2 = i4.e.Hybrid;
        MenuItem b12 = b(hVar, addSubMenu, eVar2, 2, s0.f32954b);
        addSubMenu.setGroupCheckable(20001, true, true);
        i4.e mapType = hVar.getMapType();
        if (mapType.equals(eVar)) {
            b11.setChecked(true);
        } else if (mapType.equals(eVar2)) {
            b12.setChecked(true);
        } else {
            b10.setChecked(true);
        }
    }

    private static MenuItem b(i4.h hVar, SubMenu subMenu, i4.e eVar, int i10, int i11) {
        MenuItem add = subMenu.add(20001, i10, 0, i11);
        add.setOnMenuItemClickListener(new a(add, hVar, eVar));
        return add;
    }
}
