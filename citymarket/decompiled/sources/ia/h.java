package ia;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class h {
    public static final Object a(r9.g gVar, z9.p pVar) {
        x0 a10;
        d1 d1Var;
        Thread currentThread = Thread.currentThread();
        r9.e eVar = (r9.e) gVar.c(r9.e.V2);
        if (eVar == null) {
            a10 = b2.f29373a.b();
            d1Var = d1.f29385a;
            gVar = gVar.h(a10);
        } else {
            x0 x0Var = eVar instanceof x0 ? (x0) eVar : null;
            if (x0Var != null) {
                x0 x0Var2 = x0Var.v0() ? x0Var : null;
                if (x0Var2 != null) {
                    a10 = x0Var2;
                    d1Var = d1.f29385a;
                }
            }
            a10 = b2.f29373a.a();
            d1Var = d1.f29385a;
        }
        e eVar2 = new e(c0.d(d1Var, gVar), currentThread, a10);
        eVar2.G0(j0.DEFAULT, eVar2, pVar);
        return eVar2.H0();
    }

    public static /* synthetic */ Object b(r9.g gVar, z9.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = r9.h.f33484a;
        }
        return g.c(gVar, pVar);
    }
}
