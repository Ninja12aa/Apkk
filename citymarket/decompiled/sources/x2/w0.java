package x2;

import com.genexus.android.core.externalobjects.InteropAPI;

/* loaded from: classes.dex */
public final class w0 extends b {

    /* renamed from: i, reason: collision with root package name */
    public static final a f36021i = new a(null);

    /* renamed from: h, reason: collision with root package name */
    private final int f36022h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final boolean a(e3.a aVar) {
            aa.k.f(aVar, "definition");
            String S0 = aVar.S0();
            String k10 = aVar.k("@exoMethod");
            aa.k.e(k10, "definition.optStringProperty(\"@exoMethod\")");
            return S0 != null && aVar.T0() == 6 && aVar.c().size() >= 1 && ha.q.n(S0, InteropAPI.OBJECT_NAME, true) && ha.q.n(k10, "Jump", true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        aa.k.f(h1Var, "context");
        aa.k.f(aVar, "definition");
        aa.k.f(gVar, "parameters");
        Integer o10 = u3.g0.f34473r.o(aVar.a1(0).c());
        aa.k.e(o10, "Strings.tryParseInt(defi…on.getParameter(0).value)");
        this.f36022h = o10.intValue();
    }

    @Override // x2.b
    protected boolean I() {
        return false;
    }

    @Override // x2.b
    public boolean d() {
        f0 y10 = y();
        if (y10 == null) {
            throw new IllegalStateException("JumpAction cannot be executed without a parent composite.");
        }
        y10.b0(this.f36022h);
        return true;
    }

    @Override // x2.b
    public String r() {
        return "";
    }
}
