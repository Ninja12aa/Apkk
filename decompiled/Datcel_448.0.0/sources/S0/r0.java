package S0;

/* loaded from: classes.dex */
public final class r0 implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final j0 f6151a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6152b;

    public r0(j0 j0Var, long j9) {
        this.f6151a = j0Var;
        this.f6152b = j9;
    }

    @Override // S0.j0
    public final void a() {
        this.f6151a.a();
    }

    @Override // S0.j0
    public final boolean f() {
        return this.f6151a.f();
    }

    @Override // S0.j0
    public final int g(A0.l lVar, B0.g gVar, int i9) {
        int g2 = this.f6151a.g(lVar, gVar, i9);
        if (g2 == -4) {
            gVar.f255t += this.f6152b;
        }
        return g2;
    }

    @Override // S0.j0
    public final int h(long j9) {
        return this.f6151a.h(j9 - this.f6152b);
    }
}
