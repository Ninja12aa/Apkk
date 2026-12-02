package j$.util.stream;

/* loaded from: classes2.dex */
public final class G2 extends AbstractC1338x2 {

    /* renamed from: b, reason: collision with root package name */
    public long f10947b;

    /* renamed from: c, reason: collision with root package name */
    public long f10948c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H2 f10949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G2(H2 h22, D2 d22) {
        super(d22);
        this.f10949d = h22;
        this.f10947b = h22.f10953s;
        long j = h22.f10954t;
        this.f10948c = j < 0 ? Long.MAX_VALUE : j;
    }

    @Override // j$.util.stream.AbstractC1338x2, j$.util.stream.D2
    public final void f(long j) {
        this.f11327a.f(N1.f(j, this.f10949d.f10953s, this.f10948c));
    }

    @Override // j$.util.stream.B2, j$.util.stream.D2, java.util.function.IntConsumer
    public final void accept(int i6) {
        long j = this.f10947b;
        if (j == 0) {
            long j6 = this.f10948c;
            if (j6 > 0) {
                this.f10948c = j6 - 1;
                this.f11327a.accept(i6);
                return;
            }
            return;
        }
        this.f10947b = j - 1;
    }

    @Override // j$.util.stream.AbstractC1338x2, j$.util.stream.D2
    public final boolean h() {
        return this.f10948c == 0 || this.f11327a.h();
    }
}
