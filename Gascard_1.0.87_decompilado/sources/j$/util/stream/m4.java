package j$.util.stream;

/* loaded from: classes2.dex */
public final class m4 extends AbstractC1333w2 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f11224b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n4 f11225c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(n4 n4Var, D2 d22) {
        super(d22);
        this.f11225c = n4Var;
        this.f11224b = true;
    }

    @Override // j$.util.stream.AbstractC1333w2, j$.util.stream.D2
    public final void f(long j) {
        this.f11312a.f(-1L);
    }

    @Override // j$.util.stream.A2, j$.util.stream.D2, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        if (this.f11224b) {
            boolean test = this.f11225c.f11233t.test(d6);
            this.f11224b = test;
            if (test) {
                this.f11312a.accept(d6);
            }
        }
    }

    @Override // j$.util.stream.AbstractC1333w2, j$.util.stream.D2
    public final boolean h() {
        return !this.f11224b || this.f11312a.h();
    }
}
