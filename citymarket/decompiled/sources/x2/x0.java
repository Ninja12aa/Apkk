package x2;

import com.genexus.android.core.externalobjects.InteropAPI;
import g3.q;

/* loaded from: classes.dex */
public final class x0 extends k {

    /* renamed from: l, reason: collision with root package name */
    public static final a f36024l = new a(null);

    /* renamed from: k, reason: collision with root package name */
    private final int f36025k;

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
            return S0 != null && aVar.T0() == 6 && aVar.c().size() >= 2 && ha.q.n(S0, InteropAPI.OBJECT_NAME, true) && ha.q.n(k10, "JumpIfNot", true);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x0(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar, r0);
        aa.k.f(h1Var, "context");
        aa.k.f(aVar, "definition");
        aa.k.f(gVar, "parameters");
        e3.b a12 = aVar.a1(0);
        aa.k.e(a12, "definition.getParameter(0)");
        Integer o10 = u3.g0.f34473r.o(aVar.a1(1).c());
        aa.k.e(o10, "Strings.tryParseInt(defi…on.getParameter(1).value)");
        this.f36025k = o10.intValue();
    }

    @Override // x2.b
    protected boolean I() {
        return false;
    }

    @Override // x2.k
    public void N(q.b bVar) {
        aa.k.f(bVar, "value");
        f0 y10 = y();
        if (y10 == null) {
            throw new IllegalStateException("JumpAction cannot be executed without a parent composite.");
        }
        Boolean b10 = bVar.b();
        aa.k.e(b10, "value.coerceToBoolean()");
        if (b10.booleanValue()) {
            return;
        }
        y10.b0(this.f36025k);
    }
}
