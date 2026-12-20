package x2;

import android.app.Activity;
import e3.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class z0 extends l {

    /* renamed from: i, reason: collision with root package name */
    private final a.b f36035i;

    /* renamed from: j, reason: collision with root package name */
    private final com.genexus.android.core.controls.e1 f36036j;

    /* renamed from: k, reason: collision with root package name */
    private final e3.o0 f36037k;

    /* renamed from: l, reason: collision with root package name */
    private c3.g f36038l;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z0.this.f36036j.d(false, null);
        }
    }

    z0(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        a.b Y0 = aVar.Y0();
        this.f36035i = Y0;
        this.f36036j = (com.genexus.android.core.controls.e1) n5.d.a(com.genexus.android.core.controls.e1.class, i(Y0.a()));
        this.f36037k = u3.g0.f34456a.getDefinition().u(l3.i.g(aVar.k("@call")));
    }

    private List N(s3.b bVar, r3.f fVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = fVar.iterator();
        while (it.hasNext()) {
            r3.b bVar2 = (r3.b) it.next();
            if (!this.f36035i.b() || bVar2.S()) {
                fVar.y(bVar2);
                arrayList.add((r3.k) r.T(bVar, this, p(), this.f36037k, bVar2).d());
            }
        }
        return arrayList;
    }

    public static boolean O(e3.a aVar) {
        return "foreachlineproc".equals(aVar.k("@statementName"));
    }

    @Override // x2.l, x2.u0
    public c3.g a() {
        return this.f36038l;
    }

    @Override // x2.l, x2.b, x2.u0
    public Activity b() {
        return super.b();
    }

    @Override // x2.b
    public boolean d() {
        e3.o0 o0Var = this.f36037k;
        if (o0Var == null) {
            return false;
        }
        if (this.f36036j == null) {
            u3.g0.f34465j.c(String.format("Grid '%s' not found on UI context.", this.f36035i.a()));
            return false;
        }
        s3.b m10 = m(o0Var);
        c3.g c10 = m10.a(this.f36037k.getName()).c(N(m10, this.f36036j.getData()));
        this.f36038l = c10;
        if (c10.f()) {
            u3.g0.f34458c.h(new a());
        }
        return this.f36038l.f();
    }
}
