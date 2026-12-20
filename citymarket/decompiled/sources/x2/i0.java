package x2;

import g3.q;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
class i0 extends b {

    /* renamed from: h, reason: collision with root package name */
    private final String f35950h;

    /* renamed from: i, reason: collision with root package name */
    private final List f35951i;

    /* renamed from: j, reason: collision with root package name */
    private final List f35952j;

    public i0(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f35950h = aVar.k("@DependencyService");
        this.f35951i = (List) aVar.a("@DependencyServiceInput");
        this.f35952j = (List) aVar.a("@DependencyServiceOutput");
    }

    public static boolean L(e3.a aVar) {
        return x3.v.d(aVar.k("@DependencyService"));
    }

    @Override // x2.b
    public boolean d() {
        HashMap hashMap = new HashMap();
        for (String str : this.f35951i) {
            q.b u10 = u(new e3.b(str));
            hashMap.put(str, u10 != null ? u10.l() : "");
        }
        List e10 = o().e(this.f35950h, hashMap);
        for (int i10 = 0; i10 < this.f35952j.size() && i10 < e10.size(); i10++) {
            F((String) this.f35952j.get(i10), q.b.G((String) e10.get(i10)));
        }
        return true;
    }

    @Override // x2.b
    public String r() {
        return "";
    }
}
