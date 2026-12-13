package C0;

import S0.AbstractC0275z;
import v0.AbstractC1352O;
import v0.C1350M;
import v0.C1351N;
import v0.C1359b;
import v0.C1378u;
import v0.C1381x;

/* loaded from: classes.dex */
public final class r0 extends AbstractC0275z {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f995c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Object f996d;

    public r0(AbstractC1352O abstractC1352O, C1381x c1381x) {
        super(abstractC1352O);
        this.f996d = c1381x;
    }

    @Override // S0.AbstractC0275z, v0.AbstractC1352O
    public C1350M f(int i9, C1350M c1350m, boolean z8) {
        switch (this.f995c) {
            case 0:
                AbstractC1352O abstractC1352O = this.f6200b;
                C1350M f9 = abstractC1352O.f(i9, c1350m, z8);
                if (abstractC1352O.m(f9.f16782c, (C1351N) this.f996d, 0L).a()) {
                    f9.h(c1350m.f16780a, c1350m.f16781b, c1350m.f16782c, c1350m.f16783d, c1350m.f16784e, C1359b.f16869c, true);
                } else {
                    f9.f16785f = true;
                }
                return f9;
            default:
                return super.f(i9, c1350m, z8);
        }
    }

    @Override // S0.AbstractC0275z, v0.AbstractC1352O
    public C1351N m(int i9, C1351N c1351n, long j9) {
        switch (this.f995c) {
            case 1:
                super.m(i9, c1351n, j9);
                C1381x c1381x = (C1381x) this.f996d;
                c1351n.f16791c = c1381x;
                C1378u c1378u = c1381x.f17010b;
                if (c1378u != null) {
                    String str = c1378u.f17006e;
                }
                c1351n.getClass();
                return c1351n;
            default:
                return super.m(i9, c1351n, j9);
        }
    }

    public r0(AbstractC1352O abstractC1352O) {
        super(abstractC1352O);
        this.f996d = new C1351N();
    }
}
