package v4;

import com.genexus.reports.GXReportText;
import e3.k0;
import e3.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public class i implements c3.c {

    /* renamed from: a, reason: collision with root package name */
    private final String f34625a;

    /* renamed from: b, reason: collision with root package name */
    private final b2.g f34626b;

    public i(String str) {
        this.f34625a = str;
        this.f34626b = d.g(str);
    }

    private static k0 e(o0 o0Var) {
        if (o0Var == null) {
            return null;
        }
        for (k0 k0Var : o0Var.a()) {
            if ("Messages".equalsIgnoreCase(k0Var.getName())) {
                return k0Var;
            }
        }
        return null;
    }

    private c3.g g(r3.k kVar) {
        k0 e10 = e(g0.f34456a.getDefinition().u(this.f34625a));
        if (e10 == null) {
            return c3.g.g();
        }
        List list = (List) n5.d.a(List.class, kVar.a(e10.getName()));
        if (list == null) {
            g0.f34465j.d(String.format("Could not read output messages after calling procedure '%s'.", this.f34625a));
            return c3.g.g();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r3.b bVar = (r3.b) n5.d.a(r3.b.class, it.next());
            if (bVar != null) {
                arrayList.add(new c3.e(b.e(bVar.k("Type")), bVar.k("Description")));
            }
        }
        return new c3.g(arrayList);
    }

    @Override // c3.c
    public boolean a() {
        return this.f34626b != null;
    }

    @Override // c3.b
    public c3.g b(r3.k kVar) {
        if (this.f34626b == null) {
            return k.e(this.f34625a);
        }
        k.a();
        try {
            this.f34626b.a(kVar);
            k.c();
            f.i();
            return g(kVar);
        } catch (Throwable th) {
            k.c();
            throw th;
        }
    }

    @Override // c3.c
    public c3.g c(List list) {
        if (this.f34626b == null) {
            return k.e(this.f34625a);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r3.k kVar = (r3.k) it.next();
            k.a();
            try {
                this.f34626b.a(kVar);
            } finally {
                k.c();
            }
        }
        f.i();
        return c3.g.g();
    }

    @Override // c3.c
    public c3.g d(r3.k kVar) {
        return b(kVar);
    }

    public boolean f() {
        return this.f34626b instanceof GXReportText;
    }

    public i(String str, String str2) {
        this.f34625a = str2;
        this.f34626b = d.h(str, str2);
    }
}
