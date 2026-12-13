package O0;

import S0.AbstractC0275z;
import v0.AbstractC1352O;
import v0.C1350M;
import v0.C1351N;

/* loaded from: classes.dex */
public final class t extends AbstractC0275z {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4946c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(AbstractC1352O abstractC1352O, int i9) {
        super(abstractC1352O);
        this.f4946c = i9;
    }

    @Override // S0.AbstractC0275z, v0.AbstractC1352O
    public final C1350M f(int i9, C1350M c1350m, boolean z8) {
        switch (this.f4946c) {
            case 0:
                super.f(i9, c1350m, z8);
                c1350m.f16785f = true;
                break;
            default:
                super.f(i9, c1350m, z8);
                c1350m.f16785f = true;
                break;
        }
        return c1350m;
    }

    @Override // S0.AbstractC0275z, v0.AbstractC1352O
    public final C1351N m(int i9, C1351N c1351n, long j9) {
        switch (this.f4946c) {
            case 0:
                super.m(i9, c1351n, j9);
                c1351n.f16799k = true;
                break;
            default:
                super.m(i9, c1351n, j9);
                c1351n.f16799k = true;
                break;
        }
        return c1351n;
    }
}
