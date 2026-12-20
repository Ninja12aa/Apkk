package e4;

import android.view.MenuItem;
import androidx.appcompat.view.menu.g;
import com.genexus.android.core.controls.b1;
import g3.q;
import java.util.List;
import y3.a0;

/* loaded from: classes.dex */
public class h extends d {

    /* renamed from: h, reason: collision with root package name */
    private final n f27295h;

    /* renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.l f27296i;

    /* renamed from: j, reason: collision with root package name */
    private final g.a f27297j;

    class a implements g.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean onMenuItemSelected(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            h.this.g(h.this.f27295h.d(menuItem.getItemId()));
            return true;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void onMenuModeChange(androidx.appcompat.view.menu.g gVar) {
        }
    }

    public h(s4.j jVar, k3.d dVar) {
        super(jVar, dVar);
        this.f27297j = new a();
        n nVar = new n(jVar.p());
        this.f27295h = nVar;
        nVar.h(dVar);
    }

    @Override // e4.d
    public b1 c(String str) {
        return this.f27295h.b(str);
    }

    @Override // e4.d
    protected void e() {
        androidx.appcompat.view.menu.l lVar = this.f27296i;
        if (lVar != null) {
            lVar.b();
            this.f27296i = null;
        }
        this.f27295h.j();
    }

    @Override // e4.d
    public /* bridge */ /* synthetic */ void f() {
        super.f();
    }

    @Override // e4.d, com.genexus.android.core.controls.b1
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    @Override // e4.d
    protected void h() {
        d5.b g10 = b().g();
        if (g10 == null || g10.c() == null) {
            return;
        }
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(a());
        gVar.setCallback(this.f27297j);
        this.f27295h.k(gVar);
        androidx.appcompat.view.menu.l lVar = new androidx.appcompat.view.menu.l(c4.a.b(a()), gVar, g10.c());
        this.f27296i = lVar;
        lVar.k();
    }

    @Override // e4.d, com.genexus.android.core.controls.l, d3.e
    public /* bridge */ /* synthetic */ void setExecutionContext(a0 a0Var) {
        super.setExecutionContext(a0Var);
    }

    @Override // e4.d, com.genexus.android.core.controls.l, d3.d
    public /* bridge */ /* synthetic */ q.b z(String str, List list) {
        return super.z(str, list);
    }
}
