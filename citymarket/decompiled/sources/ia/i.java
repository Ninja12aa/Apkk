package ia;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class i {
    public static final k1 a(h0 h0Var, r9.g gVar, j0 j0Var, z9.p pVar) {
        r9.g d10 = c0.d(h0Var, gVar);
        z1 s1Var = j0Var.c() ? new s1(d10, pVar) : new z1(d10, true);
        s1Var.G0(j0Var, s1Var, pVar);
        return s1Var;
    }

    public static /* synthetic */ k1 b(h0 h0Var, r9.g gVar, j0 j0Var, z9.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = r9.h.f33484a;
        }
        if ((i10 & 2) != 0) {
            j0Var = j0.DEFAULT;
        }
        return g.a(h0Var, gVar, j0Var, pVar);
    }
}
