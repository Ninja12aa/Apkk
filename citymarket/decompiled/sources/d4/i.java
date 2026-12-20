package d4;

import e3.b0;
import e3.c0;
import e3.h0;
import e3.u0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private final z2.b f26140a;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f26141b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final f3.b f26142c;

    public i(z2.b bVar, f3.b bVar2) {
        this.f26140a = bVar;
        this.f26142c = bVar2;
        h0 h0Var = bVar.f36699b;
        if (h0Var instanceof c0) {
            Iterator<E> it = ((c0) h0Var).j().iterator();
            while (it.hasNext()) {
                b0 b0Var = (b0) it.next();
                h(b0Var, new s3.a(b0Var).u(this.f26140a.f36701d));
            }
        }
    }

    private void h(b0 b0Var, s3.a aVar) {
        if (b0Var.getParent() != this.f26140a.f36699b) {
            throw new IllegalArgumentException(String.format("Data source '%s' does not belong to this data view (%s)", b0Var.getName(), this.f26140a.f36699b.getName()));
        }
        if (b0Var != aVar.d()) {
            throw new IllegalArgumentException(String.format("Uri data source does not match model data source (%s =/= %s).", aVar.d(), b0Var));
        }
        e c10 = c(b0Var);
        if (c10 == null) {
            this.f26141b.put(b0Var, new e(this, b0Var, aVar));
        } else {
            c10.h(aVar);
        }
    }

    f3.b a() {
        return this.f26142c;
    }

    public e3.g b() {
        h0 h0Var = this.f26140a.f36699b;
        if (h0Var instanceof e3.g) {
            return (e3.g) h0Var;
        }
        return null;
    }

    e c(b0 b0Var) {
        return (e) this.f26141b.get(b0Var);
    }

    Iterable d() {
        return this.f26141b.values();
    }

    public c0 e() {
        h0 h0Var = this.f26140a.f36699b;
        if (h0Var instanceof c0) {
            return (c0) h0Var;
        }
        return null;
    }

    public z2.b f() {
        return this.f26140a;
    }

    public List g() {
        ArrayList arrayList = new ArrayList(e().E());
        Iterator it = d().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((e) it.next()).a().r().iterator();
            while (it2.hasNext()) {
                u0 u0Var = (u0) n5.d.a(u0.class, (e3.h) it2.next());
                if (u0Var != null) {
                    arrayList.add(u0Var);
                }
            }
        }
        return arrayList;
    }
}
