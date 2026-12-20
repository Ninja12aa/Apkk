package x2;

import com.genexus.android.core.externalobjects.PropertiesTypeAPI;
import g3.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
class y0 extends b {

    /* renamed from: i, reason: collision with root package name */
    private static final Set f36027i = x3.v.g("FromImage", PropertiesTypeAPI.METHOD_FROM_JSON, "FromString", "FromURL", "SetEmpty");

    /* renamed from: h, reason: collision with root package name */
    private final g3.d0 f36028h;

    protected y0(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        g3.q b10 = g3.s.b((t3.b) aVar.o0(t3.b.class, "targetExpression"));
        String k10 = aVar.k("@method");
        ArrayList arrayList = new ArrayList();
        Iterator it = aVar.c().iterator();
        while (it.hasNext()) {
            arrayList.add(((e3.b) it.next()).a());
        }
        this.f36028h = g3.s.a(b10, k10, arrayList);
    }

    public static boolean L(e3.a aVar) {
        return f.d(aVar, "targetExpression", "@method");
    }

    @Override // x2.b
    public boolean d() {
        q.b u10 = u(new e3.b(this.f36028h));
        if (u10.o() == q.a.UNKNOWN || !f36027i.contains(this.f36028h.getMethod())) {
            return true;
        }
        E(new e3.b(null, this.f36028h.u().toString(), this.f36028h.u()), u10);
        return true;
    }

    @Override // x2.b
    public String r() {
        return "";
    }
}
