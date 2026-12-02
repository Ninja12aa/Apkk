package j$.util.stream;

/* loaded from: classes2.dex */
public final class K2 extends AbstractC1333w2 {

    /* renamed from: b, reason: collision with root package name */
    public long f10980b;

    /* renamed from: c, reason: collision with root package name */
    public long f10981c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ L2 f10982d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K2(L2 l22, D2 d22) {
        super(d22);
        this.f10982d = l22;
        this.f10980b = l22.f10987s;
        long j = l22.f10988t;
        this.f10981c = j < 0 ? Long.MAX_VALUE : j;
    }

    @Override // j$.util.stream.AbstractC1333w2, j$.util.stream.D2
    public final void f(long j) {
        this.f11312a.f(N1.f(j, this.f10982d.f10987s, this.f10981c));
    }

    @Override // j$.util.stream.A2, j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        long j = this.f10980b;
        if (j == 0) {
            long j6 = this.f10981c;
            if (j6 > 0) {
                this.f10981c = j6 - 1;
                this.f11312a.accept(d6);
                return;
            }
            return;
        }
        this.f10980b = j - 1;
    }

    @Override // j$.util.stream.AbstractC1333w2, j$.util.stream.D2
    public final boolean h() {
        return this.f10981c == 0 || this.f11312a.h();
    }
}
