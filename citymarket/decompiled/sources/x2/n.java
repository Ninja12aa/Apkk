package x2;

import g3.q;

/* loaded from: classes.dex */
public final class n extends k {

    /* renamed from: l, reason: collision with root package name */
    public static final a f35987l = new a(null);

    /* renamed from: k, reason: collision with root package name */
    private final e3.b f35988k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final boolean a(e3.a aVar) {
            aa.k.f(aVar, "definition");
            return f.d(aVar, "@assignVariable", "@assignValue") || f.d(aVar, "assignExpression", "expression");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar, r0);
        aa.k.f(h1Var, "context");
        aa.k.f(aVar, "definition");
        aa.k.f(gVar, "parameters");
        e3.b b10 = f.b(aVar);
        aa.k.e(b10, "getAssignmentRight(definition)");
        this.f35988k = f.a(aVar);
    }

    @Override // x2.b
    protected boolean I() {
        return false;
    }

    @Override // x2.k
    public void N(q.b bVar) {
        aa.k.f(bVar, "value");
        E(this.f35988k, bVar);
    }
}
