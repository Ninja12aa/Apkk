package j$.util.stream;

/* loaded from: classes2.dex */
public final class p5 extends f5 {

    /* renamed from: b, reason: collision with root package name */
    public long f12759b;

    /* renamed from: c, reason: collision with root package name */
    public long f12760c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q5 f12761d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(q5 q5Var, k5 k5Var) {
        super(k5Var);
        this.f12761d = q5Var;
        this.f12759b = q5Var.f12780s;
        long j6 = q5Var.f12781t;
        this.f12760c = j6 < 0 ? Long.MAX_VALUE : j6;
    }

    @Override // j$.util.stream.f5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12622a.c(u3.X(j6, this.f12761d.f12780s, this.f12760c));
    }

    @Override // j$.util.stream.j5, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        long j7 = this.f12759b;
        if (j7 == 0) {
            long j8 = this.f12760c;
            if (j8 > 0) {
                this.f12760c = j8 - 1;
                this.f12622a.accept(j6);
                return;
            }
            return;
        }
        this.f12759b = j7 - 1;
    }

    @Override // j$.util.stream.f5, j$.util.stream.k5
    public final boolean e() {
        return this.f12760c == 0 || this.f12622a.e();
    }
}
