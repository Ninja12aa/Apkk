package j$.util.stream;

/* loaded from: classes2.dex */
public final class l5 extends g5 {

    /* renamed from: b, reason: collision with root package name */
    public long f12707b;

    /* renamed from: c, reason: collision with root package name */
    public long f12708c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m5 f12709d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(m5 m5Var, k5 k5Var) {
        super(k5Var);
        this.f12709d = m5Var;
        this.f12707b = m5Var.f12725s;
        long j6 = m5Var.f12726t;
        this.f12708c = j6 < 0 ? Long.MAX_VALUE : j6;
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12630a.c(u3.X(j6, this.f12709d.f12725s, this.f12708c));
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        long j6 = this.f12707b;
        if (j6 == 0) {
            long j7 = this.f12708c;
            if (j7 > 0) {
                this.f12708c = j7 - 1;
                this.f12630a.n((k5) obj);
                return;
            }
            return;
        }
        this.f12707b = j6 - 1;
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public final boolean e() {
        return this.f12708c == 0 || this.f12630a.e();
    }
}
