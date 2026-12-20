package m6;

import h2.u0;
import h2.z0;

/* loaded from: classes.dex */
final class r extends d {
    static {
        if (h2.c.b().c()) {
            return;
        }
        z0.f28619h = "client.cfg";
    }

    r() {
    }

    @Override // m6.d
    public n6.d h(u0 u0Var, int i10, String str, boolean z10, boolean z11) {
        return ((s) o(i10)).k(u0Var, str);
    }

    @Override // m6.d
    public x n(t tVar) {
        return new s(tVar);
    }

    @Override // m6.d
    public boolean r(int i10, String str) {
        return ((s) o(i10)).m(str);
    }
}
