package x2;

import g3.q;
import x2.b;

/* loaded from: classes.dex */
class c1 extends b {

    /* renamed from: h, reason: collision with root package name */
    private final String f35903h;

    /* renamed from: i, reason: collision with root package name */
    private final String f35904i;

    /* renamed from: j, reason: collision with root package name */
    private final e3.b f35905j;

    public c1(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f35903h = aVar.k("@assignControl");
        this.f35904i = aVar.k("@assignProperty");
        this.f35905j = f.b(aVar);
    }

    public static boolean L(e3.a aVar) {
        return f.d(aVar, "@assignControl", "@assignProperty", "@assignValue");
    }

    @Override // x2.b
    public boolean d() {
        com.genexus.android.core.controls.b1 i10;
        q.b u10;
        if (!u3.g0.f34473r.i(this.f35903h) || !u3.g0.f34473r.i(this.f35904i) || this.f35905j == null || (i10 = i(this.f35903h)) == null || (u10 = u(this.f35905j)) == q.b.f28082e) {
            return true;
        }
        s4.n nVar = (s4.n) n5.d.a(s4.n.class, getContext().i());
        if (nVar != null) {
            nVar.h0().h(this.f35903h, this.f35904i, u10);
        }
        com.genexus.android.layout.c.m(y3.a0.d(this), i10, this.f35904i, u10);
        return true;
    }

    @Override // x2.b
    public boolean h() {
        return false;
    }

    @Override // x2.b
    public String r() {
        return "";
    }

    @Override // x2.b
    public b.c z() {
        return this.f35905j.a().U0() ? b.c.BACKGROUND_THREAD : b.c.MAIN_THREAD;
    }
}
