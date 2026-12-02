package j$.util.stream;

/* loaded from: classes2.dex */
public final class I2 extends AbstractC1343y2 {

    /* renamed from: b, reason: collision with root package name */
    public long f10962b;

    /* renamed from: c, reason: collision with root package name */
    public long f10963c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J2 f10964d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I2(J2 j22, D2 d22) {
        super(d22);
        this.f10964d = j22;
        this.f10962b = j22.f10975s;
        long j = j22.f10976t;
        this.f10963c = j < 0 ? Long.MAX_VALUE : j;
    }

    @Override // j$.util.stream.AbstractC1343y2, j$.util.stream.D2
    public final void f(long j) {
        this.f11336a.f(N1.f(j, this.f10964d.f10975s, this.f10963c));
    }

    @Override // j$.util.stream.C2, j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        long j6 = this.f10962b;
        if (j6 == 0) {
            long j7 = this.f10963c;
            if (j7 > 0) {
                this.f10963c = j7 - 1;
                this.f11336a.accept(j);
                return;
            }
            return;
        }
        this.f10962b = j6 - 1;
    }

    @Override // j$.util.stream.AbstractC1343y2, j$.util.stream.D2
    public final boolean h() {
        return this.f10963c == 0 || this.f11336a.h();
    }
}
