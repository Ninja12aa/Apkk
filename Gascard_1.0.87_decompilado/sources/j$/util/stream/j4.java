package j$.util.stream;

/* loaded from: classes2.dex */
public final class j4 extends AbstractC1343y2 {

    /* renamed from: b, reason: collision with root package name */
    public boolean f11204b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k4 f11205c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(k4 k4Var, D2 d22) {
        super(d22);
        this.f11205c = k4Var;
        this.f11204b = true;
    }

    @Override // j$.util.stream.AbstractC1343y2, j$.util.stream.D2
    public final void f(long j) {
        this.f11336a.f(-1L);
    }

    @Override // j$.util.stream.C2, j$.util.stream.D2, java.util.function.LongConsumer
    public final void accept(long j) {
        if (this.f11204b) {
            boolean test = this.f11205c.f11211t.test(j);
            this.f11204b = test;
            if (test) {
                this.f11336a.accept(j);
            }
        }
    }

    @Override // j$.util.stream.AbstractC1343y2, j$.util.stream.D2
    public final boolean h() {
        return !this.f11204b || this.f11336a.h();
    }
}
