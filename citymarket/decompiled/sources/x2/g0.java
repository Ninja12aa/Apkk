package x2;

/* loaded from: classes.dex */
public final class g0 extends b {

    /* renamed from: i, reason: collision with root package name */
    public static final a f35931i = new a(null);

    /* renamed from: h, reason: collision with root package name */
    private final f0 f35932h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final boolean a(e3.a aVar) {
            aa.k.f(aVar, "definition");
            return aa.k.a("composite", aVar.k("@statementName"));
        }
    }

    public g0(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        f0 c10 = e.c(h1Var, aVar, gVar, true);
        aa.k.e(c10, "getInnerActionChildren(c…nition, parameters, true)");
        this.f35932h = c10;
    }

    public static final boolean L(e3.a aVar) {
        return f35931i.a(aVar);
    }

    @Override // x2.b
    public boolean d() {
        new d(this.f35932h).C();
        return true;
    }

    @Override // x2.b
    public boolean h() {
        return true;
    }

    @Override // x2.b
    public String r() {
        return "";
    }
}
