package x2;

import g3.q;

/* loaded from: classes.dex */
public class b1 extends b {

    /* renamed from: h, reason: collision with root package name */
    private final String f35896h;

    /* renamed from: i, reason: collision with root package name */
    private final String f35897i;

    /* renamed from: j, reason: collision with root package name */
    private final String f35898j;

    public b1(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f35896h = l3.i.g(aVar.k("@optionTarget"));
        this.f35897i = aVar.k("@optionName");
        this.f35898j = u3.g0.f34463h.b(aVar.k("@optionValue"));
    }

    public static boolean L(e3.a aVar) {
        return aVar.a("@optionTarget") != null;
    }

    @Override // x2.b
    public boolean d() {
        q.b u10 = u(new e3.b(this.f35898j));
        if (u10 == q.b.f28082e) {
            return true;
        }
        e5.b.h(this.f35896h, this.f35897i, u10.l());
        return true;
    }

    @Override // x2.b
    public String r() {
        return "";
    }
}
