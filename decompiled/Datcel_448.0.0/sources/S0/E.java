package S0;

import v0.AbstractC1352O;
import v0.C1350M;
import v0.C1351N;
import v0.C1359b;
import v0.C1381x;

/* loaded from: classes.dex */
public final class E extends AbstractC1352O {

    /* renamed from: b, reason: collision with root package name */
    public final C1381x f5889b;

    public E(C1381x c1381x) {
        this.f5889b = c1381x;
    }

    @Override // v0.AbstractC1352O
    public final int b(Object obj) {
        return obj == D.f5886e ? 0 : -1;
    }

    @Override // v0.AbstractC1352O
    public final C1350M f(int i9, C1350M c1350m, boolean z8) {
        c1350m.h(z8 ? 0 : null, z8 ? D.f5886e : null, 0, -9223372036854775807L, 0L, C1359b.f16869c, true);
        return c1350m;
    }

    @Override // v0.AbstractC1352O
    public final int h() {
        return 1;
    }

    @Override // v0.AbstractC1352O
    public final Object l(int i9) {
        return D.f5886e;
    }

    @Override // v0.AbstractC1352O
    public final C1351N m(int i9, C1351N c1351n, long j9) {
        Object obj = C1351N.f16787q;
        c1351n.b(this.f5889b, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0L);
        c1351n.f16799k = true;
        return c1351n;
    }

    @Override // v0.AbstractC1352O
    public final int o() {
        return 1;
    }
}
