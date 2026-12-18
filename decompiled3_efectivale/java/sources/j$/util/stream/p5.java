package j$.util.stream;

/* loaded from: classes2.dex */
public final class p5 extends f5 {

    /* renamed from: b, reason: collision with root package name */
    public long f12756b;

    /* renamed from: c, reason: collision with root package name */
    public long f12757c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q5 f12758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(q5 q5Var, k5 k5Var) {
        super(k5Var);
        this.f12758d = q5Var;
        this.f12756b = q5Var.f12777s;
        long j6 = q5Var.f12778t;
        this.f12757c = j6 < 0 ? Long.MAX_VALUE : j6;
    }

    @Override // j$.util.stream.f5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12619a.c(u3.X(j6, this.f12758d.f12777s, this.f12757c));
    }

    @Override // j$.util.stream.j5, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        long j7 = this.f12756b;
        if (j7 == 0) {
            long j8 = this.f12757c;
            if (j8 > 0) {
                this.f12757c = j8 - 1;
                this.f12619a.accept(j6);
                return;
            }
            return;
        }
        this.f12756b = j7 - 1;
    }

    @Override // j$.util.stream.f5, j$.util.stream.k5
    public final boolean e() {
        return this.f12757c == 0 || this.f12619a.e();
    }
}
