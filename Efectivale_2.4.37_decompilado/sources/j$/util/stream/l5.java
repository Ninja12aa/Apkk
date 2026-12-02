package j$.util.stream;

/* loaded from: classes2.dex */
public final class l5 extends g5 {

    /* renamed from: b, reason: collision with root package name */
    public long f12710b;

    /* renamed from: c, reason: collision with root package name */
    public long f12711c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m5 f12712d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(m5 m5Var, k5 k5Var) {
        super(k5Var);
        this.f12712d = m5Var;
        this.f12710b = m5Var.f12728s;
        long j6 = m5Var.f12729t;
        this.f12711c = j6 < 0 ? Long.MAX_VALUE : j6;
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12633a.c(u3.X(j6, this.f12712d.f12728s, this.f12711c));
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        long j6 = this.f12710b;
        if (j6 == 0) {
            long j7 = this.f12711c;
            if (j7 > 0) {
                this.f12711c = j7 - 1;
                this.f12633a.n((k5) obj);
                return;
            }
            return;
        }
        this.f12710b = j6 - 1;
    }

    @Override // j$.util.stream.g5, j$.util.stream.k5
    public final boolean e() {
        return this.f12711c == 0 || this.f12633a.e();
    }
}
