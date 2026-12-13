package F0;

/* loaded from: classes.dex */
public final class n extends T0.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2187d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final Object f2188e;

    public n(R0.b bVar, int i9) {
        super(i9, bVar.f5672k - 1);
        this.f2188e = bVar;
    }

    @Override // T0.l
    public final long c() {
        switch (this.f2187d) {
            case 0:
                a();
                return ((m) this.f2188e).e(this.f6359c);
            default:
                return ((R0.b) this.f2188e).b((int) this.f6359c) + h();
        }
    }

    @Override // T0.l
    public final long h() {
        switch (this.f2187d) {
            case 0:
                a();
                return ((m) this.f2188e).f(this.f6359c);
            default:
                a();
                return ((R0.b) this.f2188e).f5674o[(int) this.f6359c];
        }
    }

    public n(m mVar, long j9, long j10) {
        super(j9, j10);
        this.f2188e = mVar;
    }
}
