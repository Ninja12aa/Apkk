package j$.util.stream;

/* loaded from: classes2.dex */
public final class r5 extends d5 {

    /* renamed from: b, reason: collision with root package name */
    public long f12790b;

    /* renamed from: c, reason: collision with root package name */
    public long f12791c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s5 f12792d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(s5 s5Var, k5 k5Var) {
        super(k5Var);
        this.f12792d = s5Var;
        this.f12790b = s5Var.f12797s;
        long j6 = s5Var.f12798t;
        this.f12791c = j6 < 0 ? Long.MAX_VALUE : j6;
    }

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final void c(long j6) {
        this.f12599a.c(u3.X(j6, this.f12792d.f12797s, this.f12791c));
    }

    @Override // j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        long j6 = this.f12790b;
        if (j6 == 0) {
            long j7 = this.f12791c;
            if (j7 > 0) {
                this.f12791c = j7 - 1;
                this.f12599a.accept(d6);
                return;
            }
            return;
        }
        this.f12790b = j6 - 1;
    }

    @Override // j$.util.stream.d5, j$.util.stream.k5
    public final boolean e() {
        return this.f12791c == 0 || this.f12599a.e();
    }
}
