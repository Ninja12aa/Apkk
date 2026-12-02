package j$.util.stream;

/* loaded from: classes2.dex */
public final class r5 extends d5 {

    /* renamed from: b, reason: collision with root package name */
    public long f12793b;

    /* renamed from: c, reason: collision with root package name */
    public long f12794c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s5 f12795d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(s5 s5Var, k5 k5Var) {
        super(k5Var);
        this.f12795d = s5Var;
        this.f12793b = s5Var.f12800s;
        long j6 = s5Var.f12801t;
        this.f12794c = j6 < 0 ? Long.MAX_VALUE : j6;
    }

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12602a.c(u3.X(j6, this.f12795d.f12800s, this.f12794c));
    }

    @Override // j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        long j6 = this.f12793b;
        if (j6 == 0) {
            long j7 = this.f12794c;
            if (j7 > 0) {
                this.f12794c = j7 - 1;
                this.f12602a.accept(d6);
                return;
            }
            return;
        }
        this.f12793b = j6 - 1;
    }

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final boolean e() {
        return this.f12794c == 0 || this.f12602a.e();
    }
}
