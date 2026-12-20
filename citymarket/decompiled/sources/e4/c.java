package e4;

import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.view.b;
import com.genexus.android.core.controls.b1;

/* loaded from: classes.dex */
class c extends d {

    /* renamed from: h, reason: collision with root package name */
    private final n f27280h;

    /* renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.b f27281i;

    /* renamed from: j, reason: collision with root package name */
    private final b.a f27282j;

    class a implements b.a {
        a() {
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            c.this.f27280h.k(menu);
            return true;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            return false;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            e3.a d10 = c.this.f27280h.d(menuItem.getItemId());
            if (d10 == null) {
                return true;
            }
            c.this.g(d10);
            return true;
        }
    }

    public c(s4.j jVar, k3.d dVar) {
        super(jVar, dVar);
        this.f27282j = new a();
        n nVar = new n(jVar.p());
        this.f27280h = nVar;
        nVar.h(dVar);
    }

    private void j() {
        androidx.appcompat.view.b bVar = this.f27281i;
        if (bVar != null) {
            bVar.a();
            this.f27281i = null;
        }
        this.f27280h.j();
    }

    @Override // e4.d
    public b1 c(String str) {
        return this.f27280h.b(str);
    }

    @Override // e4.d
    protected void e() {
        j();
    }

    @Override // e4.d
    protected void h() {
        androidx.appcompat.view.b h10 = c4.a.h(a(), this.f27282j);
        this.f27281i = h10;
        h10.p(getCaption());
    }

    @Override // com.genexus.android.core.controls.l, com.genexus.android.core.controls.b1
    public void setCaption(String str) {
        super.setCaption(str);
        androidx.appcompat.view.b bVar = this.f27281i;
        if (bVar != null) {
            bVar.p(str);
        }
    }
}
