package e4;

import com.genexus.android.core.controls.b1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f27291a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f27292b = new ArrayList();

    private void f(k3.d dVar, List list) {
        for (k3.f fVar : dVar.e()) {
            if (fVar.R0() == 1) {
                e g10 = g(fVar, this.f27291a.size());
                this.f27291a.add(g10);
                list.add(g10);
            } else if (fVar.R0() == 3) {
                k3.h hVar = (k3.h) fVar;
                e g11 = g(hVar, this.f27291a.size());
                this.f27291a.add(g11);
                list.add(g11);
                f(hVar.V0(), g11.c());
            }
        }
    }

    protected List a() {
        return this.f27291a;
    }

    public b1 b(String str) {
        Iterator it = this.f27291a.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (eVar.getName().equalsIgnoreCase(str)) {
                return eVar;
            }
        }
        return null;
    }

    protected e c(int i10) {
        if (i10 < this.f27291a.size()) {
            return (e) this.f27291a.get(i10);
        }
        return null;
    }

    public e3.a d(int i10) {
        e c10 = c(i10);
        if (c10 == null || c10.a() == null) {
            return null;
        }
        return c10.a().G();
    }

    protected List e() {
        return this.f27292b;
    }

    protected abstract e g(k3.f fVar, int i10);

    public void h(k3.d dVar) {
        this.f27291a.clear();
        this.f27292b.clear();
        f(dVar, this.f27292b);
    }
}
