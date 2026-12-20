package x2;

import android.content.Intent;
import g3.q;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
class d0 extends b {

    /* renamed from: h, reason: collision with root package name */
    private boolean f35916h;

    public d0(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
    }

    private String L() {
        ArrayList arrayList = new ArrayList();
        Iterator it = p().c().iterator();
        while (it.hasNext()) {
            q.b u10 = u((e3.b) it.next());
            if (u10 != null) {
                arrayList.add(u3.g0.f34461f.x(g3.t.g(u10)));
            }
        }
        String c02 = u3.g0.f34456a.get().c0(p().S0());
        if (arrayList.size() <= 0) {
            return c02;
        }
        return c02 + "?" + u3.g0.f34473r.B(arrayList, ",");
    }

    @Override // x2.b
    public boolean d() {
        this.f35916h = true;
        String L = L();
        Intent i10 = com.genexus.android.core.activities.d0.i(getContext(), L);
        e5.j b10 = e5.h.b(new e5.l(getContext(), new z2.b(L)), i10);
        if (b10 != e5.j.NOT_HANDLED) {
            this.f35916h = b10 == e5.j.HANDLED_WAIT_FOR_RESULT;
            return true;
        }
        b().startActivityForResult(i10, 20);
        return true;
    }

    @Override // x2.b
    public boolean h() {
        return this.f35916h;
    }

    @Override // x2.b
    public String r() {
        return "";
    }
}
